package pl.es8it.mas.autotests.common.hooks;

import pl.es8it.mas.autotests.common.client.AbstractClient;

import static org.awaitility.Awaitility.await;
import static pl.es8it.mas.autotests.common.config.TechnicalRequirements.getServicesReadinessPollInterval;
import static pl.es8it.mas.autotests.common.config.TechnicalRequirements.getServicesReadinessTimeout;

public final class Readiness {

    private Readiness() {
    }

    public static void waitUntilReady(AbstractClient client) {
        await("%s is ready".formatted(client.getApplicationName()))
                .atMost(getServicesReadinessTimeout())
                .pollInterval(getServicesReadinessPollInterval())
                .ignoreExceptions()
                .until(client::isReady);
    }
}
