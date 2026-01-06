/**
 * Service métier pour la gestion des comptes bancaires.
 * Couche intermédiaire entre le contrôleur gRPC et le repository.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.grpc2.services;

import org.example.grpc2.entities.Compte;
import org.example.grpc2.repositories.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * Service de gestion des comptes bancaires.
 * Fournit les opérations métier pour le service gRPC.
 * 
 * @author Ilyas MICHICH
 */
@Service
public class GestionCompteService {
    
    /** Repository pour l'accès aux données */
    private final CompteRepository repositoireComptes;

    /**
     * Constructeur avec injection du repository.
     * 
     * @param repositoireComptes Repository JPA des comptes
     */
    public GestionCompteService(CompteRepository repositoireComptes) {
        this.repositoireComptes = repositoireComptes;
    }

    /**
     * Récupère tous les comptes bancaires.
     * 
     * @return Liste complète des comptes
     */
    public List<Compte> recupererTousLesComptes() {
        System.out.println("[Ilyas MICHICH] Service: Récupération de tous les comptes");
        return repositoireComptes.findAll();
    }

    /**
     * Recherche un compte par son identifiant.
     * 
     * @param identifiantCompte ID du compte recherché
     * @return Le compte trouvé ou null
     */
    public Compte rechercherCompteParId(String identifiantCompte) {
        System.out.println("[Ilyas MICHICH] Service: Recherche du compte " + identifiantCompte);
        return repositoireComptes.findById(identifiantCompte).orElse(null);
    }

    /**
     * Enregistre un nouveau compte bancaire.
     * 
     * @param compteBancaire Compte à enregistrer
     * @return Le compte enregistré avec son ID généré
     */
    public Compte enregistrerCompte(Compte compteBancaire) {
        System.out.println("[Ilyas MICHICH] Service: Enregistrement d'un nouveau compte");
        return repositoireComptes.save(compteBancaire);
    }

    /**
     * Calcule les statistiques des soldes des comptes.
     * 
     * @return Map contenant nombreComptes, sommeSoldes et moyenneSoldes
     */
    public Map<String, Number> calculerStatistiquesSoldes() {
        System.out.println("[Ilyas MICHICH] Service: Calcul des statistiques de solde");
        List<Compte> listeComptes = repositoireComptes.findAll();
        int nombreComptes = listeComptes.size();
        float sommeSoldes = (float) listeComptes.stream().mapToDouble(Compte::getSolde).sum();
        float moyenneSoldes = nombreComptes > 0 ? sommeSoldes / nombreComptes : 0;
        
        return Map.of(
            "nombreComptes", nombreComptes, 
            "sommeSoldes", sommeSoldes, 
            "moyenneSoldes", moyenneSoldes
        );
    }
}
