package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import java.awt.BorderLayout;

public class TabPartidos extends JPanel {
	public TabPartidos() {
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane splitPane = new JSplitPane();
		add(splitPane);
		
		ListaEditable listaPartidos = new ListaEditable();
		listaPartidos.setTitulo("Partidos");
		splitPane.setLeftComponent(listaPartidos);
		
		TarjetaPartido tarjetaPartido = new TarjetaPartido();
		splitPane.setRightComponent(tarjetaPartido);
	}

}
