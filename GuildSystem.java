import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * ================================================
 *   GUILD MAGES - Arcane Registry System v3.0
 *   Mata Kuliah : Struktur Data & Algoritma
 *   Topik       : Java Collections Framework
 * ================================================
 */
public class GuildSystem {

    public static void main(String[] args) {

        System.out.println("################################################");
        System.out.println("#      ARCANE REGISTRY - GUILD OF MAGES      #");
        System.out.println("################################################");
        System.out.println();

        // ================================================
        // PILAR 1 : SET — Anti KTP Ganda
        // HashSet menjamin setiap ID hanya tersimpan
        // satu kali, duplikat ditolak secara otomatis.
        // ================================================
        System.out.println("[PILAR 1] SET - Pencegah ID Dobel");
        System.out.println("----------------------------------");

        Set<String> registeredID = new HashSet<>();

        registeredID.add("A01");   // mage pertama, diterima
        registeredID.add("A02");   // mage kedua, diterima
        registeredID.add("A01");   // coba daftar ulang — HashSet menolak diam-diam

        System.out.println("Total mage terdaftar : " + registeredID.size());
        System.out.println("Daftar ID aktif      : " + registeredID);
        System.out.println();

        // ================================================
        // PILAR 2 : LIST — Scroll Aktivitas (History Log)
        // ArrayList menyimpan log secara berurutan dan
        // mengizinkan entri yang sama masuk lebih dari sekali.
        // ================================================
        System.out.println("[PILAR 2] LIST - Scroll Aktivitas");
        System.out.println("----------------------------------");

        List<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // Iterasi menggunakan Iterator (berbeda dari versi sebelumnya)
        Iterator<String> scrollReader = loginHistory.iterator();
        while (scrollReader.hasNext()) {
            System.out.println("  [LOG] " + scrollReader.next());
        }
        System.out.println();

        // ================================================
        // PILAR 3 : MAP — Buku Besar Job Class (O(1) Search)
        // HashMap menyimpan pasangan Key-Value sehingga
        // pencarian berdasarkan ID berjalan sangat cepat.
        // ================================================
        System.out.println("[PILAR 3] MAP - Buku Besar Job Class");
        System.out.println("-------------------------------------");

        Map<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        //! .get("A02") mencari Value berdasarkan Key "A02" secara INSTAN
        //! tanpa perlu looping — HashMap langsung melompat ke lokasi
        //! data menggunakan nilai hash dari Key, kompleksitas O(1).
        String jobDitemukan = memberJob.get("A02");
        System.out.println("Job Class A02 : " + jobDitemukan);

        System.out.println();
        System.out.println("################################################");
        System.out.println("#        Registrasi selesai tanpa error!        #");
        System.out.println("################################################");
    }
}