/**
 * Implémentation du service gRPC pour la gestion des comptes bancaires.
 * Expose les opérations RPC définies dans le fichier .proto.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.grpc2.controllers;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.example.grpc2.services.GestionCompteService;
import org.example.grpc2.stubs.*;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service gRPC pour les opérations bancaires.
 * Hérite du stub généré par Protocol Buffers.
 * 
 * @author Ilyas MICHICH
 */
@GrpcService
public class CompteServiceImpl extends CompteServiceGrpc.CompteServiceImplBase {

    /** Service métier pour la gestion des comptes */
    private final GestionCompteService serviceGestionComptes;
    
    /**
     * Constructeur avec injection du service métier.
     * 
     * @param serviceGestionComptes Service de gestion des comptes
     */
    public CompteServiceImpl(GestionCompteService serviceGestionComptes) {
        this.serviceGestionComptes = serviceGestionComptes;
    }

    /**
     * Récupère tous les comptes bancaires via gRPC.
     * 
     * @param requete Requête gRPC vide
     * @param observateurReponse Observer pour envoyer la réponse
     */
    @Override
    public void allComptes(GetAllComptesRequest requete, StreamObserver<GetAllComptesResponse> observateurReponse) {
        System.out.println("[Ilyas MICHICH] Requête gRPC: Récupération de tous les comptes");
        
        var listeComptesGrpc = serviceGestionComptes.recupererTousLesComptes().stream()
                .map(compteBancaire -> Compte.newBuilder()
                        .setId(compteBancaire.getId())
                        .setSolde(compteBancaire.getSolde())
                        .setDateCreation(compteBancaire.getDateCreation())
                        .setType(TypeCompte.valueOf(compteBancaire.getType()))
                        .build())
                .collect(Collectors.toList());

        observateurReponse.onNext(GetAllComptesResponse.newBuilder()
                .addAllComptes(listeComptesGrpc).build());
        observateurReponse.onCompleted();
    }

    /**
     * Récupère un compte par son identifiant via gRPC.
     * 
     * @param requete Requête contenant l'ID du compte
     * @param observateurReponse Observer pour envoyer la réponse
     */
    @Override
    public void compteById(GetCompteByIdRequest requete, StreamObserver<GetCompteByIdResponse> observateurReponse) {
        System.out.println("[Ilyas MICHICH] Requête gRPC: Recherche du compte N° " + requete.getId());
        
        var compteTrouve = serviceGestionComptes.rechercherCompteParId(requete.getId());
        if (compteTrouve != null) {
            var compteGrpc = Compte.newBuilder()
                    .setId(compteTrouve.getId())
                    .setSolde(compteTrouve.getSolde())
                    .setDateCreation(compteTrouve.getDateCreation())
                    .setType(TypeCompte.valueOf(compteTrouve.getType()))
                    .build();
            observateurReponse.onNext(GetCompteByIdResponse.newBuilder().setCompte(compteGrpc).build());
        } else {
            System.out.println("[Ilyas MICHICH] Compte non trouvé");
            observateurReponse.onError(new Throwable("[Ilyas MICHICH] Compte bancaire introuvable"));
        }
        observateurReponse.onCompleted();
    }

    /**
     * Calcule les statistiques des soldes via gRPC.
     * 
     * @param requete Requête gRPC vide
     * @param observateurReponse Observer pour envoyer la réponse
     */
    @Override
    public void totalSolde(GetTotalSoldeRequest requete, StreamObserver<GetTotalSoldeResponse> observateurReponse) {
        System.out.println("[Ilyas MICHICH] Requête gRPC: Calcul des statistiques de solde");
        
        Map<String, Number> donneesStatistiques = serviceGestionComptes.calculerStatistiquesSoldes();

        SoldeStats statistiques = SoldeStats.newBuilder()
                .setCount(donneesStatistiques.get("nombreComptes").intValue())
                .setSum(donneesStatistiques.get("sommeSoldes").floatValue())
                .setAverage(donneesStatistiques.get("moyenneSoldes").floatValue())
                .build();

        observateurReponse.onNext(GetTotalSoldeResponse.newBuilder().setStats(statistiques).build());
        observateurReponse.onCompleted();
    }

    /**
     * Enregistre un nouveau compte bancaire via gRPC.
     * 
     * @param requete Requête contenant les données du compte
     * @param observateurReponse Observer pour envoyer la réponse
     */
    @Override
    public void saveCompte(SaveCompteRequest requete, StreamObserver<SaveCompteResponse> observateurReponse) {
        System.out.println("[Ilyas MICHICH] Requête gRPC: Création d'un nouveau compte");
        
        var donneesCompte = requete.getCompte();

        // Création de l'entité JPA à partir des données gRPC
        var entiteCompte = new org.example.grpc2.entities.Compte();
        entiteCompte.setSolde(donneesCompte.getSolde());
        entiteCompte.setDateCreation(donneesCompte.getDateCreation());
        entiteCompte.setType(donneesCompte.getType().name());

        var compteSauvegarde = serviceGestionComptes.enregistrerCompte(entiteCompte);
        System.out.println("[Ilyas MICHICH] Compte créé avec ID: " + compteSauvegarde.getId());

        var compteGrpc = Compte.newBuilder()
                .setId(compteSauvegarde.getId())
                .setSolde(compteSauvegarde.getSolde())
                .setDateCreation(compteSauvegarde.getDateCreation())
                .setType(TypeCompte.valueOf(compteSauvegarde.getType()))
                .build();

        observateurReponse.onNext(SaveCompteResponse.newBuilder()
                .setCompte((org.example.grpc2.stubs.Compte) compteGrpc).build());
        observateurReponse.onCompleted();
    }
}
