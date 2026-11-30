package Interfaz;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.Box;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import java.awt.Dimension;
import javax.swing.JButton;

public class TarjetaPartido extends JPanel {
	public TarjetaPartido() {
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		JPanel panelSup = new JPanel();
		add(panelSup, BorderLayout.NORTH);
		
		JPanel panelInf = new JPanel();
		add(panelInf, BorderLayout.SOUTH);
		
		JPanel panelIzq = new JPanel();
		add(panelIzq, BorderLayout.WEST);
		
		JPanel panelDer = new JPanel();
		add(panelDer, BorderLayout.EAST);
		
		Box raiz = Box.createVerticalBox();
		raiz.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		add(raiz, BorderLayout.CENTER);
		
		Component verticalStrut = Box.createVerticalStrut(20);
		raiz.add(verticalStrut);
		
		Box filaEquipos = Box.createHorizontalBox();
		raiz.add(filaEquipos);
		
		JLabel lblEquipo1 = new JLabel("Equipo 1");
		filaEquipos.add(lblEquipo1);
		
		Component rigidArea_1 = Box.createRigidArea(new Dimension(20, 20));
		filaEquipos.add(rigidArea_1);
		
		Component rigidArea_2 = Box.createRigidArea(new Dimension(20, 20));
		filaEquipos.add(rigidArea_2);
		
		JLabel lblEquipo2 = new JLabel("Equipo 2");
		filaEquipos.add(lblEquipo2);
		
		JLabel lblVs = new JLabel("VS");
		lblVs.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblVs);
		
		Box filaCarreras = Box.createHorizontalBox();
		raiz.add(filaCarreras);
		
		JLabel lblCarreras1 = new JLabel("Carreras 1");
		filaCarreras.add(lblCarreras1);
		
		Component rigidArea = Box.createRigidArea(new Dimension(50, 20));
		filaCarreras.add(rigidArea);
		
		JLabel lblCarreras2 = new JLabel("Carreras 2");
		filaCarreras.add(lblCarreras2);
		
		Component verticalStrut_1 = Box.createVerticalStrut(20);
		raiz.add(verticalStrut_1);
		
		JLabel lblFecha = new JLabel("Fecha");
		lblFecha.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblFecha);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JLabel lblParticipantes = new JLabel("Participantes");
		lblParticipantes.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblParticipantes);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		JLabel lblEstado = new JLabel("Estado");
		lblEstado.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblEstado);
		
		Component verticalStrut_3 = Box.createVerticalStrut(20);
		raiz.add(verticalStrut_3);
		
		JButton btnTerminarPartido = new JButton("Terminar Partido");
		btnTerminarPartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnTerminarPartido);
	}

}
