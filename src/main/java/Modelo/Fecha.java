/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
public class Fecha {
    private int dia, mes, anio;

    public Fecha(int d, int m, int a) {
        dia = d;
        mes = m;
        anio = a;
    }

    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}