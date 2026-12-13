package io.javelin.support;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.function.UnaryOperator;

public final class Image {
    private Image() {
    }

    public static Handle of(Path path) {
        return new Handle(path);
    }

    public static boolean isImage(Path path) {
        return info(path).isPresent();
    }

    public static Optional<Info> info(Path path) {
        Objects.requireNonNull(path, "path");
        try (var stream = Files.newInputStream(path);
             ImageInputStream input = ImageIO.createImageInputStream(stream)) {
            if (input == null) {
                return Optional.empty();
            }
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) {
                return Optional.empty();
            }
            ImageReader reader = readers.next();
            try {
                reader.setInput(input, true, true);
                return Optional.of(new Info(
                        reader.getWidth(0),
                        reader.getHeight(0),
                        reader.getFormatName().toLowerCase(Locale.ROOT)
                ));
            } finally {
                reader.dispose();
            }
        } catch (IOException exception) {
            return Optional.empty();
        }
    }

    public static Dimensions dimensions(Path path) {
        return info(path)
                .map(Info::dimensions)
                .orElseThrow(() -> new IllegalArgumentException("Unable to read image dimensions from " + path));
    }

    public static BufferedImage read(Path path) {
        Objects.requireNonNull(path, "path");
        try {
            BufferedImage image = ImageIO.read(path.toFile());
            if (image == null) {
                throw new IllegalArgumentException("Unable to read image from " + path);
            }
            return image;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read image from " + path, exception);
        }
    }

    /**
     * Scales to exact dimensions with bicubic interpolation. Pure Java2D, so
     * it works headless; for thumbnails that preserve aspect ratio use
     * {@link #thumbnail(Path, Path, int, int)} instead.
     */
    public static BufferedImage resize(BufferedImage image, int width, int height) {
        Objects.requireNonNull(image, "image");
        if (width < 1) {
            throw new IllegalArgumentException("width must be at least 1");
        }
        if (height < 1) {
            throw new IllegalArgumentException("height must be at least 1");
        }
        int type = image.getType() == BufferedImage.TYPE_CUSTOM ? BufferedImage.TYPE_INT_ARGB : image.getType();
        BufferedImage resized = new BufferedImage(width, height, type);
        Graphics2D graphics = resized.createGraphics();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.drawImage(image, 0, 0, width, height, null);
        } finally {
            graphics.dispose();
        }
        return resized;
    }

    /**
     * Aspect-preserving fit inside the box. Never upscales: small images keep
     * their original size instead of blurring up.
     */
    public static Dimensions fit(Dimensions original, int maxWidth, int maxHeight) {
        Objects.requireNonNull(original, "original");
        if (maxWidth < 1) {
            throw new IllegalArgumentException("maxWidth must be at least 1");
        }
        if (maxHeight < 1) {
            throw new IllegalArgumentException("maxHeight must be at least 1");
        }
        double scale = Math.min((double) maxWidth / original.width(), (double) maxHeight / original.height());
        if (scale >= 1.0) {
            return original;
        }
        return new Dimensions(Math.max(1, (int) (original.width() * scale)),
                Math.max(1, (int) (original.height() * scale)));
    }

    /**
     * Reads, aspect-fit resizes, and writes in one call. The output format
     * comes from the target extension ({@code thumb.webp}); an extensionless
     * target writes PNG.
     */
    public static Path thumbnail(Path source, Path target, int maxWidth, int maxHeight) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        Dimensions size = dimensions(source);
        Dimensions fitted = fit(size, maxWidth, maxHeight);
        return write(resize(read(source), fitted.width(), fitted.height()), target);
    }

    public static Path write(BufferedImage image, Path target) {
        Objects.requireNonNull(image, "image");
        Objects.requireNonNull(target, "target");
        String format = File.extension(target);
        if (format.isEmpty()) {
            format = "png";
        }
        try {
            File.ensureParentDirectory(target);
            if (!ImageIO.write(image, format, target.toFile())) {
                throw new IllegalArgumentException("No image writer for format: " + format);
            }
            return target;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to write image to " + target, exception);
        }
    }

    public static final class Handle {
        private final Path path;

        private Handle(Path path) {
            this.path = Objects.requireNonNull(path, "path");
        }

        public Path path() {
            return path;
        }

        public boolean exists() {
            return Files.exists(path);
        }

        public boolean isImage() {
            return Image.isImage(path);
        }

        public Optional<Info> info() {
            return Image.info(path);
        }

        public Dimensions dimensions() {
            return Image.dimensions(path);
        }

        public int width() {
            return info().map(Info::width).orElseThrow(() -> new IllegalArgumentException("Unable to read image dimensions from " + path));
        }

        public int height() {
            return info().map(Info::height).orElseThrow(() -> new IllegalArgumentException("Unable to read image dimensions from " + path));
        }

        public String format() {
            return info().map(Info::format).orElseThrow(() -> new IllegalArgumentException("Unable to read image metadata from " + path));
        }

        public BufferedImage read() {
            return Image.read(path);
        }

        public BufferedImage resize(int width, int height) {
            return Image.resize(read(), width, height);
        }

        public Path thumbnail(Path target, int maxWidth, int maxHeight) {
            return Image.thumbnail(path, target, maxWidth, maxHeight);
        }

        public Handle when(boolean condition, UnaryOperator<Handle> callback) {
            Objects.requireNonNull(callback, "callback");
            return condition ? Objects.requireNonNull(callback.apply(this), "callback result") : this;
        }

        public Handle unless(boolean condition, UnaryOperator<Handle> callback) {
            return when(!condition, callback);
        }
    }

    public record Info(int width, int height, String format) {
        public Info {
            Objects.requireNonNull(format, "format");
        }

        public Dimensions dimensions() {
            return new Dimensions(width, height);
        }
    }

    public record Dimensions(int width, int height) {
    }
}
