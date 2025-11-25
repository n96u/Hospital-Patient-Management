package hpms_package;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import hpms_package.utils.GradientBackground;
import hpms_package.utils.RoundedTextField;
import hpms_package.utils.RoundedPasswordField;
import hpms_package.utils.CustomButton;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Point;
import javax.swing.border.LineBorder;
import java.awt.Dimension;
import javax.swing.border.CompoundBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

public class Login_Frame extends JFrame {

	private static final long serialVersionUID = 1L;
	private GradientBackground contentPane;
	private Point initialClick;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login_Frame frame = new Login_Frame();
					frame.requestFocus();
			        frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Login_Frame() {
		setUndecorated(true);
		setVisible(true);
		setSize(new Dimension(500, 690));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		applyRoundedCorners(30);
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				initialClick = e.getPoint();
				requestFocus();
			}
		});
		
		addMouseMotionListener(new MouseAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				int thisX = getLocation().x;
				int thisY = getLocation().y;
				
				int xMoved = e.getX() - initialClick.x;
				int yMoved = e.getY() - initialClick.y;
				
				int newX = thisX + xMoved;
				int newY = thisY + yMoved;
				setLocation(newX, newY);
			}
		});
		
		// Background Gradient Colors
		contentPane = new GradientBackground(
			    new Color(90, 114, 255),     // Blue (start)
			    new Color(182, 56, 249),    // Coral (middle)
			    new Color(204, 61, 213),     // Purple (end)
			    GradientBackground.GradientPosition.TOP_LEFT,
			    GradientBackground.GradientPosition.BOTTOM_RIGHT
			);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel logo_placeholder = new JLabel("");
		logo_placeholder.setIcon(new ImageIcon(Login_Frame.class.getResource("/imgs/HPLOGO.png")));
		logo_placeholder.setIconTextGap(0);
		logo_placeholder.setHorizontalAlignment(SwingConstants.CENTER);
		logo_placeholder.setBounds(200, 30, 100, 100);
		contentPane.add(logo_placeholder);
		
		JLabel lblNewLabel = new JLabel("MediCare Hospital");
		lblNewLabel.setFont(new Font("SansSerif", Font.PLAIN, 28));
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setHorizontalTextPosition(SwingConstants.CENTER);
		lblNewLabel.setBounds(102, 125, 296, 42);
		contentPane.add(lblNewLabel);
		
		JLabel lblManagementSystem = new JLabel("Patient Management System");
		lblManagementSystem.setHorizontalTextPosition(SwingConstants.CENTER);
		lblManagementSystem.setHorizontalAlignment(SwingConstants.CENTER);
		lblManagementSystem.setForeground(Color.WHITE);
		lblManagementSystem.setFont(new Font("SansSerif", Font.PLAIN, 16));
		lblManagementSystem.setBounds(140, 166, 219, 31);
		contentPane.add(lblManagementSystem);
		
		JPanel Login_Panel = new JPanel();
		Login_Panel.setOpaque(false);
		Login_Panel.setBackground(new Color(255, 255, 255));
		Login_Panel.setBorder(new CompoundBorder(new LineBorder(new Color(255, 255, 255), 30, true), new EmptyBorder(10, 10, 10, 10)));
		Login_Panel.setBounds(42, 223, 416, 382);
		contentPane.add(Login_Panel);
		Login_Panel.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setForeground(new Color(0, 0, 0));
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(10, 11, 396, 360);
		Login_Panel.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Sign In");
		lblNewLabel_1.setFont(new Font("SansSerif", Font.PLAIN, 18));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setBounds(152, 11, 92, 21);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Enter you credentials to access the system");
		lblNewLabel_1_1.setForeground(new Color(114, 114, 114));
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblNewLabel_1_1.setBounds(0, 37, 396, 21);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Username");
		lblNewLabel_1_2.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_2.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblNewLabel_1_2.setBounds(31, 91, 92, 21);
		panel.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("Password");
		lblNewLabel_1_2_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1_2_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblNewLabel_1_2_1.setBounds(31, 163, 92, 21);
		panel.add(lblNewLabel_1_2_1);
		
		RoundedTextField username_tf = new RoundedTextField();
		username_tf.setBorderColor(new Color(255, 255, 255));
		username_tf.setLeftIcon(new ImageIcon(Login_Frame.class.getResource("/imgs/envelope.png")));
		username_tf.setFont(new Font("SansSerif", Font.PLAIN, 14));
		username_tf.setSelectionColor(Color.GRAY);
		username_tf.setForeground(new Color(0, 0, 0));
		username_tf.setBackground(new Color(0, 0, 0));
		username_tf.setBounds(26, 112, 343, 40);
		panel.add(username_tf);
		username_tf.setColumns(10);
		username_tf.setPlaceholder("Enter your Username");
		
		RoundedPasswordField passwordField = new RoundedPasswordField();
		passwordField.setFocusBorderColor(new Color(192, 192, 192));
		passwordField.setBorderColor(new Color(255, 255, 255));
		passwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));
		passwordField.setLeftIcon(new ImageIcon(Login_Frame.class.getResource("/imgs/lock.png")));
		passwordField.setPlaceholder("Enter your Password");
		passwordField.setBounds(27, 185, 341, 40);
		panel.add(passwordField);
		
		final JFrame loginFrame = this;
		CustomButton signIn_button = new CustomButton("Sign In");
		signIn_button.setForeground(new Color(255, 255, 255));
		signIn_button.setBackground(new Color(0, 0, 0));
		signIn_button.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			Admin mainFrame = new Admin();
			mainFrame.setVisible(true);
			loginFrame.setVisible(false);
			loginFrame.dispose();
			}
		});
		signIn_button.setFont(new Font("SansSerif", Font.PLAIN, 14));
		signIn_button.setBounds(27, 243, 341, 35);
		panel.add(signIn_button);
		
		JLabel lblNewLabel_2 = new JLabel("Forgot password");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblNewLabel_2.setBounds(137, 289, 121, 21);
		panel.add(lblNewLabel_2);
		
		JLabel exit_button = new JLabel("");
		exit_button.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				System.exit(0);
			}
		});
		exit_button.setIcon(new ImageIcon(Login_Frame.class.getResource("/imgs/close.png")));
		exit_button.setFont(new Font("SansSerif", Font.PLAIN, 24));
		exit_button.setHorizontalAlignment(SwingConstants.CENTER);
		exit_button.setBounds(467, 0, 33, 31);
		contentPane.add(exit_button);
		
		JLabel minimize_button = new JLabel("-");
		minimize_button.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				setState(JFrame.ICONIFIED);
			}
		});
		minimize_button.setHorizontalAlignment(SwingConstants.CENTER);
		minimize_button.setFont(new Font("SansSerif", Font.PLAIN, 24));
		minimize_button.setBounds(433, 0, 33, 31);
		contentPane.add(minimize_button);
		
		JLabel lblNewLabel_2_1 = new JLabel("@ 2025 Medicare Hospital. All rights reserved.");
		lblNewLabel_2_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblNewLabel_2_1.setBounds(0, 647, 500, 21);
		contentPane.add(lblNewLabel_2_1);
	}
	
	private void applyRoundedCorners(int cornerRadius) {
		try {
			// For Java 9+
			setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
		} catch (Exception e1) {
			try {
				// For Java 8 and earlier (using reflection for compatibility)
				Class<?> awtUtilitiesClass = Class.forName("com.sun.awt.AWTUtilities");
				java.lang.reflect.Method setWindowShapeMethod = awtUtilitiesClass.getMethod(
					"setWindowShape", java.awt.Window.class, java.awt.Shape.class);
				setWindowShapeMethod.invoke(null, this, 
					new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
			} catch (Exception e2) {
				System.out.println("Rounded corners not supported in this Java version");
			}
		}
	}
}