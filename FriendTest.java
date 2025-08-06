
//Driver class
public class FriendTest {
    public static void main(String[] args) {

       //membuat object
        friendship naura = new friendship ("naura", "SMPN 2 TUBAN", 'P', 16);
       naura.cetak();

       friendship anggun = new friendship("anggun", "MTSN 2 MALANG", 'P', 15);
       anggun.cetak();

       friendship Kia = new friendship("Kia", "Tebu Ireng", 'P', 15);
       Kia.cetak();

       friendship Aurel = new friendship("Aurel", "SMPN 1 JABUNG", 'P', 14);
       Aurel.cetak();
        
       friendship Jasmine = new friendship( "Jasmine", "SMPN 1 LAWANG",'P', 15);
       Jasmine.cetak();

       friendship Kinan = new friendship("Kinan", "SMPN 1 PATI", 'P', 14);
       Kinan.cetak();

    }
}
