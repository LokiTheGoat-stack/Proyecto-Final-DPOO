package Interfaz;

import javax.swing.JPanel;

import java.awt.BorderLayout;

import javax.swing.Box;
import javax.swing.JSplitPane;

import java.awt.Dimension;
import java.awt.Component;

import javax.swing.JLabel;
import javax.swing.border.TitledBorder;

import Logica.Jugador;
import Logica.Lanzador;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class InfoJugador extends JPanel {
	
	ElementoAgregadoListener listener;
	Jugador jugador;
	
	//Listas
	ListaEditable listaLesiones = new ListaEditable();
	ListaEditable listaErrores = new ListaEditable();
	
	// Etiquetas comunes
	JLabel lblPosicion = new JLabel("Posicion");
	JLabel lblPosicionjugador = new JLabel("posicionJugador");
	JLabel lblVecesAlBate = new JLabel("Veces al Bate");
	JLabel lblVecesbatejugador = new JLabel("vecesBateJugador");
	JLabel lblHits = new JLabel("Hits");
	JLabel lblHitsjugador = new JLabel("hitsJugador");
	JLabel lblHomeruns = new JLabel("Homeruns");
	JLabel lblHomerunsjugador = new JLabel("homerunsJugador");
	
	// Etiquetas especificas de Jugador
	JLabel lblEntradasLanzadas = new JLabel("Entradas Lanzadas");
	JLabel lblEntradaslanzadasjugador = new JLabel("entradasLanzadasJugador");
	JLabel lblCarrerasPermitidas = new JLabel("Carreras Permitidas");
	JLabel lblCarrerasPermitidasjugador = new JLabel("carrerasPermitidasJugador");
	JLabel lblPromedioCarrerasLimpias = new JLabel("Promedio de Carreras Limpias");
	JLabel lblPromedioCarreraslimpiasjugador = new JLabel("carrerasLimpiasJugador");
	
	public InfoJugador(ElementoAgregadoListener listenerIn) {
		this.listener = listenerIn;
		
		setOpaque(false);
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setOpaque(false);
		add(splitPane, BorderLayout.CENTER);
		
		Box horizontalBox = Box.createHorizontalBox();
		splitPane.setRightComponent(horizontalBox);
		
		JPanel panelListaEditable = new JPanel();
		panelListaEditable.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		horizontalBox.add(panelListaEditable);
		panelListaEditable.setLayout(new BorderLayout(0, 0));
		
		panelListaEditable.add(listaLesiones);
		listaLesiones.setTitulo(" Lesiones");
		
		JPanel panelListaErrores = new JPanel();
		horizontalBox.add(panelListaErrores);
		panelListaErrores.setLayout(new BorderLayout(0, 0));
		
		listaErrores.setBorder(new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		listaErrores.setTitulo(" Errores");
		panelListaErrores.add(listaErrores, BorderLayout.CENTER);
		
		Box verticalBox = Box.createVerticalBox();
		verticalBox.setBackground(new Color(255, 255, 255));
		verticalBox.setOpaque(true);
		splitPane.setLeftComponent(verticalBox);
		
		Component rigidArea = Box.createRigidArea(new Dimension(250, 0));
		verticalBox.add(rigidArea);
		
		Component verticalGlue = Box.createVerticalGlue();
		verticalBox.add(verticalGlue);
		
		lblPosicion.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblPosicion);
		
		Component verticalStrut = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut);
		
		lblPosicionjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblPosicionjugador);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_1);
		
		lblVecesAlBate.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblVecesAlBate);
		
		Component verticalStrut_1 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_1);
		
		lblVecesbatejugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblVecesbatejugador);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_2);
		
		lblHits.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblHits);
		
		Component verticalStrut_2 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_2);
		
		lblHitsjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblHitsjugador);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_3);
		
		lblHomeruns.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblHomeruns);
		
		Component verticalStrut_3 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_3);
		
		lblHomerunsjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblHomerunsjugador);
		
		Component verticalGlue_5 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_5);
		
		lblEntradasLanzadas.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEntradasLanzadas);
		
		Component verticalStrut_4 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_4);
		
		lblEntradaslanzadasjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEntradaslanzadasjugador);
		
		Component verticalGlue_6 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_6);
		
		lblCarrerasPermitidas.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCarrerasPermitidas);
		
		Component verticalStrut_5 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_5);
		
		lblCarrerasPermitidasjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCarrerasPermitidasjugador);
		
		Component verticalGlue_7 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_7);
		
		lblPromedioCarrerasLimpias.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblPromedioCarrerasLimpias);
		
		Component verticalStrut_6 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_6);
		
		lblPromedioCarreraslimpiasjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblPromedioCarreraslimpiasjugador);
		
		Component verticalGlue_8 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_8);
		
		// Configuracion de botones de listaLesiones y listaErrores
		listaLesiones.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				VentanaAddLesion ventanaAddLesion = new VentanaAddLesion(jugador, listener);
				ventanaAddLesion.setBounds(500, 200, 350, 200);
				ventanaAddLesion.show();
				
			}
		});
		
		listaLesiones.btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if (listaLesiones.lista.getSelectedIndex() != -1){
					jugador.removeLesion(listaLesiones.lista.getSelectedIndex());
					refrescarInfoJugador(jugador);
					listener.elementoAgregado();
				}
			}
		});
		
		listaErrores.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				VentanaAddError ventanaAddError = new VentanaAddError(jugador, listener);
				ventanaAddError.setBounds(500, 200, 350, 200);
				ventanaAddError.show();
				
			}
		});
		
		listaErrores.btnEliminar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				if (listaErrores.lista.getSelectedIndex() != -1){
					jugador.removeError(listaErrores.lista.getSelectedIndex());
					refrescarInfoJugador(jugador);
					listener.elementoAgregado();
				}
			}
		});
	}
	
	public void refrescarInfoJugador (Jugador jugador){
		this.jugador = jugador;
		
		this.lblPosicionjugador.setText(jugador.getPosicion());
		this.lblVecesbatejugador.setText("" + jugador.getVecesAlBate());
		this.lblHitsjugador.setText("" + jugador.getHits());
		this.lblHomerunsjugador.setText("" + jugador.getHomeRuns());
	
		if (jugador instanceof Lanzador){
			this.lblEntradaslanzadasjugador.setText("" + ((Lanzador) jugador).getEntradasLanzadas());
			this.lblCarrerasPermitidasjugador.setText("" + ((Lanzador) jugador).getCarrerasPermitidas());
			this.lblPromedioCarreraslimpiasjugador.setText("" + ((Lanzador) jugador).getPromedioCarrerasLimpias());
		}
		else{
			this.lblEntradasLanzadas.setText("");
			this.lblCarrerasPermitidas.setText("");
			this.lblPromedioCarrerasLimpias.setText("");
			
			this.lblEntradaslanzadasjugador.setText("");
			this.lblCarrerasPermitidasjugador.setText("");
			this.lblPromedioCarreraslimpiasjugador.setText("");
		}
		
		this.listaErrores.clear();
		for (String error : jugador.getErrores()){
			System.out.println(error);
			this.listaErrores.modelo.addElement(error);
		}
		
		this.listaLesiones.clear();
		for (String lesion : jugador.getLesiones()){
			System.out.println(lesion);
			this.listaLesiones.modelo.addElement(lesion);
		}
;	}

}
