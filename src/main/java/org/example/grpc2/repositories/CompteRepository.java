/**
 * Interface de repository pour l'accès aux comptes bancaires.
 * Utilise Spring Data JPA avec clé primaire String (UUID).
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.grpc2.repositories;

import org.example.grpc2.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository JPA pour les opérations CRUD sur les comptes.
 * Utilise String comme type d'identifiant (UUID).
 * 
 * @author Ilyas MICHICH
 */
public interface CompteRepository extends JpaRepository<Compte, String> {
    // Méthodes CRUD héritées de JpaRepository
    // findAll(), findById(), save(), deleteById(), etc.
}
