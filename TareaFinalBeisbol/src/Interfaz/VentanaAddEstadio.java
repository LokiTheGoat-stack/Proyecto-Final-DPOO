package Interfaz;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.Box;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import java.awt.Color;

public class VentanaAddEstadio extends JFrame {
	
	private JTextField nombre;
	private JTextField provincia;
	private JTextField capacidad;
	
	public VentanaAddEstadio() {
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
		
		JLabel lblProvincia = new JLabel("Provincia");
		lblProvincia.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblProvincia);
		
		provincia = new JTextField();
		raiz.add(provincia);
		provincia.setMaximumSize(new Dimension(100, 20));
		provincia.setHorizontalAlignment(SwingConstants.CENTER);
		provincia.setColumns(10);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		JLabel lblCapacidad = new JLabel("Capacidad");
		lblCapacidad.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblCapacidad);
		
		capacidad = new JTextField();
		raiz.add(capacidad);
		capacidad.setMaximumSize(new Dimension(100, 20));
		capacidad.setHorizontalAlignment(SwingConstants.CENTER);
		capacidad.setColumns(10);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JButton btnAnadirEstadio = new JButton("A\u00F1adir Estadio");
		btnAnadirEstadio.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnAnadirEstadio);
	}

}
