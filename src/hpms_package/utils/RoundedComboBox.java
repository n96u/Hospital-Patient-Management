package hpms_package.utils;

import javax.swing.*;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class RoundedComboBox<T> extends JComboBox<T> {
    private Color borderColor = new Color(180, 180, 180);
    private Color backgroundColor = new Color(248, 248, 248);
    private Color arrowColor = new Color(100, 100, 100);
    private Color dropdownBackground = Color.WHITE;
    private Color dropdownBorderColor = new Color(200, 200, 200);
    private int cornerRadius = 8;
    
    public RoundedComboBox() {
        super();
        setupComboBox();
    }
    
    public RoundedComboBox(ComboBoxModel<T> model) {
        super(model);
        setupComboBox();
    }
    
    public RoundedComboBox(T[] items) {
        super(items);
        setupComboBox();
    }
    
    private void setupComboBox() {
        setOpaque(false);
        setBackground(backgroundColor);
        setForeground(Color.BLACK);
        setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        // Completely remove default UI and install our custom UI
        setUI(new CustomComboBoxUI());
        
        // Remove all default borders - adjust padding for right arrow
        setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 30));
        
        // Custom renderer for dropdown items
        setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                
                setOpaque(true);
                setBackground(isSelected ? new Color(240, 240, 240) : Color.WHITE);
                setForeground(Color.BLACK);
                setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
                setFont(new Font("SansSerif", Font.PLAIN, 13));
                
                return this;
            }
        });
        
        // Add focus listener for better visual feedback
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                borderColor = new Color(180, 180, 180);
                repaint();
            }
            
            @Override
            public void focusLost(FocusEvent e) {
                borderColor = new Color(180, 180, 180);
                repaint();
            }
        });
    }
    
    // Custom UI that completely overrides the default look
    private class CustomComboBoxUI extends BasicComboBoxUI {
        
        @Override
        protected JButton createArrowButton() {
            JButton button = new JButton() {
                @Override
                public void paint(Graphics g) {
                    // Completely hide the default arrow button
                    // Don't paint anything
                }
                
                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(0, 0); // Make it invisible
                }
                
                @Override
                public boolean isVisible() {
                    return false; // Completely hide it
                }
            };
            
            // Make sure the button doesn't take any space
            button.setBounds(0, 0, 0, 0);
            button.setVisible(false);
            button.setFocusable(false);
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);
            
            return button;
        }
        
        @Override
        public void paint(Graphics g, JComponent c) {
            // Don't paint anything - we'll handle everything in paintComponent
        }
        
        @Override
        public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
            // Don't paint the default current value
        }
        
        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
            // Don't paint default background
        }
        
        @Override
        protected ComboPopup createPopup() {
            return new BasicComboPopup(comboBox) {
                @Override
                protected void configurePopup() {
                    super.configurePopup();
                    setOpaque(true);
                    setBackground(dropdownBackground);
                    setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(dropdownBorderColor, 1),
                        BorderFactory.createEmptyBorder(4, 0, 4, 0)
                    ));
                }
                
                @Override
                protected JScrollPane createScroller() {
                    JScrollPane scroller = new JScrollPane(list, 
                        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, 
                        JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                    scroller.getViewport().setOpaque(false);
                    scroller.setOpaque(false);
                    scroller.setBorder(BorderFactory.createEmptyBorder());
                    return scroller;
                }
            };
        }
        
        // Override layout manager to prevent default button positioning
        public void layoutContainer(Container parent) {
            // Don't do any layout for the arrow button
            // Just ensure the combo box is properly sized
            if (arrowButton != null) {
                arrowButton.setBounds(0, 0, 0, 0);
                arrowButton.setVisible(false);
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Paint main background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        // Paint border
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, cornerRadius, cornerRadius);
        
        // Paint custom arrow on RIGHT side
        paintCustomArrow(g2);
        
        // Paint the selected text
        paintSelectedText(g2);
        
        g2.dispose();
    }
    
    private void paintCustomArrow(Graphics2D g2) {
        int arrowWidth = 8;
        int arrowHeight = 5;
        int x = getWidth() - 20; // Right side position (20px from right edge)
        int y = (getHeight() - arrowHeight) / 2;
        
        g2.setColor(arrowColor);
        g2.fillPolygon(new int[] {x, x + arrowWidth, x + arrowWidth / 2}, 
                      new int[] {y, y, y + arrowHeight}, 3);
    }
    
    private void paintSelectedText(Graphics2D g2) {
        if (getSelectedItem() != null) {
            String text = getSelectedItem().toString();
            g2.setColor(getForeground());
            g2.setFont(getFont());
            
            FontMetrics fm = g2.getFontMetrics();
            int textX = 12; // Start from left with padding
            int textY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            
            // Ensure text doesn't overflow (account for arrow space on right)
            int maxWidth = getWidth() - 35; // 12px left padding + 20px arrow space + 3px buffer
            if (fm.stringWidth(text) > maxWidth) {
                text = truncateText(text, fm, maxWidth);
            }
            
            g2.drawString(text, textX, textY);
        }
    }
    
    private String truncateText(String text, FontMetrics fm, int maxWidth) {
        if (fm.stringWidth(text) <= maxWidth) {
            return text;
        }
        
        String ellipsis = "...";
        int ellipsisWidth = fm.stringWidth(ellipsis);
        
        for (int i = text.length() - 1; i > 0; i--) {
            String substring = text.substring(0, i);
            if (fm.stringWidth(substring) + ellipsisWidth <= maxWidth) {
                return substring + ellipsis;
            }
        }
        
        return ellipsis;
    }
    
    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (enabled) {
            setBackground(backgroundColor);
            setForeground(Color.BLACK);
            arrowColor = new Color(100, 100, 100);
        } else {
            setBackground(new Color(240, 240, 240));
            setForeground(new Color(150, 150, 150));
            arrowColor = new Color(180, 180, 180);
        }
        repaint();
    }
    
    // ===== BACKGROUND ADAPTATION METHODS =====
    
    public void adaptToParentBackground(Color parentBackground) {
        if (parentBackground != null) {
            double luminance = (0.299 * parentBackground.getRed() + 
                              0.587 * parentBackground.getGreen() + 
                              0.114 * parentBackground.getBlue()) / 255;
            
            if (luminance > 0.7) {
                // Light background
                setBackgroundColor(darkenColor(parentBackground, 0.05f));
                setBorderColor(darkenColor(parentBackground, 0.15f));
                setArrowColor(darkenColor(parentBackground, 0.3f));
            } else {
                // Dark background
                setBackgroundColor(lightenColor(parentBackground, 0.1f));
                setBorderColor(lightenColor(parentBackground, 0.2f));
                setArrowColor(lightenColor(parentBackground, 0.4f));
            }
        }
    }
    
    public void setColorsForBackground(Color background) {
        if (background != null) {
            Color comboBg = blendColors(background, Color.WHITE, 0.8f);
            setBackgroundColor(comboBg);
            setBorderColor(darkenColor(comboBg, 0.15f));
            setArrowColor(darkenColor(comboBg, 0.3f));
        }
    }
    
    // ===== COLOR UTILITY METHODS =====
    
    private Color darkenColor(Color color, float factor) {
        return new Color(
            Math.max((int)(color.getRed() * (1 - factor)), 0),
            Math.max((int)(color.getGreen() * (1 - factor)), 0),
            Math.max((int)(color.getBlue() * (1 - factor)), 0)
        );
    }
    
    private Color lightenColor(Color color, float factor) {
        return new Color(
            Math.min((int)(color.getRed() + (255 - color.getRed()) * factor), 255),
            Math.min((int)(color.getGreen() + (255 - color.getGreen()) * factor), 255),
            Math.min((int)(color.getBlue() + (255 - color.getBlue()) * factor), 255)
        );
    }
    
    private Color blendColors(Color color1, Color color2, float ratio) {
        float inverseRatio = 1 - ratio;
        return new Color(
            (int)(color1.getRed() * ratio + color2.getRed() * inverseRatio),
            (int)(color1.getGreen() * ratio + color2.getGreen() * inverseRatio),
            (int)(color1.getBlue() * ratio + color2.getBlue() * inverseRatio)
        );
    }
    
    // ===== SETTER METHODS =====
    
    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }
    
    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        setBackground(backgroundColor);
        repaint();
    }
    
    public void setArrowColor(Color arrowColor) {
        this.arrowColor = arrowColor;
        repaint();
    }
    
    public void setDropdownBackground(Color dropdownBackground) {
        this.dropdownBackground = dropdownBackground;
        repaint();
    }
    
    public void setDropdownBorderColor(Color dropdownBorderColor) {
        this.dropdownBorderColor = dropdownBorderColor;
        repaint();
    }
    
    public void setCornerRadius(int cornerRadius) {
        this.cornerRadius = cornerRadius;
        repaint();
    }
    
    public void setTextColor(Color textColor) {
        setForeground(textColor);
        repaint();
    }
    
    // ===== GETTER METHODS =====
    
    public Color getBorderColor() { return borderColor; }
    public Color getBackgroundColor() { return backgroundColor; }
    public Color getArrowColor() { return arrowColor; }
    public Color getDropdownBackground() { return dropdownBackground; }
    public Color getDropdownBorderColor() { return dropdownBorderColor; }
    public int getCornerRadius() { return cornerRadius; }
    
    // ===== QUICK STYLE METHODS =====
    
    public void setLightStyle() {
        setBorderColor(new Color(200, 200, 200));
        setBackgroundColor(Color.GRAY);
        setArrowColor(new Color(120, 120, 120));
        setDropdownBackground(Color.WHITE);
        setDropdownBorderColor(new Color(220, 220, 220));
        setForeground(Color.BLACK);
    }
    
    public void setMinimalStyle() {
        setBorderColor(new Color(220, 220, 220));
        setBackgroundColor(new Color(243, 243, 245));
        setArrowColor(new Color(150, 150, 150));
        setDropdownBackground(Color.WHITE);
        setDropdownBorderColor(new Color(220, 220, 220));
        setForeground(Color.BLACK);
        setCornerRadius(6);
    }
}