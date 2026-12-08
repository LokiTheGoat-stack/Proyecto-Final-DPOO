package Interfaz;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.Box;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class VentanaAddLesion extends JFrame {
	private JTextField lesion;
	
	public VentanaAddLesion() {
		setTitle("A\u00F1adir Lesi\u00F3n");
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		getContentPane().add(panel, BorderLayout.NORTH);
		JPanel panel_1 = new JPanel();
		getContentPane().add(panel_1, BorderLayout.WEST);
		JPanel panel_2 = new JPanel();
		getContentPane().add(panel_2, BorderLayout.SOUTH);
		JPanel panel_3 = new JPanel();
		getContentPane().add(panel_3, BorderLayout.EAST);
		
		Box raiz = Box.createVerticalBox();
		raiz.setOpaque(true);
		raiz.setBackground(new Color(255, 255, 255));
		raiz.setBorder(new LineBorder(new Color(51, 153, 204), 1, true));
		getContentPane().add(raiz, BorderLayout.CENTER);
		
		Component verticalGlue = Box.createVerticalGlue();
		raiz.add(verticalGlue);
		
		JLabel lblLesion = new JLabel("Lesi\u00F3n");
		lblLesion.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(lblLesion);
		
		lesion = new JTextField();
		raiz.add(lesion);
		lesion.setMaximumSize(new Dimension(100, 20));
		lesion.setHorizontalAlignment(SwingConstants.CENTER);
		lesion.setColumns(10);
		
		Component verticalGlue_1 = Box.createVerticalGlue();
		raiz.add(verticalGlue_1);
		
		JButton btnAnadirLesion = new JButton("A\u00F1adir Lesi\u00F3n");
		btnAnadirLesion.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent arg0) {
				
			}
		});
		btnAnadirLesion.setAlignmentX(Component.CENTER_ALIGNMENT);
		raiz.add(btnAnadirLesion);
	}

}
