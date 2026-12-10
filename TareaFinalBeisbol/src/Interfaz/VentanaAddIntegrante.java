package Interfaz;

import javax.swing.JFrame;

import java.awt.BorderLayout;

import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.Box;
import javax.swing.JButton;

import java.awt.Component;

import javax.swing.border.LineBorder;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.SwingConstants;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JLabel;

import Logica.Controladora;
import Logica.Entrenador;
import Logica.Equipo;
import Logica.Pelotero;

public class VentanaAddIntegrante extends JFrame {
	
	final JPanel panelPrincipal;
	JButton btnAadirIntegrante;
	private CreadorDePeloteros formulario = null;
	private ElementoAgregadoListener listener;
	Equipo equipo;
	
	public VentanaAddIntegrante(Equipo equipo, ElementoAgregadoListener listener) {
		this.equipo = equipo;
		this.listener = listener;
		
		setTitle("A\u00F1adir Integrante");
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		panelPrincipal = new JPanel();
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		
		JPanel panel_1 = new JPanel();
		getContentPane().add(panel_1, BorderLayout.SOUTH);
		
		JPanel panel_2 = new JPanel();
		getContentPane().add(panel_2, BorderLayout.WEST);
		
		JPanel panel_3 = new JPanel();
		getContentPane().add(panel_3, BorderLayout.EAST);
		
		panelPrincipal.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		panelPrincipal.setBackground(new Color(255, 255, 255));
		getContentPane().add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(new BorderLayout(0, 0));
		
		btnAadirIntegrante = new JButton("A\u00F1adir Integrante");

		btnAadirIntegrante.setHorizontalTextPosition(SwingConstants.CENTER);
		panelPrincipal.add(btnAadirIntegrante, BorderLayout.SOUTH);
		
		JPanel panel_5 = new JPanel();
		panel_5.setOpaque(false);
		panelPrincipal.add(panel_5, BorderLayout.NORTH);
		panel_5.setLayout(new BorderLayout(0, 0));
		

		JButton btnAadirEntrenador = new JButton("A\u00F1adir Entrenador");
		panel_5.add(btnAadirEntrenador, BorderLayout.WEST);
		
		JButton btnAadirBateador = new JButton("A\u00F1adir Bateador");
		panel_5.add(btnAadirBateador, BorderLayout.CENTER);
		
		JButton btnAadirLanzador = new JButton("A\u00F1adir Lanzador");
		panel_5.add(btnAadirLanzador, BorderLayout.EAST);
		btnAadirLanzador.setAlignmentX(Component.RIGHT_ALIGNMENT);
		
		VentanaAddEntrenador ventanaAddEntrenador = new VentanaAddEntrenador();
		panelPrincipal.add(ventanaAddEntrenador, BorderLayout.CENTER);
		formulario = ventanaAddEntrenador;
		btnAadirIntegrante.setText("Añadir Entrenador");
		
		btnAadirIntegrante.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				crearPelotero();
			}
		});
		
		btnAadirEntrenador.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				vaciarFormulario();
				
				VentanaAddEntrenador ventanaAddEntrenador = new VentanaAddEntrenador();
				panelPrincipal.add(ventanaAddEntrenador, BorderLayout.CENTER);
				formulario = ventanaAddEntrenador;
				btnAadirIntegrante.setText("Añadir Entrenador");
				
				panelPrincipal.revalidate();
				panelPrincipal.repaint();
			}
		});
		
		btnAadirLanzador.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				vaciarFormulario();
				
				VentanaAddLanzador ventanaAddLanzador = new VentanaAddLanzador();
				panelPrincipal.add(ventanaAddLanzador, BorderLayout.CENTER);
				formulario = ventanaAddLanzador;
				btnAadirIntegrante.setText("Añadir Lanzador");
				
				panelPrincipal.revalidate();
				panelPrincipal.repaint();
			}
		});
		
		btnAadirBateador.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				vaciarFormulario();
				
				VentanaAddBateador ventanaAddBateador = new VentanaAddBateador();
				panelPrincipal.add(ventanaAddBateador, BorderLayout.CENTER);
				formulario = ventanaAddBateador;
				btnAadirIntegrante.setText("Añadir Bateador");
				
				panelPrincipal.revalidate();
				panelPrincipal.repaint();
			}
		});
	}
	
	public void addPelotero(Pelotero pelotero){
		equipo.addPelotero(pelotero);
		for (Pelotero integrante : equipo.getPeloteros()){
			System.out.println(integrante.getNombre() + " esta en el equipo");
		}
		this.listener.elementoAgregado();
	}
	
	public void crearPelotero(){
		try{
			Pelotero nuevo = formulario.crearPelotero();
			addPelotero(nuevo);
			dispose();
		}
		catch (IllegalArgumentException error){
			mostrarError(error.getMessage());
		}
		catch (Exception errorDesconocido){
			mostrarError("Excepcion desconocida: " + errorDesconocido);
		}
	}
	
	public void mostrarError(String error){
		JOptionPane.showMessageDialog(
				VentanaAddIntegrante.this,
				error,
				"Datos Invalidos",
				JOptionPane.ERROR_MESSAGE);
	}
	
	public void vaciarFormulario(){
		if (formulario != null){
			panelPrincipal.remove((JComponent)formulario);
		}
	}
}
