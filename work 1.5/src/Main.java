import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String text = readString();
        int choice = readChoice();

        if (choice == 1) {
            System.out.println("Результат: " + reverseString(text));
        } else {
            System.out.println("Результат: " + reverseWords(text));
        }
    }

    static String readString() {
        while (true) {
            System.out.print("Введіть рядок (мінімум 2 слова по 3 символи і більше): ");
            String input = scanner.nextLine();

            if (isValid(input)) {
                return input;
            }

            System.out.println("Рядок не відповідає критерію. Спробуйте ще раз.");
        }
    }

    static boolean isValid(String input) {
        String[] words = input.trim().split("\\s+");
        int count = 0;

        for (String word : words) {
            if (word.length() >= 3) {
                count++;
            }
        }

        return count >= 2;
    }

    // 2)
    static String reverseString(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = text.length() - 1; i >= 0; i--) {
            result.append(text.charAt(i));
        }

        return result.toString();
    }

    // 3)
    static String reverseWords(String text) {
        StringBuilder result = new StringBuilder();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char symbol = text.charAt(i);

            if (Character.isWhitespace(symbol)) {
                result.append(reverseString(word.toString()));
                result.append(symbol);
                word.setLength(0);
            } else {
                word.append(symbol);
            }
        }

        result.append(reverseString(word.toString()));

        return result.toString();
    }

    // 4)
    static int readChoice() {
        while (true) {
            System.out.println("Оберіть дію:");
            System.out.println("1 - перевернути весь рядок");
            System.out.println("2 - перевернути кожне слово окремо");
            System.out.print("Ваш вибір: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                return 1;
            }
            if (choice.equals("2")) {
                return 2;
            }

            System.out.println("Невірний вибір. Введіть 1 або 2.");
        }
    }
}
