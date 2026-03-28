package ma.ens.tpmonitoring.controller;

import ma.ens.tpmonitoring.service.DemoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST de démonstration.
 *
 * Chaque appel à /process :
 *  - Génère des logs dans logs/application.log
 *  - Incrémente le compteur custom.requests.count dans Prometheus
 *  - Contribue aux métriques HTTP visibles sur /actuator/prometheus
 */
@RestController
public class DemoController {

    private final DemoService service;

    public DemoController(DemoService service) {
        this.service = service;
    }

    /**
     * GET /process — Déclenche un traitement avec simulation de charge.
     * Chaque appel incrémente le compteur Prometheus.
     */
    @GetMapping("/process")
    public String process() {
        return service.processData();
    }

    /**
     * GET /error — Simule une erreur pour tester les alertes Prometheus.
     */
    @GetMapping("/error")
    public String error() {
        return service.simulateError();
    }

    /**
     * GET / — Page d'accueil simple pour vérifier que l'app tourne.
     */
    @GetMapping("/")
    public String home() {
        return "Application opérationnelle. Endpoints : /process | /error | /actuator/health | /actuator/prometheus";
    }
}
