package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;

import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TabEstadios extends JPanel {
	
	ListaEditable listaEditable = new ListaEditable();
	
	public TabEstadios() {
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane splitPane = new JSplitPane();
		add(splitPane);
		
		listaEditable.setTitulo(" Estadios");
		splitPane.setLeftComponent(listaEditable);
		
		TarjetaEstadio tarjetaEstadio = new TarjetaEstadio();
		splitPane.setRightComponent(tarjetaEstadio);
		
		listaEditable.btnAnnadir.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
				VentanaAddEstadio ventanaAddEstadio = new VentanaAddEstadio();
				ventanaAddEstadio.setBounds(500, 200, 520, 350);
				ventanaAddEstadio.show();
				
			}
		});
	}

}
