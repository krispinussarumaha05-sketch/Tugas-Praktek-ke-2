public class Main {
    public static void main(String[] args) {
        // Instansiasi objek Weapon
        Weapon pedangSakti = new Weapon();

        // Mengisi atribut nama dan damage
        pedangSakti.name = "Pedang Excalibur";
        pedangSakti.damage = 150;

        // Memanggil method showWeapon()
        System.out.println("--- Detail Senjata Hero ---");
        pedangSakti.showWeapon();
    }
}