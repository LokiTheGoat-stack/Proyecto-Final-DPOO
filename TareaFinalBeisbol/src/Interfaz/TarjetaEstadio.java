package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.border.LineBorder;
import javax.swing.Box;

import java.awt.Component;

import javax.swing.JLabel;

import Logica.Estadio;

public class TarjetaEstadio extends JPanel {
	
	JLabel lblEstadio = new JLabel("Estadio");
	JLabel lblEstadionombre = new JLabel("EstadioNombre");
	JLabel lblProvincia = new JLabel("Provincia");
	JLabel lblProvincianombre = new JLabel("ProvinciaNombre");
	JLabel lblCapacidad = new JLabel("Capacidad");
	JLabel lblCapacidadcant = new JLabel("CapacidadCant");
	
	public TarjetaEstadio() {
		
		vaciarTarjetaEstadio();
		
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		add(panel, BorderLayout.NORTH);
		JPanel panel_1 = new JPanel();
		add(panel_1, BorderLayout.WEST);
		JPanel panel_2 = new JPanel();
		add(panel_2, BorderLayout.SOUTH);
		JPanel panel_3 = new JPanel();
		add(panel_3, BorderLayout.EAST);
		
		Box verticalBox = Box.createVerticalBox();
		verticalBox.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		add(verticalBox, BorderLayout.CENTER);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_3);
		
		lblEstadio.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEstadio);
		
		Component verticalStrut_1 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_1);
		
		lblEstadionombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEstadionombre);
		
		Component verticalGlue = Box.createVerticalGlue();
		verticalBox.add(verticalGlue);
		
		lblProvincia.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblProvincia);
		
		Component verticalStrut_4 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_4);
		
		lblProvincianombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblProvincianombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_1);
		
		lblCapacidad.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCapacidad);
		
		Component verticalStrut_3 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_3);
		
		lblCapacidadcant.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCapacidadcant);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_2);
	}

	public void refrescarTarjetaEstadio(Estadio estadio){
		this.lblEstadionombre.setText(estadio.getNombre());
		this.lblProvincianombre.setText(estadio.getProvincia());
		this.lblCapacidadcant.setText("" + estadio.getCapacidad());
	}
	
	public void vaciarTarjetaEstadio(){
		this.lblEstadionombre.setText("");
		this.lblProvincianombre.setText("");
		this.lblCapacidadcant.setText("");
	}
}
