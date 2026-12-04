package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TabPartidos extends JPanel {
	public TabPartidos() {
		
		ListaEditable listaPartidos = new ListaEditable();
		
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane splitPane = new JSplitPane();
		add(splitPane);
		
		listaPartidos.setTitulo(" Partidos");
		splitPane.setLeftComponent(listaPartidos);
		
		TarjetaPartido tarjetaPartido = new TarjetaPartido();
		splitPane.setRightComponent(tarjetaPartido);
		
		listaPartidos.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				VentanaAddPartido VentanaAddPartido = new VentanaAddPartido();
				VentanaAddPartido.setBounds(500, 200, 520, 350);
				VentanaAddPartido.show();
				
			}
		});
	}

}
