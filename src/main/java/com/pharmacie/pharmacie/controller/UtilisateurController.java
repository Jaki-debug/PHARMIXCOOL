package com.pharmacie.pharmacie.controller;

import com.pharmacie.pharmacie.model.Utilisateur;
import com.pharmacie.pharmacie.service.UtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/utilisateur")
public class UtilisateurController {

    @Autowired
    private UtilisateurService utilisateurService;

    @PostMapping("/creer")
    public ResponseEntity<?> creerUtilisateur(@RequestBody Utilisateur utilisateur) {
        // Vérification que le mot de passe est renseigné
        if (utilisateur.getMotDePasse() == null || utilisateur.getMotDePasse().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Mot de passe obligatoire");
        }

        // Vérification que l'email est renseigné
        if (utilisateur.getEmail() == null || utilisateur.getEmail().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Email obligatoire");
        }

        // Sauvegarde via le service
        Utilisateur utilisateurCree = utilisateurService.creerUtilisateur(utilisateur);

        // Retourne l'objet créé avec un code 201
        return new ResponseEntity<>(utilisateurCree, HttpStatus.CREATED);
    }



    @GetMapping("/{id}")
    public ResponseEntity<Utilisateur> getUtilisateur(@PathVariable Integer id) {  // Changed Long to Integer
        Optional<Utilisateur> utilisateur = utilisateurService.getUtilisateurById(id);
        if (utilisateur.isPresent()) {
            return new ResponseEntity<>(utilisateur.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/")
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurService.getTousLesUtilisateurs();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> updateUtilisateur(@PathVariable Integer id, @RequestBody Utilisateur utilisateur) {  // Changed Long to Integer
        Optional<Utilisateur> utilisateurUpdated = utilisateurService.updateUtilisateur(id, utilisateur);
        if (utilisateurUpdated.isPresent()) {
            return new ResponseEntity<>(utilisateurUpdated.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilisateur(@PathVariable Integer id) {  // Changed Long to Integer
        boolean isDeleted = utilisateurService.deleteUtilisateur(id);
        if (isDeleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    
    //17 AOUT
    
    @PostMapping("/connexion")
    public ResponseEntity<?> connecterUtilisateur(@RequestBody Utilisateur loginRequest) {
        Optional<Utilisateur> utilisateurOpt = utilisateurService.connecter(loginRequest.getEmail(), loginRequest.getMotDePasse());
        if (utilisateurOpt.isPresent()) {
            return ResponseEntity.ok(utilisateurOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou mot de passe incorrect");
        }
    }
}
