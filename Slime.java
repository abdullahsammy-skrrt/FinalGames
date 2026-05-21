public class Slime extends Musuh implements BisaLoot {
    public Slime() {
        super("Slime", 50);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namamusuh + " menyerang dengan lendir lengket!");
    }

    @Override
    public void suaraMonster() {
        System.out.println("Slime: blurbb... blurbb...");
    }

    @Override
    public void dropLoot() {
        System.out.println("Loot dropped: magical element crystal!");
    }
}