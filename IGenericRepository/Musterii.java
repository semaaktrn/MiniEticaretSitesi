package MiniE_ticaretSistemi.IGenericRepository;

public class Musterii {
    private int id;
    private String isim;
    private String email;

    public Musterii(){

    }

    public Musterii(int id,String isim,String email) {
        this.id = id;
        this.isim=isim;
        this.email=email;

    }
    public int getId(){return id;}
    public String getIsim(){return isim;}
    public String getEmail(){return email;}

    @Override
    public String toString() {
        return "Musterii{" +
                "email='" + email + '\'' +
                ", id=" + id +
                ", isim='" + isim + '\'' +
                '}';
    }
}
