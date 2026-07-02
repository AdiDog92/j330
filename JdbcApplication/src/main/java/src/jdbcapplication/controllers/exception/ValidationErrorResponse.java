package src.jdbcapplication.controllers.exception;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ValidationErrorResponse extends ErrorResponse {

    private List<ErrorDescription> errorDescriptions;

    public ValidationErrorResponse(String message, List<ErrorDescription> errorDescriptions) {
        super(message);
        this.errorDescriptions = errorDescriptions;
    }
}
