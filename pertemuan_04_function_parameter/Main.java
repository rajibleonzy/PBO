package pertemuan_04_function_parameter;

// ============================================================
// PERTEMUAN 4 - Function and Parameter
// Pengembangan dari sesi 3: logika dipecah jadi fungsi-fungsi
// di ShopFunctions.java sehingga Main hanya "merangkai" saja.
// File   : Main.java + Product.java + ShopFunctions.java
// ============================================================
public class Main {
    public static void main(String[] args) {
        Product[] products = ShopFunctions.initProducts();
        int choice;
        do {
            System.out.println("\n===== TOKO OLAHRAGA =====");
            System.out.println("1. Lihat produk");
            System.out.println("2. Beli produk");
            System.out.println("3. Tambah stok");
            System.out.println("4. Paket hemat (3 produk pertama)");
            System.out.println("5. Demo pass-by-value vs reference");
            System.out.println("0. Keluar");
            choice = ShopFunctions.readInt("Pilih: ");

            switch (choice) {
                case 1:
                    ShopFunctions.displayAll(products);
                    break;
                case 2: {
                    int id = ShopFunctions.readInt("ID produk : ");
                    int qty = ShopFunctions.readInt("Jumlah    : ");
                    int member = ShopFunctions.readInt("Member? (1=ya, 0=tidak): ");
                    Product p = ShopFunctions.findProductById(products, id);
                    if (p == null) {
                        System.out.println("Produk tidak ditemukan!");
                    } else if (!ShopFunctions.reduceStock(p, qty)) {
                        System.out.println("Stok tidak cukup / jumlah tidak valid!");
                    } else {
                        double total = (member == 1)
                                ? ShopFunctions.calculateTotal(p.price, qty, 10)   // overload 3 parameter
                                : ShopFunctions.calculateTotal(p, qty);            // overload Product
                        System.out.println("Berhasil! Total bayar: " + ShopFunctions.rupiah(total));
                    }
                    break;
                }
                case 3: {
                    int id = ShopFunctions.readInt("ID produk  : ");
                    int qty = ShopFunctions.readInt("Tambah stok: ");
                    Product p = ShopFunctions.findProductById(products, id);
                    if (p != null && qty > 0) {
                        p.stock += qty;
                        System.out.println("Stok diperbarui.");
                    } else {
                        System.out.println("Input tidak valid.");
                    }
                    break;
                }
                case 4: {
                    double paket = ShopFunctions.sumPrices(products[0].price, products[1].price, products[2].price);
                    System.out.println("Harga normal paket : " + ShopFunctions.rupiah(paket));
                    System.out.println("Harga paket hemat  : " + ShopFunctions.rupiah(paket * 0.85) + " (diskon 15%)");
                    break;
                }
                case 5: {
                    Product p = products[3];
                    double harga = p.price;
                    ShopFunctions.tryChangePriceByValue(harga);
                    System.out.println("Setelah tryChangePriceByValue : " + ShopFunctions.rupiah(harga) + " (tidak berubah)");
                    ShopFunctions.changePriceByReference(p, p.price + 10000);
                    System.out.println("Setelah changePriceByReference: " + ShopFunctions.rupiah(p.price) + " (berubah)");
                    break;
                }
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (choice != 0);
    }
}
