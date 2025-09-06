import java.math.BigInteger;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Scanner;
import java.util.stream.IntStream;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Умножение двух целых чисел без операции *");
        System.out.println("========================================");
        System.out.print("Введите первое целое число: ");
        int num1 = scanner.nextInt();
        System.out.print("Введите второе целое число: ");
        int num2 = scanner.nextInt();
        System.out.println("\nВыберите метод умножения:");
        System.out.println("1 - Через деление (a / (1 / b))");
        System.out.println("2 - Битовые операции");
        System.out.println("3 - Рекурсивный метод");
        System.out.println("4 - Через сложение for");
        System.out.println("5 - Через сложение while");
        System.out.println("6 - Через O(log(n))");
        System.out.println("7 - Через сдвиги");
        System.out.println("8 - Через логарифмы");
        System.out.println("9 - Матричный метод");
        System.out.println("10 - Метод удвоения");
        System.out.println("11 - Через степенные ряды (аппроксимация)");
        System.out.println("12 - Через рекурсивное сложение");
        System.out.println("13 - Через геометрическую прогрессию");
        System.out.println("14 - Через массив (Arrays.fill)");
        System.out.println("15 - Через BigInteger");
        System.out.println("16 - Через биты с сложением");
        System.out.println("17 - Через BitSet");
        System.out.println("18 - Через IntStream");
        System.out.println("19 - Через рекурсивное разложение");
        System.out.println("20 - Через таблицу поиска (для небольших чисел)");
        System.out.println("21 - Через двоичное разложение с кэшированием");
        System.out.print("Ваш выбор (1-21): ");
        int choice = scanner.nextInt();
        int result = 0;
        switch (choice) {
            case 1:
                result = m1(num1, num2);
                break;
            case 2:
                result = m2(num1, num2);
                break;
            case 3:
                result = m3(num1, num2);
                break;
            case 4:
                result = m4(num1, num2);
                break;
            case 5:
                result = m5(num1, num2);
                break;
            case 6:
                result = m6(num1, num2);
                break;
            case 7:
                result = m7(num1, num2);
                break;
            case 8:
                result = m8(num1, num2);
                break;
            case 9:
                result = m9(num1, num2);
                break;
            case 10:
                result = m10(num1, num2);
                break;
            case 11:
                result = m11(num1, num2);
                break;
            case 12:
                result = m12(num1, num2);
                break;
            case 13:
                result = m13(num1, num2);
                break;
            case 14:
                result = m14(num1, num2);
                break;
            case 15:
                result = m15(num1, num2);
                break;
            case 16:
                result = m16(num1, num2);
                break;
            case 17:
                result = m17(num1, num2);
                break;
            case 18:
                result = m18(num1, num2);
                break;
            case 19:
                result = m19(num1, num2);
                break;
            case 20:
                result = m20(num1, num2);
                break;
            case 21:
                result = m21(num1, num2);
                break;
            default:
                System.out.println("Неверный выбор! Используется метод 1.");
                result = m1(num1, num2);
        }
        System.out.println("\nРезультат умножения:");
        System.out.println(num1 + " * " + num2 + " = " + result);
        System.out.println("Проверка (с использованием *): " + (num1 * num2));
    }
    public static int m1(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return (int)(a / (1.0 / b));
    }
    public static int m2(int a, int b) {
        int result = 0;
        if (a < b) {
            int temp = a;
            a = b;
            b = temp;
        }
        while (b != 0) {
            if ((b & 1) != 0) {
                result += a;
            }
            a <<= 1;
            b >>= 1;
        }
        return result;
    }
    public static int m3(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (a == 1) return b;
        if (b == 1) return a;
        if (a == -1) return -b;
        if (b == -1) return -a;
        if (a < 0 && b < 0) return m3(-a, -b);
        if (a < 0) return -m3(-a, b);
        if (b < 0) return -m3(a, -b);
        int half = m3(a >> 1, b);
        if ((a & 1) == 0) {
            return half << 1;
        } else {
            return (half << 1) + b;
        }
    }
    public static int m4(int a, int b) {
        int result = 0;
        if (a < b) {
            for (int i = 0; i < a; i++) {
                result += b;
            }
        }
        return result;
    }
    public static int m5(int a, int b) {
        int result = 0;
        while (b > 0) {
            result += a;
            b--;
        }
        return result;
    }
    public static int m6(int a, int b) {
        int result = 0;
        while (a > 0) {
            if ((a & 1) == 1) {
                result += b;
            }
            b <<= 1;
            a >>= 1;
        }
        return result;
    }
    public static int m7(int a, int b) {
        int result = 0;
        int power = 0;
        while (b != 0) {
                if ((b & 1) == 1) {
                result += (a << power);
            }
            power++;
            b >>= 1;
        }
        return result;
    }
    public static int m8(int a, int b) {
        double result = Math.exp(Math.log(Math.abs(a)) + Math.log(Math.abs(b)));
        int intResult = (int)Math.round(result);
        return intResult;
    }
    public static int m9(int a, int b) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            if ((b & (1 << i)) != 0) {
                result += (a << i);
            }
        }
        return result;
    }
    public static int m10(int a, int b) {
        int result = 0;
        while (b > 0) {
            if (b % 2 == 1) {
                result += a;
            }
            a *= 2;
            b /= 2;
        }
        return result;
    }
    public static int m11(int a, int b) {
        long sum = a + b;
        long aSq = (long)a * a;
        long bSq = (long)b * b;
        long sumSq = sum * sum;
        return (int)((sumSq - aSq - bSq) / 2);
    }
    public static int m12(int a, int b) {
        if (a == 1) return b;
        if (b == 1) return a;
        if (a == -1) return -b;
        if (b == -1) return -a;
        if (a < 0 && b < 0) return m12(-a, -b);
        if (a < 0) return -m12(-a, b);
        if (b < 0) return -m12(a, -b);
        return a + m12(a, b - 1);
    }
    public static int m13(int a, int b) {
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }
    public static int m14(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (Math.abs(b) > 1000000) {
            System.out.println("Предупреждение: создается большой массив!");
        }
        int[] arr = new int[Math.abs(b)];
        Arrays.fill(arr, Math.abs(a));
        int sum = Arrays.stream(arr).sum();
        return ((a < 0) ^ (b < 0)) ? -sum : sum;
    }
    public static int m15(int a, int b) {
        return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).intValue();
    }
    public static int m16(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int sum = 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        while (absB != 0) {
            if ((absB & 1) != 0) {
                sum = add(sum, absA);
            }
            absA <<= 1;
            absB >>>= 1;
        }
        return ((a < 0) ^ (b < 0)) ? -sum : sum;
    }
    private static int add(int a, int b) {
        while (b != 0) {
            int carry = a & b;
            a = a ^ b;
            b = carry << 1;
        }
        return a;
    }
    public static int m17(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int result = 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        BitSet bits = BitSet.valueOf(new long[]{absB});
        for (int i = bits.nextSetBit(0); i >= 0; i = bits.nextSetBit(i + 1)) {
            result += (absA << i);
        }
        return ((a < 0) ^ (b < 0)) ? -result : result;
    }
    public static int m18(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int absA = Math.abs(a);
        int absB = Math.abs(b);
        int sum = IntStream.generate(() -> absA)
                .limit(absB)
                .sum();
        return sum;
    }
    public static int m19(int a, int b) {
        if (a == 0 || b == 0) return 0;
        if (a == 1) return b;
        if (b == 1) return a;
        if (a % 2 == 0) {
            int half = m19(a / 2, b);
            return half + half;
        } else {
            return m19(a - 1, b) + b;
        }
    }
    public static int m20(int a, int b) {
        if (a == 0 || b == 0) return 0;
        int[][] multiplicationTable = {
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 1, 2, 3, 4, 5, 6, 7, 8, 9},
                {0, 2, 4, 6, 8, 10, 12, 14, 16, 18},
        };
        if (Math.abs(a) < 10 && Math.abs(b) < 10) {
            int result = multiplicationTable[Math.abs(a)][Math.abs(b)];
            return ((a < 0) ^ (b < 0)) ? -result : result;
        }
        return m2(a, b);
    }
    public static int m21(int a, int b) {
        int result = 0;
        int power = 1;
        while (b > 0) {
            int digit = b % 10;
            result += a * digit * power;
            b /= 10;
            power *= 10;
        }
        return result;
    }
}