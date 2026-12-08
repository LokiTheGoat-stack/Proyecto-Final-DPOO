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

import Logica.Partido;

public class TarjetaPartido extends JPanel {
	
	JLabel lblEquipo1 = new JLabel("Equipo 1");
	JLabel lblEquipo2 = new JLabel("Equipo 2");
	JLabel lblVs = new JLabel("VS");
	JLabel lblCarreras1 = new JLabel("Carreras 1");
	JLabel lblCarreras2 = new JLabel("Carreras 2");
	JLabel lblFecha = new JLabel("Fecha");
	JLabel lblFechapartido = new JLabel("fechaPartido");
	JLabel lblParticipantes = new JLabel("Participantes");
	JLabel lblParticipantespartido = new JLabel("participantesPartido");
	JLabel lblEstado = new JLabel("Estado");
	JLabel lblEstadopartido = new JLabel("estadoPartido");
	JButton btnTerminarPartido = new JButton("Terminar Partido");
	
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
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		raiz.add(verticalGlue_3);
		
		Box filaEquipos = Box.createHorizontalBox();
		raiz.add(filaEquipos);
		
		filaEquipos.add(lblEquipo1);
		
		Component rigidArea_1 = Box.createRigidArea(new Dimension(20, 20));
		filaEquipos.add(rigidArea_1);
		
		Component rigidArea_2 = Box.createRigidArea(new Dimension(20, 20));
		filaEquipos.add(rigidArea_2);
		
		filaEquipos.add(lblEquipo2);
		
		lblVs.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblVs);
		
		Box filaCarreras = Box.createHorizontalBox();
		raiz.add(filaCarreras);
		
		filaCarreras.add(lblCarreras1);
		
		Component rigidArea = Box.createRigidArea(new Dimension(50, 20));
		filaCarreras.add(rigidArea);
		
		filaCarreras.add(lblCarreras2);
		
		Component verticalStrut_1 = Box.createVerticalStrut(20);
		raiz.add(verticalStrut_1);
		
		lblFecha.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblFecha);
		
		Component verticalStrut = Box.createVerticalStrut(5);
		raiz.add(verticalStrut);
		
		lblFechapartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblFechapartido);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		lblParticipantes.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblParticipantes);
		
		Component verticalStrut_2 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_2);
		
		lblParticipantespartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblParticipantespartido);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		lblEstado.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblEstado);
		
		Component verticalStrut_3 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_3);
		
		lblEstadopartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblEstadopartido);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		raiz.add(verticalGlue_2);
		
		btnTerminarPartido.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnTerminarPartido);
	}

	public void refrescarTarjetaPartido(Partido partido){
		this.lblEquipo1.setText(partido.getEquipos().get(0).getNombre());
		this.lblEquipo2.setText(partido.getEquipos().get(1).getNombre());
		this.lblCarreras1.setText(partido.getCarreras().get(0) + " Carreras");
		this.lblCarreras2.setText(partido.getCarreras().get(1) + " Carreras");
		this.lblFechapartido.setText("" + partido.getFecha());
		this.lblParticipantespartido.setText("" + partido.getCantAudiencia());
		this.lblEstadopartido.setText(partido.getTerminado() ? "Terminado" : "No terminado");
	}
}
