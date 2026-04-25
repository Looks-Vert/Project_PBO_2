/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arknight;

/**
 *
 * @author LENOVO
 */
public class OperatorEndfield {
    // 1. Isi Atribut
    String nama;
    String peran;
    int level;
    int attack;

    // 2. Buat 2 Constructor
    // Constructor 1: Hanya menerima nama dan peran (level dan attack diatur default)
    public OperatorEndfield(String namaKarakter, String peranKarakter) {
        this.nama = namaKarakter;
        this.peran = peranKarakter;
        this.level = 1;
        this.attack = 150;
    }

    // Constructor 2: Menerima semua nilai atribut dari parameter
    public OperatorEndfield(String namaKarakter, String peranKarakter, int levelKarakter, int attackKarakter) {
        this.nama = namaKarakter;
        this.peran = peranKarakter;
        this.level = levelKarakter;
        this.attack = attackKarakter;
    }

    // 3. Method tanpa nilai balik (menggunakan void)
    public void tampilkanStatus() {
        System.out.println("Nama Operator : " + nama);
        System.out.println("Peran         : " + peran);
        System.out.println("Level         : " + level);
        System.out.println("Attack Power  : " + attack);
        System.out.println("-----------------------------------");
    }

    // 4. Method dengan nilai balik (menggunakan return)
    public int keluarkanUltimate(int multiplierSkill) {
        // Menghitung total damage dari base attack dikali multiplier skill
        int totalDamage = attack * multiplierSkill;
        return totalDamage;
    }
}

