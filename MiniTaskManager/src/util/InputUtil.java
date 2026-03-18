
package util;

import java.util.Scanner;

public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);
    public static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
    public static int readInt(String message) {
        System.out.print(message);
        return Integer.parseInt(scanner.nextLine());
    }
}
