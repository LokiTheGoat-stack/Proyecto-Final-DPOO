package Interfaz;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.JLayeredPane;
import java.awt.BorderLayout;

public class PanelEquipo extends JPanel {
	public PanelEquipo() {
		setLayout(new BorderLayout(0, 0));
		
		JSplitPane panelPrincipal = new JSplitPane();
		add(panelPrincipal);
		
		JLayeredPane panelesDerecha = new JLayeredPane();
		panelPrincipal.setRightComponent(panelesDerecha);
		panelesDerecha.setLayout(new BorderLayout(0, 0));
		
		TarjetaEquipo tarjetaEquipo = new TarjetaEquipo();
		panelesDerecha.add(tarjetaEquipo, BorderLayout.CENTER);
		
		ListaEditable listaIntegrantes = new ListaEditable();
		listaIntegrantes.setTitulo("Integrantes");
		panelPrincipal.setLeftComponent(listaIntegrantes);
	}

}
