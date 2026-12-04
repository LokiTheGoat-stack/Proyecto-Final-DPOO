package Interfaz;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.Box;
import javax.swing.JSplitPane;
import java.awt.Dimension;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.border.TitledBorder;
import java.awt.Color;

public class InfoJugador extends JPanel {
	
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
	JLabel lblEntradasPermitidas = new JLabel("Entradas Permitidas");
	JLabel lblEntradaspermitidasjugador = new JLabel("entradasPermitidasJugador");
	JLabel lblCarrerasLimpias = new JLabel("Carreras Limpias");
	JLabel lblCarreraslimpiasjugador = new JLabel("carrerasLimpiasJugador");
	
	public InfoJugador() {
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
		
		Component rigidArea = Box.createRigidArea(new Dimension(150, 0));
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
		
		lblEntradasPermitidas.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEntradasPermitidas);
		
		Component verticalStrut_5 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_5);
		
		lblEntradaspermitidasjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblEntradaspermitidasjugador);
		
		Component verticalGlue_7 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_7);
		
		lblCarrerasLimpias.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCarrerasLimpias);
		
		Component verticalStrut_6 = Box.createVerticalStrut(5);
		verticalBox.add(verticalStrut_6);
		
		lblCarreraslimpiasjugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblCarreraslimpiasjugador);
		
		Component verticalGlue_8 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_8);
	}

}
