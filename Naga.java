public class Naga extends Musuh implements BisaTerbang, BisaLoot {
    public Naga() {
        super("Naga", 200);
    }

    @Override
    public void lepasLandas() {
        System.out.println(this.namamusuh + " lepas landas dan terbang ke udara!");
    }

    @Override
    public void seranganUdara() {
        System.out.println(this.namamusuh + " melakukan serangan udara! Pemain -50 HP");
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namamusuh + " menyemburkan api!");
    }

    @Override
    public void suaraMonster() {
        System.out.println("Naga: ROAARRRR!");
    }

    @Override
    public void dropLoot() {
        System.out.println("Loot dropped: 100 gold coins and a rare item!");
    }
}