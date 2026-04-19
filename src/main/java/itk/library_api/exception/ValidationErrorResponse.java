package itk.library_api.exception;

import itk.library_api.dto.ErrorResponse;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = true)
public class ValidationErrorResponse extends ErrorResponse {
    private Map<String, String> errors;

    public ValidationErrorResponse(int status, String message, String path,
                                    Map<String, String> errors) {
        super(status, message, path);
        this.errors = errors;
    }
}