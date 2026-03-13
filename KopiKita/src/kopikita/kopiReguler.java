/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author acer
 */
public class kopiReguler extends pesananKopi {

    public kopiReguler(double hargaDasar) throws DataPesananTidakValidException {
        super("Kopi Reguler", hargaDasar);
    }

    @Override
    public double hitungTotalBiaya() {
    return hargaDasar;   
    }
    
}
