package ma.ens.tpmonitoring.service;

import io.micrometer.core.instrument.Metrics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service de démonstration avec :
 *  - Journalisation SLF4J structurée (INFO / ERROR)
 *  - Simulation de charge (Thread.sleep)
 *  - Compteur Micrometer personnalisé exporté vers Prometheus
 */
@Service
public class DemoService {

    // Logger SLF4J — les messages apparaissent dans logs/application.log
    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    /**
     * Simule un traitement métier.
     * Enregistre un compteur personnalisé dans Prometheus.
     */
    public String processData() {
        logger.info("Démarrage du traitement des données");

        try {
            // Simulation d'un traitement de 500ms
            Thread.sleep(500);
        } catch (InterruptedException e) {
            logger.error("Erreur dans le traitement", e);
        }

        // Incrémente un compteur Micrometer — visible sur /actuator/prometheus
        // sous le nom : custom_requests_count_total
        Metrics.counter("custom.requests.count").increment();

        logger.info("Traitement terminé avec succès");
        return "Traitement effectué";
    }

    /**
     * Simule une erreur pour tester les logs d'erreur.
     */
    public String simulateError() {
        logger.warn("Simulation d'une situation anormale");
        logger.error("Erreur simulée pour les tests de supervision");
        return "Erreur simulée enregistrée dans les logs";
    }
}
