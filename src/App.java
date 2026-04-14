import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner tangentbord = new Scanner(System.in);

        String[] rotfrukter = {"morot", "potatis", "gurka", "tomat","rödbeta" };

        int försök = 3;
        int poäng = 0;

        System.out.println("Du har 5 val: Morot, Potatis, Gurka, Tomat och Rödbeta");
        System.out.println("Gissa rotfrukten! Du har " + försök + " försök.");


        for (int i = 1; i <= försök; i++) {
            System.out.print("Försök " + i + ": ");
            String gissning = tangentbord.nextLine().toLowerCase();

            boolean rätt = false;
            for (String rotfrukt : rotfrukter) {
                if (gissning.equals(rotfrukt)) {
                    rätt = true;
                    break;
                }
            }
                       if (rätt) {
                System.out.println("Rätt gissat!");
                poäng++;
            } else {
                System.out.println("Fel gissat!");
            }
        }

        System.out.println("Spelet slut! Du fick " + poäng + " poäng av " + försök + ".");
        tangentbord.close();
    }
}
