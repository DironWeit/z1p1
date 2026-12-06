package antonov.z1p1;

import antonov.z1p1.model.UserForm;
import antonov.z1p1.validate.UserFormValidator;
import antonov.z1p1.validate.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Tests {
    private UserFormValidator validator;
    private UserForm user;

    @BeforeEach
    void setUp() {
        validator = new UserFormValidator();
        user = new UserForm();
    }

    @Test
    void test001AllVolide() {
        user.setName("Антонов Арсений");
        user.setInn("987654321000");
        user.setPasport("12345678900");
        user.setEmail("aaaaa@aaaaa.aaa");
        user.setBday("09.09.2009 год");
        user.setPhone("+7 999-888-77-55");
        ValidationResult result = validator.validate(user);
        assertTrue(result.isValid());
    }

    @Test
    void test002UnVolideName() {
        user.setName("");
        user.setInn("987654321000");
        user.setPasport("12345678900");
        user.setEmail("aaaaa@aaaaa.aaa");
        user.setBday("09.09.2009 год");
        user.setPhone("+7 999-888-77-55");
        ValidationResult result = validator.validate(user);
        assertFalse(result.isValid());
    }

    @Test
    void test003UnVolideEmail() {
        user.setName("Антонов Арсений");
        user.setInn("987654321000");
        user.setPasport("12345678900");
        user.setEmail("");
        user.setBday("09.09.2009 год");
        user.setPhone("+7 999-888-77-55");
        ValidationResult result = validator.validate(user);
        assertFalse(result.isValid());
    }

    @Test
    void test004UnVolidePhone() {
        user.setName("Антонов Арсений");
        user.setInn("987654321000");
        user.setPasport("12345678900");
        user.setEmail("aaaaa@aaaaa.aaa");
        user.setBday("09.09.2009 год");
        user.setPhone("");
        ValidationResult result = validator.validate(user);
        assertFalse(result.isValid());
    }

    @Test
    void test005UnVolideAll() {
        user.setName("");
        user.setInn("");
        user.setPasport("");
        user.setEmail("");
        user.setBday("");
        user.setPhone("");
        ValidationResult result = validator.validate(user);
        assertFalse(result.isValid());
    }
}
