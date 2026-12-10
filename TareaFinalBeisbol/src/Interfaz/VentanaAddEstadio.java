package Interfaz;

import javax.swing.JFrame;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.Box;

import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.border.LineBorder;

import java.awt.Color;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

import Logica.Controladora;
import Logica.Estadio;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaAddEstadio extends JFrame {
	
	private JTextField nombre;
	private JTextField capacidad;
	ElementoAgregadoListener listener;
	JComboBox<String> provincia;
	DefaultComboBoxModel<String> modelo;
	
	public VentanaAddEstadio(ElementoAgregadoListener listener) {
		this.listener = listener;
		
		setTitle("A\u00F1adir Estadio");
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		JPanel panel_1 = new JPanel();
		getContentPane().add(panel_1, BorderLayout.WEST);
		JPanel panel_2 = new JPanel();
		getContentPane().add(panel_2, BorderLayout.SOUTH);
		JPanel panel_3 = new JPanel();
		getContentPane().add(panel_3, BorderLayout.EAST);
		
		Box raiz = Box.createVerticalBox();
		raiz.setOpaque(true);
		raiz.setBackground(new Color(255, 255, 255));
		raiz.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		getContentPane().add(raiz, BorderLayout.CENTER);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		JLabel lblNombreDelEstadio = new JLabel("Nombre del Estadio");
		lblNombreDelEstadio.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblNombreDelEstadio);
		
		nombre = new JTextField();
		raiz.add(nombre);
		nombre.setMaximumSize(new Dimension(100, 20));
		nombre.setHorizontalAlignment(SwingConstants.CENTER);
		nombre.setColumns(10);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		raiz.add(verticalGlue_2);
		
		JLabel lblCapacidad = new JLabel("Capacidad");
		lblCapacidad.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblCapacidad);
		
		capacidad = new JTextField();
		raiz.add(capacidad);
		capacidad.setMaximumSize(new Dimension(100, 20));
		capacidad.setHorizontalAlignment(SwingConstants.CENTER);
		capacidad.setColumns(10);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		JLabel lblProvincia = new JLabel("Provincia");
		lblProvincia.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblProvincia);
		
		provincia = new JComboBox<String>();
		modelo = new DefaultComboBoxModel<String>(new String[] {"La Habana", "Matanzas", "Pinar del R\u00EDo", "Mayabeque", "Holgu\u00EDn", "Santiago de Cuba", "Artemisa", "Isla de la Juventud", "Guant\u00E1namo", "Granma", "Las Tunas", "Ciego de \u00C1vila", "Villa Clara", "Camaguey", "Sancti Esp\u00EDritus", "Cienfuegos"});
		provincia.setModel(modelo);
		provincia.setMaximumSize(new Dimension(100, 20));
		raiz.add(provincia);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JButton btnAnadirEstadio = new JButton("A\u00F1adir Estadio");
		btnAnadirEstadio.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if (provincia.getSelectedIndex() != -1){
					addEstadio();
				}
			}
		});
		btnAnadirEstadio.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnAnadirEstadio);
	}
	
	public void addEstadio(){
		try {
		Estadio nuevo = new Estadio(this.nombre.getText(),
									Integer.parseInt(this.capacidad.getText()),
									this.provincia.getSelectedItem().toString()
									);
		Controladora.serie.addEstadio(nuevo);
		listener.elementoAgregado();
		this.dispose();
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
				VentanaAddEstadio.this,
				error,
				"Datos Invalidos",
				JOptionPane.ERROR_MESSAGE);
	}

}
