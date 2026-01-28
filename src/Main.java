class Logger {
    public enum LogLevel {
        ERROR, WARNING, INFO
    }

    //Один метод вместо трех
    public void log(LogLevel level, String message) {
        System.out.println(level + ": " + message);
    }

    //Удобные обертки для читаемости
    public void logError(String message) {
        log(LogLevel.ERROR, message);
    }

    public void logWarning(String message) {
        log(LogLevel.WARNING, message);
    }

    public void logInfo(String message) {
        log(LogLevel.INFO, message);
    }
}


class DatabaseConfig {
    //Строка подключения в одном месте
    private static final String CONNECTION_STRING =
            "Server=myServer;Database=myDb;User=myUser;Password=myPass;";

    public static String getConnectionString() {
        return CONNECTION_STRING;
    }
}

class DatabaseService {
    public void connect() {
        String connectionString = DatabaseConfig.getConnectionString();
        System.out.println("Подключение к БД: " + connectionString);
    }
}

class LoggingService {
    public void log(String message) {
        String connectionString = DatabaseConfig.getConnectionString();
        System.out.println("Запись лога в БД: " + message);
    }
}

class NumberProcessor {
    public void processNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return;
        }

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}

class SimpleNumberPrinter {
    public void printPositiveNumbers(int[] numbers) {
        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }

    public void printPositiveNumbersSorted(int[] numbers) {
        // Сортируем только положительные
        java.util.List<Integer> positive = new java.util.ArrayList<>();
        for (int number : numbers) {
            if (number > 0) {
                positive.add(number);
            }
        }
        java.util.Collections.sort(positive);

        for (int number : positive) {
            System.out.println(number);
        }
    }
}


class Calculator {
    public int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public Integer divideWithNull(int a, int b) {
        if (b == 0) {
            return null;
        }
        return a / b;
    }
}


class User {
    private String name;
    private String email;

    // YAGNI: Только нужные поля и методы
    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }

    // Методы для работы с данными вынесены в отдельные классы
}

// Если нужна работа с БД - отдельный класс
class UserRepository {
    public void save(User user) {
        System.out.println("Сохранение пользователя: " + user.getName());
    }
}

// Если нужна отправка email - отдельный класс
class EmailService {
    public void send(User user, String message) {
        System.out.println("Отправка email на " + user.getEmail());
    }
}

class FileReader {
    // YAGNI: Только необходимые параметры
    public String readFile(String filePath) {
        System.out.println("Чтение файла: " + filePath);
        return "file content";
    }

}

class ReportGenerator {
    // YAGNI: Добавляем только то, что нужно сейчас
    public void generatePdfReport() {
        System.out.println("Генерация PDF отчета");
    }

    // Excel и HTML добавим, когда они реально понадобятся
}

public class Main {
    public static void main(String[] args) {
        // === DRY ===
        Logger logger = new Logger();
        logger.log(Logger.LogLevel.ERROR, "Ошибка подключения");
        logger.log(Logger.LogLevel.WARNING, "Низкая память");
        logger.log(Logger.LogLevel.INFO, "Приложение запущено");

        System.out.println();

        DatabaseService dbService = new DatabaseService();
        dbService.connect();

        LoggingService logService = new LoggingService();
        logService.log("Тестовое сообщение");

        // === KISS ===
        NumberProcessor processor = new NumberProcessor();
        int[] numbers = {-5, 3, -1, 8, 0, 12};
        System.out.println("Обработка чисел:");
        processor.processNumbers(numbers);

        System.out.println();

        Calculator calc = new Calculator();
        System.out.println("10 / 2 = " + calc.divide(10, 2));
        System.out.println("10 / 0 = " + calc.divide(10, 0));

        // === YAGNI ===
        User user = new User("Федоров Данилка", "danawhite@gamil.com");

        UserRepository userRepo = new UserRepository();
        userRepo.save(user);

        EmailService emailService = new EmailService();
        emailService.send(user, "Добро пожаловать!");

        System.out.println();

        ReportGenerator reportGen = new ReportGenerator();
        reportGen.generatePdfReport();

    }
}