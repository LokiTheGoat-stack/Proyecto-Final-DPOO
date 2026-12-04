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

public class VentanaAddPartido extends JFrame {
	
	private JTextField afitrion;
	private JTextField visitante;
	private JTextField audiencia;
	
	public VentanaAddPartido() {
		setTitle("A\u00F1adir Partido");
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
		
		JLabel lblEquipoAnfitrin = new JLabel("Equipo Anfitri\u00F3n:");
		lblEquipoAnfitrin.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblEquipoAnfitrin);
		
		afitrion = new JTextField();
		raiz.add(afitrion);
		afitrion.setMaximumSize(new Dimension(100, 20));
		afitrion.setHorizontalAlignment(SwingConstants.CENTER);
		afitrion.setColumns(10);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		raiz.add(verticalGlue_2);
		
		JLabel lblEquipovisitante = new JLabel("EquipoVisitante:");
		lblEquipovisitante.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblEquipovisitante);
		
		visitante = new JTextField();
		raiz.add(visitante);
		visitante.setMaximumSize(new Dimension(100, 20));
		visitante.setHorizontalAlignment(SwingConstants.CENTER);
		visitante.setColumns(10);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		JLabel lblCantidadDeEspectadores = new JLabel("Cantidad de espectadores :");
		lblCantidadDeEspectadores.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblCantidadDeEspectadores);
		
		audiencia = new JTextField();
		raiz.add(audiencia);
		audiencia.setMaximumSize(new Dimension(100, 20));
		audiencia.setHorizontalAlignment(SwingConstants.CENTER);
		audiencia.setColumns(10);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JButton btnAadirPartido = new JButton("A\u00F1adir Partido");
		btnAadirPartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnAadirPartido);
	}

}
