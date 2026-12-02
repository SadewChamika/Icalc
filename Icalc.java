import java.util.*;

class Icalc {

    static final char[] DIGITS = "0123456789ABCDEF".toCharArray();

    static final String[] MENU = {
        "Decimal Converter",
        "Binary Converter",
        "Octal Converter",
        "Hexadecimal Converter",
        "Roman Number Converter"
    };

    static final String[] BASE_NAMES   = { "Decimal", "Binary", "Octal", "Hexadecimal" };
    static final String[] BASE_PROMPTS = { "a Decimal", "a Binary", "an Octal", "a Hexadecimal" };
    static final int[]    BASES        = { 10, 2, 8, 16 };

    static final int[]    ROMAN_VALS  = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };
    static final String[] ROMAN_SYMS = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };

    static final char[] ROMAN_CHARS       = { 'I', 'V', 'X', 'L', 'C', 'D', 'M' };
    static final int[]  ROMAN_CHAR_VALS = { 1, 5, 10, 50, 100, 500, 1000 };

    static final String LINE = "+----------------------------------------------+";

    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        while (isRunning) {
            clearConsole();
            showHomePage();
            System.out.print("Enter Option -> ");

            char opt = readOption(scanner.next());

            if (opt >= '1' && opt <= '4') {
                isRunning = runBaseConverter(scanner, opt - '1');
            } else if (opt == '5') {
                isRunning = runRomanMenu(scanner);
            } else {
                System.out.println("\tInvalid option...");
                System.out.print("\tEnter any text to continue: ");
                scanner.next();
            }
        }
    }

    static String toBase(long n, int base) {
        if (n == 0) return "0";
        String res = "";
        long tmpVal = n;
        while (tmpVal > 0) {
            res = DIGITS[(int) (tmpVal % base)] + res;
            tmpVal = tmpVal / base;
        }
        return res;
    }

    static String toDecimal(long n) {
        return toBase(n, 10);
    }

    static String toBinary(long n) {
        return toBase(n, 2);
    }

    static String toOctal(long n) {
        return toBase(n, 8);
    }

    static String toHexadecimal(long n) {
        return toBase(n, 16);
    }

    static String convertTo(int baseIndex, long n) {
        switch (baseIndex) {
            case 0:  return toDecimal(n);
            case 1:  return toBinary(n);
            case 2:  return toOctal(n);
            default: return toHexadecimal(n);
        }
    }

    static String decimalToRoman(long n) {
        String romanStr = "";
        long val = n;
        for (int i = 0; i < ROMAN_VALS.length; i++) {
            while (val >= ROMAN_VALS[i]) {
                romanStr += ROMAN_SYMS[i];
                val -= ROMAN_VALS[i];
            }
        }
        return romanStr;
    }

    static long romanToDecimal(String text) {
        if (text.length() == 0) {
            return -1;
        }

        long totalVal = 0;
        int prev = 0;

        for (int i = text.length() - 1; i >= 0; i--) {
            int current = romanLetterValue(text.charAt(i));
            if (current == 0) {
                return -1;
            }
            if (current < prev) {
                totalVal -= current;
            } else {
                totalVal += current;
            }
            prev = current;
        }

        if (totalVal < 1 || totalVal > 3999) {
            return -1;
        }

        if (!decimalToRoman(totalVal).equals(text)) {
            return -1;
        }
        return totalVal;
    }

    static int romanLetterValue(char ch) {
        for (int i = 0; i < ROMAN_CHARS.length; i++) {
            if (ROMAN_CHARS[i] == ch) {
                return ROMAN_CHAR_VALS[i];
            }
        }
        return 0;
    }

    static long parseNumber(String text, int base) {
        if (text.length() == 0 || text.length() > 15) {
            return -1;
        }

        long value = 0;
        for (int i = 0; i < text.length(); i++) {
            int digit = digitValue(text.charAt(i), base);
            if (digit < 0) {
                return -1;
            }
            value = value * base + digit;
        }
        return value;
    }

    static int digitValue(char ch, int base) {
        for (int i = 0; i < base; i++) {
            if (DIGITS[i] == ch) {
                return i;
            }
        }
        return -1;
    }

    static char readOption(String str) {
        if (str.length() == 1) {
            return str.charAt(0);
        } else if (str.length() == 2 && str.charAt(0) == '0') {
            return str.charAt(1);
        }
        return 'x';
    }

    static boolean runBaseConverter(Scanner input, int baseIndex) {
        boolean running = true;
        boolean retry = true;

        do {
            clearConsole();
            showTitle(BASE_NAMES[baseIndex] + " Converter");
            System.out.print("Enter " + BASE_PROMPTS[baseIndex] + " number: ");

            String text = input.next().toUpperCase();
            long value = parseNumber(text, BASES[baseIndex]);

            if (value >= 0) {
                System.out.println();

                for (int i = 0; i < BASE_NAMES.length; i++) {
                    if (i != baseIndex) {
                        System.out.println("\t" + BASE_NAMES[i] + " number: " + convertTo(i, value));
                    }
                }

                running = askGoHome(input);
                retry = false;
            } else {
                System.out.println("\tInvalid input...");
                retry = askInputAgain(input);
            }
        } while (retry);

        return running;
    }

    static boolean runRomanMenu(Scanner input) {
        clearConsole();
        showTitle("Roman Number Converter");
        System.out.println("\t[01] Decimal Number to Roman Number Converter");
        System.out.println();
        System.out.println("\t[02] Roman Number to Decimal Number Converter");
        System.out.println();
        System.out.print("Enter an option: ");

        char subOption = readOption(input.next());

        if (subOption == '1') {
            return runDecimalToRoman(input);
        } else if (subOption == '2') {
            return runRomanToDecimal(input);
        }

        System.out.println("\tInvalid option...");
        System.out.print("\tEnter any text to continue: ");
        input.next();
        return true;
    }

    static boolean runDecimalToRoman(Scanner input) {
        boolean running = true;
        boolean retry = true;

        do {
            clearConsole();
            showTitle("Decimal Number to Roman Number Converter");
            System.out.print("Enter a Decimal number: ");

            long value = parseNumber(input.next(), 10);

            if (value >= 1 && value <= 3999) {
                System.out.println();
                System.out.println("\tRoman numeral: " + decimalToRoman(value));

                running = askGoHome(input);
                retry = false;
            } else {
                System.out.println("\tInvalid input...");
                retry = askInputAgain(input);
            }
        } while (retry);

        return running;
    }

    static boolean runRomanToDecimal(Scanner input) {
        boolean running = true;
        boolean retry = true;

        do {
            clearConsole();
            showTitle("Roman Number to Decimal Number Converter");
            System.out.print("Enter a Roman number: ");

            long value = romanToDecimal(input.next().toUpperCase());

            if (value >= 0) {
                System.out.println();
                System.out.println("\tDecimal number: " + value);

                running = askGoHome(input);
                retry = false;
            } else {
                System.out.println("\tInvalid input...");
                retry = askInputAgain(input);
            }
        } while (retry);

        return running;
    }

    static boolean askGoHome(Scanner input) {
        while (true) {
            System.out.println();
            System.out.print("Do you want to go to homepage (Y/N) -> ");
            char choice = input.next().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                return true;
            } else if (choice == 'N' || choice == 'n') {
                System.out.println("Bye!");
                return false;
            }
        }
    }

    static boolean askInputAgain(Scanner input) {
        while (true) {
            System.out.println();
            System.out.print("Do you want to input number again (Y/N) -> ");
            char choice = input.next().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                return true;
            } else if (choice == 'N' || choice == 'n') {
                return false;
            }
        }
    }

    static void showTitle(String title) {
        int space = LINE.length() - 2 - title.length();
        int left = space / 2;
        int right = space - left;

        System.out.println();
        System.out.println(LINE);
        System.out.println("|" + " ".repeat(left) + title + " ".repeat(right) + "|");
        System.out.println(LINE);
        System.out.println();
    }

    static void showHomePage() {
        System.out.println("                                     __   ______             __           ");
        System.out.println("                                    |  \\ /      \\           |  \\          ");
        System.out.println("                                     \\$$|  $$$$$$\\  ______  | $$  _______ ");
        System.out.println("                                    |  \\| $$   \\$$ |      \\ | $$ /       \\");
        System.out.println("                                    | $$| $$        \\$$$$$$\\| $$|  $$$$$$$");
        System.out.println("                                    | $$| $$   __  /      $$| $$| $$      ");
        System.out.println("                                    | $$| $$__/  \\|  $$$$$$$| $$| $$_____ ");
        System.out.println("                                    | $$ \\$$    $$ \\$$    $$| $$ \\$$     \\");
        System.out.println("                                     \\$$  \\$$$$$$   \\$$$$$$$ \\$$  \\$$$$$$$");
        System.out.println();
        System.out.println(" _   _                 _                  _____                          _");
        System.out.println("| \\ | |               | |                / ____|                        | |");
        System.out.println("|  \\| |_   _ _ __ ___ | |__   ___ _ __  | |     ___  _ ____   _____ _ __| |_ ___ _ __");
        System.out.println("| . ` | | | | '_ ` _ \\| '_ \\ / _ \\ '__| | |    / _ \\| '_ \\ \\ / / _ \\ '__| __/ _ \\ '__|");
        System.out.println("| |\\  | |_| | | | | | | |_) |  __/ |    | |___| (_) | | | \\ V /  __/ |  | ||  __/ |");
        System.out.println("|_| \\_|\\__,_|_| |_| |_|_.__/ \\___|_|     \\_____\\___/|_| |_|\\_/ \\___|_|   \\__\\___|_|");
        System.out.println("================================================================================");
        System.out.println();
        for (int i = 0; i < MENU.length; i++) {
            System.out.println("\t[" + (i < 9 ? "0" : "") + (i + 1) + "] " + MENU[i]);
        }
        System.out.println();
    }

    public static void clearConsole() {
        try {
            String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // lazy catch block
            e.printStackTrace();
        }
    }
}