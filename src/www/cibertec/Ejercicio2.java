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

public class Ejercicio2 implements ActionListener {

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
					Ejercicio2 window = new Ejercicio2();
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
	public Ejercicio2() {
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
		
		lblNewLabel = new JLabel("Marca");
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
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(320, 32, 89, 23);
		frmMochila.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 61, 414, 189);
		frmMochila.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		cbModelo = new JComboBox();
		cbModelo.setModel(new DefaultComboBoxModel(new String[] {"Standford", "Alpha", "Justus", "Loro"}));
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
		int marca, cantidad;
		double precio, importeDescuento, importeCompra, importePagar;

		// Entrada de datos
		marca = cbModelo.getSelectedIndex();
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		
		// Proceso de calculo
		
		switch(marca) {			
		case 0:
			precio = 6.50;
			break;
		case 1:
			precio = 5.00;
			break;
		case 2:
			precio = 4.50;
			break;
		default:
			precio = 3.50;
	}
	
	importeCompra = precio * cantidad;
	
	if(cantidad >= 12) {
		importeDescuento = importeCompra * 0.10;
	} else {
		importeDescuento = 0;
	}
	
	importePagar = importeCompra - importeDescuento;
		
		// Salida de resultados
	textArea.setText("SALIDA DE RESULTADO\n\n");
	textArea.append("Importe compra " + importeCompra + "\n");
	textArea.append("Importe descuento " + importeDescuento + "\n");
	textArea.append("Importe pagar " + importePagar);     
	
	
	
	}
	
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
	     cbModelo.setSelectedIndex(0);
	     txtCantidad.setText("");
	     textArea.setText("");
	     cbModelo.requestFocus();
		
	}

}
