import java.io.*;
import java.util.ArrayList;

public class SitemPenyimpanan {
    private static final String FILE_NAME = "Savegame_rpg.dat";
    public static void simpanGame(ArrayList<Musuh> gelombangMonster) {
        try {
            FileOutputStream fileOut = new FileOutputStream(FILE_NAME);
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);

            objectOut.writeObject(gelombangMonster);
            objectOut.close();
            fileOut.close();

            System.out.println("[SISTEM] Progress permainan berhasil disimpan!");
        } catch (IOException e) {
            System.out.println("[ERROR] Gagal menyimpan progress: " + e.getMessage());
        }}
    @SuppressWarnings("unchecked")
    public static ArrayList<Musuh> loadGame() {
        ArrayList<Musuh> dataTermuat = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(FILE_NAME);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);

            dataTermuat = (ArrayList<Musuh>) objectIn.readObject();
            objectIn.close();
            fileIn.close();
            System.out.println("[SISTEM] Progress permainan berhasil dimuat!");
        
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[ERROR] Tidak ada save data. memulai game baru: " + e.getMessage());
        }
        return dataTermuat;
    }
}
