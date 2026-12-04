package io.javelin.cli.generator;

import io.javelin.cli.CliException;

import java.util.Locale;

/** Selects the file set and stubs used by {@code javelin new --template=...}. */
public enum ProjectTemplate {
    WEB("web", "home-controller.stub", "routes.stub", "workspace-readme.stub", true),
    API("api", "api-controller.stub", "api-routes.stub", "workspace-readme-api.stub", false),
    MINIMAL("minimal", "api-controller.stub", "api-routes.stub", "workspace-readme-minimal.stub", false),
    SAAS("saas", "saas-controller.stub", "saas-routes.stub", "workspace-readme-saas.stub", true);

    private final String key;
    private final String controllerStub;
    private final String routesStub;
    private final String readmeStub;
    private final boolean frontend;

    ProjectTemplate(String key, String controllerStub, String routesStub, String readmeStub, boolean frontend) {
        this.key = key;
        this.controllerStub = controllerStub;
        this.routesStub = routesStub;
        this.readmeStub = readmeStub;
        this.frontend = frontend;
    }

    public static ProjectTemplate parse(String value) {
        if (value == null || value.isBlank()) {
            return WEB;
        }
        for (ProjectTemplate template : values()) {
            if (template.key.equalsIgnoreCase(value.trim())) {
                return template;
            }
        }
        throw new CliException("Unknown project template: " + value,
                "Use one of: web, api, minimal, saas.");
    }

    public String key() {
        return key;
    }

    public String controllerStub() {
        return controllerStub;
    }

    public String routesStub() {
        return routesStub;
    }

    public String readmeStub() {
        return readmeStub;
    }

    public boolean includesFrontend() {
        return frontend;
    }

    public boolean isSaas() {
        return this == SAAS;
    }

    public String label() {
        return key.toUpperCase(Locale.ROOT);
    }
}
