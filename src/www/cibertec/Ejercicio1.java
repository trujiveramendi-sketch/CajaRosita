package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio1 implements ActionListener {

	private JFrame frmMochila;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	private JComboBox cbModelo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio1 window = new Ejercicio1();
					window.frmMochila.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio1() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmMochila = new JFrame();
		frmMochila.setTitle("Mochila");
		frmMochila.setBounds(100, 100, 450, 300);
		frmMochila.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmMochila.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 11, 46, 14);
		frmMochila.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 46, 14);
		frmMochila.getContentPane().add(lblNewLabel_1);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(106, 33, 99, 20);
		frmMochila.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(320, 7, 89, 23);
		frmMochila.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Limpiar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(320, 32, 89, 23);
		frmMochila.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 61, 414, 189);
		frmMochila.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		cbModelo = new JComboBox();
		cbModelo.setModel(new DefaultComboBoxModel(new String[] {"Sherman", "Faguo", "Aldo", "Suburdan"}));
		cbModelo.setBounds(106, 7, 99, 22);
		frmMochila.getContentPane().add(cbModelo);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
	
		// Declaracion de variables
		int modelo, cantidad;
		double precio; importePagar;

		// Entrada de datos
		cantidad = Integer.parseInt(txtCantidad.getText());
        modelo = cbModelo.getSelectedIndex();
		
		
		// Proceso de calculo
		
		switch(modelo) {
		 case 0:
		     precio = 120.0;
		     break;
		 case 1:
		     precio = 95.0;
		     break;
		 case 2:
		     precio = 150.0;
		     break;
		 default
		     precio = 80.0;
		}
		
		importePagar = precio * cantidad;
		
		     // Salida de resultados
		     textArea.setText("SALIDA DE RESULTADO\n\n");
		     textArea.append("Precio unitario " + precio + "\n");
		     textArea.append("Importe Pagar " + importePagar);
	
	
	
	}
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
	     cbModelo.setSelectedIndex(0);
	     txtCantidad.setText("");
	     textArea.setText("");
	     cbModelo.requestFocus();
		
	}

}
