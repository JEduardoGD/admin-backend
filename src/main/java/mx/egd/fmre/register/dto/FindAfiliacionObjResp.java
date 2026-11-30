package mx.egd.fmre.register.dto;

import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;

@Data
public class FindAfiliacionObjResp implements Serializable {
    private static final long serialVersionUID = 2011888368905665036L;
    private Integer id;
    private Integer rnd;
    private String nombre;
    private String indicativo;
    private byte[] thumbnailImagenPersonal;
    private LocalDate inicioVigencia;
    private LocalDate finVigencia;
    private String estadoNombre;
    private String tipoAfiliacion;
}
