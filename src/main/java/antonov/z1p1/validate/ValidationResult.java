package antonov.z1p1.validate;

import java.util.LinkedHashMap;
import java.util.Map;

public class ValidationResult {
    private final Map<String, String> errors = new LinkedHashMap<>();

    public void addErrors(String fieldName, String errorMessage) {
        errors.put(fieldName, errorMessage);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public Map<String, String> getErrors() {
        return errors;
    }
}
