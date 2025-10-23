public class oleholeh3 {
    public static void main(String[] args) {
        String[] peliharaan = { "Kucing", "Burung", "Ikan", "Ayam", "Kelinci" };

        for (int i = 0; i < peliharaan.length; i++) {
            if (peliharaan[i].length() > 4) {
                System.out.println(peliharaan[i]);
            }
        }
    }
}