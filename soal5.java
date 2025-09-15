public class soal5 {
    public static void main(String[] args) {
        boolean anggota = true; 
        boolean bayar = false; // input bayar true dan false

        if (anggota){    
        if (bayar == true) {
            System.out.println("akses e-book dibuka");
        }else {
            System.out.println("harap bayar iuran dulu");
           }
        }else {
            System.out.println("silahkan daftar anggota dulu");
        }
    }
}
