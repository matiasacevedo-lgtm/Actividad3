/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author HP
 */


import Controlador.ControladorCuenta;

public class MainEjercicio3 {

    public static void main(String[] args) {

        ControladorCuenta ctrl = new ControladorCuenta();

        ctrl.crearCuentaCorriente("001", 100, 200);

        System.out.println("Cuenta creada correctamente");
    }
}

