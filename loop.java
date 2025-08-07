public class loop {
    public static void main(String[] args) {
        String nama = "faadhil abid sakha riyanto ";
        System.out.println("uang ayu dari hari ke 1 sampai hari ke 30");
        for (int hitungan = 1; hitungan <= 30; hitungan++) {
            System.out.println("hari ke-" + hitungan + ":" + "Rp " + (hitungan * 1000));
       
        }
        System.out.println("total uang ayu = " + (30 * 1000));
        System.out.println( nama + " telah membuat program ini");
    }
}
