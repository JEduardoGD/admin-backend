package mx.egd.fmre.register.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mx.egd.fmre.register.dto.FindAfiliacionObjReq;
import mx.egd.fmre.register.dto.FindAfiliacionObjResp;
import mx.egd.fmre.register.service.ApiPublicService;
import mx.egd.fmre.register.service.exceptions.AficionadoServiceException;
import mx.egd.fmre.register.service.exceptions.ApiPublicServiceException;

@RestController
@RequestMapping("api/public")
@RequiredArgsConstructor
@Slf4j
public class ApiPublicController {

    private final ApiPublicService apiPublicService;

    @PostMapping
    public ResponseEntity<FindAfiliacionObjResp> findAfiliacion(@RequestBody FindAfiliacionObjReq findAfiliacionObjReq)
            throws AficionadoServiceException {
        FindAfiliacionObjResp findAfiliacionObjResp = null;
        try {
            findAfiliacionObjResp = apiPublicService.findAfiliacionData(findAfiliacionObjReq);
        } catch (ApiPublicServiceException e) {
            log.error(e.getMessage());
        }
        return new ResponseEntity<>(findAfiliacionObjResp, HttpStatus.OK);
    }

    @ExceptionHandler(ApiPublicServiceException.class)
    public ResponseEntity<String> handleUnexpected(AficionadoServiceException ex) {
        return ResponseEntity.internalServerError().body(ex.getMessage());
    }
}
