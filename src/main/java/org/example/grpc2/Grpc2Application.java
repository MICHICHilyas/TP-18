/**
 * Application principale du service gRPC bancaire avec Spring Boot.
 * Point d'entrée de l'API gRPC pour la gestion des comptes.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.grpc2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot gRPC.
 * Configure automatiquement le serveur gRPC et les composants.
 * 
 * @author Ilyas MICHICH
 */
@SpringBootApplication
public class Grpc2Application {

    /**
     * Méthode principale de démarrage de l'application.
     * Initialise le contexte Spring et le serveur gRPC.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("   Service gRPC Bancaire - Ilyas MICHICH   ");
        System.out.println("============================================");
        System.out.println("[Ilyas MICHICH] Démarrage du serveur gRPC...");
        SpringApplication.run(Grpc2Application.class, args);
        System.out.println("[Ilyas MICHICH] Serveur gRPC prêt à recevoir les requêtes");
    }

}
