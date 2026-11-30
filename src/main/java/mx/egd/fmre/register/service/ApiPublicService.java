package mx.egd.fmre.register.service;

import mx.egd.fmre.register.dto.FindAfiliacionObjReq;
import mx.egd.fmre.register.dto.FindAfiliacionObjResp;
import mx.egd.fmre.register.service.exceptions.ApiPublicServiceException;

public interface ApiPublicService {

    FindAfiliacionObjResp findAfiliacionData(FindAfiliacionObjReq findAfiliacionObj) throws ApiPublicServiceException;

}
