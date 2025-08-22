package com.pharmacie.pharmacie.service;

import com.pharmacie.pharmacie.model.Commande;
import com.pharmacie.pharmacie.repository.CommandeRepository;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PaiementService {

    @Autowired
    private CommandeRepository commandeRepository;

    // ✅ Sauvegarde une commande
    public Commande sauvegarderCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    // ✅ Cherche une commande par référence
    public Optional<Commande> trouverParReference(String reference) {
        return commandeRepository.findByReference(reference);
    }

    // ✅ Créer le checkout_url PayDunya
    public Map<String, Object> creerCheckoutUrl(Commande commande) {
        // --- Clés API de test PayDunya ---
        String masterKey = "eTGzzjeP-puSb-VFnw-rAJn-raNvlT4vnq5G";
        String privateKey = "test_private_X3fvFPPev213o6OS1a58wDPNylI";
        String token = "3z40n2ls6w35mI2vaKAr";

        // Construire la facture
        JSONObject item = new JSONObject()
                .put("name", "Commande " + commande.getReference())
                .put("quantity", 1)
                .put("unit_price", commande.getTotalCommande())
                .put("total_price", commande.getTotalCommande());

        JSONObject invoice = new JSONObject()
                .put("items", new JSONArray().put(item))
                .put("total_amount", commande.getTotalCommande())
                .put("custom_data", commande.getReference());

        JSONObject store = new JSONObject()
                .put("name", "Pharmacie XYZ")
                .put("tagline", "Gestion de commandes");

        JSONObject actions = new JSONObject()
                .put("callback_url", "https://b01f31301aaa.ngrok-free.app/api/paiement/notification")
                .put("return_url", "https://b01f31301aaa.ngrok-free.app/success")
                .put("cancel_url", "https://b01f31301aaa.ngrok-free.app/cancel");

        JSONObject data = new JSONObject()
                .put("invoice", invoice)
                .put("store", store)
                .put("actions", actions);

        // Préparer la requête HTTP
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("PAYDUNYA-MASTER-KEY", masterKey);
        headers.set("PAYDUNYA-PRIVATE-KEY", privateKey);
        headers.set("PAYDUNYA-TOKEN", token);

        HttpEntity<String> request = new HttpEntity<>(data.toString(), headers);
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://app.paydunya.com/api/v1/checkout-invoice/create",
                request,
                String.class
        );

        JSONObject jsonResponse = new JSONObject(response.getBody());
        String checkoutUrl = jsonResponse
                .getJSONObject("response_text")
                .optString("invoice_url", "");

        Map<String, Object> result = new HashMap<>();
        result.put("checkout_url", checkoutUrl);
        return result;
    }
}
