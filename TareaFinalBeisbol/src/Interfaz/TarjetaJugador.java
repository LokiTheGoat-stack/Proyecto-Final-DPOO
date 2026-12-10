package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.Box;

import java.awt.Color;

import javax.swing.border.LineBorder;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

import java.awt.Dimension;

import javax.swing.border.MatteBorder;

import Logica.Bateador;
import Logica.Entrenador;
import Logica.Jugador;
import Logica.Pelotero;

public class TarjetaJugador extends JPanel implements ElementoAgregadoListener {
	
	Pelotero pelotero;
	
	JLabel lblNumero = new JLabel("Numero");
	JLabel lblPeloteroNumero = new JLabel("peloteroNumero");
	JLabel lblNombrePelotero = new JLabel("Nombre Pelotero");
	JLabel lblNumeroId = new JLabel("Id");
	JLabel lblPeloteroId = new JLabel("peloteroId");
	JLabel lblRol = new JLabel("Rol");
	JLabel lblRoljugador = new JLabel("rolJugador");
	
	JPanel infoPelotero;
	
	ElementoAgregadoListener listener;
	
	public TarjetaJugador(ElementoAgregadoListener listener) {
		this.listener = listener;
		
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		add(panel, BorderLayout.NORTH);
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.SOUTH);
		JPanel panel_2 = new JPanel();
		add(panel_2, BorderLayout.WEST);
		JPanel panel_3 = new JPanel();
		add(panel_3, BorderLayout.EAST);
		
		Box raiz = Box.createVerticalBox();
		raiz.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		raiz.setOpaque(true);
		raiz.setBackground(new Color(255, 255, 255));
		add(raiz, BorderLayout.CENTER);
		
		Box cabecera = Box.createVerticalBox();
		cabecera.setBorder(new MatteBorder(0, 0, 1, 0, (Color) new Color(51, 153, 204)));
		raiz.add(cabecera);
		
		Component verticalStrut = Box.createVerticalStrut(5);
		cabecera.add(verticalStrut);
		
		Box textoCabecera = Box.createHorizontalBox();
		cabecera.add(textoCabecera);
		
		Box columnaNumero = Box.createVerticalBox();
		columnaNumero.setMinimumSize(new Dimension(100, 50));
		columnaNumero.setMaximumSize(new Dimension(100, 50));
		textoCabecera.add(columnaNumero);
		
		lblNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaNumero.add(lblNumero);
		
		Component verticalStrut_1 = Box.createVerticalStrut(5);
		columnaNumero.add(verticalStrut_1);
		
		lblPeloteroNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaNumero.add(lblPeloteroNumero);
		
		Component horizontalStrut = Box.createHorizontalStrut(40);
		textoCabecera.add(horizontalStrut);
		
		Box columnaNombre = Box.createVerticalBox();
		textoCabecera.add(columnaNombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		columnaNombre.add(verticalGlue_1);
		columnaNombre.add(lblNombrePelotero);
		
		lblNombrePelotero.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalGlue = Box.createVerticalGlue();
		columnaNombre.add(verticalGlue);
		
		Component horizontalStrut_1 = Box.createHorizontalStrut(40);
		textoCabecera.add(horizontalStrut_1);
		
		Box columnaId = Box.createVerticalBox();
		columnaId.setMinimumSize(new Dimension(100, 50));
		columnaId.setMaximumSize(new Dimension(100, 50));
		textoCabecera.add(columnaId);
		
		lblNumeroId.setAlignmentX(Component.CENTER_ALIGNMENT);
		columnaId.add(lblNumeroId);
		
		Component verticalStrut_2 = Box.createVerticalStrut(5);
		columnaId.add(verticalStrut_2);
		columnaId.add(lblPeloteroId);
		
		lblPeloteroId.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_3 = Box.createVerticalStrut(5);
		cabecera.add(verticalStrut_3);
		
		Component verticalStrut_5 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_5);
		
		lblRol.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblRol);
		
		Component verticalStrut_4 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_4);
		
		lblRoljugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblRoljugador);
		
		Component verticalStrut_6 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_6);
		
		infoPelotero = new JPanel();
		infoPelotero.setOpaque(false);
		raiz.add(infoPelotero);
		infoPelotero.setLayout(new BorderLayout(0, 0));
		
	}
	
	public void refrescarTarjeta(Pelotero pelotero){
		this.pelotero = pelotero;
		infoPelotero.removeAll();
		
		this.lblPeloteroNumero.setText("" + pelotero.getNumero());
		this.lblNombrePelotero.setText(pelotero.getNombre());
		this.lblPeloteroId.setText(pelotero.getId());
		
		if (pelotero instanceof Entrenador){
			System.out.println("Mostrando info Entrenador");
			InfoEntrenador infoEntrenador = new InfoEntrenador();
			infoEntrenador.refrescarInfoEntrenador((Entrenador)pelotero);
			infoPelotero.add(infoEntrenador, BorderLayout.CENTER);
			this.lblRoljugador.setText("Entrenador");
		} else {
			System.out.println("Mostrando info Jugador");
			InfoJugador infoJugador = new InfoJugador(TarjetaJugador.this);
			infoJugador.refrescarInfoJugador((Jugador) pelotero);
			infoPelotero.add(infoJugador, BorderLayout.CENTER);
			if (pelotero instanceof Bateador){
				this.lblRoljugador.setText("Bateador");
			}
			else{
				this.lblRoljugador.setText("Lanzador");
			}
		}
	}

	@Override
	public void elementoAgregado() {
		this.refrescarTarjeta(pelotero);
		listener.elementoAgregado();
	}

}
