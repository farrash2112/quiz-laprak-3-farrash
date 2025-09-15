public class soal6 {
    public static void main(String[] args) {
        String angin = "barat"; // input angin barat dan selatan
        if (angin.equals("utara")){
            System.out.println("drone terbang ke selatan");
        }else if (angin.equals("barat")){
            System.out.println("drone terbang ke timur");
        }else {
            System.out.println("drone diam di tempat");
        }
    }
}
