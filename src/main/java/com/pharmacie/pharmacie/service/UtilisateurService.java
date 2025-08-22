package com.pharmacie.pharmacie.service;

import com.pharmacie.pharmacie.model.Utilisateur;
import com.pharmacie.pharmacie.repository.UtilisateurRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UtilisateurService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    // Création utilisateur, avec hachage du mot de passe
    public Utilisateur registerUser(Utilisateur utilisateur) {
        // S'assurer que le rôle n'est pas null ou vide
        if (utilisateur.getRole() == null || utilisateur.getRole().isEmpty()) {
            utilisateur.setRole("user"); // rôle par défaut
        }
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        return utilisateurRepository.save(utilisateur);
    }

    // Récupérer un utilisateur par son ID
    public Optional<Utilisateur> getUtilisateurById(Integer id) {
        return utilisateurRepository.findById(id);
    }

    // Récupérer tous les utilisateurs
    public List<Utilisateur> getTousLesUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    // Mettre à jour un utilisateur
    public Optional<Utilisateur> updateUtilisateur(Integer id, Utilisateur utilisateur) {
        Optional<Utilisateur> utilisateurExist = utilisateurRepository.findById(id);
        if (utilisateurExist.isPresent()) {
            Utilisateur existingUtilisateur = utilisateurExist.get();

            existingUtilisateur.setNom(utilisateur.getNom());
            existingUtilisateur.setEmail(utilisateur.getEmail());
            if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()) {
                existingUtilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
            }
            return Optional.of(utilisateurRepository.save(existingUtilisateur));
        }
        return Optional.empty();
    }

    // Supprimer un utilisateur
    public boolean deleteUtilisateur(Integer id) {
        Optional<Utilisateur> utilisateur = utilisateurRepository.findById(id);
        if (utilisateur.isPresent()) {
            utilisateurRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Trouver un utilisateur par ID
    public Utilisateur findUtilisateurById(Integer id) {
        return utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
    }
    
    //AUJ 15 AOUT
    
  
//AUJ 17 AOUT


    public Optional<Utilisateur> connecter(String email, String motDePasse) {
        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(email);
        if (utilisateurOpt.isPresent()) {
            Utilisateur utilisateur = utilisateurOpt.get();
            // ✅ Vérification du mot de passe hashé
            if (passwordEncoder.matches(motDePasse, utilisateur.getMotDePasse())) {
                return Optional.of(utilisateur);
            } else {
                System.out.println("Mot de passe ne correspond pas : " + motDePasse + " / " + utilisateur.getMotDePasse());
            }
        }
        return Optional.empty();
    }

    
    
    
    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        // Vérification que le mot de passe est renseigné
        if (utilisateur.getMotDePasse() == null || utilisateur.getMotDePasse().isEmpty()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }

        // Vérification que l'email est renseigné
        if (utilisateur.getEmail() == null || utilisateur.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email obligatoire");
        }

        // Hasher le mot de passe avant de sauvegarder
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));

        // Sauvegarde dans la base
        return utilisateurRepository.save(utilisateur);
    }
}
