/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author acer
 */
public abstract class pesananKopi {

    static void add(pesananKopi kopi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    protected String namaKopi;
    protected double hargaDasar;
    public pesananKopi (String namaKopi, double hargaDasar)
throws DataPesananTidakValidException {
if (hargaDasar <= 0) {
throw new DataPesananTidakValidException(
"Harga dasar tidak boleh 0 atau negatif");
}
this.namaKopi = namaKopi;
this.hargaDasar = hargaDasar;
}
public abstract double hitungTotalBiaya();
public String getNamaKopi() {
return namaKopi;
}
public double gethargaDasar() {
return hargaDasar;
}

}
