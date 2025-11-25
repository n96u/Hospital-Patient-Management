package hpms_package.utils;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.RoundRectangle2D;

public class RoundedTextField extends JTextField {
    private int cornerRadius;
    private Color borderColor;
    private int borderThickness;
    private Color focusBorderColor;
    private Icon leftIcon;
    private int iconPadding = 5;
    private String placeholder;
    private Color placeholderColor = new Color(180, 180, 180);
    
    // Default constructor
    public RoundedTextField() {
        this(15, Color.GRAY, 2, new Color(66, 133, 244));
        initialize();
    }
    
    // Constructor with custom corner radius
    public RoundedTextField(int cornerRadius) {
        this(cornerRadius, Color.GRAY, 2, new Color(180, 180, 180));
        initialize();
    }
    
    // Full custom constructor
    public RoundedTextField(int cornerRadius, Color borderColor, int borderThickness, Color focusBorderColor) {
        super();
        this.cornerRadius = cornerRadius;
        this.borderColor = borderColor;
        this.borderThickness = borderThickness;
        this.focusBorderColor = focusBorderColor;
        initialize();
    }
    
    private void initialize() {
        // Make the background transparent since we're drawing our own
        setOpaque(false);
        
        // Add padding so text doesn't touch the rounded edges and leaves space for icon
        updateBorderPadding();
        
        // Set preferred size
        setPreferredSize(new Dimension(200, 35));
        
        // Add focus listener to handle placeholder and focus border
        addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                // Clear placeholder when focused if text is empty
                if (getText().equals(placeholder)) {
                    setText("");
                    setForeground(getOriginalForeground());
                }
                repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                // Show placeholder when focus lost and text is empty
                if (getText().isEmpty() && placeholder != null) {
                    setText(placeholder);
                    setForeground(placeholderColor);
                }
                repaint();
            }
        });
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Create rounded rectangle for the background
        RoundRectangle2D roundedRect = new RoundRectangle2D.Float(
            borderThickness / 2.0f, 
            borderThickness / 2.0f,
            getWidth() - borderThickness, 
            getHeight() - borderThickness,
            cornerRadius, 
            cornerRadius
        );
        
        // Fill the background
        g2.setColor(new Color(243, 243, 245));
        g2.fill(roundedRect);
        
        // Draw the border
        if (hasFocus()) {
            g2.setColor(new Color(203, 203, 203));
        } else {
            g2.setColor(borderColor);
        }
        g2.setStroke(new BasicStroke(borderThickness));
        g2.draw(roundedRect);
        
        // Draw the icon if set
        if (leftIcon != null) {
            int iconX = iconPadding;
            int iconY = (getHeight() - leftIcon.getIconHeight()) / 2;
            leftIcon.paintIcon(this, g2, iconX, iconY);
        }
        
        g2.dispose();
        
        // Paint the text (including placeholder)
        super.paintComponent(g);
    }
    
    @Override
    protected void paintBorder(Graphics g) {
        // Do nothing - we handle the border in paintComponent
    }
    
    private void updateBorderPadding() {
        int leftPadding = 10;
        if (leftIcon != null) {
            leftPadding = leftIcon.getIconWidth() + iconPadding * 2;
        }
        setBorder(new EmptyBorder(5, leftPadding, 5, 10));
    }
    
    // Placeholder methods
    public String getPlaceholder() {
        return placeholder;
    }
    
    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        if (getText().isEmpty() && !hasFocus() && placeholder != null) {
            setText(placeholder);
            setForeground(placeholderColor);
        }
    }
    
    public Color getPlaceholderColor() {
        return placeholderColor;
    }
    
    public void setPlaceholderColor(Color placeholderColor) {
        this.placeholderColor = placeholderColor;
        if (getText().equals(placeholder)) {
            setForeground(placeholderColor);
        }
        repaint();
    }
    
    @Override
    public void setText(String text) {
        super.setText(text);
        // If setting empty text and we have placeholder, show it (unless focused)
        if (text.isEmpty() && placeholder != null && !hasFocus()) {
            super.setText(placeholder);
            setForeground(placeholderColor);
        }
    }
    
    // Get the actual text (without placeholder)
    public String getActualText() {
        if (getText().equals(placeholder)) {
            return "";
        }
        return getText();
    }
    
    // Original foreground color storage
    private Color getOriginalForeground() {
        // Store the original foreground color when not showing placeholder
        Color original = super.getForeground();
        return original == placeholderColor ? Color.BLACK : original;
    }
    
    // Getters and setters
    public int getCornerRadius() {
        return cornerRadius;
    }
    
    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }
    
    public Color getBorderColor() {
        return borderColor;
    }
    
    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }
    
    public int getBorderThickness() {
        return borderThickness;
    }
    
    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint();
    }
    
    public Color getFocusBorderColor() {
        return focusBorderColor;
    }
    
    public void setFocusBorderColor(Color focusBorderColor) {
        this.focusBorderColor = focusBorderColor;
        repaint();
    }
    
    public Icon getLeftIcon() {
        return leftIcon;
    }
    
    public void setLeftIcon(Icon leftIcon) {
        this.leftIcon = leftIcon;
        updateBorderPadding();
        repaint();
    }
    
    public int getIconPadding() {
        return iconPadding;
    }
    
    public void setIconPadding(int iconPadding) {
        this.iconPadding = iconPadding;
        updateBorderPadding();
        repaint();
    }
}