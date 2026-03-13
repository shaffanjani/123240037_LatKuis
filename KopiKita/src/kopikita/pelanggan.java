/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kopikita;

/**
 *
 * @author acer
 */
public class pelanggan {
    private String idPelanggan;
    private String nama;
    private String nomorMeja;
    private static int counter = 1;
public pelanggan(String nama, String nomorMeja) {
this.idPelanggan = String.format("c%03d", counter++);
this.nama = nama;
this.nomorMeja = nomorMeja;
}
public String getNama() {
return nama;
}
public String getMeja() {
return nomorMeja;
}

}
