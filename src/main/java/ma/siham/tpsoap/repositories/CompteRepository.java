package ma.siham.tpsoap.repositories;

import ma.siham.tpsoap.entities.CompteBancaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<CompteBancaire, Long> {
    // JpaRepository fournit déjà toutes les méthodes CRUD
}
