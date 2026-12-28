package pl.es8it.mas.autotests.common.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;

public final class TechnicalRequirements {

    private static final String REQUIREMENTS_FILE = "requirements/technical-requirements.yaml";
    private static final JsonNode REQUIREMENTS = load();

    private TechnicalRequirements() {
    }

    public static Duration getEndpointsResponseTimeout() {
        return Duration.ofMillis(get("mas.requirements.performance.endpoints.response-timeout").asLong());
    }

    public static String getEndpointsResponseErrorCodePattern() {
        return get("mas.requirements.conventions.endpoints.response-error.error-code-pattern").asText();
    }

    public static Duration getServicesReadinessTimeout() {
        return Duration.ofMillis(get("mas.requirements.performance.services.readiness.timeout").asLong());
    }

    public static Duration getServicesReadinessPollInterval() {
        return Duration.ofMillis(get("mas.requirements.performance.services.readiness.poll-interval").asLong());
    }

    private static JsonNode get(String property) {
        JsonNode value = REQUIREMENTS.at("/%s".formatted(property.replace('.', '/')));
        if (value.isMissingNode() || value.isNull()) {
            throw new IllegalStateException("Missing %s in %s".formatted(property, REQUIREMENTS_FILE));
        }
        return value;
    }

    private static JsonNode load() {
        try (InputStream file = TechnicalRequirements.class.getClassLoader().getResourceAsStream(REQUIREMENTS_FILE)) {
            if (file == null) {
                throw new IllegalStateException("Missing %s on classpath".formatted(REQUIREMENTS_FILE));
            }
            return new YAMLMapper().readTree(file);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
