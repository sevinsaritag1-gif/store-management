package zincirmagaza.service;

import zincirmagaza.model.*;

import java.util.HashMap;
import java.util.Map;

/**
 * MagazaService sınıfı, zincir mağaza sisteminin iş kurallarını (business logic)
 * yöneten servis katmanıdır.
 *
 * Şubelerin eklenmesi, ürünlerin şubelere tanımlanması, satış işlemleri
 * ve şubeler arası ürün transferleri bu sınıf üzerinden gerçekleştirilir.
 *
 * Bu sınıf, model katmanı (Sube, Urun) ile kullanıcı arayüzü arasında
 * aracı (facade) görevi görür.
 */
public class MagazaService {

    /**
     * Sistemde kayıtlı tüm şubeleri tutan koleksiyon.
     * Key   : Şube adı
     * Value : Sube nesnesi
     */
    private Map<String, Sube> subeler = new HashMap<>();

    /**
     * Sistemde kayıtlı olan tüm şubeleri döndürür.
     *
     * @return Şube adlarına göre eşlenmiş Sube nesneleri
     */
    public Map<String, Sube> getSubeler() {
        return subeler;
    }

    /**
     * Sisteme yeni bir şube ekler.
     *
     * @param ad Eklenecek şubenin adı
     * @throws IllegalArgumentException Aynı isimde bir şube zaten varsa
     */
    public void subeEkle(String ad) {
        if (subeler.containsKey(ad))
            throw new IllegalArgumentException("Şube zaten var");
        subeler.put(ad, new Sube(ad));
    }

    /**
     * Belirtilen şubeye yeni bir ürün ekler.
     *
     * @param subeAdi Ürünün ekleneceği şube adı
     * @param urunAdi Eklenecek ürünün adı
     * @param stok   Ürünün başlangıç stok miktarı
     * @throws IllegalArgumentException Şube bulunamazsa
     */
    public void urunEkle(String subeAdi, String urunAdi, int stok) {
        Sube s = subeler.get(subeAdi);
        if (s == null)
            throw new IllegalArgumentException("Şube yok");
        s.urunEkle(urunAdi, stok);
    }

    /**
     * Belirli bir şubede ürün satışı gerçekleştirir.
     * Satış işlemi sonucunda ürün stoğu azaltılır.
     *
     * @param subeAdi Satışın yapılacağı şube adı
     * @param urunAdi Satılacak ürünün adı
     * @param adet   Satılacak ürün adedi
     * @throws IllegalArgumentException Şube veya ürün bulunamazsa
     * @throws IllegalArgumentException Yetersiz stok varsa
     */
    public void satisYap(String subeAdi, String urunAdi, int adet) {
        Sube s = subeler.get(subeAdi);
        if (s == null)
            throw new IllegalArgumentException("Şube yok");

        Urun u = s.getUrunler().get(urunAdi);
        if (u == null)
            throw new IllegalArgumentException("Ürün yok");

        if (u.getStok() < adet)
            throw new IllegalArgumentException("Yetersiz stok");

        u.stokAzalt(adet);
    }

    /**
     * İki şube arasında ürün transferi gerçekleştirir.
     * Kaynak şubedeki stok azaltılır, hedef şubedeki stok artırılır.
     *
     * Eğer hedef şubede ürün yoksa, ürün otomatik olarak oluşturulur.
     *
     * @param kaynak Transferin yapılacağı kaynak şube adı
     * @param hedef  Ürünün gönderileceği hedef şube adı
     * @param urunAdi Transfer edilecek ürün adı
     * @param adet   Transfer edilecek ürün miktarı
     * @throws IllegalArgumentException Şubelerden biri veya ürün bulunamazsa
     * @throws IllegalArgumentException Kaynak şubede yeterli stok yoksa
     */
    public void transfer(String kaynak, String hedef, String urunAdi, int adet) {
        Sube k = subeler.get(kaynak);
        Sube h = subeler.get(hedef);

        if (k == null || h == null)
            throw new IllegalArgumentException("Kaynak veya hedef şube yok");

        Urun u = k.getUrunler().get(urunAdi);
        if (u == null)
            throw new IllegalArgumentException("Ürün yok");

        if (u.getStok() < adet)
            throw new IllegalArgumentException("Yetersiz stok");

        u.stokAzalt(adet);
        h.getUrunler()
                .computeIfAbsent(urunAdi, x -> new Urun(x, 0))
                .stokArtir(adet);
    }
}
