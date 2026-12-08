package Interfaz;

import javax.swing.JPanel;
import javax.swing.Box;
import javax.swing.JLabel;

import Logica.Entrenador;

import java.awt.Component;
import java.awt.BorderLayout;

public class InfoEntrenador extends JPanel {
	
	JLabel lblAnnosExperiencia = new JLabel("annosExperiencia");
	
	public InfoEntrenador() {
		setOpaque(false);
		setLayout(new BorderLayout(0, 0));
		
		Box verticalBox = Box.createVerticalBox();
		add(verticalBox);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_1);
		
		JLabel lblAosDeExperiencia = new JLabel("A\u00F1os de Experiencia");
		lblAosDeExperiencia.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblAosDeExperiencia);
		
		Component verticalStrut = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut);
		
		lblAnnosExperiencia.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblAnnosExperiencia);
		
		Component verticalGlue = Box.createVerticalGlue();
		verticalBox.add(verticalGlue);
	}
	
	public void refrescarInfoEntrenador(Entrenador entrenador){
		this.lblAnnosExperiencia.setText("" + entrenador.getAniosExperiencia());
	}

}
