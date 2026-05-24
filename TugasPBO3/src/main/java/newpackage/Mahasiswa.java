/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasnetbeans;

public class Mahasiswa {

    // Atribut
    String nim;
    String nama;
    String jurusan;

    // Constructor 1
    public Mahasiswa() {
        this.nim = "000";
        this.nama = "Default";
        this.jurusan = "TI";
    }

    // Constructor 2
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = "Belum Ada";
    }

    // Constructor 3
    public Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    // Method tanpa nilai balik
    public void tampilData() {
        System.out.println("NIM      : " + nim);
        System.out.println("Nama     : " + nama);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println();
    }

    // Method dengan nilai balik
    public String getInfo() {
        return nim + " - " + nama + " - " + jurusan;
    }

    // CREATE
    public void createData() {
        String sql = "INSERT INTO mahasiswa(nim, nama, jurusan) "
                   + "VALUES('" + nim + "','" + nama + "','" + jurusan + "')";
        System.out.println("SQL CREATE:");
        System.out.println(sql);
        System.out.println();
    }

    // READ
    public String readData() {
        String sql = "SELECT * FROM mahasiswa";
        return sql;
    }

    // UPDATE
    public void updateData() {
        String sql = "UPDATE mahasiswa SET "
                   + "nama='" + nama + "', "
                   + "jurusan='" + jurusan + "' "
                   + "WHERE nim='" + nim + "'";
        System.out.println("SQL UPDATE:");
        System.out.println(sql);
        System.out.println();
    }

    // DELETE
    public void deleteData() {
        String sql = "DELETE FROM mahasiswa WHERE nim='" + nim + "'";
        System.out.println("SQL DELETE:");
        System.out.println(sql);
        System.out.println();
    }
}
