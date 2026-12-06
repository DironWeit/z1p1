package antonov.z1p1.validate;

import antonov.z1p1.model.UserForm;

public class UserFormValidator {
    public ValidationResult validate(UserForm form) {
        ValidationResult result = new ValidationResult();

        if (form == null) {
            result.addErrors("form", "Форма пуста");
            return result;
        }

        if (isTooShort(form.getName(), 10)) {
            result.addErrors("name", "Имя слишком короткое (минимум 11 символов)");
        }
        if (isTooShort(form.getBday(), 10)) {
            result.addErrors("bday", "Дата рождения слишком короткая (минимум 11 символов)");
        }
        if (isTooShort(form.getPhone(), 12)) {
            result.addErrors("phone", "Телефон слишком короткий (минимум 13 символов)");
        }
        if (isTooShort(form.getInn(), 10)) {
            result.addErrors("inn", "ИНН слишком короткий (минимум 11 символов)");
        }
        if (isTooShort(form.getPasport(), 10)) {
            result.addErrors("pasport", "Паспорт слишком короткий (минимум 11 символов)");
        }
        if (isTooShort(form.getEmail(), 10)) {
            result.addErrors("email", "Почта слишком короткая (минимум 11 символов)");
        }

        return result;
    }

    private boolean isTooShort(String value, int minLength) {
        return value == null || value.isBlank() || value.length() <= minLength;
    }
}
