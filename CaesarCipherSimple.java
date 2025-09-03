import java.util.Scanner;

public class CaesarCipherSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input message
        System.out.print("Enter message: ");
        String msg = sc.nextLine();

        // Input shift value
        System.out.print("Enter shift value: ");
        int shift = sc.nextInt();

        // Input choice
        System.out.print("Encrypt or Decrypt? (e/d): ");
        char choice = sc.next().charAt(0);

        String result = "";
        for (int i = 0; i < msg.length(); i++) {
            char c = msg.charAt(i);
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                if (choice == 'e') { // Encrypt
                    c = (char) ((c - base + shift) % 26 + base);
                } else { // Decrypt
                    c = (char) ((c - base - shift + 26) % 26 + base);
                }
            }
            result += c;
        }

        System.out.println("Result: " + result);

        sc.close();
    }
}
