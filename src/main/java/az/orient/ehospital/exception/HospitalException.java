package az.orient.ehospital.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor

public class HospitalException extends RuntimeException {
    private Integer Code;
    public HospitalException(String message) {
        super(message);
    }

    public HospitalException(Integer code, String message) {
        super(message);
        this.Code = code;
    }

    public Integer getCode() {
        return Code;
    }
}
