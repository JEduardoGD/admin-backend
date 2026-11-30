package mx.egd.fmre.register.dto;

import java.io.Serializable;

import lombok.Data;

@Data
public class FindAfiliacionObjReq implements Serializable {
    private static final long serialVersionUID = 2011888368905665036L;
    private Integer id;
    private Integer rnd;
}
