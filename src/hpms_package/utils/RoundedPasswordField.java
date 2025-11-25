package hpms_package.utils;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPasswordField extends JPasswordField {
    private int cornerRadius = 15;
    private Color borderColor = Color.GRAY;
    private int borderThickness = 2;
    private Color focusBorderColor = new Color(66, 133, 244);
    private String placeholder;
    private Color placeholderColor = Color.GRAY;
    private Icon leftIcon;
    private int iconPadding = 5;

    // Constructors
    public RoundedPasswordField() {
        initialize();
    }

    public RoundedPasswordField(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        initialize();
    }

    public RoundedPasswordField(int cornerRadius, Color borderColor, int borderThickness, Color focusBorderColor) {
        this.cornerRadius = cornerRadius;
        this.borderColor = borderColor;
        this.borderThickness = borderThickness;
        this.focusBorderColor = focusBorderColor;
        initialize();
    }

    private void initialize() {
        setOpaque(false);
        updateBorderPadding();
        setPreferredSize(new Dimension(200, 35));
        
        // Add focus listener for placeholder
        addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (String.valueOf(getPassword()).equals(placeholder)) {
                    setText("");
                    setEchoChar('•');
                    setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (getPassword().length == 0 && placeholder != null) {
                    setText(placeholder);
                    setEchoChar((char) 0);
                    setForeground(placeholderColor);
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw rounded background
        RoundRectangle2D roundedRect = new RoundRectangle2D.Float(
            borderThickness / 2.0f, 
            borderThickness / 2.0f,
            getWidth() - borderThickness, 
            getHeight() - borderThickness,
            cornerRadius, 
            cornerRadius
        );

        g2.setColor(new Color(243, 243, 245));
        g2.fill(roundedRect);

        // Draw border
        if (hasFocus()) {
            g2.setColor(focusBorderColor);
        } else {
            g2.setColor(borderColor);
        }
        g2.setStroke(new BasicStroke(borderThickness));
        g2.draw(roundedRect);

        // Draw left icon
        if (leftIcon != null) {
            int iconX = iconPadding;
            int iconY = (getHeight() - leftIcon.getIconHeight()) / 2;
            leftIcon.paintIcon(this, g2, iconX, iconY);
        }

        g2.dispose();

        // Paint text
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        // Empty - we draw our own border
    }

    private void updateBorderPadding() {
        int leftPadding = 10;
        if (leftIcon != null) {
            leftPadding = leftIcon.getIconWidth() + iconPadding * 2;
        }
        setBorder(new EmptyBorder(5, leftPadding, 5, 10));
    }

    // Icon methods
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

    // Placeholder methods
    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        if (getPassword().length == 0 && !hasFocus() && placeholder != null) {
            setText(placeholder);
            setEchoChar((char) 0);
            setForeground(placeholderColor);
        }
    }

    public Color getPlaceholderColor() {
        return placeholderColor;
    }

    public void setPlaceholderColor(Color placeholderColor) {
        this.placeholderColor = placeholderColor;
        repaint();
    }

    // Get actual password (without placeholder)
    public char[] getActualPassword() {
        if (String.valueOf(getPassword()).equals(placeholder)) {
            return new char[0];
        }
        return getPassword();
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
}