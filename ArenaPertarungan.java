import java.util.Scanner;

public class ArenaPertarungan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array monster
        Musuh[] gelombangMonster = new Musuh[4];
        gelombangMonster[0] = new Slime();
        gelombangMonster[1] = new Zombie();
        gelombangMonster[2] = new Naga();
        gelombangMonster[3] = new Slime();

        System.out.println("----------------------------------------");
        System.out.println("        ARENA RPG : MONSTER BATTLE      ");
        System.out.println("----------------------------------------");
        System.out.println("Sekelompok monster menghadangmu!");
        System.out.println("Kalahkan mereka sebelum terlambat!");

        boolean isBermain = true;

        // GAME LOOP
        while (isBermain) {
            System.out.println("\n========= STATUS MONSTER =========");
            for (int i = 0; i < gelombangMonster.length; i++) {
                if (gelombangMonster[i].healthpoint > 0) {
                    System.out.println((i + 1) + ". " + gelombangMonster[i].namamusuh + " (HP : " + gelombangMonster[i].healthpoint + ")");
                } else {
                    System.out.println((i + 1) + ". " + gelombangMonster[i].namamusuh + " (TEWAS)");
                }
            }

            System.out.println("5. Kabur dari arena");

            // Mulai Blok Try-Catch
            try {
                System.out.print("\nPilih monster yang ingin diserang (1-4) atau 5 untuk kabur : ");
                int pilihanTarget = input.nextInt();

                // 1. Cek jika pemain memilih kabur
                if (pilihanTarget == 5) {
                    System.out.println("\nKamu memilih kabur dari pertarungan!");
                    isBermain = false;
                    continue; 
                }

                // 2. Validasi range input
                if (pilihanTarget < 1 || pilihanTarget > 4) {
                    throw new IllegalArgumentException("Pilihan tidak valid! Masukkan angka antara 1-4 atau 5 untuk kabur.");
                }

                // 3. Input kekuatan serangan
                System.out.print("Masukkan kekuatan serangan (10 - 100) : ");
                int power = input.nextInt();

                int indeksMonster = pilihanTarget - 1;
                System.out.println("\n>>> HASIL SERANGAN <<<");

                // 4. Cek apakah monster target masih hidup
                if (gelombangMonster[indeksMonster].healthpoint > 0) {
                    gelombangMonster[indeksMonster].terimaSerangan(power);
                } else {
                    System.out.println(gelombangMonster[indeksMonster].namamusuh + " sudah mati!");
                }

                // 5. Giliran Monster Membalas
                System.out.println("\n<<< GILIRAN MONSTER MEMBALAS >>>");
                for (int i = 0; i < gelombangMonster.length; i++) {
                    if (gelombangMonster[i].healthpoint > 0) {
                        Musuh monsterAktif = gelombangMonster[i];
                        monsterAktif.suaraMonster();

                        if (monsterAktif instanceof BisaTerbang) {
                            System.out.println("[PERINGATAN: SERANGAN UDARA TERDETEKSI!!!]");
                            BisaTerbang monsterTerbang = (BisaTerbang) monsterAktif;
                            monsterTerbang.lepasLandas();
                            monsterTerbang.seranganUdara();
                        } else {
                            monsterAktif.serangPemain();
                        }
                    }
                }
                System.out.println("----------------------------------------");

                // 6. Cek Kondisi Menang
                boolean semuaMati = true;
                for (int i = 0; i < gelombangMonster.length; i++) {
                    if (gelombangMonster[i].healthpoint > 0) {
                        semuaMati = false;
                        break;
                    }
                }

                if (semuaMati) {
                    System.out.println("Selamat! Kamu telah mengalahkan semua monster!");
                    isBermain = false;
                }

            } catch (java.util.InputMismatchException e) {
                System.out.println("ERROR INPUT: Anda harus memasukkan ANGKA!");
                input.nextLine(); 
            } catch (IllegalArgumentException e) {
                System.out.println("KESALAHAN INPUT: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan sistem: " + e.getMessage());
            }
        } // <<< TUTUP WHILE LOOP

        input.close();
        System.out.println("\nGAME OVER! SEE YOU IN THE NEXT BATTLE!");
        
    } // <<< TUTUP METHOD main
} // <<< TUTUP CLASS ArenaPertarungan