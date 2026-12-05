package pertemuan_10_polymorphism.Quiz;
import java.util.Scanner;

    public class projek {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Jumlah hewan yang ingin diinput: ");
            int jumlah = input.nextInt();
            input.nextLine(); // buang sisa enter

            Hewan[] daftarHewan = new Hewan[jumlah];

            for (int i = 0; i < jumlah; i++) {
                System.out.println("\n=== Hewan ke-" + (i + 1) + " ===");
                System.out.println("1. Hewan Berenang");
                System.out.println("2. Hewan Berjalan");
                System.out.println("3. Hewan Terbang");
                System.out.print("Pilih jenis: ");
                int jenis = input.nextInt();
                input.nextLine();

                System.out.print("Nama    : ");
                String nama = input.nextLine();

                System.out.println("Pilih Habitat:");
                System.out.println("1. Darat");
                System.out.println("2. Laut");
                System.out.println("3. Udara");
                System.out.println("4. Hutan");
                System.out.print("Pilihan habitat: ");
                int pilihHabitat = input.nextInt();
                input.nextLine();

                String habitat;
                switch (pilihHabitat) {
                    case 1:
                        habitat = "Darat";
                        break;
                    case 2:
                        habitat = "Laut";
                        break;
                    case 3:
                        habitat = "Udara";
                        break;
                    case 4:
                        habitat = "Hutan";
                        break;
                    default:
                        habitat = "Tidak diketahui";
                        System.out.println("Pilihan tidak valid, habitat diisi 'Tidak diketahui'.");
                }

                System.out.print("Umur    : ");
                int umur = input.nextInt();
                input.nextLine();

                switch (jenis) {
                    case 1:
                        System.out.println("Pilih Sistem Pernapasan:");
                        System.out.println("1. Insang");
                        System.out.println("2. Paru-paru");
                        System.out.print("Pilihan sistem pernapasan: ");
                        int pilihNapas = input.nextInt();
                        input.nextLine();

                        String sistemPernapasan;
                        switch (pilihNapas) {
                            case 1:
                                sistemPernapasan = "Insang";
                                break;
                            case 2:
                                sistemPernapasan = "Paru-paru";
                                break;
                            default:
                                sistemPernapasan = "Tidak diketahui";
                                System.out.println("Pilihan tidak valid, sistem pernapasan diisi 'Tidak diketahui'.");
                        }
                        daftarHewan[i] = new HewanBerenang(nama, habitat, umur, sistemPernapasan);
                        break;
                    case 2:
                        System.out.print("Jumlah Kaki: ");
                        int jumlahKaki = input.nextInt();
                        input.nextLine();
                        daftarHewan[i] = new HewanBerjalan(nama, habitat, umur, jumlahKaki);
                        break;
                    case 3:
                        System.out.print("Bentang sayap (meter): ");
                        double bentangSayap = input.nextDouble();
                        input.nextLine();
                        daftarHewan[i] = new HewanTerbang(nama, habitat, umur, bentangSayap);
                        break;
                    default:
                        System.out.println("Pilihan jenis tidak valid; data hewan tidak disimpan.");
                        break;
                }
        }

            System.out.println("\n=== DATA HEWAN ===");
            for (Hewan h : daftarHewan) {
                if (h != null) {
                    h.info();
                    h.bergerak(); // Polymorphism
                    System.out.println("--------------------------------------------------");
                }
            }

            input.close();
        }
    }