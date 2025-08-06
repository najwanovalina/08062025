//object class
public class friendship {
 
    String namaLengkap;
    String asalSekolah;
    char jk;
    int umur;

    //constructor
    public friendship (String n,
    String a, char j, int u ) { 
       namaLengkap = n;
       asalSekolah = a;
       jk = j;
       umur = u;

    }

    //getter 
    //setter
    //method
    public void cetak () {
        System.out.println (namaLengkap);
        System.out.println(asalSekolah);
        System.out.println (umur + "tahun");
        System.out.println("Jenis Kelamin : " + jk);
    
    }

}
