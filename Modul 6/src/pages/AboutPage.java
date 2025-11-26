package pages;
import cores.Page;
import java.util.Scanner;

public class AboutPage extends Page {
    public AboutPage() {
        super("Tentang Kami");
    }

    @Override
    public void display(Scanner scan) {
        System.out.println("NR-CLI ini dibuat menggunakan prinsip OOP dengan rincian sebagai berikut.");
        System.out.println("1. Abstract Class");
        System.out.println("   - Digunakan pada 'Page.java' sebagai dasar semua halaman.");
        System.out.println("   - Setiap halaman (HomePage, ProfilePage, AboutPage, ExitPage) mewarisi abstract class ini.");
        System.out.println("   - Menyediakan kerangka dasar method seperti 'display()' dan properti 'title'.");

        System.out.println("2. Interface");
        System.out.println("   - Digunakan pada 'Menu.java' untuk pengaturan input menu.");
        System.out.println("   - 'implMenu' mengimplementasikan interface ini untuk membaca dan memvalidasi input pengguna.");

        System.out.println("3. Composition");
        System.out.println("   - Digunakan pada 'CLI.java' agar CLI memiliki kumpulan halaman (pages) sebagai objek.");
        System.out.println("   - CLI mengelola navigasi antar halaman dan menampilkan menu sesuai daftar pages.");

        System.out.println("4. Modular dan Single Responsibility");
        System.out.println("   - Setiap halaman bertanggung jawab hanya pada tampilan dan interaksi yang spesifik.");
        System.out.println("   - Main.java hanya bertugas memulai aplikasi CLI.");
    }
}