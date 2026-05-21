import java.io.Serializable;
public abstract class Musuh {
    protected String namamusuh;
    protected int healthpoint;


    public Musuh(String namaMusuh, int hp) {
        this.namamusuh = namaMusuh;
        this.healthpoint = hp;
    }

    public void terimaSerangan(int damage) {
        this.healthpoint -= damage;
        System.out.println(this.namamusuh + " menerima serangan! Sisa HP: " + this.healthpoint);
        
        if (this.healthpoint <= 0) {
            System.out.println(this.namamusuh + " telah dikalahkan!");
            // Cek jika monster ini mengimplementasikan BisaLoot
            if (this instanceof BisaLoot) {
                ((BisaLoot) this).dropLoot();
            }
        }
    }

    public abstract void serangPemain();
    public abstract void suaraMonster();
}