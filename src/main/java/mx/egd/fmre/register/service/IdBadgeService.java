package mx.egd.fmre.register.service;

import mx.egd.fmre.register.component.exception.IdBadgeComponentException;
import mx.egd.fmre.register.dto.Persona;
import mx.egd.fmre.register.service.exceptions.IdBadgeServiceException;

public interface IdBadgeService {

    byte[] createIdBadgeService(Integer idPersona) throws IdBadgeServiceException;

    boolean sendIdBadge(Integer idPersona, String token) throws IdBadgeServiceException;

	String createIdBadgdFileName(Integer idPersona) throws IdBadgeServiceException;

	String getIndicativoAficionadoOAspirante(Persona persona) throws IdBadgeComponentException;
}
