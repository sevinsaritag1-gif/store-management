package zincirmagaza.model;

// Ürünleri tutmak için Map ve HashMap kullanıyoruz
import java.util.HashMap;
import java.util.Map;

/**
 * Sube sınıfı:
 * - Bir mağaza şubesini temsil eder
 * - Şubeye ait ürünleri ve stoklarını tutar
 */
public class Sube {

    // Şubenin adı
    private String ad;

    // Şubeye ait ürünler
    // Key: ürün adı, Value: Urun nesnesi
    private Map<String, Urun> urunler = new HashMap<>();

    /**
     * Sube constructor'ı
     * Yeni bir şube oluştururken ad bilgisini alır
     */
    public Sube(String ad) {
        this.ad = ad;
    }

    /**
     * Şube adını döndürür
     * @return şube adı
     */
    public String getAd() {
        return ad;
    }

    /**
     * Şubeye ait ürün listesini döndürür
     * @return ürünleri tutan Map yapısı
     */
    public Map<String, Urun> getUrunler() {
        return urunler;
    }

    /**
     * Şubeye yeni bir ürün ekler
     * Eğer ürün daha önce yoksa, yeni bir Urun nesnesi oluşturulur
     *
     * @param urunAdi eklenecek ürünün adı
     * @param stok ürünün başlangıç stok miktarı
     */
    public void urunEkle(String urunAdi, int stok) {
        urunler.put(urunAdi, new Urun(urunAdi, stok));
    }
}
