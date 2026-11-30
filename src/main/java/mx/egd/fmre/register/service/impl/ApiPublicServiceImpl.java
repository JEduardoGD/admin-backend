package mx.egd.fmre.register.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mx.egd.fmre.register.component.IdBadgeComponent;
import mx.egd.fmre.register.component.exception.IdBadgeComponentException;
import mx.egd.fmre.register.dto.Afiliacion;
import mx.egd.fmre.register.dto.Estado;
import mx.egd.fmre.register.dto.FindAfiliacionObjReq;
import mx.egd.fmre.register.dto.FindAfiliacionObjResp;
import mx.egd.fmre.register.dto.ImagenDto;
import mx.egd.fmre.register.dto.Persona;
import mx.egd.fmre.register.service.AfiliacionService;
import mx.egd.fmre.register.service.ApiPublicService;
import mx.egd.fmre.register.service.EstadoService;
import mx.egd.fmre.register.service.IdBadgeService;
import mx.egd.fmre.register.service.ImagenService;
import mx.egd.fmre.register.service.PersonaService;
import mx.egd.fmre.register.service.exceptions.AfiliacionServiceException;
import mx.egd.fmre.register.service.exceptions.ApiPublicServiceException;
import mx.egd.fmre.register.service.exceptions.ImagenServiceException;
import mx.egd.fmre.register.util.IdBadgeComponentStaticValues;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApiPublicServiceImpl extends IdBadgeComponentStaticValues implements ApiPublicService {

    private final AfiliacionService afiliacionService;
    private final PersonaService    personaService;
    private final IdBadgeComponent  idBadgeComponent;
    private final ImagenService     imagenService;
    private final EstadoService     estadoService;
    private final IdBadgeService    idBadgeService;
    
    @Override
    public FindAfiliacionObjResp findAfiliacionData(FindAfiliacionObjReq findAfiliacionObj) throws ApiPublicServiceException {
        if (findAfiliacionObj == null) {
            throw new ApiPublicServiceException("findAfiliacionObj is null");
        }
        Integer id = findAfiliacionObj.getId();
        Integer rnd = findAfiliacionObj.getRnd();
        if (id == null || rnd == null) {
            throw new ApiPublicServiceException("id is null or rnd is null");
        }
        Persona persona = personaService.findByIdPersona(id);

        List<Afiliacion> afiliacionList;
        try {
            afiliacionList = afiliacionService.findByVerificacionAndIdpersona(rnd, id);
        } catch (AfiliacionServiceException e) {
            throw new ApiPublicServiceException(e);
        }

        Afiliacion afiliacion = null;
        if (afiliacionList != null && !afiliacionList.isEmpty()) {
            afiliacion = afiliacionList.get(0);
        } else {
            return null;
        }
        
        Estado estado = null;
        String tipoAficionadoStr = null;
        if (afiliacion != null) {
            estado = estadoService.getEstadoByIdEstado(afiliacion.getIdEstado());
            switch (afiliacion.getIdTipoAfiliacion()) {
            default:
                tipoAficionadoStr = "";
                break;
            case 1:
            case 3:
                tipoAficionadoStr = "Radioaficionado";
                break;
            case 2:
                tipoAficionadoStr = "Radioescucha SWL";
                break;
            }
        }
        
        String indicativo;
        try {
            indicativo = idBadgeService.getIndicativoAficionadoOAspirante(persona);
        } catch (IdBadgeComponentException e) {
            throw new ApiPublicServiceException(e);
        }

        FindAfiliacionObjResp findAfiliacionObjResp = null;
        if (afiliacion != null && persona != null) {
            findAfiliacionObjResp = new FindAfiliacionObjResp();
            findAfiliacionObjResp.setId(id);
            findAfiliacionObjResp.setRnd(rnd);
            findAfiliacionObjResp.setNombre(idBadgeComponent.createNombreAfiliado(persona));
            findAfiliacionObjResp.setIndicativo(indicativo);
            findAfiliacionObjResp.setThumbnailImagenPersonal(getThumbnailImagenPersonal(persona));
            findAfiliacionObjResp.setInicioVigencia(afiliacion.getFechaInicio());
            findAfiliacionObjResp.setFinVigencia(afiliacion.getFechaFin());
            findAfiliacionObjResp.setEstadoNombre(estado != null ? estado.getNombre() : null);
            findAfiliacionObjResp.setTipoAfiliacion(tipoAficionadoStr);
        }

        return findAfiliacionObjResp;
    }
    
    private byte[] getThumbnailImagenPersonal(Persona persona) {
        List<ImagenDto> imagenList = imagenService.findByIdPersona(persona.getIdPersona());
        ImagenDto imagenDtoPersonal = null;
        if (imagenList != null && !imagenList.isEmpty()) {
            imagenDtoPersonal = imagenList.stream()
                    .filter(i -> i.getIdTipoImagenDocumento() == 1)
                    .findFirst()
                    .orElse(null);
        }
        byte[] thumbnail = null;
        if (imagenDtoPersonal != null) {
            try {
                thumbnail = imagenService.getThumbnail(imagenDtoPersonal.getUuid());
            } catch (ImagenServiceException e) {
                log.error(e.getMessage());
            }
        }
        return thumbnail;
    }
}
