public class soal3 {
    public static void main(String[] args) {
        double jammasuk = 20.00; // input double jam 10 pagi dan 20 malam
        if (jammasuk < 12.00){
            System.out.println("pagi, tarif Rp 5000");
        }else if (jammasuk >= 12.00 && jammasuk <= 17.59){
            System.out.println("siang, tarif Rp 7000");
        }else {
            System.out.println("malam, tarif Rp 10000");
        }
    }
}
