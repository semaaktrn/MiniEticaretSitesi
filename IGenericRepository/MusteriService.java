package MiniE_ticaretSistemi.IGenericRepository;


public class MusteriService {
    private RepositoryImpl<Musterii> repository=new RepositoryImpl<Musterii>();
    public void musteriOlustur(Musterii musteri){
        repository.kaydet(musteri);
    }
}
