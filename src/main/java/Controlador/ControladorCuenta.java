/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author HP
 */
import Modelo.Cuenta;
import Modelo.CuentaCorriente;

public class ControladorCuenta {

    private Cuenta[] cuentas;
    private int contador;

    public ControladorCuenta() {
        cuentas = new Cuenta[50];
        contador = 0;
    }

    public void crearCuentaCorriente(String numero, double saldo, double sobregiro) {
        cuentas[contador] = new CuentaCorriente(numero, saldo, sobregiro);
        contador++;
    }

    public Cuenta buscarCuenta(String numero) {
        for (int i = 0; i < contador; i++) {
            if (cuentas[i].getNumero().equalsIgnoreCase(numero)) {
                return cuentas[i];
            }
        }
        return null;
    }

    public boolean retirarConSobregiro(String numero, double valor) {
        Cuenta cuenta = buscarCuenta(numero);

        if (cuenta != null && cuenta instanceof CuentaCorriente) {
            CuentaCorriente cc = (CuentaCorriente) cuenta;
            return cc.retirar(valor, true);
        }

        return false;
    }
}
