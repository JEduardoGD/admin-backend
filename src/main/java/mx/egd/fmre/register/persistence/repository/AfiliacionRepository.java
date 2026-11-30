package mx.egd.fmre.register.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import mx.egd.fmre.register.persistence.entity.AfiliacionEntity;
import mx.egd.fmre.register.persistence.entity.PersonaEntity;

public interface AfiliacionRepository extends JpaRepository<AfiliacionEntity, Integer> {
    public List<AfiliacionEntity> findByPersona(PersonaEntity personaEntity);
    
    
    @Query("""
            SELECT a 
            FROM AfiliacionEntity a 
            INNER JOIN PersonaEntity p on p.idPersona = a.persona.idPersona
            WHERE a.verificacion = :verificacion and p.idPersona = :idPersona
            """)
    public List<AfiliacionEntity> findByIdAfiliacionAndIdPersona(Integer verificacion, Integer idPersona);
}
