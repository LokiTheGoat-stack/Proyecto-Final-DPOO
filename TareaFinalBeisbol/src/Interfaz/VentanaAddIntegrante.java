package Interfaz;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.Box;
import javax.swing.JButton;
import java.awt.Component;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.SwingConstants;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaAddIntegrante extends JFrame {
	
	final JPanel panelPrincipal = new JPanel();
	
	public VentanaAddIntegrante() {
		setTitle("A\u00F1adir Integrante");
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		
		JPanel panel_1 = new JPanel();
		getContentPane().add(panel_1, BorderLayout.SOUTH);
		
		JPanel panel_2 = new JPanel();
		getContentPane().add(panel_2, BorderLayout.WEST);
		
		JPanel panel_3 = new JPanel();
		getContentPane().add(panel_3, BorderLayout.EAST);
		
		panelPrincipal.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		panelPrincipal.setBackground(new Color(255, 255, 255));
		getContentPane().add(panelPrincipal, BorderLayout.CENTER);
		panelPrincipal.setLayout(new BorderLayout(0, 0));
		
		JButton btnAadirIntegrante = new JButton("A\u00F1adir Integrante");
		btnAadirIntegrante.setHorizontalTextPosition(SwingConstants.CENTER);
		panelPrincipal.add(btnAadirIntegrante, BorderLayout.SOUTH);
		
		JPanel panel_5 = new JPanel();
		panel_5.setOpaque(false);
		panelPrincipal.add(panel_5, BorderLayout.NORTH);
		panel_5.setLayout(new BorderLayout(0, 0));
		
		JButton btnAadirEntrenador = new JButton("A\u00F1adir Entrenador");
		panel_5.add(btnAadirEntrenador, BorderLayout.WEST);
		
		JButton btnAadirBateador = new JButton("A\u00F1adir Bateador");
		panel_5.add(btnAadirBateador, BorderLayout.CENTER);
		
		JButton btnAadirLanzador = new JButton("A\u00F1adir Lanzador");
		panel_5.add(btnAadirLanzador, BorderLayout.EAST);
		btnAadirLanzador.setAlignmentX(Component.RIGHT_ALIGNMENT);

		btnAadirEntrenador.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				//WIP
				VentanaAddEntrenador ventanaAddEntrenador_1 = new VentanaAddEntrenador();
				panelPrincipal.add(ventanaAddEntrenador_1, BorderLayout.CENTER);
			}
		});
	}

}
