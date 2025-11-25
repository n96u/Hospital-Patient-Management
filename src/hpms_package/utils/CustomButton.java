package hpms_package.utils;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class CustomButton extends JButton {
    private int cornerRadius = 10;
    
    // Constructors
    public CustomButton() {
        super();
        initialize();
    }
    
    public CustomButton(String text) {
        super(text);
        initialize();
    }
    
    public CustomButton(String text, int cornerRadius) {
        super(text);
        this.cornerRadius = cornerRadius;
        initialize();
    }
    
    private void initialize() {
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        
        // Use default button colors and behavior
        setForeground(Color.BLACK);
        setBackground(Color.WHITE);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Create rounded rectangle
        RoundRectangle2D roundedRect = new RoundRectangle2D.Float(
            0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius
        );
        
        // Fill background with default button color
        g2.setColor(getBackground());
        g2.fill(roundedRect);
        
        g2.dispose();
        
        // Paint text and default button behavior
        super.paintComponent(g);
    }
    
    @Override
    protected void paintBorder(Graphics g) {
        // No border painting - we handle everything in paintComponent
    }
    
    // Getter and setter for corner radius
    public int getCornerRadius() {
        return cornerRadius;
    }
    
    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }
}