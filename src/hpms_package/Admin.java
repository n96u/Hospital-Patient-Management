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
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import java.awt.Rectangle;
import javax.swing.JTextField;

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
    
    // Title bar labels
    private JLabel lblNewLabel;
    private JLabel lblPatientManagementSystem;
    private JLabel lblNewLabel_1;
    
    // Main panels
    private JPanel patientPanel;
    private JPanel dashboardPanel;
    private JPanel staffPanel;
    private JPanel appointPanel;
    private JPanel databasePanel;
    
    // Dashboard labels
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
    
    // Sidebar components
    private JPanel panel_1;
    private JButton btnNewButton;
    
    // Scroll panes
    private JScrollPane systemAlert_scrollPane;
    private JScrollPane recentPatient_scrollPane;
    private JScrollPane recentAppointment_scrollPane;
    private JLabel lblNewLabel_4;
    private JScrollPane patientScrollPane;
    
    // Staff panel labels
    private JLabel lblNewLabel_2_2;
    private JLabel lblNewLabel_3_2;
    private JLabel lblNewLabel_5;
    private JLabel lblNewLabel_24;
    private JLabel lblNewLabel_25;
    private JScrollPane staffScrollPane;
    private JScrollPane appointScrollPane;
    private JTextField txtMedicinesHave;
    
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
                dashboardPanel.requestFocusInWindow();
                break;
            case PATIENT:
                patientPanel.setVisible(true);
                patientPanel.setEnabled(true);
                patientPanel.requestFocusInWindow();
                break;
            case STAFF:
                staffPanel.setVisible(true);
                staffPanel.setEnabled(true);
                staffPanel.requestFocusInWindow();
                break;
            case APPOINTMENT:
                appointPanel.setVisible(true);
                appointPanel.setEnabled(true);
                appointPanel.requestFocusInWindow();
                break;
            case DATABASE:
                databasePanel.setVisible(true);
                databasePanel.setEnabled(true);
                databasePanel.requestFocusInWindow();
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
        createDashboardPanel();
        createPatientPanel();
        createStaffPanel();
        createAppointmentPanel();
        createDatabasePanel();
        
        // Initialize panel visibility - only dashboard should be visible initially
        switchToPanel(PanelType.DASHBOARD);
    }

    // ========== TITLE BAR ==========
    private void createTitleBar() {
        titleBar = new JPanel();
        titleBar.setBorder(new MatteBorder(0, 0, 1, 0, new Color(138, 138, 138)));
        titleBar.setBackground(new Color(255, 255, 255));
        titleBar.setBounds(0, 0, 1305, 55);
        titleBar.setLayout(null);
        contentPane.add(titleBar);

        createWindowControls();
        setupTitleBarDrag(titleBar);
        
        lblNewLabel = new JLabel("MediCare Hospital");
        lblNewLabel.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel.setBounds(58, 0, 212, 35);
        titleBar.add(lblNewLabel);
        
        lblPatientManagementSystem = new JLabel("Patient Management System");
        lblPatientManagementSystem.setForeground(new Color(92, 92, 92));
        lblPatientManagementSystem.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblPatientManagementSystem.setBounds(58, 28, 193, 22);
        titleBar.add(lblPatientManagementSystem);
        
        lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon(Admin.class.getResource("/imgs/HPLOGOV2.png")));
        lblNewLabel_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_1.setBounds(10, 0, 48, 55);
        titleBar.add(lblNewLabel_1);
    }

    // ========== SIDEBAR ==========
    private void createSidebar() {
        RoundedPanel sideBar = new RoundedPanel();
        sideBar.setBorderColor(new Color(200, 200, 200));
        sideBar.setBorder(new MatteBorder(0, 0, 1, 1, (Color) new Color(200, 200, 200)));
        sideBar.setBackground(new Color(255, 255, 255));
        sideBar.setBounds(0, 45, 211, 696);
        contentPane.add(sideBar);
        sideBar.setLayout(null);
        
        SideBarButton dashboardButton = new SideBarButton("Dashboard", new ImageIcon(Admin.class.getResource("/imgs/dashboard.png")));
        dashboardButton.setBounds(10, 24, 191, 51);
        dashboardButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                switchToPanel(PanelType.DASHBOARD);
            }
        });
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
                // Logout functionality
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
    }

    // ========== DASHBOARD PANEL ==========
    private void createDashboardPanel() {
        dashboardPanel = new JPanel();
        dashboardPanel.setBorder(new MatteBorder(0, 1, 0, 0, (Color) new Color(200, 200, 200)));
        dashboardPanel.setBackground(new Color(245, 245, 245));
        dashboardPanel.setBounds(210, 56, 1095, 685);
        contentPane.add(dashboardPanel);
        dashboardPanel.setLayout(null);
        
        JLabel lblNewLabel_2 = new JLabel("Dashboard Overview");
        lblNewLabel_2.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_2.setBounds(20, 11, 273, 32);
        dashboardPanel.add(lblNewLabel_2);
        
        lblNewLabel_3 = new JLabel("Real-time Hospital Statistic");
        lblNewLabel_3.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_3.setBounds(20, 44, 273, 21);
        dashboardPanel.add(lblNewLabel_3);
        
        createDashboardCards();
        createDashboardScrollPanes();
    }

    private void createDashboardCards() {
        // Card 1 - Total Patient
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
        
        // Card 2 - Active Staff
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
        
        // Card 3 - Appointments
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
        
        // Card 4 - Revenue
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
        
        // Card 5 - Medicine Inventory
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
        
        // Card 6 - Queue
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
    }

    private void createDashboardScrollPanes() {
        systemAlert_scrollPane = new JScrollPane();
        systemAlert_scrollPane.setBorder(null);
        systemAlert_scrollPane.setBackground(new Color(254, 247, 237));
        systemAlert_scrollPane.setBounds(22, 339, 1051, 110);
        dashboardPanel.add(systemAlert_scrollPane);
        
        RoundedPanel systemAlert_Panel = new RoundedPanel();
        systemAlert_Panel.setBackground(new Color(254, 247, 237));
        systemAlert_scrollPane.setViewportView(systemAlert_Panel);
        systemAlert_Panel.setLayout(null);
        
        JLabel lblNewLabel_32 = new JLabel("⚠️ System Alert");
        lblNewLabel_32.setForeground(new Color(255, 97, 51));
        lblNewLabel_32.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_32.setBounds(10, 11, 114, 14);
        systemAlert_Panel.add(lblNewLabel_32);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        scrollPane.setBounds(20, 33, 1021, 66);
        systemAlert_Panel.add(scrollPane);
        
        txtMedicinesHave = new JTextField();
        txtMedicinesHave.setForeground(new Color(255, 97, 51));
        txtMedicinesHave.setText("1 medicine(s) have low stock (below 50 units)");
        txtMedicinesHave.setEditable(false);
        txtMedicinesHave.setHorizontalAlignment(SwingConstants.LEFT);
        txtMedicinesHave.setFont(new Font("SansSerif", Font.PLAIN, 12));
        txtMedicinesHave.setBorder(new EmptyBorder(0, 0, 0, 0));
        txtMedicinesHave.setBackground(new Color(254, 247, 237));
        scrollPane.setViewportView(txtMedicinesHave);
        txtMedicinesHave.setColumns(10);
        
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

    // ========== PATIENT PANEL ==========
    private void createPatientPanel() {
        patientPanel = new JPanel();
        patientPanel.setBackground(new Color(245, 245, 245));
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
        
        RoundedPanel patientPanel2 = new RoundedPanel();
        patientPanel2.setBackground(new Color(255, 255, 255));
        patientPanel2.setBounds(20, 76, 1065, 598);
        patientPanel.add(patientPanel2);
        patientPanel2.setLayout(null);
        
        RoundedTextField searchBar1 = new RoundedTextField();
        searchBar1.setBorderColor(new Color(128, 128, 128));
        searchBar1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBar1.setPlaceholder("Search by Name, or ID");
        searchBar1.setLeftIcon(new ImageIcon(Admin.class.getResource("/imgs/search.png")));
        searchBar1.setBounds(23, 22, 635, 38);
        patientPanel2.add(searchBar1);
        searchBar1.setColumns(10);
        
        RoundedComboBox<String> comboBox1 = new RoundedComboBox<>();
        comboBox1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboBox1.setBounds(668, 22, 155, 38);
        comboBox1.addItem("All Status");
        comboBox1.addItem("Admitted");
        comboBox1.addItem("Outpatient");
        comboBox1.addItem("Discharged");
        comboBox1.setMinimalStyle();
        patientPanel2.add(comboBox1);
        
        patientScrollPane = new JScrollPane();
        patientScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        patientScrollPane.setOpaque(false);
        patientScrollPane.setBounds(23, 71, 1020, 493);
        patientPanel2.add(patientScrollPane);
        
        DefaultTableModel model = new DefaultTableModel();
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
        
        RoundedPanel appointPanel3_1 = new RoundedPanel();
        appointPanel3_1.setBorderColor(new Color(180, 180, 180));
        appointPanel3_1.setBorder(new EmptyBorder(0, 0, 0, 0));
        appointPanel3_1.setLayout(null);
        appointPanel3_1.setCornerRadius(15);
        appointPanel3_1.setBackgroundColor(new Color(248, 248, 248));
        appointPanel3_1.setBackground(new Color(248, 248, 248));
        appointPanel3_1.setBounds(833, 22, 210, 38);
        patientPanel2.add(appointPanel3_1);
        
        CustomButton patientAdd_button = new CustomButton("Add Patient");
        patientAdd_button.setBounds(10, 9, 55, 20);
        appointPanel3_1.add(patientAdd_button);
        patientAdd_button.setForeground(new Color(0, 0, 0));
        patientAdd_button.setText("Add");
        patientAdd_button.setOpaque(false);
        patientAdd_button.setMargin(new Insets(2, 2, 2, 2));
        patientAdd_button.setIconTextGap(1);
        patientAdd_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientAdd_button.setBackground(new Color(192, 192, 192));
        
        CustomButton patientUpdate_button = new CustomButton("Add Patient");
        patientUpdate_button.setBounds(78, 9, 55, 20);
        appointPanel3_1.add(patientUpdate_button);
        patientUpdate_button.setForeground(new Color(0, 0, 0));
        patientUpdate_button.setText("Update");
        patientUpdate_button.setOpaque(false);
        patientUpdate_button.setMargin(new Insets(2, 2, 2, 2));
        patientUpdate_button.setIconTextGap(1);
        patientUpdate_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientUpdate_button.setBackground(new Color(192, 192, 192));
        
        CustomButton patientDelete_button = new CustomButton("Add Patient");
        patientDelete_button.setBounds(145, 9, 55, 20);
        appointPanel3_1.add(patientDelete_button);
        patientDelete_button.setForeground(new Color(0, 0, 0));
        patientDelete_button.setText("Delete");
        patientDelete_button.setOpaque(false);
        patientDelete_button.setMargin(new Insets(2, 2, 2, 2));
        patientDelete_button.setIconTextGap(1);
        patientDelete_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        patientDelete_button.setBackground(new Color(192, 192, 192));
    }

    // ========== STAFF PANEL ==========
    private void createStaffPanel() {
        staffPanel = new JPanel();
        staffPanel.setBackground(new Color(245, 245, 245));
        staffPanel.setEnabled(false);
        staffPanel.setBounds(210, 56, 1095, 685);
        contentPane.add(staffPanel);
        staffPanel.setLayout(null);
        
        lblNewLabel_2_2 = new JLabel("Staff Management");
        lblNewLabel_2_2.setBounds(21, 11, 273, 32);
        lblNewLabel_2_2.setFont(new Font("SansSerif", Font.PLAIN, 24));
        staffPanel.add(lblNewLabel_2_2);
        
        lblNewLabel_3_2 = new JLabel("Mange Hospital Staff and Accounts");
        lblNewLabel_3_2.setBounds(21, 44, 273, 21);
        lblNewLabel_3_2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        staffPanel.add(lblNewLabel_3_2);
        
        RoundedPanel staffPanel2 = new RoundedPanel();
        staffPanel2.setBounds(21, 76, 1064, 467);
        staffPanel2.setBackground(new Color(255, 255, 255));
        staffPanel.add(staffPanel2);
        staffPanel2.setLayout(null);
        
        RoundedTextField searchBar2 = new RoundedTextField();
        searchBar2.setPlaceholder("Search by Name, or ID");
        searchBar2.setLeftIcon(new ImageIcon(Admin.class.getResource("/imgs/search.png")));
        searchBar2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBar2.setBounds(22, 20, 640, 38);
        staffPanel2.add(searchBar2);
        
        RoundedComboBox<String> comboBox2 = new RoundedComboBox<String>();
        comboBox2.setBorderColor(new Color(128, 128, 128));
        comboBox2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboBox2.setBounds(672, 20, 155, 38);
        comboBox2.addItem("All Roles");
        comboBox2.addItem("Doctor");
        comboBox2.addItem("Nurse");
        comboBox2.addItem("Receptionist");
        comboBox2.setMinimalStyle();
        staffPanel2.add(comboBox2);
        
        staffScrollPane = new JScrollPane();
        staffScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        staffScrollPane.setOpaque(false);
        staffScrollPane.setBounds(22, 70, 1017, 364);
        staffPanel2.add(staffScrollPane);
        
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
        ListSelectionModel selectionModel2 = staffTable.getSelectionModel();
        staffScrollPane.setViewportView(staffTable);
        staffScrollPane.getViewport().setBackground(Color.WHITE);
        
        RoundedPanel panel_3 = new RoundedPanel();
        panel_3.setLayout(null);
        panel_3.setCornerRadius(15);
        panel_3.setBackground(new Color(248, 248, 248));
        panel_3.setBounds(837, 20, 203, 38);
        staffPanel2.add(panel_3);
        
        CustomButton staffAdd_button = new CustomButton("Add Patient");
        staffAdd_button.setBounds(10, 9, 55, 20);
        panel_3.add(staffAdd_button);
        staffAdd_button.setForeground(new Color(0, 0, 0));
        staffAdd_button.setText("Add");
        staffAdd_button.setOpaque(false);
        staffAdd_button.setMargin(new Insets(2, 2, 2, 2));
        staffAdd_button.setIconTextGap(1);
        staffAdd_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffAdd_button.setBackground(new Color(192, 192, 192));
        
        CustomButton staffEdit_button = new CustomButton("Add Patient");
        staffEdit_button.setBounds(75, 9, 55, 20);
        panel_3.add(staffEdit_button);
        staffEdit_button.setForeground(new Color(0, 0, 0));
        staffEdit_button.setText("Edit");
        staffEdit_button.setOpaque(false);
        staffEdit_button.setMargin(new Insets(2, 2, 2, 2));
        staffEdit_button.setIconTextGap(1);
        staffEdit_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffEdit_button.setBackground(new Color(192, 192, 192));
        
        CustomButton staffDelete_button = new CustomButton("Add Patient");
        staffDelete_button.setBounds(140, 9, 55, 20);
        panel_3.add(staffDelete_button);
        staffDelete_button.setForeground(new Color(0, 0, 0));
        staffDelete_button.setText("Delete");
        staffDelete_button.setOpaque(false);
        staffDelete_button.setMargin(new Insets(2, 2, 2, 2));
        staffDelete_button.setIconTextGap(1);
        staffDelete_button.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffDelete_button.setBackground(new Color(192, 192, 192));
        
        RoundedPanel staffPanel3 = new RoundedPanel();
        staffPanel3.setBounds(21, 554, 1064, 120);
        staffPanel3.setBackground(new Color(244, 250, 251));
        staffPanel.add(staffPanel3);
        staffPanel3.setLayout(null);
        
        RoundedPanel panel_6 = new RoundedPanel();
        panel_6.setBackground(new Color(255, 255, 255));
        panel_6.setBounds(20, 34, 248, 75);
        staffPanel3.add(panel_6);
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
        staffPanel3.add(lblNewLabel_5);
        
        RoundedPanel panel_6_1 = new RoundedPanel();
        panel_6_1.setLayout(null);
        panel_6_1.setBackground(Color.WHITE);
        panel_6_1.setBounds(278, 34, 248, 75);
        staffPanel3.add(panel_6_1);
        
        JLabel lblNewLabel_24_1 = new JLabel("Doctors");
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
        staffPanel3.add(panel_6_1_1);
        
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
        staffPanel3.add(panel_6_1_1_1);
        
        JLabel lblNewLabel_24_1_1_1 = new JLabel("Receptionist");
        lblNewLabel_24_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_24_1_1_1.setBounds(10, 11, 83, 14);
        panel_6_1_1_1.add(lblNewLabel_24_1_1_1);
        
        JLabel lblNewLabel_25_1_1_1 = new JLabel("4");
        lblNewLabel_25_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_25_1_1_1.setBounds(10, 26, 112, 38);
        panel_6_1_1_1.add(lblNewLabel_25_1_1_1);
    }

    // ========== APPOINTMENT PANEL ==========
    private void createAppointmentPanel() {
        appointPanel = new JPanel();
        appointPanel.setBackground(new Color(245, 245, 245));
        appointPanel.setEnabled(false);
        appointPanel.setBounds(210, 57, 1095, 684);
        contentPane.add(appointPanel);
        appointPanel.setLayout(null);
        
        JLabel lblNewLabel_2_2_1 = new JLabel("Appointment Management");
        lblNewLabel_2_2_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_2_2_1.setBounds(20, 11, 312, 32);
        appointPanel.add(lblNewLabel_2_2_1);
        
        JLabel lblNewLabel_3_2_1 = new JLabel("Schedule and manage patient appointments");
        lblNewLabel_3_2_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_3_2_1.setBounds(20, 44, 312, 21);
        appointPanel.add(lblNewLabel_3_2_1);
        
        RoundedPanel appointPanel2 = new RoundedPanel();
        appointPanel2.setBackground(new Color(255, 255, 255));
        appointPanel2.setBounds(20, 76, 1065, 597);
        appointPanel.add(appointPanel2);
        appointPanel2.setLayout(null);
        
        RoundedTextField searchBar3 = new RoundedTextField();
        searchBar3.setPlaceholder("Search by patient, doctor, or appointment ID...");
        searchBar3.setLeftIcon(new ImageIcon(Admin.class.getResource("/imgs/search.png")));
        searchBar3.setFont(new Font("SansSerif", Font.PLAIN, 14));
        searchBar3.setColumns(10);
        searchBar3.setBorderColor(Color.GRAY);
        searchBar3.setBounds(21, 22, 635, 38);
        appointPanel2.add(searchBar3);
        
        RoundedComboBox<String> comboBox3 = new RoundedComboBox<String>();
        comboBox3.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboBox3.addItem("All Status");
        comboBox3.addItem("Scheduled");
        comboBox3.addItem("Completed");
        comboBox3.addItem("Cancelled");
        comboBox3.addItem("Re-Scheduled");
        comboBox3.setBounds(666, 22, 155, 38);
        appointPanel2.add(comboBox3);
        
        appointScrollPane = new JScrollPane();
        appointScrollPane.setOpaque(false);
        appointScrollPane.setBorder(new EmptyBorder(0, 0, 0, 0));
        appointScrollPane.setBounds(21, 71, 1020, 511);
        appointPanel2.add(appointScrollPane);
        
        DefaultTableModel model2 = new DefaultTableModel();
        CustomTable appointTable_1 = new CustomTable(model2);
        appointTable_1.setModel(new DefaultTableModel(
            new Object[][] {
                {null, null, null, null, null, null},
            },
            new String[] {
                "Appointment ID", "Patient Name", "Doctor", "Data & Time", "Status", "Notes"
            }
        ) {
            Class[] columnTypes = new Class[] {
                Integer.class, String.class, String.class, String.class, String.class, String.class
            };
            public Class getColumnClass(int columnIndex) {
                return columnTypes[columnIndex];
            }
            boolean[] columnEditables = new boolean[] {
                false, false, false, false, false, false
            };
            public boolean isCellEditable(int row, int column) {
                return columnEditables[column];
            }
        });
        appointTable_1.getColumnModel().getColumn(0).setResizable(false);
        appointTable_1.getColumnModel().getColumn(0).setPreferredWidth(92);
        appointTable_1.getColumnModel().getColumn(1).setResizable(false);
        appointTable_1.getColumnModel().getColumn(1).setPreferredWidth(170);
        appointTable_1.getColumnModel().getColumn(2).setResizable(false);
        appointTable_1.getColumnModel().getColumn(2).setPreferredWidth(160);
        appointTable_1.getColumnModel().getColumn(3).setPreferredWidth(155);
        appointTable_1.getColumnModel().getColumn(4).setPreferredWidth(88);
        appointTable_1.getColumnModel().getColumn(5).setResizable(false);
        appointTable_1.getColumnModel().getColumn(5).setPreferredWidth(152);
        appointScrollPane.setViewportView(appointTable_1);
        appointScrollPane.getViewport().setBackground(Color.WHITE);
        
        RoundedPanel appointPanel3 = new RoundedPanel();
        appointPanel3.setBackgroundColor(new Color(248, 248, 248));
        appointPanel3.setCornerRadius(15);
        appointPanel3.setBackground(new Color(248, 248, 248));
        appointPanel3.setBounds(831, 22, 210, 38);
        appointPanel2.add(appointPanel3);
        appointPanel3.setLayout(null);
        
        CustomButton staffDelete_button_1 = new CustomButton("Add Patient");
        staffDelete_button_1.setBounds(147, 9, 55, 20);
        appointPanel3.add(staffDelete_button_1);
        staffDelete_button_1.setText("Delete");
        staffDelete_button_1.setOpaque(false);
        staffDelete_button_1.setMargin(new Insets(2, 2, 2, 2));
        staffDelete_button_1.setIconTextGap(1);
        staffDelete_button_1.setForeground(Color.BLACK);
        staffDelete_button_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffDelete_button_1.setBackground(Color.LIGHT_GRAY);
        
        CustomButton staffEdit_button_1 = new CustomButton("Add Patient");
        staffEdit_button_1.setBounds(79, 9, 55, 20);
        appointPanel3.add(staffEdit_button_1);
        staffEdit_button_1.setText("View");
        staffEdit_button_1.setOpaque(false);
        staffEdit_button_1.setMargin(new Insets(2, 2, 2, 2));
        staffEdit_button_1.setIconTextGap(1);
        staffEdit_button_1.setForeground(Color.BLACK);
        staffEdit_button_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffEdit_button_1.setBackground(Color.LIGHT_GRAY);
        
        CustomButton staffAdd_button_1 = new CustomButton("Add Patient");
        staffAdd_button_1.setBounds(10, 9, 55, 20);
        appointPanel3.add(staffAdd_button_1);
        staffAdd_button_1.setText("Add");
        staffAdd_button_1.setOpaque(false);
        staffAdd_button_1.setMargin(new Insets(2, 2, 2, 2));
        staffAdd_button_1.setIconTextGap(1);
        staffAdd_button_1.setForeground(Color.BLACK);
        staffAdd_button_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        staffAdd_button_1.setBackground(Color.LIGHT_GRAY);
        databasePanel = new JPanel();
        databasePanel.setBorder(new MatteBorder(0, 1, 0, 0, (Color) new Color(0, 0, 0)));
        databasePanel.setBackground(new Color(245, 245, 245));
        databasePanel.setEnabled(false);
        databasePanel.setBounds(210, 56, 1095, 685);
        contentPane.add(databasePanel);
        databasePanel.setLayout(null);
        
        JLabel lblNewLabel_2_1 = new JLabel("Database Management");
        lblNewLabel_2_1.setFont(new Font("SansSerif", Font.PLAIN, 24));
        lblNewLabel_2_1.setBounds(20, 11, 273, 32);
        databasePanel.add(lblNewLabel_2_1);
        
        JLabel lblNewLabel_3_1 = new JLabel("Backup and restore system data");
        lblNewLabel_3_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_3_1.setBounds(20, 44, 273, 21);
        databasePanel.add(lblNewLabel_3_1);
        
        RoundedPanel panel = new RoundedPanel();
        panel.setBackground(new Color(255, 255, 255));
        panel.setBounds(20, 76, 520, 168);
        databasePanel.add(panel);
        panel.setLayout(null);
        
        JLabel lblNewLabel_26 = new JLabel("Backup Database");
        lblNewLabel_26.setIcon(new ImageIcon(Admin.class.getResource("/imgs/download.png")));
        lblNewLabel_26.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_26.setBounds(10, 11, 160, 23);
        panel.add(lblNewLabel_26);
        
        JLabel lblNewLabel_27 = new JLabel("<html>Download a complete backupo of all system data including patients, staff, appointments, medicines, billings, and EMR records</html>");
        lblNewLabel_27.setHorizontalAlignment(SwingConstants.LEFT);
        lblNewLabel_27.setHorizontalTextPosition(SwingConstants.LEFT);
        lblNewLabel_27.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_27.setBounds(10, 46, 500, 45);
        panel.add(lblNewLabel_27);
        
        CustomButton btnNewButton_1 = new CustomButton("Download Backup");
        btnNewButton_1.setIcon(new ImageIcon(Admin.class.getResource("/imgs/white_download.png")));
        btnNewButton_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnNewButton_1.setForeground(new Color(255, 255, 255));
        btnNewButton_1.setBackground(new Color(0, 0, 0));
        btnNewButton_1.setBounds(10, 92, 500, 33);
        panel.add(btnNewButton_1);
        
        CustomButton btnNewButton_1_2 = new CustomButton("Download Backup");
        btnNewButton_1_2.setHorizontalAlignment(SwingConstants.LEFT);
        btnNewButton_1_2.setText("❗ Regular backups ensure data safety and recovery capability.");
        btnNewButton_1_2.setForeground(new Color(0, 64, 128));
        btnNewButton_1_2.setFont(new Font("SansSerif", Font.PLAIN, 10));
        btnNewButton_1_2.setBackground(new Color(226, 237, 254));
        btnNewButton_1_2.setBounds(10, 134, 500, 23);
        panel.add(btnNewButton_1_2);
        
        RoundedPanel panel_2 = new RoundedPanel();
        panel_2.setBackground(new Color(255, 255, 255));
        panel_2.setBounds(565, 76, 520, 168);
        databasePanel.add(panel_2);
        panel_2.setLayout(null);
        
        JLabel lblNewLabel_26_1 = new JLabel("Respore Database");
        lblNewLabel_26_1.setIcon(new ImageIcon(Admin.class.getResource("/imgs/upload.png")));
        lblNewLabel_26_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_26_1.setBounds(10, 11, 160, 23);
        panel_2.add(lblNewLabel_26_1);
        
        JLabel lblNewLabel_27_1 = new JLabel("Restore system data from a previous backup file. This will replace all current data.");
        lblNewLabel_27_1.setHorizontalTextPosition(SwingConstants.LEFT);
        lblNewLabel_27_1.setHorizontalAlignment(SwingConstants.LEFT);
        lblNewLabel_27_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_27_1.setBounds(10, 46, 500, 45);
        panel_2.add(lblNewLabel_27_1);
        
        CustomButton btnNewButton_1_1 = new CustomButton("Download Backup");
        btnNewButton_1_1.setBorder(null);
        btnNewButton_1_1.setBounds(new Rectangle(1, 1, 1, 1));
        btnNewButton_1_1.setText("Upload & Restore");
        btnNewButton_1_1.setIcon(new ImageIcon(Admin.class.getResource("/imgs/upload.png")));
        btnNewButton_1_1.setForeground(new Color(0, 0, 0));
        btnNewButton_1_1.setFont(new Font("SansSerif", Font.PLAIN, 14));
        btnNewButton_1_1.setBackground(new Color(224, 224, 224));
        btnNewButton_1_1.setBounds(10, 92, 500, 33);
        panel_2.add(btnNewButton_1_1);
        
        CustomButton btnNewButton_1_2_1 = new CustomButton("Download Backup");
        btnNewButton_1_2_1.setText(" ⚠️ Warning: This action will replace all existing data. Make sure to backup current data first");
        btnNewButton_1_2_1.setHorizontalAlignment(SwingConstants.LEFT);
        btnNewButton_1_2_1.setForeground(new Color(128, 0, 0));
        btnNewButton_1_2_1.setFont(new Font("SansSerif", Font.PLAIN, 10));
        btnNewButton_1_2_1.setBackground(new Color(255, 225, 225));
        btnNewButton_1_2_1.setBounds(10, 136, 500, 23);
        panel_2.add(btnNewButton_1_2_1);
        
        RoundedPanel panel_3 = new RoundedPanel();
        panel_3.setBackground(new Color(255, 255, 255));
        panel_3.setBounds(20, 252, 1065, 253);
        databasePanel.add(panel_3);
        panel_3.setLayout(null);
        
        JLabel lblNewLabel_26_2 = new JLabel("Database Statistic");
        lblNewLabel_26_2.setIcon(new ImageIcon(Admin.class.getResource("/imgs/database.png")));
        lblNewLabel_26_2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_26_2.setBounds(10, 11, 160, 23);
        panel_3.add(lblNewLabel_26_2);
        
        RoundedPanel panel_4 = new RoundedPanel();
        panel_4.setBackground(new Color(248, 250, 251));
        panel_4.setBounds(30, 45, 235, 59);
        panel_3.add(panel_4);
        panel_4.setLayout(null);
        
        JLabel lblNewLabel_28 = new JLabel("●");
        lblNewLabel_28.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28.setForeground(new Color(0, 0, 160));
        lblNewLabel_28.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28.setBounds(0, 0, 31, 59);
        panel_4.add(lblNewLabel_28);
        
        JLabel lblNewLabel_29 = new JLabel("Patients");
        lblNewLabel_29.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29.setBounds(34, 0, 75, 24);
        panel_4.add(lblNewLabel_29);
        
        JLabel lblNewLabel_30 = new JLabel("3");
        lblNewLabel_30.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30.setBounds(34, 17, 98, 42);
        panel_4.add(lblNewLabel_30);
        
        RoundedPanel panel_4_1 = new RoundedPanel();
        panel_4_1.setLayout(null);
        panel_4_1.setBackground(new Color(248, 250, 251));
        panel_4_1.setBounds(30, 115, 235, 59);
        panel_3.add(panel_4_1);
        
        JLabel lblNewLabel_28_1 = new JLabel("●");
        lblNewLabel_28_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_1.setForeground(new Color(0, 128, 64));
        lblNewLabel_28_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_1.setBounds(0, 0, 31, 59);
        panel_4_1.add(lblNewLabel_28_1);
        
        JLabel lblNewLabel_29_1 = new JLabel("Billings");
        lblNewLabel_29_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_1.setBounds(34, 0, 75, 24);
        panel_4_1.add(lblNewLabel_29_1);
        
        JLabel lblNewLabel_30_1 = new JLabel("1");
        lblNewLabel_30_1.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_1.setBounds(34, 17, 98, 42);
        panel_4_1.add(lblNewLabel_30_1);
        
        RoundedPanel panel_4_1_1 = new RoundedPanel();
        panel_4_1_1.setLayout(null);
        panel_4_1_1.setBackground(new Color(248, 250, 251));
        panel_4_1_1.setBounds(291, 115, 235, 59);
        panel_3.add(panel_4_1_1);
        
        JLabel lblNewLabel_28_1_1 = new JLabel("●");
        lblNewLabel_28_1_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_1_1.setForeground(new Color(0, 255, 255));
        lblNewLabel_28_1_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_1_1.setBounds(0, 0, 31, 59);
        panel_4_1_1.add(lblNewLabel_28_1_1);
        
        JLabel lblNewLabel_29_1_1 = new JLabel("Queue Items");
        lblNewLabel_29_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_1_1.setBounds(34, 0, 75, 24);
        panel_4_1_1.add(lblNewLabel_29_1_1);
        
        JLabel lblNewLabel_30_1_1 = new JLabel("2");
        lblNewLabel_30_1_1.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_1_1.setBounds(34, 17, 98, 42);
        panel_4_1_1.add(lblNewLabel_30_1_1);
        
        RoundedPanel panel_4_2 = new RoundedPanel();
        panel_4_2.setLayout(null);
        panel_4_2.setBackground(new Color(248, 250, 251));
        panel_4_2.setBounds(291, 45, 235, 59);
        panel_3.add(panel_4_2);
        
        JLabel lblNewLabel_28_2 = new JLabel("●");
        lblNewLabel_28_2.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_2.setForeground(new Color(0, 255, 0));
        lblNewLabel_28_2.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_2.setBounds(0, 0, 31, 59);
        panel_4_2.add(lblNewLabel_28_2);
        
        JLabel lblNewLabel_29_2 = new JLabel("Staff");
        lblNewLabel_29_2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_2.setBounds(34, 0, 75, 24);
        panel_4_2.add(lblNewLabel_29_2);
        
        JLabel lblNewLabel_30_2 = new JLabel("4");
        lblNewLabel_30_2.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_2.setBounds(34, 17, 98, 42);
        panel_4_2.add(lblNewLabel_30_2);
        
        RoundedPanel panel_4_1_1_1 = new RoundedPanel();
        panel_4_1_1_1.setLayout(null);
        panel_4_1_1_1.setBackground(new Color(248, 250, 251));
        panel_4_1_1_1.setBounds(552, 115, 235, 59);
        panel_3.add(panel_4_1_1_1);
        
        JLabel lblNewLabel_28_1_1_1 = new JLabel("●");
        lblNewLabel_28_1_1_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_1_1_1.setForeground(new Color(128, 0, 255));
        lblNewLabel_28_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_1_1_1.setBounds(0, 0, 31, 59);
        panel_4_1_1_1.add(lblNewLabel_28_1_1_1);
        
        JLabel lblNewLabel_29_1_1_1 = new JLabel("EMR Records");
        lblNewLabel_29_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_1_1_1.setBounds(34, 0, 116, 24);
        panel_4_1_1_1.add(lblNewLabel_29_1_1_1);
        
        JLabel lblNewLabel_30_1_1_1 = new JLabel("1");
        lblNewLabel_30_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_1_1_1.setBounds(34, 17, 98, 42);
        panel_4_1_1_1.add(lblNewLabel_30_1_1_1);
        
        RoundedPanel panel_4_2_1 = new RoundedPanel();
        panel_4_2_1.setLayout(null);
        panel_4_2_1.setBackground(new Color(248, 250, 251));
        panel_4_2_1.setBounds(552, 45, 235, 59);
        panel_3.add(panel_4_2_1);
        
        JLabel lblNewLabel_28_2_1 = new JLabel("●");
        lblNewLabel_28_2_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_2_1.setForeground(new Color(255, 0, 128));
        lblNewLabel_28_2_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_2_1.setBounds(0, 0, 31, 59);
        panel_4_2_1.add(lblNewLabel_28_2_1);
        
        JLabel lblNewLabel_29_2_1 = new JLabel("Appointments");
        lblNewLabel_29_2_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_2_1.setBounds(34, 0, 116, 24);
        panel_4_2_1.add(lblNewLabel_29_2_1);
        
        JLabel lblNewLabel_30_2_1 = new JLabel("2");
        lblNewLabel_30_2_1.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_2_1.setBounds(34, 17, 98, 42);
        panel_4_2_1.add(lblNewLabel_30_2_1);
        
        RoundedPanel panel_4_2_1_1 = new RoundedPanel();
        panel_4_2_1_1.setLayout(null);
        panel_4_2_1_1.setBackground(new Color(248, 250, 251));
        panel_4_2_1_1.setBounds(808, 45, 235, 59);
        panel_3.add(panel_4_2_1_1);
        
        JLabel lblNewLabel_28_2_1_1 = new JLabel("●");
        lblNewLabel_28_2_1_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_2_1_1.setForeground(new Color(255, 128, 64));
        lblNewLabel_28_2_1_1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_2_1_1.setBounds(0, 0, 31, 59);
        panel_4_2_1_1.add(lblNewLabel_28_2_1_1);
        
        JLabel lblNewLabel_29_2_1_1 = new JLabel("Medicines");
        lblNewLabel_29_2_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_29_2_1_1.setBounds(34, 0, 75, 24);
        panel_4_2_1_1.add(lblNewLabel_29_2_1_1);
        
        JLabel lblNewLabel_30_2_1_1 = new JLabel("3");
        lblNewLabel_30_2_1_1.setFont(new Font("SansSerif", Font.PLAIN, 20));
        lblNewLabel_30_2_1_1.setBounds(34, 17, 98, 42);
        panel_4_2_1_1.add(lblNewLabel_30_2_1_1);
        
        RoundedPanel panel_4_1_2 = new RoundedPanel();
        panel_4_1_2.setLayout(null);
        panel_4_1_2.setBackground(new Color(242, 255, 242));
        panel_4_1_2.setBounds(30, 183, 1013, 59);
        panel_3.add(panel_4_1_2);
        
        JLabel lblNewLabel_28_1_2 = new JLabel("●");
        lblNewLabel_28_1_2.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_28_1_2.setForeground(new Color(128, 255, 128));
        lblNewLabel_28_1_2.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_28_1_2.setBounds(982, 0, 31, 59);
        panel_4_1_2.add(lblNewLabel_28_1_2);
        
        JLabel lblNewLabel_29_1_2 = new JLabel("Database Status");
        lblNewLabel_29_1_2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNewLabel_29_1_2.setBounds(10, 8, 149, 24);
        panel_4_1_2.add(lblNewLabel_29_1_2);
        
        JLabel lblNewLabel_30_1_2 = new JLabel("All systems operational");
        lblNewLabel_30_1_2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2.setBounds(10, 26, 396, 22);
        panel_4_1_2.add(lblNewLabel_30_1_2);
        
        RoundedPanel panel_5 = new RoundedPanel();
        panel_5.setBackground(new Color(255, 255, 255));
        panel_5.setBounds(20, 516, 1065, 157);
        databasePanel.add(panel_5);
        panel_5.setLayout(null);
        
        JLabel lblNewLabel_31 = new JLabel("Data Integrity");
        lblNewLabel_31.setFont(new Font("SansSerif", Font.PLAIN, 16));
        lblNewLabel_31.setBounds(10, 11, 118, 21);
        panel_5.add(lblNewLabel_31);
        
        RoundedPanel panel_4_1_2_1 = new RoundedPanel();
        panel_4_1_2_1.setLayout(null);
        panel_4_1_2_1.setBackground(new Color(245, 245, 245));
        panel_4_1_2_1.setBounds(26, 38, 1013, 21);
        panel_5.add(panel_4_1_2_1);
        
        JLabel lblNewLabel_30_1_2_1 = new JLabel("Last Backup");
        lblNewLabel_30_1_2_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1.setBounds(10, -1, 396, 22);
        panel_4_1_2_1.add(lblNewLabel_30_1_2_1);
        
        JLabel lblNewLabel_30_1_2_1_1 = new JLabel("Manual backup only");
        lblNewLabel_30_1_2_1_1.setHorizontalAlignment(SwingConstants.TRAILING);
        lblNewLabel_30_1_2_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_1.setBounds(716, 0, 287, 22);
        panel_4_1_2_1.add(lblNewLabel_30_1_2_1_1);
        
        RoundedPanel panel_4_1_2_1_1 = new RoundedPanel();
        panel_4_1_2_1_1.setLayout(null);
        panel_4_1_2_1_1.setBackground(new Color(245, 245, 245));
        panel_4_1_2_1_1.setBounds(26, 67, 1013, 21);
        panel_5.add(panel_4_1_2_1_1);
        
        JLabel lblNewLabel_30_1_2_1_2 = new JLabel("Data Encryption");
        lblNewLabel_30_1_2_1_2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_2.setBounds(10, -1, 396, 22);
        panel_4_1_2_1_1.add(lblNewLabel_30_1_2_1_2);
        
        JLabel lblNewLabel_30_1_2_1_1_1 = new JLabel("Active");
        lblNewLabel_30_1_2_1_1_1.setForeground(new Color(0, 255, 0));
        lblNewLabel_30_1_2_1_1_1.setHorizontalAlignment(SwingConstants.TRAILING);
        lblNewLabel_30_1_2_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_1_1.setBounds(716, 0, 287, 22);
        panel_4_1_2_1_1.add(lblNewLabel_30_1_2_1_1_1);
        
        RoundedPanel panel_4_1_2_1_1_1 = new RoundedPanel();
        panel_4_1_2_1_1_1.setLayout(null);
        panel_4_1_2_1_1_1.setBackground(new Color(245, 245, 245));
        panel_4_1_2_1_1_1.setBounds(26, 96, 1013, 21);
        panel_5.add(panel_4_1_2_1_1_1);
        
        JLabel lblNewLabel_30_1_2_1_2_1 = new JLabel("Audit Logging");
        lblNewLabel_30_1_2_1_2_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_2_1.setBounds(10, -1, 396, 22);
        panel_4_1_2_1_1_1.add(lblNewLabel_30_1_2_1_2_1);
        
        JLabel lblNewLabel_30_1_2_1_1_1_1 = new JLabel("Enabled");
        lblNewLabel_30_1_2_1_1_1_1.setForeground(new Color(0, 255, 0));
        lblNewLabel_30_1_2_1_1_1_1.setHorizontalAlignment(SwingConstants.TRAILING);
        lblNewLabel_30_1_2_1_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_1_1_1.setBounds(716, 0, 287, 22);
        panel_4_1_2_1_1_1.add(lblNewLabel_30_1_2_1_1_1_1);
        
        RoundedPanel panel_4_1_2_1_1_1_1 = new RoundedPanel();
        panel_4_1_2_1_1_1_1.setLayout(null);
        panel_4_1_2_1_1_1_1.setBackground(new Color(245, 245, 245));
        panel_4_1_2_1_1_1_1.setBounds(26, 125, 1013, 21);
        panel_5.add(panel_4_1_2_1_1_1_1);
        
        JLabel lblNewLabel_30_1_2_1_2_1_1 = new JLabel("Total Records");
        lblNewLabel_30_1_2_1_2_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_2_1_1.setBounds(10, -1, 396, 22);
        panel_4_1_2_1_1_1_1.add(lblNewLabel_30_1_2_1_2_1_1);
        
        JLabel lblNewLabel_30_1_2_1_1_1_1_1 = new JLabel("16");
        lblNewLabel_30_1_2_1_1_1_1_1.setHorizontalAlignment(SwingConstants.TRAILING);
        lblNewLabel_30_1_2_1_1_1_1_1.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblNewLabel_30_1_2_1_1_1_1_1.setBounds(716, 0, 287, 22);
        panel_4_1_2_1_1_1_1.add(lblNewLabel_30_1_2_1_1_1_1_1);
    }

    // ========== DATABASE PANEL ==========
    private void createDatabasePanel() {
        // Add database panel components as needed
    }

    // ========== WINDOW CONTROLS ==========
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
        Dimension originalSize = getSize();
        
        if (graphicsDevice.isFullScreenSupported()) {
            setShape(null);
            graphicsDevice.setFullScreenWindow(this);
        } else {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
        isFullScreen = true;
        updateWindowControlsPosition();
    }

    private void exitFullScreen() {
        if (graphicsDevice.isFullScreenSupported()) {
            graphicsDevice.setFullScreenWindow(null);
        }
        setExtendedState(JFrame.NORMAL);
        setBounds(100, 100, 1305, 741);
        applyRoundedCorners(30);
        isFullScreen = false;
        updateWindowControlsPosition();
        setLocationRelativeTo(null);
    }

    @Override
    public void setBounds(int x, int y, int width, int height) {
        super.setBounds(x, y, width, height);
        if (titleBar != null) {
            titleBar.setBounds(0, 0, width, 55);
            updateWindowControlsPosition();
        }
    }

    private void applyRoundedCorners(int cornerRadius) {
        if (!isFullScreen) {
            try {
                setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
                contentPane.setOpaque(true);
                contentPane.setBackground(new Color(240, 240, 240));
            } catch (Exception e1) {
                try {
                    Class<?> awtUtilitiesClass = Class.forName("com.sun.awt.AWTUtilities");
                    java.lang.reflect.Method setWindowShapeMethod = awtUtilitiesClass.getMethod(
                        "setWindowShape", java.awt.Window.class, java.awt.Shape.class);
                    setWindowShapeMethod.invoke(null, this, 
                        new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius));
                    contentPane.setOpaque(true);
                    contentPane.setBackground(new Color(240, 240, 240));
                } catch (Exception e2) {
                    System.out.println("Rounded corners not supported in this Java version");
                }
            }
        }
    }
}