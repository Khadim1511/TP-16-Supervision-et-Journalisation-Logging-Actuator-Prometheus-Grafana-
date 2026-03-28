# TP 16 — Supervision Spring Boot : Actuator + Prometheus + Grafana

## Structure du projet

```
tp-monitoring/
├── src/main/java/ma/ens/tpmonitoring/
│   ├── TpMonitoringApplication.java
│   ├── controller/
│   │   └── DemoController.java
│   ├── service/
│   │   └── DemoService.java
├── src/main/resources/
│   └── application.properties
├── logs/                        ← Fichiers de log générés
├── prometheus.yml               ← Config scraping Prometheus
├── alert-rules.yml              ← Règles d'alertes Prometheus
├── docker-compose.yml           ← Stack complète (app+prometheus+grafana)
└── pom.xml
```

## Lancer le projet

### 1. Lancer l'application seule
```bash
mvn spring-boot:run
```

### 2. Endpoints Actuator disponibles
| Endpoint | URL |
|----------|-----|
| Health | http://localhost:8080/actuator/health |
| Info | http://localhost:8080/actuator/info |
| Métriques JVM | http://localhost:8080/actuator/metrics |
| **Export Prometheus** | http://localhost:8080/actuator/prometheus |

### 3. Générer des métriques
```bash
curl http://localhost:8080/process
curl http://localhost:8080/error
```

### 4. Voir les logs en direct
```bash
tail -f logs/application.log
```

### 5. Lancer la stack complète (Docker)
```bash
# Construire l'image Spring Boot
mvn clean package -DskipTests
docker build -t spring-monitoring:1.0 .

# Lancer Prometheus + Grafana + App
docker-compose up -d
```

### 6. Accès aux interfaces
| Service | URL | Identifiants |
|---------|-----|-------------|
| Application | http://localhost:8080 | — |
| Prometheus | http://localhost:9090 | — |
| Grafana | http://localhost:3000 | admin / admin |

### 7. Requêtes PromQL utiles
```promql
# Requêtes HTTP par seconde
rate(http_server_requests_seconds_count[1m])

# Mémoire heap JVM utilisée
jvm_memory_used_bytes{area="heap"}

# Compteur personnalisé
custom_requests_count_total
```

### 8. Importer le dashboard Grafana
- Dashboards → Import → ID : **4701** (Spring Boot Statistics)
- Sélectionner Prometheus comme source de données
# TP-16-Supervision-et-Journalisation-Logging-Actuator-Prometheus-Grafana-
