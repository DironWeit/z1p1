package antonov.z1p1;

import antonov.z1p1.model.UserForm;
import antonov.z1p1.validate.UserFormValidator;
import antonov.z1p1.validate.ValidationResult;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserForm user = new UserForm();

        System.out.println("=== Регистрация пользователя ===");

        System.out.print("Введите имя: ");
        user.setName(scanner.nextLine());

        System.out.print("Введите дату рождения: ");
        user.setBday(scanner.nextLine());

        System.out.print("Введите телефон: ");
        user.setPhone(scanner.nextLine());

        System.out.print("Введите ИНН: ");
        user.setInn(scanner.nextLine());

        System.out.print("Введите паспорт: ");
        user.setPasport(scanner.nextLine());

        System.out.print("Введите электронную почту: ");
        user.setEmail(scanner.nextLine());

        UserFormValidator validator = new UserFormValidator();
        ValidationResult result = validator.validate(user);

        System.out.println("\n=== Результат проверки ===");
        if (result.isValid()) {
            System.out.println("Данные успешно прошли проверку.");
        } else {
            System.out.println("Обнаружены ошибки:");
            result.getErrors().values().forEach(error -> System.out.println("- " + error));
        }
    }
}
