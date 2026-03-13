/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author acer
 */
public class kopiSpesial extends pesananKopi {

    public kopiSpesial(double hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Spesial", hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
    return hargaDasar + 10000;    
    }
    public void cetakInfoRefill() {
    System.out.println("Gratis Refill Sekali Kopi Kita");
}

}
