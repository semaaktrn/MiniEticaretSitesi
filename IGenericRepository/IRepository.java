package MiniE_ticaretSistemi.IGenericRepository;

public interface IRepository<T> {
    T kaydet(T entity);
    T sil (T entity);
    T guncelle(T entity);

}
