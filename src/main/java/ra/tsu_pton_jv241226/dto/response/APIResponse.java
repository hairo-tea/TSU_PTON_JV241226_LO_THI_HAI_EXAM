package ra.tsu_pton_jv241226.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class APIResponse<T, E> {
    private boolean success;
    private String message;
    private T data;
    private E errors;
    private int httpStatus;
}
