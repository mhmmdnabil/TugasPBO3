/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugasnetbeans;

public class Main {

    public static void main(String[] args) {

        // Object Constructor 1
        Mahasiswa mhs1 = new Mahasiswa();

        // Object Constructor 2
        Mahasiswa mhs2 = new Mahasiswa("2410010234", "Riduan hafiz", "Teknik Informatika");

        // Object Constructor 3
        Mahasiswa mhs3 = new Mahasiswa("2410010233", "Muhammad Nabil", "Teknik Informatika");

        // Menampilkan data
        mhs1.tampilData();
        mhs2.tampilData();
        mhs3.tampilData();

        // Method dengan nilai balik
        System.out.println("Info Mahasiswa:");
        System.out.println(mhs3.getInfo());
        System.out.println();

        // CRUD SQL
        mhs3.createData();

        System.out.println("SQL READ:");
        System.out.println(mhs3.readData());
        System.out.println();

        mhs3.updateData();

        mhs3.deleteData();
    }
}