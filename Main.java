import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println("5. Сумма 8 и 7 в диапазоне от 10 до 20: " + isSumInRange(8, 7));
        printNumberSign(0);
        System.out.println("7. Число -3 отрицательное: " + isNegative(-3));
        printRepeated("Привет!", 3);
        System.out.println("9. 2024 год високосный: " + isLeapYear(2024));
        invertBits();
        fillSequence();
        doubleSmallNumbers();
        printDiagonals();
        System.out.println("14. " + Arrays.toString(createArray(5, 7)));
    }

    // 1. Каждое слово выводим с новой строки.
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. По условию нулевую сумму считаем положительной.
    public static void checkSumSign() {
        int a = 10;
        int b = -5;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3. Ноль относится к красному цвету, 100 — к жёлтому.
    public static void printColor() {
        int value = 75;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4. Сравнение двух чисел.
    public static void compareNumbers() {
        int a = 4;
        int b = 9;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Обе границы входят в диапазон.
    public static boolean isSumInRange(int a, int b) {
        long sum = (long) a + b;
        return sum >= 10 && sum <= 20;
    }

    // 6. Печатаем знак числа.
    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // 7. Возвращаем результат проверки.
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // 8. Повторяем строку count раз.
    public static void printRepeated(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // 9. Годы, кратные 100, високосны только при делении на 400 без остатка.
    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    // 10. Меняем нули и единицы местами.
    public static void invertBits() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
        }
        System.out.println("10. " + Arrays.toString(arr));
    }

    // 11. Индексы начинаются с 0, а значения — с 1.
    public static void fillSequence() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println("11. " + Arrays.toString(arr));
    }

    // 12. Удваиваем только элементы меньше 6.
    public static void doubleSmallNumbers() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println("12. " + Arrays.toString(arr));
    }

    // 13. Номер столбца второй диагонали отсчитываем справа.
    public static void printDiagonals() {
        int size = 5;
        int[][] matrix = new int[size][size];
        System.out.println("13. Диагонали:");
        for (int i = 0; i < size; i++) {
            matrix[i][i] = 1;
            matrix[i][size - 1 - i] = 1;
            System.out.println(Arrays.toString(matrix[i]));
        }
    }

    // 14. Заполняем массив заданным значением и возвращаем его.
    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }
        return arr;
    }
}
