package Interfaz;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JSplitPane;
import javax.swing.JLayeredPane;
import java.awt.CardLayout;
import java.awt.BorderLayout;

public class TabEquipo extends JPanel {
	public TabEquipo() {
		setLayout(new BorderLayout(0, 0));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		add(tabbedPane);
		
		JSplitPane splitPane = new JSplitPane();
		tabbedPane.addTab("New tab", null, splitPane, null);
		
		JLayeredPane layeredPane = new JLayeredPane();
		splitPane.setRightComponent(layeredPane);
		layeredPane.setLayout(new BorderLayout(0, 0));
		
		PanelEquipo panelEquipo = new PanelEquipo();
		layeredPane.add(panelEquipo);
	}
}
