package MiniE_ticaretSistemi.IGenericRepository;

public class MAIN {
    public static void main(String[] args) {
        MusteriService service=new MusteriService();
        Musterii musteri=new Musterii(1,"ALİ","ali@mail.com");
        service.musteriOlustur(musteri);
        System.out.println(musteri);

    }
}
