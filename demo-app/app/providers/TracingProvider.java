package app.providers;

import io.javelin.core.Application;
import io.javelin.core.ServiceProvider;
import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.exporter.otlp.metrics.OtlpGrpcMetricExporter;
import io.opentelemetry.exporter.otlp.trace.OtlpGrpcSpanExporter;
import io.opentelemetry.sdk.OpenTelemetrySdk;
import io.opentelemetry.sdk.metrics.SdkMeterProvider;
import io.opentelemetry.sdk.metrics.export.PeriodicMetricReader;
import io.opentelemetry.sdk.trace.SdkTracerProvider;
import io.opentelemetry.sdk.trace.export.BatchSpanProcessor;

import java.time.Duration;

/**
 * Example OpenTelemetry wiring: installs OTLP trace and metrics exporters only when
 * OTEL_EXPORTER_OTLP_ENDPOINT is set, so local runs stay dependency-free.
 */
public final class TracingProvider implements ServiceProvider {
    @Override
    public void register(Application app) {
        String endpoint = app.env().get("OTEL_EXPORTER_OTLP_ENDPOINT").orElse("");
        if (endpoint.isBlank()) {
            return;
        }
        OtlpGrpcSpanExporter exporter = OtlpGrpcSpanExporter.builder()
                .setEndpoint(endpoint)
                .build();
        SdkTracerProvider tracerProvider = SdkTracerProvider.builder()
                .addSpanProcessor(BatchSpanProcessor.builder(exporter).build())
                .build();
        OtlpGrpcMetricExporter metricExporter = OtlpGrpcMetricExporter.builder()
                .setEndpoint(endpoint)
                .build();
        SdkMeterProvider meterProvider = SdkMeterProvider.builder()
                .registerMetricReader(PeriodicMetricReader.builder(metricExporter)
                        .setInterval(Duration.ofSeconds(15))
                        .build())
                .build();
        // buildAndRegisterGlobal() installs GlobalOpenTelemetry exactly once.
        OpenTelemetrySdk.builder()
                .setTracerProvider(tracerProvider)
                .setMeterProvider(meterProvider)
                .buildAndRegisterGlobal();
        GlobalOpenTelemetry.getMeter("javelin-demo").counterBuilder("javelin.demo.startup")
                .build()
                .add(1);
    }
}
