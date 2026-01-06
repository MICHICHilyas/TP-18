/**
 * Entité JPA représentant un compte bancaire.
 * Mappée sur la table 'compte' pour la persistance.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.grpc2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité représentant un compte bancaire dans le service gRPC.
 * Utilise UUID comme stratégie de génération d'identifiant.
 * 
 * @author Ilyas MICHICH
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    
    /** Identifiant unique généré automatiquement (UUID) */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    /** Solde du compte en dirhams */
    private float solde;
    
    /** Date de création au format chaîne */
    private String dateCreation;
    
    /** Type/catégorie du compte */
    private String type;
}
