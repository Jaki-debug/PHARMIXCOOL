Pharmix : API de gestion de pharmacie

Pharmix est une API REST pour la gestion de stock d’une pharmacie.
Elle permet de détecter les produits périmés ou proches de la péremption, d’identifier les ruptures de stock, 
de gérer les mouvements de stock, et de visualiser un dashboard (produits les plus vendus, alertes, tendances).

Fonctionnalités principales

Détection automatique des produits périmés et des produits bientôt périmés.

Alertes pour ruptures de stock et seuils personnalisables.

CRUD complet pour produits, fournisseurs, commandes et ventes.

Historique des mouvements de stock (entrées/sorties, ajustements).

Dashboard avec métriques : top produits vendus, tendances de vente, valeur du stock, alertes en cours.

Authentification JWT + rôles (admin, gestionnaire, pharmacien).

API documentée (OpenAPI / Swagger).

Cas d’usage

Il analyse automatiquement la date de péremption et signale les lots expirés ou proches d’expiration.

Il notifie quand un produit atteint un seuil minimal (rupture imminente).

Il génère des rapports de ventes pour prioriser les achats et optimiser les rotations de stock.

Interface front (séparée) peut consommer les endpoints pour afficher un dashboard interactif.

📦 Endpoints principaux (exemples)
