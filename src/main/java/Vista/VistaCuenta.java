/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author HP
 */


import Controlador.ControladorCuenta;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VistaCuenta extends JFrame {

    private ControladorCuenta controlador;

    private JTextField campoNumero;
    private JTextField campoSaldo;
    private JTextField campoSobregiro;
    private JTextField campoValorRetiro;

    private JTextArea areaTexto;

    private JButton botonCrearCuenta;
    private JButton botonBuscarCuenta;
    private JButton botonRetirarNormal;
    private JButton botonRetirarConSobregiro;

    public VistaCuenta() {
        controlador = new ControladorCuenta();

        setTitle("Sistema Banco");
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        iniciarComponentes();
        asignarEventos();
    }

    private void iniciarComponentes() {
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new GridLayout(4, 2, 5, 5));

        campoNumero = new JTextField();
        campoSaldo = new JTextField();
        campoSobregiro = new JTextField();
        campoValorRetiro = new JTextField();

        panelDatos.add(new JLabel("Numero de cuenta"));
        panelDatos.add(campoNumero);
        panelDatos.add(new JLabel("Saldo inicial"));
        panelDatos.add(campoSaldo);
        panelDatos.add(new JLabel("Sobregiro"));
        panelDatos.add(campoSobregiro);
        panelDatos.add(new JLabel("Valor retiro"));
        panelDatos.add(campoValorRetiro);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(1, 4, 5, 5));

        botonCrearCuenta = new JButton("Crear");
        botonBuscarCuenta = new JButton("Buscar");
        botonRetirarNormal = new JButton("Retirar");
        botonRetirarConSobregiro = new JButton("Retirar con sobregiro");

        panelBotones.add(botonCrearCuenta);
        panelBotones.add(botonBuscarCuenta);
        panelBotones.add(botonRetirarNormal);
        panelBotones.add(botonRetirarConSobregiro);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);

        add(panelDatos, BorderLayout.NORTH);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void asignarEventos() {
        botonCrearCuenta.addActionListener(e -> {
            String numero = leerTexto(campoNumero, "Ingrese numero de cuenta");
            double saldo = leerDecimal(campoSaldo, "Ingrese saldo inicial");
            double sobregiro = leerDecimal(campoSobregiro, "Ingrese valor de sobregiro");

            controlador.crearCuentaCorriente(numero, saldo, sobregiro);
            areaTexto.setText("Cuenta corriente creada correctamente");
        });

        botonBuscarCuenta.addActionListener(e -> {
            String numero = leerTexto(campoNumero, "Ingrese numero de cuenta");

            if (controlador.buscarCuenta(numero) != null) {
                areaTexto.setText(controlador.buscarCuenta(numero).mostrar());
            } else {
                areaTexto.setText("Cuenta no encontrada");
            }
        });

        botonRetirarNormal.addActionListener(e -> {
            String numero = leerTexto(campoNumero, "Ingrese numero de cuenta");
            double valor = leerDecimal(campoValorRetiro, "Ingrese valor a retirar");

            if (controlador.buscarCuenta(numero) != null) {
                boolean resultado = controlador.buscarCuenta(numero).retirar(valor);

                if (resultado) {
                    areaTexto.setText("Retiro realizado\n" + controlador.buscarCuenta(numero).mostrar());
                } else {
                    areaTexto.setText("No fue posible realizar el retiro");
                }
            } else {
                areaTexto.setText("Cuenta no encontrada");
            }
        });

        botonRetirarConSobregiro.addActionListener(e -> {
            String numero = leerTexto(campoNumero, "Ingrese numero de cuenta");
            double valor = leerDecimal(campoValorRetiro, "Ingrese valor a retirar");

            if (controlador.buscarCuenta(numero) != null) {
                boolean resultado = controlador.retirarConSobregiro(numero, valor);

                if (resultado) {
                    areaTexto.setText("Retiro con sobregiro realizado\n" + controlador.buscarCuenta(numero).mostrar());
                } else {
                    areaTexto.setText("No fue posible realizar el retiro con sobregiro");
                }
            } else {
                areaTexto.setText("Cuenta no encontrada");
            }
        });
    }

    private String leerTexto(JTextField campo, String mensaje) {
        String texto = campo.getText().trim();

        while (texto.isEmpty()) {
            texto = JOptionPane.showInputDialog(this, mensaje);
            if (texto == null) {
                texto = "";
            }
            texto = texto.trim();
        }

        campo.setText(texto);
        return texto;
    }

    private boolean esNumeroDecimal(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }

        int i = 0;
        int puntos = 0;

        if (texto.charAt(0) == '-') {
            if (texto.length() == 1) {
                return false;
            }
            i = 1;
        }

        while (i < texto.length()) {
            char caracter = texto.charAt(i);

            if (caracter == '.') {
                puntos++;
                if (puntos > 1) {
                    return false;
                }
            } else {
                if (!Character.isDigit(caracter)) {
                    return false;
                }
            }

            i++;
        }

        return true;
    }

    private double leerDecimal(JTextField campo, String mensaje) {
        String texto = campo.getText().trim();

        while (!esNumeroDecimal(texto)) {
            texto = JOptionPane.showInputDialog(this, mensaje);
            if (texto == null) {
                texto = "";
            }
            texto = texto.trim();
        }

        campo.setText(texto);
        return Double.parseDouble(texto);
    }
}