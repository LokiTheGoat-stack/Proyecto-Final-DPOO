package Interfaz;

import javax.swing.DefaultListModel;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;

import javax.swing.Box;

import java.awt.Insets;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Point;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.border.LineBorder;

import java.awt.Color;

import javax.swing.border.MatteBorder;
import javax.swing.border.BevelBorder;

import java.awt.FlowLayout;

import javax.swing.border.SoftBevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.CompoundBorder;

import java.awt.ComponentOrientation;
import java.awt.Rectangle;
import java.awt.Panel;
import java.awt.Button;

import javax.swing.JButton;
import javax.swing.BoxLayout;

import java.awt.GridLayout;

import net.miginfocom.swing.MigLayout;

import javax.swing.JSplitPane;
import javax.swing.JTextPane;

import Logica.Equipo;
import Logica.Jugador;
import Logica.Pelotero;

import javax.swing.JList;

public class TarjetaEquipo extends JPanel {
	
	JLabel lblPuntos = new JLabel("Puntos");
	JLabel lblNombreEquipo = new JLabel("Nombre Equipo");
	JLabel lblProvincia = new JLabel("Provincia");
	JLabel lblMascota = new JLabel("Mascota");
	JLabel lblMascotanombre = new JLabel("mascotaNombre");
	JLabel lblDirector = new JLabel("Director");
	JLabel lblDirectornombre = new JLabel("directorNombre");
	JLabel lblCampeonatos = new JLabel("Campeonatos");
	JLabel lblParticipados = new JLabel("Participados: ");
	JLabel lblParticipadosCant = new JLabel("10");
	JLabel lblGanados = new JLabel("Ganados: ");
	JLabel lblGanadosCant = new JLabel("20");
	JLabel lblMejorJugador = new JLabel("Mejor Jugador");
	JLabel lblMejorjugadorNombre = new JLabel("mejorJugadorNombre");
	JLabel lblPeorJugador = new JLabel("Peor Jugador");
	JLabel lblPeorjugadorNombre = new JLabel("peorJugadorNombre");
	JLabel lblJugadoresLesionados = new JLabel("Jugadores Lesionados");
	private JList<String> listaLesionados;
	private DefaultListModel<String> modeloLesionados;
	
	private Equipo equipo;
	public TarjetaEquipo(Equipo equipo) {
		
		this.equipo = equipo;
		modeloLesionados = new DefaultListModel<>();
		listaLesionados = new JList<String>(modeloLesionados);
		
		setForeground(new Color(0, 204, 0));
		setFont(new Font("SansSerif", Font.BOLD, 11));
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
		raiz.setOpaque(true);
		raiz.setBackground(new Color(255, 255, 255));
		add(raiz);
		
		Component verticalStrut_4 = Box.createVerticalStrut(10);
		raiz.add(verticalStrut_4);
		
		Box filaTitulo = Box.createHorizontalBox();
		raiz.add(filaTitulo);
		
		filaTitulo.add(lblPuntos);
		lblPuntos.setFont(new Font("Segoe UI Black", Font.PLAIN, 11));
		
		Component horizontalStrut_2 = Box.createHorizontalStrut(20);
		filaTitulo.add(horizontalStrut_2);
		
		filaTitulo.add(lblNombreEquipo);
		lblNombreEquipo.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblNombreEquipo.setIconTextGap(40);
		lblNombreEquipo.setSize(new Dimension(80, 80));
		lblNombreEquipo.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalStrut_5 = Box.createVerticalStrut(10);
		raiz.add(verticalStrut_5);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setOpaque(false);
		splitPane.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(splitPane);
		
		Box verticalBox = Box.createVerticalBox();
		splitPane.setLeftComponent(verticalBox);
		
		Component verticalGlue_7 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_7);
		
		verticalBox.add(lblProvincia);
		lblProvincia.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblProvincia.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalGlue = Box.createVerticalGlue();
		verticalBox.add(verticalGlue);
		
		lblMascota.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblMascota.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblMascota);
		
		lblMascotanombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblMascotanombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblMascotanombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_1);
		
		lblDirector.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblDirector.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblDirector);
		
		lblDirectornombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblDirectornombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblDirectornombre);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_2);
		
		lblCampeonatos.setFont(new Font("Segoe UI", Font.BOLD, 11));
		verticalBox.add(lblCampeonatos);
		lblCampeonatos.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Box filaCampParticipados = Box.createHorizontalBox();
		verticalBox.add(filaCampParticipados);
		filaCampParticipados.setAlignmentY(Component.CENTER_ALIGNMENT);
		
		Component horizontalStrut = Box.createHorizontalStrut(35);
		filaCampParticipados.add(horizontalStrut);
		
		lblParticipados.setAlignmentX(Component.CENTER_ALIGNMENT);
		filaCampParticipados.add(lblParticipados);
		
		lblParticipadosCant.setAlignmentX(Component.CENTER_ALIGNMENT);
		filaCampParticipados.add(lblParticipadosCant);
		
		Component horizontalStrut_1 = Box.createHorizontalStrut(35);
		filaCampParticipados.add(horizontalStrut_1);
		
		Box filaCampGanados = Box.createHorizontalBox();
		filaCampGanados.setAlignmentY(0.5f);
		verticalBox.add(filaCampGanados);
		
		lblGanados.setAlignmentX(0.5f);
		filaCampGanados.add(lblGanados);
		
		lblGanadosCant.setAlignmentX(0.5f);
		filaCampGanados.add(lblGanadosCant);
		
		Component verticalGlue_8 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_8);
		
		Box verticalBox_1 = Box.createVerticalBox();
		splitPane.setRightComponent(verticalBox_1);
		
		Component verticalGlue_6 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_6);
		
		lblMejorJugador.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblMejorJugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox_1.add(lblMejorJugador);
		
		lblMejorjugadorNombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblMejorjugadorNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox_1.add(lblMejorjugadorNombre);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_3);
		
		lblPeorJugador.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblPeorJugador.setAlignmentX(0.5f);
		verticalBox_1.add(lblPeorJugador);
		
		lblPeorjugadorNombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblPeorjugadorNombre.setAlignmentX(0.5f);
		verticalBox_1.add(lblPeorjugadorNombre);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_4);
		
		lblJugadoresLesionados.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblJugadoresLesionados.setAlignmentX(0.5f);
		verticalBox_1.add(lblJugadoresLesionados);
		
		verticalBox_1.add(listaLesionados);
		
		Component verticalGlue_5 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_5);
		
		refrescarTarjetaEquipo();
	}
	
	public void refrescarListaLesionados(){
		modeloLesionados.clear();
		for (Pelotero integrante : equipo.getIntegrantes()){
			if (integrante instanceof Jugador){
				if (((Jugador) integrante).getLesiones().size() > 0){
					modeloLesionados.addElement(integrante.getNombre());
				}
			}
		}
	}
	
	public void refrescarTarjetaEquipo(){
		lblNombreEquipo.setText(equipo.getNombre());
		lblProvincia.setText(equipo.getProvincia());
		lblMascotanombre.setText(equipo.getMascota());
		lblDirectornombre.setText(equipo.getDirector());
		this.lblGanadosCant.setText("" + equipo.getCampeonatosGanados());
		this.lblParticipadosCant.setText("" + equipo.getCampeonatosParticipados());
		this.lblPuntos.setText("Puntos: " + equipo.getPuntos());
		lblMejorjugadorNombre.setText(equipo.getMejorJugador().getNombre());
		lblPeorjugadorNombre.setText(equipo.getJugadorMasErrores().getNombre());
		refrescarListaLesionados();
	}
}
