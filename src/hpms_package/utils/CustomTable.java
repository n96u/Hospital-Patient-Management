package hpms_package.utils;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class CustomTable extends JTable {
    private Color headerBackground = new Color(240, 240, 240);
    private Color headerForeground = Color.BLACK;
    private Color rowColorEven = Color.WHITE;
    private Color rowColorOdd = Color.WHITE;
    private Color selectionColor = new Color(240, 240, 240); // Same as header
    private Color selectionForeground = Color.BLACK;
    
    public CustomTable(DefaultTableModel model) {
        super(model);
        setupTableDesign();
    }
    
    private void setupTableDesign() {
        // Table appearance
        setRowHeight(35);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setShowGrid(false);
        setIntercellSpacing(new Dimension(0, 0));
        
        // Enable row selection but remove focus painting
        setRowSelectionAllowed(true);
        setColumnSelectionAllowed(false);
        setSelectionBackground(selectionColor);
        setSelectionForeground(selectionForeground);
        setFocusable(false); // Remove focus entirely
        setFocusable(false);
        
        // Custom header renderer
        JTableHeader header = getTableHeader();
        header.setDefaultRenderer(new CustomHeaderRenderer());
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));
        
        // Custom cell renderer for alternating row colors and selection
        setDefaultRenderer(Object.class, new CustomCellRenderer());
        
        // Remove all table borders
        setBorder(BorderFactory.createEmptyBorder());
    }
    
    // Make table non-editable
    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
    
    // Custom header renderer
    private class CustomHeaderRenderer extends DefaultTableCellRenderer {
        public CustomHeaderRenderer() {
            setOpaque(true);
            setHorizontalAlignment(JLabel.CENTER);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(10, 8, 10, 8)
            ));
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setBackground(headerBackground);
            setForeground(headerForeground);
            return this;
        }
    }
    
    // Custom cell renderer for alternating row colors and selection
    private class CustomCellRenderer extends DefaultTableCellRenderer {
        public CustomCellRenderer() {
            setOpaque(true);
            setFont(new Font("SansSerif", Font.PLAIN, 12));
            setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            
            // Call parent but ignore hasFocus to remove blue border
            super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            
            // Remove focus border
            setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
            
            // If row is selected, use header color
            if (isSelected) {
                setBackground(selectionColor);
                setForeground(selectionForeground);
            } else {
                // Alternating row colors for non-selected rows
                if (row % 2 == 0) {
                    setBackground(rowColorEven);
                } else {
                    setBackground(rowColorOdd);
                }
                setForeground(Color.BLACK);
            }
            
            // Center align all content
            setHorizontalAlignment(JLabel.CENTER);
            
            return this;
        }
    }
    
    // Override changeSelection to remove focus painting
    @Override
    public void changeSelection(int rowIndex, int columnIndex, boolean toggle, boolean extend) {
        super.changeSelection(rowIndex, columnIndex, toggle, extend);
        // Repaint to ensure clean selection without focus artifacts
        repaint();
    }
    
    // Getters and setters for customization
    public void setHeaderBackground(Color color) {
        this.headerBackground = color;
        this.selectionColor = color; // Also update selection color to match
        getTableHeader().repaint();
        repaint();
    }
    
    public void setHeaderForeground(Color color) {
        this.headerForeground = color;
        this.selectionForeground = color; // Also update selection foreground
        getTableHeader().repaint();
        repaint();
    }
    
    public void setRowColorEven(Color color) {
        this.rowColorEven = color;
        repaint();
    }
    
    public void setRowColorOdd(Color color) {
        this.rowColorOdd = color;
        repaint();
    }
    
    public void setSelectionColor(Color color) {
        this.selectionColor = color;
        repaint();
    }
    
    public void setSelectionForeground(Color color) {
        this.selectionForeground = color;
        repaint();
    }
}