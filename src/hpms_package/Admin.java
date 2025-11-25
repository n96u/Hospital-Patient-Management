package hpms_package;

import hpms_package.utils.RoundedTextField;
import hpms_package.utils.CustomButton;
import hpms_package.utils.CustomTable;
import hpms_package.utils.SideBarButton;
import hpms_package.utils.RoundedComboBox;
import hpms_package.utils.RoundedPanel;
import java.awt.EventQueue;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.MatteBorder;
import javax.swing.JLabel; 
import javax.swing.ImageIcon;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.border.LineBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import java.awt.Insets;
import javax.swing.ListSelectionModel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
public class Admin extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private Point initialClick;
    private GraphicsDevice graphicsDevice;
    private boolean isFullScreen = false;
    // Window control buttons
    private JLabel closeButton;
    private JLabel minimizeButton;
    private JLabel fullScreenButton;
    private JPanel titleBar;
    private JLabel lblNewLabel;
    private JLabel lblPatientManagementSystem;
    private JLabel lblNewLabel_1;
    private JPanel patientPanel;
    private JPanel dashboardPanel;
    private JPanel staffPanel;
    private JPanel appointPanel;
    private JPanel databasePanel;
    private JLabel lblNewLabel_3;
    private JLabel lblNewLabel_7;
    private JLabel lblNewLabel_8;
    private JLabel lblNewLabel_9;
    private JLabel lblNewLabel_10;
    private JLabel lblNewLabel_11;
    private JLabel lblNewLabel_12;
    private JLabel lblNewLabel_13;
    private JLabel lblNewLabel_14;
    private JLabel lblNewLabel_15;
    private JLabel lblNewLabel_16;
    private JLabel lblNewLabel_17;
    private JLabel lblNewLabel_18;
    private JLabel lblNewLabel_19;
    private JLabel lblNewLabel_20;
    private JLabel lblNewLabel_21;
    private JLabel lblNewLabel_22;
    private JLabel lblNewLabel_23;
    private JPanel panel_1;
    private JButton btnNewButton;
    private JScrollPane systemAlert_scrollPane;
    private JScrollPane recentPatient_scrollPane;
    private JScrollPane recentAppointment_scrollPane;
    private JLabel lblNewLabel_4;
    private JScrollPane patientScrollPane;
    private JLabel lblNewLabel_2_2;
    private JLabel lblNewLabel_3_2;
    private JLabel lblNewLabel_5;
    private JLabel lblNewLabel_24;
    private JLabel lblNewLabel_25;
    private JScrollPane staffScrollPane;
    private enum PanelType {DASHBOARD, PATIENT, STAFF, APPOINTMENT, DATABASE}
    
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
    	
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Admin frame = new Admin();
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
    public Admin() {
        initializeGraphicsDevice();
        initializeFrame();
        createUIComponents();
    }
    
    private void switchToPanel(PanelType panelType) {
        // Hide all panels first
        dashboardPanel.setVisible(false);
        patientPanel.setVisible(false);
        staffPanel.setVisible(false);
        appointPanel.setVisible(false);
        databasePanel.setVisible(false);
        
        // Disable all panels to prevent interaction
        dashboardPanel.setEnabled(false);
        patientPanel.setEnabled(false);
        staffPanel.setEnabled(false);
        appointPanel.setEnabled(false);
        databasePanel.setEnabled(false);

        // Show and enable only the requested panel
        switch (panelType) {
            case DASHBOARD:
                dashboardPanel.setVisible(true);
                dashboardPanel.setEnabled(true);
                dashboardPanel.requestFocusInWindow(); // Request focus
                break;
            case PATIENT:
                patientPanel.setVisible(true);
                patientPanel.setEnabled(true);
                patientPanel.requestFocusInWindow(); // Request focus
                break;
            case STAFF:
                staffPanel.setVisible(true);
                staffPanel.setEnabled(true);
                staffPanel.requestFocusInWindow(); // Request focus
                break;
            case APPOINTMENT:
                appointPanel.setVisible(true);
                appointPanel.setEnabled(true);
                appointPanel.requestFocusInWindow(); // Request focus
                break;
            case DATABASE:
                databasePanel.setVisible(true);
                databasePanel.setEnabled(true);
                databasePanel.requestFocusInWindow(); // Request focus
                break;
        }
        
        // Force repaint to ensure proper rendering
        contentPane.revalidate();
        contentPane.repaint();
    }

    private void initializeGraphicsDevice() {
        graphicsDevice = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
    }

    private void initializeFrame() {
        setUndecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1305, 741);
        
        contentPane = new JPanel();
        contentPane.setBackground(new Color(240, 240, 240));
        contentPane.setBorder(new LineBorder(new Color(0, 0, 0)));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        applyRoundedCorners(30);
        setupDragFunctionality();
    }

    private void setupDragFunctionality() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!isFullScreen) {
                    initialClick = e.getPoint();
                    requestFocus();
                }
            }
        });
        
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (!isFullScreen && initialClick != null) {
                    int thisX = getLocation().x;
                    int thisY = getLocation().y;
                    
                    int xMoved = e.getX() - initialClick.x;
                    int yMoved = e.getY() - initialClick.y;
                    
                    int newX = thisX + xMoved;
                    int newY = thisY + yMoved;
                    setLocation(newX, newY);
                }
            }
        });
    }

    private void createUIComponents() {
        createTitleBar();
        createSidebar();
        
        // Initialize panel visibility - only dashboard should be visible initially
        dashboardPanel.setVisible(true);
        patientPanel.setVisible(false);
        staffPanel.setVisible(false);
        appointPanel.setVisible(false);
        databasePanel.setVisible(false);
        
        // Set proper z-order (bring to front)
        contentPane.setComponentZOrder(dashboardPanel, 0);
        contentPane.setComponentZOrder(patientPanel, 1);
        contentPane.setComponentZOrder(staffPanel, 2);
        contentPane.setComponentZOrder(appointPanel, 3);
        contentPane.setComponentZOrder(databasePanel, 4);
        staffPanel.setLayout(null);
        
        lblNewLabel_2_2 = new JLabel("Staff Management");
        lblNewLabel_2_2.setBounds(21, 11, 273, 32);
        lblNewLabel_2_2.setFont(new Font("SansSerif", Font.PLAIN, 24));
        staffPanel.add(lblNewLabel_2_2);
        
        lblNewLabel_3_2 = new JLabel("Mange Hospital Staff and Accounts");
        lblNewLabel_3_2.setBounds(21, 44, 273, 21);
        lblNewLabel_3_2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        staffPanel.add(lblNewLabel_3_2);
        
        RoundedPanel panel = new RoundedPanel();
        panel.setBounds(21, 76, 1064, 467);
        panel.setBackground(new Color(255, 255, 255));
        staffPanel.add(panel);
        panel.setLayout(null);
        
        RoundedTextField searchBar2 = new RoundedTextField();
        searchBar2.setPlaceholder("Search by Name, or ID");
        searchBar2.setLeftIcon(new ImageIcon(Admin.class.getResource("/imgs/search.png")));
        searchBar2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBar2.setBounds(22, 20, 855, 38);
        panel.add(searchBar2);
        
        RoundedComboBox<String> comboBox2 = new RoundedComboBox<String>();
        comboBox2.setBorderColor(new Color(128, 128, 128));
        comboBox2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboBox2.setBounds(884, 20, 155, 38);
        comboBox2.addItem("All Roles");
        comboBox2.addItem("Doctor");
        comboBox2.addItem("Nurse");
        comboBox2.addItem("Receptionist");
        comboBox2.setMinimalStyle();
        panel.add(comboBox2);
        
        staffScrollPane = new JScrollPane();
        staffScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        staffScrollPane.setOpaque(false);
        staffScrollPane.setBounds(22, 70, 1017, 364);
        panel.add(staffScrollPane);
        DefaultTableModel model1 = new DefaultTableModel();
        CustomTable staffTable = new CustomTable(model1);
        staffTable.setModel(new DefaultTableModel(
        	new Object[][] {
        		{null, null, null, null, null, null},
        	},
        	new String[] {
        		"Staff ID", "Name", "Email", "Role", "Status", "Schedule"
        	}
        ) {
        	Class[] columnTypes = new Class[] {
        		Integer.class, String.class, String.class, String.class, String.class, String.class
        	};
        	public Class getColumnClass(int columnIndex) {
        		return columnTypes[columnIndex];
        	}
        	boolean[] columnEditables = new boolean[] {
        		true, true, true, true, true, false
        	};
        	public boolean isCellEditable(int row, int column) {
        		return columnEditables[column];
        	}
        });
        staffTable.getColumnModel().getColumn(1).setResizable(false);
        staffTable.getColumnModel().getColumn(1).setPreferredWidth(144);
        staffTable.getColumnModel().getColumn(2).setResizable(false);
        staffTable.getColumnModel().getColumn(2).setPreferredWidth(221);
        staffTable.getColumnModel().getColumn(3).setResizable(false);
        staffTable.getColumnModel().getColumn(4).setResizable(false);
        staffTable.getColumnModel().getColumn(5).setPreferredWidth(164);
        ListSelectionModel selectionModel = staffTable.getSelectionModel();
        staffScrollPane.setViewportView(staffTable);
        staffScrollPane.getViewport().setBackground(Color.WHITE);
        
        CustomButton staffAdd_button = new CustomButton("Add Patient");
        staffAdd_button.setForeground(new Color(0, 0, 0));
        staffAdd_button.setText("Add");
        staffAdd_button.setOpaque(false);
        staffAdd_button.setMargin(new Insets(2, 2, 2, 2));
        staffAdd_button.setIconTextGap(1);
        staffAdd_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffAdd_button.setBackground(new Color(192, 192, 192));
        staffAdd_button.setBounds(830, 440, 63, 19);
        panel.add(staffAdd_button);
        
        CustomButton staffDelete_button = new CustomButton("Add Patient");
        staffDelete_button.setForeground(new Color(0, 0, 0));
        staffDelete_button.setText("Delete");
        staffDelete_button.setOpaque(false);
        staffDelete_button.setMargin(new Insets(2, 2, 2, 2));
        staffDelete_button.setIconTextGap(1);
        staffDelete_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffDelete_button.setBackground(new Color(192, 192, 192));
        staffDelete_button.setBounds(976, 440, 63, 19);
        panel.add(staffDelete_button);
        
        CustomButton staffEdit_button = new CustomButton("Add Patient");
        staffEdit_button.setForeground(new Color(0, 0, 0));
        staffEdit_button.setText("Edit");
        staffEdit_button.setOpaque(false);
        staffEdit_button.setMargin(new Insets(2, 2, 2, 2));
        staffEdit_button.setIconTextGap(1);
        staffEdit_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffEdit_button.setBackground(new Color(192, 192, 192));
        staffEdit_button.setBounds(903, 440, 63, 19);
        panel.add(staffEdit_button);
        
        
        RoundedPanel panel_5 = new RoundedPanel();
        panel_5.setBounds(21, 554, 1064, 120);
        panel_5.setBackground(new Color(244, 250, 251));
        staffPanel.add(panel_5);
        panel_5.setLayout(null);
        
        RoundedPanel panel_6 = new RoundedPanel();
        panel_6.setBackground(new Color(255, 255, 255));
        panel_6.setBounds(20, 34, 248, 75);
        panel_5.add(panel_6);
        panel_6.setLayout(null);
        
        lblNewLabel_24 = new JLabel("Total Staff");
        lblNewLabel_24.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_24.setBounds(10, 11, 83, 14);
        panel_6.add(lblNewLabel_24);
        
        lblNewLabel_25 = new JLabel("4");
        lblNewLabel_25.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_25.setBounds(10, 26, 112, 38);
        panel_6.add(lblNewLabel_25);
        
        lblNewLabel_5 = new JLabel("Staff Summary");
        lblNewLabel_5.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_5.setBounds(10, 9, 94, 14);
        panel_5.add(lblNewLabel_5);
        
        RoundedPanel panel_6_1 = new RoundedPanel();
        panel_6_1.setLayout(null);
        panel_6_1.setBackground(Color.WHITE);
        panel_6_1.setBounds(278, 34, 248, 75);
        panel_5.add(panel_6_1);
        
        JLabel lblNewLabel_24_1 = new JLabel("Docts");
        lblNewLabel_24_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_24_1.setBounds(10, 11, 83, 14);
        panel_6_1.add(lblNewLabel_24_1);
        
        JLabel lblNewLabel_25_1 = new JLabel("4");
        lblNewLabel_25_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_25_1.setBounds(10, 26, 112, 38);
        panel_6_1.add(lblNewLabel_25_1);
        
        RoundedPanel panel_6_1_1 = new RoundedPanel();
        panel_6_1_1.setLayout(null);
        panel_6_1_1.setBackground(Color.WHITE);
        panel_6_1_1.setBounds(536, 34, 248, 75);
        panel_5.add(panel_6_1_1);
        
        JLabel lblNewLabel_24_1_1 = new JLabel("Nurse");
        lblNewLabel_24_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_24_1_1.setBounds(10, 11, 83, 14);
        panel_6_1_1.add(lblNewLabel_24_1_1);
        
        JLabel lblNewLabel_25_1_1 = new JLabel("4");
        lblNewLabel_25_1_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_25_1_1.setBounds(10, 26, 112, 38);
        panel_6_1_1.add(lblNewLabel_25_1_1);
        
        RoundedPanel panel_6_1_1_1 = new RoundedPanel();
        panel_6_1_1_1.setLayout(null);
        panel_6_1_1_1.setBackground(Color.WHITE);
        panel_6_1_1_1.setBounds(794, 34, 248, 75);
        panel_5.add(panel_6_1_1_1);
        
        JLabel lblNewLabel_24_1_1_1 = new JLabel("Receptionist");
        lblNewLabel_24_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_24_1_1_1.setBounds(10, 11, 83, 14);
        panel_6_1_1_1.add(lblNewLabel_24_1_1_1);
        
        JLabel lblNewLabel_25_1_1_1 = new JLabel("4");
        lblNewLabel_25_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_25_1_1_1.setBounds(10, 26, 112, 38);
        panel_6_1_1_1.add(lblNewLabel_25_1_1_1);
        contentPane.setComponentZOrder(appointPanel, 3);
        contentPane.setComponentZOrder(databasePanel, 4);
    }

    private void createTitleBar() {
        titleBar = new JPanel();
        titleBar.setBorder(new MatteBorder(0, 0, 1, 0, new Color(138, 138, 138)));
        titleBar.setBackground(new Color(255, 255, 255));
        titleBar.setBounds(0, 0, 1305, 55);
        titleBar.setLayout(null);
        contentPane.add(titleBar);

        createWindowControls();
        setupTitleBarDrag(titleBar);
        
        {
            lblNewLabel = new JLabel("MediCare Hospital");
            lblNewLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
            lblNewLabel.setBounds(58, 0, 212, 35);
            titleBar.add(lblNewLabel);
        }
        {
            lblPatientManagementSystem = new JLabel("Patient Management System");
            lblPatientManagementSystem.setForeground(new Color(92, 92, 92));
            lblPatientManagementSystem.setFont(new Font("SansSerif", Font.PLAIN, 14));
            lblPatientManagementSystem.setBounds(58, 28, 193, 22);
            titleBar.add(lblPatientManagementSystem);
        }
        {
            lblNewLabel_1 = new JLabel("");
            lblNewLabel_1.setIcon(new ImageIcon(Admin.class.getResource("/imgs/HPLOGOV2.png")));
            lblNewLabel_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
            lblNewLabel_1.setBounds(10, 0, 48, 55);
            titleBar.add(lblNewLabel_1);
        }
    }

    private void createSidebar() {
    	RoundedPanel sideBar = new RoundedPanel();
    	sideBar.setBorder(new MatteBorder(0, 0, 1, 1, (Color) new Color(200, 200, 200)));
        sideBar.setBackground(new Color(255, 255, 255));
        sideBar.setBounds(0, 45, 211, 696);
        contentPane.add(sideBar);
        
        SideBarButton dashboardButton = new SideBarButton("Dashboard", new ImageIcon(Admin.class.getResource("/imgs/dashboard.png")));
        dashboardButton.setBounds(10, 24, 191, 51);
        dashboardButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                switchToPanel(PanelType.DASHBOARD);
            }
        });
        sideBar.setLayout(null);
        dashboardButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sideBar.add(dashboardButton);
        
        SideBarButton patientButton = new SideBarButton("Patient Management", new ImageIcon(Admin.class.getResource("/imgs/user.png")));
        patientButton.setBounds(10, 81, 191, 51);
        patientButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                switchToPanel(PanelType.PATIENT);
            }
        });
        patientButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sideBar.add(patientButton);
        
        SideBarButton staffButton = new SideBarButton("Staff Management", new ImageIcon(Admin.class.getResource("/imgs/staff.png")));
        staffButton.setBounds(10, 141, 191, 51);
        staffButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	switchToPanel(PanelType.STAFF);
            }
        });
        staffButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sideBar.add(staffButton);
        
        SideBarButton appointButton = new SideBarButton("Appointments", new ImageIcon(Admin.class.getResource("/imgs/appointment.png")));
        appointButton.setBounds(10, 203, 191, 51);
        appointButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	switchToPanel(PanelType.APPOINTMENT);
            }
        });
        appointButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sideBar.add(appointButton);
        
        SideBarButton databaseButton = new SideBarButton("Database", new ImageIcon(Admin.class.getResource("/imgs/database.png")));
        databaseButton.setBounds(10, 262, 191, 51);
        databaseButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	switchToPanel(PanelType.DATABASE);
            }
        });
        databaseButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        sideBar.add(databaseButton);
        
        panel_1 = new JPanel();
        panel_1.setBorder(new MatteBorder(1, 0, 0, 1, (Color) new Color(200, 200, 200)));
        panel_1.setBounds(0, 645, 211, 51);
        panel_1.setBackground(new Color(255, 255, 255));
        sideBar.add(panel_1);
        panel_1.setLayout(null);
        
        btnNewButton = new JButton("Logout");
        btnNewButton.setHorizontalAlignment(SwingConstants.LEFT);
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
        btnNewButton.setIconTextGap(0);
        btnNewButton.setBackground(new Color(255, 255, 255));
        btnNewButton.setOpaque(false);
        btnNewButton.setIcon(new ImageIcon(Admin.class.getResource("/imgs/logout.png")));
        btnNewButton.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btnNewButton.setBounds(84, 11, 117, 29);
        panel_1.add(btnNewButton);
        
        lblNewLabel_4 = new JLabel("Admin");
        lblNewLabel_4.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_4.setBounds(0, 0, 74, 51);
        panel_1.add(lblNewLabel_4);
        DefaultTableModel model = new DefaultTableModel();
        {
        	appointPanel = new JPanel();
        	appointPanel.setEnabled(false);
        	appointPanel.setBounds(210, 57, 1095, 684);
        	contentPane.add(appointPanel);
        }
        
        {
        	staffPanel = new JPanel();
        	staffPanel.setEnabled(false);
        	staffPanel.setBounds(210, 56, 1095, 685);
        	contentPane.add(staffPanel);
        }
        {
        	dashboardPanel = new JPanel();
        	dashboardPanel.setBorder(new MatteBorder(0, 1, 0, 0, (Color) new Color(200, 200, 200)));
        	dashboardPanel.setBackground(new Color(243, 245, 245));
        	dashboardPanel.setBounds(210, 56, 1095, 685);
        	contentPane.add(dashboardPanel);
        	dashboardPanel.setLayout(null);
        	
        	JLabel lblNewLabel_2 = new JLabel("Dashboard Overview");
        	lblNewLabel_2.setFont(new Font("SansSerif", Font.PLAIN, 24));
        	lblNewLabel_2.setBounds(20, 11, 273, 32);
        	dashboardPanel.add(lblNewLabel_2);
        	{
        		lblNewLabel_3 = new JLabel("Real-time Hospital Statistic");
        		lblNewLabel_3.setFont(new Font("SansSerif", Font.PLAIN, 14));
        		lblNewLabel_3.setBounds(20, 44, 273, 21);
        		dashboardPanel.add(lblNewLabel_3);
        	}
        	{
        		RoundedPanel card1 = new RoundedPanel();
        		card1.setBackground(new Color(255, 255, 255));
        		card1.setBounds(20, 76, 340, 122);
        		dashboardPanel.add(card1);
        		card1.setLayout(null);
        		
        		JLabel lblNewLabel_6 = new JLabel("Total Patient");
        		lblNewLabel_6.setFont(new Font("SansSerif", Font.PLAIN, 14));
        		lblNewLabel_6.setBounds(26, 25, 120, 14);
        		card1.add(lblNewLabel_6);
        		
        		lblNewLabel_7 = new JLabel("67");
        		lblNewLabel_7.setFont(new Font("SansSerif", Font.PLAIN, 30));
        		lblNewLabel_7.setBounds(26, 38, 178, 58);
        		card1.add(lblNewLabel_7);
        		
        		lblNewLabel_8 = new JLabel("");
        		lblNewLabel_8.setIcon(new ImageIcon(Admin.class.getResource("/imgs/patient_logo.png")));
        		lblNewLabel_8.setHorizontalAlignment(SwingConstants.CENTER);
        		lblNewLabel_8.setHorizontalTextPosition(SwingConstants.CENTER);
        		lblNewLabel_8.setBounds(207, 12, 107, 99);
        		card1.add(lblNewLabel_8);
        	}
        	
        	RoundedPanel card1_1 = new RoundedPanel();
        	card1_1.setLayout(null);
        	card1_1.setBackground(Color.WHITE);
        	card1_1.setBounds(377, 76, 340, 122);
        	dashboardPanel.add(card1_1);
        	
        	lblNewLabel_9 = new JLabel("Active Staff");
        	lblNewLabel_9.setFont(new Font("SansSerif", Font.PLAIN, 14));
        	lblNewLabel_9.setBounds(26, 25, 120, 14);
        	card1_1.add(lblNewLabel_9);
        	
        	lblNewLabel_10 = new JLabel("67");
        	lblNewLabel_10.setFont(new Font("SansSerif", Font.PLAIN, 30));
        	lblNewLabel_10.setBounds(26, 38, 178, 58);
        	card1_1.add(lblNewLabel_10);
        	
        	lblNewLabel_11 = new JLabel("");
        	lblNewLabel_11.setIcon(new ImageIcon(Admin.class.getResource("/imgs/active_staff.png")));
        	lblNewLabel_11.setHorizontalTextPosition(SwingConstants.CENTER);
        	lblNewLabel_11.setHorizontalAlignment(SwingConstants.CENTER);
        	lblNewLabel_11.setBounds(207, 12, 107, 99);
        	card1_1.add(lblNewLabel_11);
        	
        	RoundedPanel card1_2 = new RoundedPanel();
        	card1_2.setLayout(null);
        	card1_2.setBackground(Color.WHITE);
        	card1_2.setBounds(736, 76, 340, 122);
        	dashboardPanel.add(card1_2);
        	
        	lblNewLabel_12 = new JLabel("Appointments");
        	lblNewLabel_12.setFont(new Font("SansSerif", Font.PLAIN, 14));
        	lblNewLabel_12.setBounds(26, 25, 120, 14);
        	card1_2.add(lblNewLabel_12);
        	
        	lblNewLabel_13 = new JLabel("67");
        	lblNewLabel_13.setFont(new Font("SansSerif", Font.PLAIN, 30));
        	lblNewLabel_13.setBounds(26, 38, 178, 58);
        	card1_2.add(lblNewLabel_13);
        	
        	lblNewLabel_14 = new JLabel("");
        	lblNewLabel_14.setIcon(new ImageIcon(Admin.class.getResource("/imgs/appointments.png")));
        	lblNewLabel_14.setHorizontalTextPosition(SwingConstants.CENTER);
        	lblNewLabel_14.setHorizontalAlignment(SwingConstants.CENTER);
        	lblNewLabel_14.setBounds(207, 12, 107, 99);
        	card1_2.add(lblNewLabel_14);
        	
        	RoundedPanel card1_3 = new RoundedPanel();
        	card1_3.setLayout(null);
        	card1_3.setBackground(Color.WHITE);
        	card1_3.setBounds(20, 206, 340, 122);
        	dashboardPanel.add(card1_3);
        	
        	lblNewLabel_15 = new JLabel("Revenue");
        	lblNewLabel_15.setFont(new Font("SansSerif", Font.PLAIN, 14));
        	lblNewLabel_15.setBounds(26, 25, 120, 14);
        	card1_3.add(lblNewLabel_15);
        	
        	lblNewLabel_16 = new JLabel("$67");
        	lblNewLabel_16.setFont(new Font("SansSerif", Font.PLAIN, 30));
        	lblNewLabel_16.setBounds(26, 38, 178, 58);
        	card1_3.add(lblNewLabel_16);
        	
        	lblNewLabel_17 = new JLabel("");
        	lblNewLabel_17.setIcon(new ImageIcon(Admin.class.getResource("/imgs/revenue.png")));
        	lblNewLabel_17.setHorizontalTextPosition(SwingConstants.CENTER);
        	lblNewLabel_17.setHorizontalAlignment(SwingConstants.CENTER);
        	lblNewLabel_17.setBounds(207, 12, 107, 99);
        	card1_3.add(lblNewLabel_17);
        	
        	RoundedPanel card1_4 = new RoundedPanel();
        	card1_4.setLayout(null);
        	card1_4.setBackground(Color.WHITE);
        	card1_4.setBounds(377, 206, 340, 122);
        	dashboardPanel.add(card1_4);
        	
        	lblNewLabel_18 = new JLabel("Medicine Inventory");
        	lblNewLabel_18.setFont(new Font("SansSerif", Font.PLAIN, 14));
        	lblNewLabel_18.setBounds(26, 25, 120, 14);
        	card1_4.add(lblNewLabel_18);
        	
        	lblNewLabel_19 = new JLabel("67");
        	lblNewLabel_19.setFont(new Font("SansSerif", Font.PLAIN, 30));
        	lblNewLabel_19.setBounds(26, 38, 178, 58);
        	card1_4.add(lblNewLabel_19);
        	
        	lblNewLabel_20 = new JLabel("");
        	lblNewLabel_20.setIcon(new ImageIcon(Admin.class.getResource("/imgs/medine_inventory.png")));
        	lblNewLabel_20.setHorizontalTextPosition(SwingConstants.CENTER);
        	lblNewLabel_20.setHorizontalAlignment(SwingConstants.CENTER);
        	lblNewLabel_20.setBounds(207, 12, 107, 99);
        	card1_4.add(lblNewLabel_20);
        	
        	RoundedPanel card1_5 = new RoundedPanel();
        	card1_5.setLayout(null);
        	card1_5.setBackground(Color.WHITE);
        	card1_5.setBounds(736, 206, 340, 122);
        	dashboardPanel.add(card1_5);
        	
        	lblNewLabel_21 = new JLabel("Queue");
        	lblNewLabel_21.setFont(new Font("SansSerif", Font.PLAIN, 14));
        	lblNewLabel_21.setBounds(26, 25, 120, 14);
        	card1_5.add(lblNewLabel_21);
        	
        	lblNewLabel_22 = new JLabel("67");
        	lblNewLabel_22.setFont(new Font("SansSerif", Font.PLAIN, 30));
        	lblNewLabel_22.setBounds(26, 38, 178, 58);
        	card1_5.add(lblNewLabel_22);
        	
        	lblNewLabel_23 = new JLabel("");
        	lblNewLabel_23.setIcon(new ImageIcon(Admin.class.getResource("/imgs/queue.png")));
        	lblNewLabel_23.setHorizontalTextPosition(SwingConstants.CENTER);
        	lblNewLabel_23.setHorizontalAlignment(SwingConstants.CENTER);
        	lblNewLabel_23.setBounds(207, 12, 107, 99);
        	card1_5.add(lblNewLabel_23);
        	
        	systemAlert_scrollPane = new JScrollPane();
        	systemAlert_scrollPane.setBorder(null);
        	systemAlert_scrollPane.setBackground(new Color(254, 247, 237));
        	systemAlert_scrollPane.setBounds(22, 339, 1051, 110);
        	dashboardPanel.add(systemAlert_scrollPane);
        	
        	RoundedPanel systemAlert_Panel = new RoundedPanel();
        	systemAlert_Panel.setBackground(new Color(254, 247, 237));
        	systemAlert_scrollPane.setViewportView(systemAlert_Panel);
        	systemAlert_Panel.setLayout(null);
        	
        	recentPatient_scrollPane = new JScrollPane();
        	recentPatient_scrollPane.setBorder(null);
        	recentPatient_scrollPane.setBounds(20, 460, 519, 214);
        	dashboardPanel.add(recentPatient_scrollPane);
        	
        	RoundedPanel panel_2 = new RoundedPanel();
        	panel_2.setBackground(new Color(255, 255, 255));
        	recentPatient_scrollPane.setViewportView(panel_2);
        	panel_2.setLayout(null);
        	
        	recentAppointment_scrollPane = new JScrollPane();
        	recentAppointment_scrollPane.setBorder(null);
        	recentAppointment_scrollPane.setBounds(563, 460, 508, 214);
        	dashboardPanel.add(recentAppointment_scrollPane);
        	
        	RoundedPanel panel_3 = new RoundedPanel();
        	panel_3.setBackground(new Color(255, 255, 255));
        	recentAppointment_scrollPane.setViewportView(panel_3);
        	panel_3.setLayout(null);
        }
        
        patientPanel = new JPanel();
        patientPanel.setEnabled(false);
        patientPanel.setBounds(210, 56, 1095, 685);
        contentPane.add(patientPanel);
        patientPanel.setLayout(null);
        
        JLabel lblNewLabel_2_1 = new JLabel("Patient Management");
        lblNewLabel_2_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_2_1.setBounds(20, 11, 273, 32);
        patientPanel.add(lblNewLabel_2_1);
        
        JLabel lblNewLabel_3_1 = new JLabel("Manage patient records and information");
        lblNewLabel_3_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_3_1.setBounds(20, 44, 273, 21);
        patientPanel.add(lblNewLabel_3_1);
        
        RoundedPanel panel_4 = new RoundedPanel();
        panel_4.setBackground(new Color(255, 255, 255));
        panel_4.setBounds(20, 76, 1065, 598);
        patientPanel.add(panel_4);
        panel_4.setLayout(null);
        
        RoundedTextField searchBar1 = new RoundedTextField();
        searchBar1.setBorderColor(new Color(128, 128, 128));
        searchBar1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBar1.setPlaceholder("Search by Name, or ID");
        searchBar1.setLeftIcon(new ImageIcon(Admin.class.getResource("/imgs/search.png")));
        searchBar1.setBounds(23, 11, 855, 38);
        panel_4.add(searchBar1);
        searchBar1.setColumns(10);
        
        RoundedComboBox<String> comboBox1 = new RoundedComboBox<>();
        comboBox1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboBox1.setBounds(888, 11, 155, 38);
        comboBox1.addItem("All Status");
        comboBox1.addItem("Admitted");
        comboBox1.addItem("Outpatient");
        comboBox1.addItem("Discharged");
        comboBox1.setMinimalStyle();
        panel_4.add(comboBox1);
        
        patientScrollPane = new JScrollPane();
        patientScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        patientScrollPane.setOpaque(false);
        patientScrollPane.setBounds(23, 60, 1020, 504);
        panel_4.add(patientScrollPane);
        CustomTable patientTable_1 = new CustomTable(model);
        patientTable_1.setModel(new DefaultTableModel(
        	new Object[][] {
        		{null, null, null, null, null, null},
        	},
        	new String[] {
        		"Patient ID", "Name", "Birth Date", "Contact", "Assigned Doctor", "Room/Bed"
        	}
        ) {
        	Class[] columnTypes = new Class[] {
        		Integer.class, String.class, String.class, Integer.class, String.class, String.class
        	};
        	public Class getColumnClass(int columnIndex) {
        		return columnTypes[columnIndex];
        	}
        });
        patientTable_1.getColumnModel().getColumn(0).setResizable(false);
        patientTable_1.getColumnModel().getColumn(0).setPreferredWidth(65);
        patientTable_1.getColumnModel().getColumn(1).setResizable(false);
        patientTable_1.getColumnModel().getColumn(1).setPreferredWidth(124);
        patientTable_1.getColumnModel().getColumn(2).setResizable(false);
        patientTable_1.getColumnModel().getColumn(2).setPreferredWidth(105);
        patientTable_1.getColumnModel().getColumn(3).setResizable(false);
        patientTable_1.getColumnModel().getColumn(3).setPreferredWidth(99);
        patientTable_1.getColumnModel().getColumn(4).setResizable(false);
        patientTable_1.getColumnModel().getColumn(4).setPreferredWidth(117);
        patientTable_1.getColumnModel().getColumn(5).setResizable(false);
        ListSelectionModel selectionModel = patientTable_1.getSelectionModel();
        patientScrollPane.setViewportView(patientTable_1);
        patientScrollPane.getViewport().setBackground(Color.WHITE);
        
        CustomButton patientAdd_button = new CustomButton("Add Patient");
        patientAdd_button.setForeground(new Color(0, 0, 0));
        patientAdd_button.setBounds(840, 570, 63, 21);
        panel_4.add(patientAdd_button);
        patientAdd_button.setText("Add");
        patientAdd_button.setOpaque(false);
        patientAdd_button.setMargin(new Insets(2, 2, 2, 2));
        patientAdd_button.setIconTextGap(1);
        patientAdd_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientAdd_button.setBackground(new Color(192, 192, 192));
        CustomButton patientUpdate_button = new CustomButton("Add Patient");
        patientUpdate_button.setForeground(new Color(0, 0, 0));
        patientUpdate_button.setText("Update");
        patientUpdate_button.setOpaque(false);
        patientUpdate_button.setMargin(new Insets(2, 2, 2, 2));
        patientUpdate_button.setIconTextGap(1);
        patientUpdate_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientUpdate_button.setBackground(new Color(192, 192, 192));
        patientUpdate_button.setBounds(913, 570, 63, 21);
        panel_4.add(patientUpdate_button);
        
        CustomButton patientDelete_button = new CustomButton("Add Patient");
        patientDelete_button.setForeground(new Color(0, 0, 0));
        patientDelete_button.setText("Delete");
        patientDelete_button.setOpaque(false);
        patientDelete_button.setMargin(new Insets(2, 2, 2, 2));
        patientDelete_button.setIconTextGap(1);
        patientDelete_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientDelete_button.setBackground(new Color(192, 192, 192));
        patientDelete_button.setBounds(982, 570, 63, 21);
        panel_4.add(patientDelete_button);
        {
        	databasePanel = new JPanel();
        	databasePanel.setEnabled(false);
        	databasePanel.setBounds(210, 56, 1095, 685);
        	contentPane.add(databasePanel);
        }
    }

    private void createWindowControls() {
        createMinimizeButton();
        createFullScreenButton();
        createCloseButton();
        updateWindowControlsPosition();
    }

    private void updateWindowControlsPosition() {
        int titleBarWidth = titleBar.getWidth();
        int buttonWidth = 27;
        int buttonHeight = 25;
        int spacing = 2;
        
        // Position buttons from right edge
        int closeX = titleBarWidth - buttonWidth - spacing;
        int fullScreenX = closeX - buttonWidth - spacing;
        int minimizeX = fullScreenX - buttonWidth - spacing;
        
        if (closeButton != null) closeButton.setBounds(closeX, 0, buttonWidth, buttonHeight);
        if (fullScreenButton != null) fullScreenButton.setBounds(fullScreenX, 0, buttonWidth, buttonHeight);
        if (minimizeButton != null) minimizeButton.setBounds(minimizeX, 0, buttonWidth, buttonHeight);
    }

    private void createMinimizeButton() {
        minimizeButton = new JLabel("");
        minimizeButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                setState(JFrame.ICONIFIED);
            }
        });
        minimizeButton.setIcon(new ImageIcon(Admin.class.getResource("/imgs/minimize.png")));
        titleBar.add(minimizeButton);
    }

    private void createFullScreenButton() {
        fullScreenButton = new JLabel("");
        fullScreenButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                toggleFullScreen();
            }
        });
        fullScreenButton.setIcon(new ImageIcon(Admin.class.getResource("/imgs/fullscreen.png")));
        titleBar.add(fullScreenButton);
    }

    private void createCloseButton() {
        closeButton = new JLabel("");
        closeButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                System.exit(0);
            }
        });
        closeButton.setIcon(new ImageIcon(Admin.class.getResource("/imgs/close.png")));
        titleBar.add(closeButton);
    }

    private void setupTitleBarDrag(JPanel titleBar) {
        titleBar.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!isFullScreen) {
                    initialClick = e.getPoint();
                }
            }
        });
        
        titleBar.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (!isFullScreen && initialClick != null) {
                    int thisX = getLocation().x;
                    int thisY = getLocation().y;
                    
                    int xMoved = e.getX() - initialClick.x;
                    int yMoved = e.getY() - initialClick.y;
                    
                    int newX = thisX + xMoved;
                    int newY = thisY + yMoved;
                    setLocation(newX, newY);
                }
            }
        });
    }

    private void toggleFullScreen() {
        if (isFullScreen) {
            exitFullScreen();
        } else {
            enterFullScreen();
        }
    }

    private void enterFullScreen() {
        // Store the original size before going fullscreen
        Dimension originalSize = getSize();
        
        if (graphicsDevice.isFullScreenSupported()) {
            setShape(null); // Remove rounded corners
            graphicsDevice.setFullScreenWindow(this);
        } else {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
        isFullScreen = true;
        
        // Update button positions after fullscreen
        updateWindowControlsPosition();
    }

    private void exitFullScreen() {
        if (graphicsDevice.isFullScreenSupported()) {
            graphicsDevice.setFullScreenWindow(null);
        }
        setExtendedState(JFrame.NORMAL);
        setBounds(100, 100, 1305, 741); // Restore original size
        applyRoundedCorners(30); // Restore rounded corners
        isFullScreen = false;
        
        // Update button positions after exiting fullscreen
        updateWindowControlsPosition();
        setLocationRelativeTo(null);
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        // Update title bar and controls when window is resized
        if (titleBar != null) {
            titleBar.setBounds(0, 0, width, 55);
            updateWindowControlsPosition();
        }
    }

    private void applyRoundedCorners(int cornerRadius) {
        if (!isFullScreen) {
            try {
                // Create a shape that includes the rounded rectangle
                setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
                
                // Ensure the content pane covers the entire area
                contentPane.setOpaque(true);
                contentPane.setBackground(new Color(240, 240, 240));
                
            } catch (Exception e1) {
                try {
                    Class<?> awtUtilitiesClass = Class.forName("com.sun.awt.AWTUtilities");
                    java.lang.reflect.Method setWindowShapeMethod = awtUtilitiesClass.getMethod(
                        "setWindowShape", java.awt.Window.class, java.awt.Shape.class);
                    setWindowShapeMethod.invoke(null, this, 
                        new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
                    
                    // Set background for the rounded areas
                    contentPane.setOpaque(true);
                    contentPane.setBackground(new Color(240, 240, 240));
                    
                } catch (Exception e2) {
                    System.out.println("Rounded corners not supported in this Java version");
                }
            }
        }
    }
}