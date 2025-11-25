package hpms_package.utils;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public class SideBarButton extends JButton {
    private int cornerRadius = 15;
    private Color normalColor = Color.WHITE;
    private Color hoverColor = new Color(245, 245, 245);
    private Color selectedColor = new Color(240, 246, 255);
    private Color selectedTextColor = new Color(56, 81, 251);
    private Color normalTextColor = Color.BLACK;
    private Icon leftIcon;
    private int iconPadding = 8;
    private int iconSize = 20;
    private boolean isHovered = false;
    private boolean isSelected = false;
    private boolean autoTintIcon = true;
    
    private static List<SideBarButton> allButtons = new ArrayList<>();

    public SideBarButton() {
        initialize();
    }

    public SideBarButton(String text) {
        super(text);
        initialize();
    }

    public SideBarButton(String text, Icon icon) {
        super(text);
        this.leftIcon = icon;
        initialize();
    }

    public SideBarButton(String text, Icon icon, int iconSize) {
        super(text);
        this.leftIcon = icon;
        this.iconSize = iconSize;
        initialize();
    }

    private void initialize() {
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setForeground(normalTextColor);
        setHorizontalAlignment(SwingConstants.LEFT);
        setPreferredSize(new Dimension(160, 45));
        
        updateButtonPadding();
        allButtons.add(this);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                setSelected(true);
            }
        });
    }

    @Override
    public void setSelected(boolean selected) {
        if (selected) {
            // Deselect all other buttons
            for (SideBarButton button : allButtons) {
                if (button != this) {
                    button.isSelected = false;
                    button.setForeground(button.normalTextColor);
                    button.repaint();
                }
            }
        }
        
        this.isSelected = selected;
        setForeground(selected ? selectedTextColor : normalTextColor);
        repaint();
    }

    public boolean isSelected() {
        return isSelected;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw background
        Color bgColor = isSelected ? selectedColor : (isHovered ? hoverColor : normalColor);
        g2.setColor(bgColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        // Draw icon
        if (leftIcon != null) {
            int iconX = iconPadding;
            int iconY = (getHeight() - iconSize) / 2;
            
            Icon iconToDraw = autoTintIcon ? createTintedIcon(leftIcon, getForeground()) : leftIcon;
            iconToDraw.paintIcon(this, g2, iconX, iconY);
        }

        g2.dispose();
        super.paintComponent(g);
    }

    private Icon createTintedIcon(Icon icon, Color tintColor) {
        if (icon instanceof ImageIcon) {
            BufferedImage buffered = new BufferedImage(iconSize, iconSize, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = buffered.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Draw original icon
            icon.paintIcon(this, g2, 0, 0);
            
            // Apply tint
            g2.setComposite(AlphaComposite.SrcAtop);
            g2.setColor(tintColor);
            g2.fillRect(0, 0, iconSize, iconSize);
            
            g2.dispose();
            return new ImageIcon(buffered);
        }
        return icon;
    }
    
    

    private void updateButtonPadding() {
        int leftPadding = leftIcon != null ? (iconSize + iconPadding * 2) : 15;
        setBorder(new EmptyBorder(10, leftPadding, 10, 15));
    }

    // Static method to clear all buttons (useful when disposing)
    public static void clearAllButtons() {
        allButtons.clear();
    }

    // Getters and Setters
    public int getCornerRadius() { return cornerRadius; }
    public void setCornerRadius(int cornerRadius) { 
        this.cornerRadius = cornerRadius; 
        repaint(); 
    }

    public Color getNormalColor() { return normalColor; }
    public void setNormalColor(Color normalColor) { 
        this.normalColor = normalColor; 
        repaint(); 
    }

    public Color getHoverColor() { return hoverColor; }
    public void setHoverColor(Color hoverColor) { 
        this.hoverColor = hoverColor; 
        repaint(); 
    }

    public Color getSelectedColor() { return selectedColor; }
    public void setSelectedColor(Color selectedColor) { 
        this.selectedColor = selectedColor; 
        repaint(); 
    }

    public Color getNormalTextColor() { return normalTextColor; }
    public void setNormalTextColor(Color normalTextColor) { 
        this.normalTextColor = normalTextColor; 
        if (!isSelected) setForeground(normalTextColor);
    }

    public Color getSelectedTextColor() { return selectedTextColor; }
    public void setSelectedTextColor(Color selectedTextColor) { 
        this.selectedTextColor = selectedTextColor; 
        if (isSelected) setForeground(selectedTextColor);
    }

    public Icon getLeftIcon() { return leftIcon; }
    public void setLeftIcon(Icon leftIcon) { 
        this.leftIcon = leftIcon; 
        updateButtonPadding(); 
        repaint(); 
    }

    public int getIconSize() { return iconSize; }
    public void setIconSize(int iconSize) { 
        this.iconSize = iconSize; 
        updateButtonPadding(); 
        repaint(); 
    }

    public boolean isAutoTintIcon() { return autoTintIcon; }
    public void setAutoTintIcon(boolean autoTintIcon) { 
        this.autoTintIcon = autoTintIcon; 
        repaint(); 
    }

    @Override
    public void setText(String text) {
        super.setText(text);
        updateButtonPadding();
    }
}