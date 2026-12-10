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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TarjetaPartido extends JPanel {
	
	JLabel lblEquipo1;
	JLabel lblEquipo2;
	JLabel lblVs;
	JLabel lblCarreras1;
	JLabel lblCarreras2;
	JLabel lblFecha;
	JLabel lblFechapartido;
	JLabel lblParticipantes;
	JLabel lblParticipantespartido;
	JLabel lblEstado;
	JLabel lblEstadopartido;
	JButton btnTerminarPartido;
	JLabel lblEstadioPartido;
	Partido partido;
	ElementoAgregadoListener listener;
	
	public TarjetaPartido(ElementoAgregadoListener listenerIn) {
		this.listener = listenerIn;
		
		setBackground(new Color(255, 255, 255));
		setLayout(new BorderLayout(0, 0));
		
		vaciarTarjetaPartido();
		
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
		
		JLabel lblEstadio = new JLabel("Estadio");
		lblEstadio.setAlignmentX(0.5f);
		raiz.add(lblEstadio);
		
		Component verticalStrut_4 = Box.createVerticalStrut(5);
		raiz.add(verticalStrut_4);
		
		lblEstadioPartido = new JLabel("");
		lblEstadioPartido.setAlignmentX(0.5f);
		raiz.add(lblEstadioPartido);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		raiz.add(verticalGlue_4);
		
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
		

		btnTerminarPartido.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				partido.setTerminado(true);
				refrescarTarjetaPartido(partido);
				listener.elementoAgregado();
			}
		});
	}

	public void refrescarTarjetaPartido(Partido partido){
		this.partido = partido;
		this.lblEquipo1.setText(partido.getEquipos().get(0).getNombre());
		this.lblEquipo2.setText(partido.getEquipos().get(1).getNombre());
		this.lblCarreras1.setText(partido.getCarreras().get(0) + " Carreras");
		this.lblCarreras2.setText(partido.getCarreras().get(1) + " Carreras");
		this.lblFechapartido.setText("" + partido.getFecha());
		this.lblEstadioPartido.setText(partido.getEstadio().getNombre());
		this.lblParticipantespartido.setText("" + partido.getCantAudiencia());
		this.lblEstadopartido.setText(partido.getTerminado() ? "Terminado" : "No terminado");
		if (partido.getTerminado()){
			btnTerminarPartido.setEnabled(false);;
		}
		else{
			btnTerminarPartido.setEnabled(true);
		}
	}
	
	public void vaciarTarjetaPartido(){
		lblEquipo1 = new JLabel("Equipo");
		lblEquipo2 = new JLabel("Equipo");
		lblVs = new JLabel("VS");
		lblCarreras1 = new JLabel("Carreras Equipo");
		lblCarreras2 = new JLabel("Carreras Equipo");
		lblFecha = new JLabel("Fecha");
		lblFechapartido = new JLabel("");
		lblParticipantes = new JLabel("Participantes");
		lblParticipantespartido = new JLabel("");
		lblEstado = new JLabel("Estado");
		lblEstadopartido = new JLabel("");
		btnTerminarPartido = new JButton("Terminar Partido");
	}
}
