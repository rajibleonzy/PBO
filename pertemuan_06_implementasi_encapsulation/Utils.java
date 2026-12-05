package pertemuan_06_implementasi_encapsulation;

import java.util.Locale;
import java.util.Scanner;

// Fungsi bantu (hasil pengembangan sesi 4 dipindah ke class tersendiri)
public class Utils {
    private static final Scanner SC = new Scanner(System.in);
    private static final Locale ID = Locale.forLanguageTag("id-ID");

    public static String rupiah(double value) {
        return String.format(ID, "Rp %,.0f", value);
    }

    public static int readInt(String prompt) {
        System.out.print(prompt);
        while (!SC.hasNextInt()) {
            SC.next();
            System.out.print("Input harus angka! " + prompt);
        }
        return SC.nextInt();
    }

    public static void line() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 70; i++) sb.append('-');
        System.out.println(sb);
    }
}
