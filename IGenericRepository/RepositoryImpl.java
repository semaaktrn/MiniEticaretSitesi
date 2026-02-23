package MiniE_ticaretSistemi.IGenericRepository;

public class RepositoryImpl<T>implements IRepository<T> {
    @Override
    public T kaydet(T entity) {
        System.out.println("veri kaydedildi");
        return entity;
    }

    @Override
    public T guncelle(T entity) {
        System.out.println("veri güncellendi");
        return entity;
    }

    @Override
    public T sil(T entity) {
        System.out.println("veri silindi");
        return entity;
    }
}
