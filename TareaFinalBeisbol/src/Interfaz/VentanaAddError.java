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

import Logica.Jugador;
import Logica.Pelotero;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaAddError extends JFrame {
	private JTextField error;
	private Jugador jugador;
	private ElementoAgregadoListener listener;
	
	public VentanaAddError(Jugador jugador, ElementoAgregadoListener listener) {
		this.listener = listener;
		
		this.jugador = jugador;
		
		setTitle("A\u00F1adir Error");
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
		
		JLabel lblError = new JLabel("Error");
		lblError.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblError);
		
		error = new JTextField();
		raiz.add(error);
		error.setMaximumSize(new Dimension(100, 20));
		error.setHorizontalAlignment(SwingConstants.CENTER);
		error.setColumns(10);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JButton btnAnadirError = new JButton("A\u00F1adir Error");
		btnAnadirError.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				addError();
			}
		});
		btnAnadirError.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnAnadirError);
	}
	
	public void addError(){
		try{
			this.jugador.addError(this.error.getText());
			this.listener.elementoAgregado();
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
				VentanaAddError.this,
				error,
				"Datos Invalidos",
				JOptionPane.ERROR_MESSAGE);
	}
}
