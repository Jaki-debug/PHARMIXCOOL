package com.pharmacie.pharmacie.controller;

import com.pharmacie.pharmacie.model.Commande;
import com.pharmacie.pharmacie.service.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/paiement")
public class PaiementController {

    @Autowired
    private PaiementService paiementService;

    // 1️⃣ Crée une commande et génère une référence unique
    @PostMapping("/creer-commande")
    public ResponseEntity<Commande> creerCommande(@RequestBody Commande commande) {
        String reference = "CMD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        commande.setReference(reference);
        commande.setStatutPaiement("pending");

        Commande sauvegardee = paiementService.sauvegarderCommande(commande);
        return ResponseEntity.ok(sauvegardee);
    }

    // 2️⃣ Initie le paiement et récupère le checkout_url PayDunya
    @PostMapping("/initier")
    public ResponseEntity<Map<String, Object>> initierPaiement(@RequestBody Commande commande) {
        Map<String, Object> response = paiementService.creerCheckoutUrl(commande);
        return ResponseEntity.ok(response);
    }

    // 3️⃣ Callback PayDunya (IPN) pour mise à jour du statut de paiement
    @PostMapping("/notification")
    public ResponseEntity<String> recevoirNotification(@RequestBody Map<String, Object> payload) {
        String reference = (String) payload.get("custom_data"); // référence de la commande
        String statut = (String) payload.get("status");          // completed, cancelled, pending

        paiementService.trouverParReference(reference).ifPresent(commande -> {
            commande.setStatutPaiement(statut);
            paiementService.sauvegarderCommande(commande);
        });

        return ResponseEntity.ok("Notification reçue");
    }
}
