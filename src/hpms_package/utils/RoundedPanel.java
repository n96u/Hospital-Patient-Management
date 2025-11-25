package hpms_package.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPanel extends JPanel {
    private Color backgroundColor = Color.WHITE;
    private Color borderColor = new Color(200, 200, 200);
    private int cornerRadius = 20;
    private int borderThickness = 1;
    private boolean paintBorder = true;
    
    public RoundedPanel() {
        super();
        setOpaque(false);
    }
    
    public RoundedPanel(LayoutManager layout) {
        super(layout);
        setOpaque(false);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Paint background
        g2.setColor(backgroundColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        // Paint border
        if (paintBorder && borderThickness > 0) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(borderThickness));
            g2.drawRoundRect(borderThickness / 2, borderThickness / 2, 
                           getWidth() - borderThickness, getHeight() - borderThickness, 
                           cornerRadius, cornerRadius);
        }
        
        g2.dispose();
        super.paintComponent(g);
    }
    
    @Override
    public void setBackground(Color bg) {
        this.backgroundColor = bg;
        repaint();
    }
    
    // ===== SETTER METHODS FOR CUSTOMIZATION =====
    
    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        repaint();
    }
    
    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }
    
    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }
    
    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint();
    }
    
    public void setPaintBorder(boolean paintBorder) {
        this.paintBorder = paintBorder;
        repaint();
    }
    
    // ===== GETTER METHODS =====
    
    public Color getBackgroundColor() {
        return backgroundColor;
    }
    
    public Color getBorderColor() {
        return borderColor;
    }
    
    public int getCornerRadius() {
        return cornerRadius;
    }
    
    public int getBorderThickness() {
        return borderThickness;
    }
    
    public boolean isPaintBorder() {
        return paintBorder;
    }
    
    // ===== QUICK STYLE METHODS =====
    
    public void setCardStyle() {
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(220, 220, 220));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setElevatedCardStyle() {
        setBackgroundColor(Color.WHITE);
        setBorderColor(new Color(240, 240, 240));
        setCornerRadius(16);
        setBorderThickness(0);
        setPaintBorder(false);
    }
    
    public void setPrimaryStyle() {
        setBackgroundColor(new Color(41, 128, 185));
        setBorderColor(new Color(30, 100, 160));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setSuccessStyle() {
        setBackgroundColor(new Color(39, 174, 96));
        setBorderColor(new Color(30, 150, 80));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setWarningStyle() {
        setBackgroundColor(new Color(230, 126, 34));
        setBorderColor(new Color(200, 100, 20));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setDangerStyle() {
        setBackgroundColor(new Color(231, 76, 60));
        setBorderColor(new Color(200, 60, 50));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setDarkStyle() {
        setBackgroundColor(new Color(60, 60, 60));
        setBorderColor(new Color(40, 40, 40));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    public void setLightStyle() {
        setBackgroundColor(new Color(250, 250, 250));
        setBorderColor(new Color(220, 220, 220));
        setCornerRadius(12);
        setBorderThickness(1);
        setPaintBorder(true);
    }
    
    // ===== SHAPE SUPPORT FOR UNDECORATED WINDOWS =====
    
    public RoundRectangle2D getRoundedShape() {
        return new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
    }
}