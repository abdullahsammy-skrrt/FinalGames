import java.util.Scanner;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class ArenaPertarunganDinamis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Musuh> gelombangMonster = new ArrayList<>();
        gelombangMonster.add(new Slime());
        gelombangMonster.add(new Naga());
        gelombangMonster.add(new Zombie());

        System.out.println("==================================");
        System.out.println(" SELAMAT DATANG DI ARENA RPG 2D ");
        System.out.println("==================================\n");
        System.out.println("AWAS! Sekelompok monster menghadang Anda!");

        boolean isBermain = true;
        while (isBermain && !gelombangMonster.isEmpty()) {
            System.out.println("\n--- STATUS MONSTER ---");
            for (int i = 0; i < gelombangMonster.size(); i++) {
                Musuh m = gelombangMonster.get(i);
                System.out.println((i + 1) + ". " + m.namamusuh + " (HP: " + m.healthpoint + ")");
            }
            System.out.print("\n--- STATUS MONSTER ---\n");
                for (int i = 0; i < gelombangMonster.size(); i++) {
                    Musuh m = gelombangMonster.get(i);
                    System.out.println((i + 1) + ". " + m.namamusuh 
                    
                    + " (HP: " + m.healthpoint + ")");
                }
            System.out.println("------------------------------");
            System.out.println("8. [SAVE GAME] Simpan progress pertarungan");
            System.out.println("9. [LOAD GAME] Muat progress pertarungan");
            System.out.println("0. Kabur dari pertarungan");
            System.out.print("\nPilih target monster (1-" + gelombangMonster.size() + ") atau aksi lainnya: ");

            System.out.println("0. Kabur dari pertarungan");
            System.out.print("\nPilih target monster: ");

            try { 
                int pilihanTarget = input.nextInt();

                if (pilihanTarget == 0) {
                    System.out.println("Anda lari terbirit-birit dari arena...");
                    isBermain = false;
                    continue;
                }
                else if (pilihanTarget == 8) {
                    try(ObjectOutputStream oos = new ObjectOutputStream(
                        new java.io.FileOutputStream("savegame.dat"))) {
                        oos.writeObject(gelombangMonster);
                        System.out.println(
                            ">>> BERHASIL MENYIMPAN DATA GAME <<<");

                    } catch (Exception e) {
                        System.out.println(
                            ">>> GAGAL: MENYIMPAN DATA GAME <<<" + e.getMessage());
                    }
                    continue; 
                }
                else if (pilihanTarget == 9) {
                    try(ObjectInputStream ois = new ObjectInputStream(
                        new java.io.FileInputStream("savegame.dat"))) {
                        gelombangMonster = (ArrayList<Musuh>) ois.readObject();
                        System.out.println(
                            ">>> BERHASIL MEMUAT DATA GAME <<<");

                    } catch (Exception e) {
                        System.out.println(
                            ">>> GAGAL: MEMUAT DATA GAME <<<" + e.getMessage());
                    }
                    continue; 
                }

                int indeksMonster = pilihanTarget - 1;
                Musuh target = gelombangMonster.get(indeksMonster);
                System.out.print("Masukkan kekuatan serangan Anda (10 - 100): ");
                int power = input.nextInt();

                // Validasi Kekuatan Serangan
                if (power < 10 || power > 100) {
                    throw new SeranganTidakValidException("Kekuatan serangan harus di antara 10 sampai 100!");
                }

                System.out.println("\n>>> HASIL SERANGAN ANDA <<<");
                
                // PERBAIKAN 1: Mengubah terimadamage menjadi terimaSerangan sesuai method di class Musuh
                target.terimaSerangan(power); 
                
                if (target.healthpoint <= 0) {
                    System.out.println(target.namamusuh + " berhasil dikalahkan!");
                    
                    if (target instanceof BisaLoot) {
                        BisaLoot monsterLoot = (BisaLoot) target;
                        // Try several possible method names via reflection in case interface
                        // method name differs in other files (memberikanLoot/memberiLoot/beriLoot/dropLoot)
                        try {
                            java.lang.reflect.Method m = monsterLoot.getClass().getMethod("memberikanLoot");
                            m.invoke(monsterLoot);
                        } catch (NoSuchMethodException e1) {
                            try {
                                java.lang.reflect.Method m = monsterLoot.getClass().getMethod("memberiLoot");
                                m.invoke(monsterLoot);
                            } catch (NoSuchMethodException e2) {
                                try {
                                    java.lang.reflect.Method m = monsterLoot.getClass().getMethod("beriLoot");
                                    m.invoke(monsterLoot);
                                } catch (NoSuchMethodException e3) {
                                    try {
                                        java.lang.reflect.Method m = monsterLoot.getClass().getMethod("dropLoot");
                                        m.invoke(monsterLoot);
                                    } catch (Exception ex) {
                                        System.out.println(target.namamusuh + " tidak memberikan loot.");
                                    }
                                } catch (Exception ex) {
                                    System.out.println("Gagal memanggil metode beriLoot: " + ex.getMessage());
                                }
                            } catch (Exception ex) {
                                System.out.println("Gagal memanggil metode memberiLoot: " + ex.getMessage());
                            }
                        } catch (Exception ex) {
                            System.out.println("Gagal memanggil metode memberikanLoot: " + ex.getMessage());
                        }
                    }
                    gelombangMonster.remove(indeksMonster);
                }
            } catch (SeranganTidakValidException e) {
                System.out.println("KESALAHAN GAME: " + e.getMessage());
                input.nextLine();
                continue;
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan sistem: " + e.getMessage());
                input.nextLine();
                continue;
            }

            if (gelombangMonster.isEmpty()) {
                System.out.println("\nSelamat! Anda berhasil mengalahkan semua monster!");
                break;
            }

            System.out.println("\n<<< GILIRAN MONSTER MEMBALAS >>>");
            for (int i = 0; i < gelombangMonster.size(); i++) {
                Musuh monsterAktif = gelombangMonster.get(i);
                
                // PERBAIKAN 3: Mengubah suarakhas menjadi suaraMonster sesuai method di class Musuh
                monsterAktif.suaraMonster(); 

                if (monsterAktif instanceof BisaTerbang) {
                    System.out.println("[PERINGATAN! SERANGAN UDARA TERDETEKSI]");
                    BisaTerbang monsterTerbang = (BisaTerbang) monsterAktif;

                    monsterTerbang.lepasLandas();
                    monsterTerbang.seranganUdara();
                } else {
                    monsterAktif.serangPemain();
                }
            }
            System.out.println("-------------------------------");

            // Pengecekan akhir kondisi menang luar loop
            if (gelombangMonster.isEmpty()) {
                System.out.println("Selamat! Anda berhasil mengalahkan semua monster!");
                isBermain = false;
            }
        }
        input.close();
        System.out.println("Permainan Berakhir.");
    }
}

// Custom exception for invalid attack power
class SeranganTidakValidException extends Exception {
    public SeranganTidakValidException(String message) {
        super(message);
    }
}