package mx.egd.fmre.register.service.exceptions;

import mx.egd.fmre.register.component.exception.IdBadgeComponentException;

public class ApiPublicServiceException extends ServiceException {

    private static final long serialVersionUID = 8403819997894368984L;

    public ApiPublicServiceException(AfiliacionServiceException e) {
        super(e);
    }

    public ApiPublicServiceException(String string) {
        super(string);
    }

    public ApiPublicServiceException(IdBadgeComponentException e) {
        super(e);
    }

}
