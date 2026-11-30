package zincirmagaza.model;

/**
 * Urun sınıfı, sistemde satışı yapılan bir ürünü temsil eder.
 * Her ürünün bir adı ve stok bilgisi bulunmaktadır.
 */
public class Urun {

    // Ürünün adı
    private String ad;

    // Ürünün mevcut stok miktarı
    private int stok;

    /**
     * Urun nesnesi oluşturur.
     *
     * @param ad   ürünün adı
     * @param stok ürünün başlangıç stok miktarı
     */
    public Urun(String ad, int stok) {
        this.ad = ad;
        this.stok = stok;
    }

    /**
     * Ürünün adını döndürür.
     *
     * @return ürün adı
     */
    public String getAd() {
        return ad;
    }

    /**
     * Ürünün mevcut stok miktarını döndürür.
     *
     * @return stok miktarı
     */
    public int getStok() {
        return stok;
    }

    /**
     * Ürünün stok miktarını belirtilen değer kadar artırır.
     *
     * @param miktar artırılacak stok miktarı
     */
    public void stokArtir(int miktar) {
        stok += miktar;
    }

    /**
     * Ürünün stok miktarını belirtilen değer kadar azaltır.
     *
     * @param miktar azaltılacak stok miktarı
     */
    public void stokAzalt(int miktar) {
        stok -= miktar;
    }
}
