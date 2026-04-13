/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author HP
 */
public class CuentaCorriente extends Cuenta {

    private double sobregiro;

    public CuentaCorriente(String numero, double saldo, double sobregiro) {
        super(numero, saldo);
        this.sobregiro = sobregiro;
    }

    public boolean retirar(double valor, boolean usarSobregiro) {

        if (saldo >= valor) {
            saldo -= valor;
            return true;
        }

        if (usarSobregiro && saldo + sobregiro >= valor) {
            saldo -= valor;
            return true;
        }

        return false;
    }
}
