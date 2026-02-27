import java.net.*;
import java.util.Scanner;

public class IPFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PELACAK IP ADDRESS ===");
        System.out.print("Masukkan nama domain (contoh: google.com): ");

        String domain = input.nextLine();
        
        try {
            InetAddress[] addresses = InetAddress.getAllByName(domain);
            
            System.out.println("\nMemindai " + domain + "...");
            System.out.println("------------------------------------------------");
            
            for (InetAddress address : addresses) {
                System.out.println("Alamat IP Ditemukan : " + address.getHostAddress());
            }
            System.out.println("------------------------------------------------");
            
        } catch (UnknownHostException e) {
            System.out.println("\nUps! Host tidak ditemukan. Pastikan penulisan benar atau cek koneksi internetmu.");
        } finally {
            input.close();
        }
    }
}