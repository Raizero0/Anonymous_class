import java.util.ArrayList;

// 1. Interface Instrumen (Sesuai Soal)
interface Instrumen {
    void mainkan(String judulLagu);
}

// 2. Class Utama
public class AransemenLagu {
    
    // Atribut judul lagu
    String judulLagu;

    // Constructor
    public AransemenLagu(String judulLagu) {
        this.judulLagu = judulLagu;
    }

    // Method untuk mengatur dan memainkan aransemen
    void aturAransemen() {
        // Menyimpan objek instrumen ke dalam ArrayList
        ArrayList<Instrumen> daftarInstrumen = new ArrayList<>();

        // ANONYMOUS CLASS 1: Pianika
        Instrumen Pianika = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Pianika Memainkan " + judulLagu + " dengan melodi lembut, tempo 80 BPM.");
            }
        };

        // ANONYMOUS CLASS 2: GITAR 
        Instrumen gitar = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Gitar Mengiringi " + judulLagu + " dengan ritme cepat, tempo 120 BPM.");
            }
        };

        // ANONYMOUS CLASS 3: DRUM 
        Instrumen drum = new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("Drum Menjaga beat " + judulLagu + " dengan ketukan dinamis, tempo 100 BPM.");
            }
        };

        daftarInstrumen.add(Pianika);
        daftarInstrumen.add(gitar);
        daftarInstrumen.add(drum);

        // Tampilkan hasil (Looping)
        System.out.println("= MEMULAI ARANSEMEN LAGU: " + judulLagu.toUpperCase() + " =");
        for (Instrumen alatMusik : daftarInstrumen) {
            alatMusik.mainkan(judulLagu);
        }
    }

    // Method Improvisasi (Menerima parameter berupa Anonymous Class baru)
    void improvisasi(Instrumen instrumenTambahan) {
        System.out.println("\n=== SESI IMPROVISASI ===");
        instrumenTambahan.mainkan(judulLagu);
    }
    public static void main(String[] args) {
        AransemenLagu project = new AransemenLagu("Kami belum tentu - hindia");

        // menjalankan aransemen dasar
        project.aturAransemen();

        // membuat anonymous class langsung di dalam parameter
        project.improvisasi(new Instrumen() {
            @Override
            public void mainkan(String judulLagu) {
                System.out.println("[Biola] Masuk dengan gesekan nada tinggi yang syahdu...");
            }
        });
    }
}