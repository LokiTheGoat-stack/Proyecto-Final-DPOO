package Interfaz;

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

public class PanelEquipo extends JPanel {
	public PanelEquipo() {
		setForeground(new Color(0, 204, 0));
		setFont(new Font("SansSerif", Font.BOLD, 11));
		setLayout(new BorderLayout(0, 0));
		
		JPanel rellenoIzq = new JPanel();
		rellenoIzq.setBackground(new Color(255, 255, 255));
		FlowLayout fl_rellenoIzq = (FlowLayout) rellenoIzq.getLayout();
		fl_rellenoIzq.setHgap(10);
		add(rellenoIzq, BorderLayout.WEST);
		
		JPanel rellenoSup =  new JPanel();
		rellenoSup.setBackground(new Color(255, 255, 255));
		FlowLayout fl_rellenoSup = (FlowLayout) rellenoSup.getLayout();
		fl_rellenoSup.setVgap(10);
		add(rellenoSup, BorderLayout.NORTH);
		
		JPanel rellenoInf = new JPanel();
		rellenoInf.setBackground(new Color(255, 255, 255));
		add(rellenoInf, BorderLayout.SOUTH);
		rellenoInf.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 10));
		
		JPanel rellenoDer = new JPanel();
		rellenoDer.setBackground(new Color(255, 255, 255));
		FlowLayout fl_rellenoDer = (FlowLayout) rellenoDer.getLayout();
		fl_rellenoDer.setHgap(10);
		add(rellenoDer, BorderLayout.EAST);
		
		Box raiz = Box.createVerticalBox();
		raiz.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		raiz.setOpaque(true);
		raiz.setBackground(new Color(255, 255, 255));
		add(raiz);
		
		Box filaTitulo = Box.createHorizontalBox();
		raiz.add(filaTitulo);
		
		JPanel panelTitulo = new JPanel();
		panelTitulo.setOpaque(false);
		panelTitulo.setBackground(new Color(51, 153, 204));
		panelTitulo.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		filaTitulo.add(panelTitulo);
		panelTitulo.setLayout(new MigLayout("", "[128.00px][142.00]", "[4.00px,grow,fill]"));
		
		JLabel lblPuntos = new JLabel("Puntos");
		lblPuntos.setFont(new Font("Segoe UI Black", Font.PLAIN, 11));
		panelTitulo.add(lblPuntos, "cell 0 0,alignx trailing,aligny center");
		
		JLabel lblNombreEquipo = new JLabel("Nombre Equipo");
		panelTitulo.add(lblNombreEquipo, "cell 1 0,alignx center,aligny center");
		lblNombreEquipo.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblNombreEquipo.setIconTextGap(40);
		lblNombreEquipo.setSize(new Dimension(80, 80));
		lblNombreEquipo.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JSplitPane splitPane = new JSplitPane();
		splitPane.setOpaque(false);
		splitPane.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(splitPane);
		
		Box verticalBox = Box.createVerticalBox();
		splitPane.setLeftComponent(verticalBox);
		
		Component verticalStrut = Box.createVerticalStrut(10);
		verticalBox.add(verticalStrut);
		
		JLabel lblProvincia = new JLabel("Provincia");
		verticalBox.add(lblProvincia);
		lblProvincia.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblProvincia.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Component verticalGlue = Box.createVerticalGlue();
		verticalBox.add(verticalGlue);
		
		JLabel lblMascota = new JLabel("Mascota");
		lblMascota.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblMascota.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblMascota);
		
		JLabel lblMascotanombre = new JLabel("mascotaNombre");
		lblMascotanombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblMascotanombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblMascotanombre);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_1);
		
		JLabel lblDirector = new JLabel("Director");
		lblDirector.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblDirector.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblDirector);
		
		JLabel lblDirectornombre = new JLabel("directorNombre");
		lblDirectornombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblDirectornombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox.add(lblDirectornombre);
		
		Component verticalGlue_2 = Box.createVerticalGlue();
		verticalBox.add(verticalGlue_2);
		
		JLabel lblCampeonatos = new JLabel("Campeonatos");
		lblCampeonatos.setFont(new Font("Segoe UI", Font.BOLD, 11));
		verticalBox.add(lblCampeonatos);
		lblCampeonatos.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		Box filaCampParticipados = Box.createHorizontalBox();
		verticalBox.add(filaCampParticipados);
		filaCampParticipados.setAlignmentY(Component.CENTER_ALIGNMENT);
		
		Component horizontalStrut = Box.createHorizontalStrut(35);
		filaCampParticipados.add(horizontalStrut);
		
		JLabel lblParticipados = new JLabel("Participados: ");
		lblParticipados.setAlignmentX(Component.CENTER_ALIGNMENT);
		filaCampParticipados.add(lblParticipados);
		
		JLabel label = new JLabel("10");
		label.setAlignmentX(Component.CENTER_ALIGNMENT);
		filaCampParticipados.add(label);
		
		Component horizontalStrut_1 = Box.createHorizontalStrut(35);
		filaCampParticipados.add(horizontalStrut_1);
		
		Box filaCampGanados = Box.createHorizontalBox();
		filaCampGanados.setAlignmentY(0.5f);
		verticalBox.add(filaCampGanados);
		
		JLabel label_3 = new JLabel("Ganados: ");
		label_3.setAlignmentX(0.5f);
		filaCampGanados.add(label_3);
		
		JLabel label_4 = new JLabel("20");
		label_4.setAlignmentX(0.5f);
		filaCampGanados.add(label_4);
		
		Component verticalStrut_2 = Box.createVerticalStrut(10);
		verticalBox.add(verticalStrut_2);
		
		Box verticalBox_1 = Box.createVerticalBox();
		splitPane.setRightComponent(verticalBox_1);
		
		Component verticalStrut_1 = Box.createVerticalStrut(10);
		verticalBox_1.add(verticalStrut_1);
		
		JLabel lblMejorJugador = new JLabel("Mejor Jugador");
		lblMejorJugador.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblMejorJugador.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox_1.add(lblMejorJugador);
		
		JLabel lblMejorjugadorNombre = new JLabel("mejorJugadorNombre");
		lblMejorjugadorNombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblMejorjugadorNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
		verticalBox_1.add(lblMejorjugadorNombre);
		
		Component verticalGlue_3 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_3);
		
		JLabel lblPeorJugador = new JLabel("Peor Jugador");
		lblPeorJugador.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblPeorJugador.setAlignmentX(0.5f);
		verticalBox_1.add(lblPeorJugador);
		
		JLabel lblPeorjugadorNombre = new JLabel("peorJugadorNombre");
		lblPeorjugadorNombre.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblPeorjugadorNombre.setAlignmentX(0.5f);
		verticalBox_1.add(lblPeorjugadorNombre);
		
		Component verticalGlue_4 = Box.createVerticalGlue();
		verticalBox_1.add(verticalGlue_4);
		
		JLabel lblJugadoresLesionados = new JLabel("Jugadores Lesionados");
		lblJugadoresLesionados.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblJugadoresLesionados.setAlignmentX(0.5f);
		verticalBox_1.add(lblJugadoresLesionados);
		
		JLabel lblJugadoreslesionadoslista = new JLabel("jugadoresLesionadosLista");
		lblJugadoreslesionadoslista.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		lblJugadoreslesionadoslista.setAlignmentX(0.5f);
		verticalBox_1.add(lblJugadoreslesionadoslista);
		
		Component verticalStrut_3 = Box.createVerticalStrut(10);
		verticalBox_1.add(verticalStrut_3);
	}
}
