/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea4;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GUI extends JFrame implements ActionListener {

    public JButton botonIniciar, botonSalir;
    public JLabel etiqueta1, etiqueta2, etiqueta3, etiqueta4, etiqueta5;
    public boolean hayGanador = false;

    public GUI() {
        setLayout(null);
        getContentPane().setBackground(new Color(30, 33, 40));

        botonIniciar = new JButton("Empezar carrera");
        botonIniciar.setBounds(25, 520, 185, 32);
        botonIniciar.setBackground(new Color(58, 134, 255));
        botonIniciar.setForeground(Color.WHITE);
        botonIniciar.setFont(new Font("SansSerif", Font.BOLD, 13));
        botonIniciar.setFocusPainted(false);
        botonIniciar.addActionListener(this);
        add(botonIniciar);

        botonSalir = new JButton("Cerrar");
        botonSalir.setBounds(225, 520, 105, 32);
        botonSalir.setBackground(new Color(239, 71, 111));  
        botonSalir.setForeground(Color.WHITE);
        botonSalir.setFont(new Font("SansSerif", Font.BOLD, 13));
        botonSalir.setFocusPainted(false);
        botonSalir.addActionListener(this);
        add(botonSalir);

        JPanel barraSalida = new JPanel();
        barraSalida.setBackground(new Color(230, 232, 236));
        barraSalida.setBounds(135, 10, 5, 495);
        add(barraSalida);

        JPanel barraMeta = new JPanel();
        barraMeta.setBackground(new Color(0, 212, 170));
        barraMeta.setBounds(880, 10, 8, 495);
        add(barraMeta);

            ImageIcon sprite1 = new ImageIcon(getClass().getResource("/Imagenes/foto1.png"));
            ImageIcon sprite2 = new ImageIcon(getClass().getResource("/Imagenes/foto2.png"));
            ImageIcon sprite3 = new ImageIcon(getClass().getResource("/Imagenes/foto3.png"));
            ImageIcon sprite4 = new ImageIcon(getClass().getResource("/Imagenes/foto4.png"));
            ImageIcon sprite5 = new ImageIcon(getClass().getResource("/Imagenes/foto5.png"));

        etiqueta1 = new JLabel(new ImageIcon(sprite1.getImage().getScaledInstance(120, 80, Image.SCALE_DEFAULT)));
        etiqueta1.setBounds(10, 20, 120, 80);
        add(etiqueta1);

        etiqueta2 = new JLabel(new ImageIcon(sprite2.getImage().getScaledInstance(120, 80, Image.SCALE_DEFAULT)));
        etiqueta2.setBounds(10, 120, 120, 80);
        add(etiqueta2);

        etiqueta3 = new JLabel(new ImageIcon(sprite3.getImage().getScaledInstance(120, 80, Image.SCALE_DEFAULT)));
        etiqueta3.setBounds(10, 220, 120, 80);
        add(etiqueta3);

        etiqueta4 = new JLabel(new ImageIcon(sprite4.getImage().getScaledInstance(120, 80, Image.SCALE_DEFAULT)));
        etiqueta4.setBounds(10, 320, 120, 80);
        add(etiqueta4);

        etiqueta5 = new JLabel(new ImageIcon(sprite5.getImage().getScaledInstance(120, 80, Image.SCALE_DEFAULT)));
        etiqueta5.setBounds(10, 420, 120, 80);
        add(etiqueta5);

        // Las franjas van al final para que queden de fondo
        JPanel franja1 = new JPanel();
        franja1.setBackground(new Color(40, 44, 54));
        franja1.setBounds(10, 15, 965, 90);
        add(franja1);

        JPanel franja2 = new JPanel();
        franja2.setBackground(new Color(48, 53, 65));
        franja2.setBounds(10, 115, 965, 90);
        add(franja2);

        JPanel franja3 = new JPanel();
        franja3.setBackground(new Color(40, 44, 54));
        franja3.setBounds(10, 215, 965, 90);
        add(franja3);

        JPanel franja4 = new JPanel();
        franja4.setBackground(new Color(48, 53, 65));
        franja4.setBounds(10, 315, 965, 90);
        add(franja4);

        JPanel franja5 = new JPanel();
        franja5.setBackground(new Color(40, 44, 54));
        franja5.setBounds(10, 415, 965, 90);
        add(franja5);
    }

    public boolean registrarGanador(String corredor) {
        if (hayGanador == false) {
            hayGanador = true;
            return true;
        }
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == botonIniciar) {
            botonIniciar.setEnabled(false);
            hayGanador = false;

            etiqueta1.setLocation(10, 20);
            etiqueta2.setLocation(10, 120);
            etiqueta3.setLocation(10, 220);
            etiqueta4.setLocation(10, 320);
            etiqueta5.setLocation(10, 420);

            Tarea4 hilo1 = new Tarea4(etiqueta1, "PEPE", 880, this);
            Tarea4 hilo2 = new Tarea4(etiqueta2, "JUAN", 880, this);
            Tarea4 hilo3 = new Tarea4(etiqueta3, "Rayo McQueen", 880, this);
            Tarea4 hilo4 = new Tarea4(etiqueta4, "Flash", 880, this);
            Tarea4 hilo5 = new Tarea4(etiqueta5, "Francesco virgurini", 880, this);

            hilo1.start();
            hilo2.start();
            hilo3.start();
            hilo4.start();
            hilo5.start();
        } else if (evento.getSource() == botonSalir) {
            System.exit(0);
        }
    }

    public void panel() {
        this.setTitle("Carrera - Tarea 4");
        this.setBounds(0, 0, 1000, 600);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
    }
}