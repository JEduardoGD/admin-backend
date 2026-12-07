package mx.egd.fmre.register.service;

import java.util.List;

import mx.egd.fmre.register.dto.TipoAfiliacion;
import mx.egd.fmre.register.persistence.entity.TipoAfiliacionEntity;

public interface TipoAfiliacionService {

    List<TipoAfiliacion> findAll();

    TipoAfiliacionEntity findByIdTipoafiliacion(int idTipoAfiliacion);

}
