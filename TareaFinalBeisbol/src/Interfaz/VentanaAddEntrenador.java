package Interfaz;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.Box;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Dimension;

public class VentanaAddEntrenador extends JPanel {
	
	private JTextField nombre;
	private JTextField id;
	private JTextField numero;
	private JTextField experiencia;
	
	public VentanaAddEntrenador() {
		setOpaque(false);
		setLayout(new BorderLayout(0, 0));
		
		Box raiz = Box.createVerticalBox();
		add(raiz, BorderLayout.CENTER);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblNombre);
		
		nombre = new JTextField();
		nombre.setMaximumSize(new Dimension(100, 20));
		nombre.setHorizontalAlignment(SwingConstants.CENTER);
		nombre.setColumns(10);
		raiz.add(nombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JLabel lblId = new JLabel("Id");
		lblId.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblId);
		
		id = new JTextField();
		id.setMaximumSize(new Dimension(100, 20));
		id.setHorizontalAlignment(SwingConstants.CENTER);
		id.setColumns(10);
		raiz.add(id);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		raiz.add(verticalGlue_2);
		
		JLabel lblNumero = new JLabel("Numero");
		lblNumero.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblNumero);
		
		numero = new JTextField();
		numero.setMaximumSize(new Dimension(100, 20));
		numero.setHorizontalAlignment(SwingConstants.CENTER);
		numero.setColumns(10);
		raiz.add(numero);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		JLabel lblAosDeExperiencia = new JLabel("A\u00F1os de Experiencia");
		lblAosDeExperiencia.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblAosDeExperiencia);
		
		experiencia = new JTextField();
		experiencia.setMaximumSize(new Dimension(100, 20));
		experiencia.setHorizontalAlignment(SwingConstants.CENTER);
		experiencia.setColumns(10);
		raiz.add(experiencia);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		raiz.add(verticalGlue_4);
	}

}
