package Interfaz;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JSplitPane;
import javax.swing.JLayeredPane;
import java.awt.CardLayout;
import java.awt.BorderLayout;
import javax.swing.JList;
import java.awt.Dimension;
import java.awt.Component;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.JLabel;

public class TabEquipos extends JPanel {
	public TabEquipos() {
		setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
		tabs.setBorder(null);
		add(tabs);
		
		PanelEquipo equipoPrueba = new PanelEquipo();
		tabs.addTab("Equipo Prueba", null, equipoPrueba, null);
	;
	}
}
