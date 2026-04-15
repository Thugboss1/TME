// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.swing;

import javax.swing.JList;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.Container;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.ListCellRenderer;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Component;
import com.intellij.uiDesigner.core.GridConstraints;
import java.awt.Dimension;
import java.awt.LayoutManager;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Insets;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;
import net.minecraft.util.text.TextFormatting;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

public class UIEditTextArea extends JFrame implements ActionListener
{
    public volatile String text;
    public volatile boolean hasChanged;
    public volatile boolean isFinished;
    private JPanel contentPane;
    private JPanel buttonPane;
    private JButton finishButton;
    private JButton insertButton;
    private JComboBox styleSelector;
    private JTextArea textArea;
    public volatile int linkTimer;
    
    public UIEditTextArea(final String text) {
        this.hasChanged = false;
        this.isFinished = false;
        this.linkTimer = 20;
        this.text = text;
        this.setupUI();
        this.textArea.setText(text);
        for (final TextFormatting format : TextFormatting.values()) {
            this.styleSelector.addItem(format);
        }
        this.styleSelector.setMaximumRowCount(20);
        this.setTitle("Edit Text");
        this.setDefaultCloseOperation(2);
        this.insertButton.addActionListener(this);
        this.textArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(final KeyEvent e) {
                UIEditTextArea.this.text = UIEditTextArea.this.textArea.getText();
                UIEditTextArea.this.hasChanged = true;
            }
        });
        this.styleSelector.addActionListener(this);
        this.finishButton.addActionListener(this);
        final Thread timeout = new Thread() {
            @Override
            public void run() {
                while (UIEditTextArea.this.linkTimer > 0) {
                    final UIEditTextArea this$0 = UIEditTextArea.this;
                    --this$0.linkTimer;
                    try {
                        Thread.sleep(100L);
                    }
                    catch (final InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                UIEditTextArea.this.setTitle("[Error!!!] MC Connection Lost!");
            }
        };
        timeout.setDaemon(true);
        timeout.start();
    }
    
    private void setupUI() {
        (this.contentPane = new JPanel()).setLayout(new GridLayoutManager(2, 1, new Insets(10, 10, 10, 10), -1, -1));
        this.contentPane.setPreferredSize(new Dimension(600, 400));
        this.contentPane.putClientProperty("html.disable", Boolean.FALSE);
        (this.buttonPane = new JPanel()).setLayout(new GridLayoutManager(1, 5, new Insets(0, 0, 0, 0), -1, -1));
        this.contentPane.add(this.buttonPane, new GridConstraints(1, 0, 1, 1, 0, 3, 3, 1, null, null, null, 0, false));
        (this.finishButton = new JButton()).setText("Finish");
        this.buttonPane.add(this.finishButton, new GridConstraints(0, 4, 1, 1, 0, 1, 3, 0, null, null, null, 0, false));
        final Spacer spacer1 = new Spacer();
        this.buttonPane.add(spacer1, new GridConstraints(0, 3, 1, 1, 0, 1, 4, 1, null, null, null, 0, false));
        (this.insertButton = new JButton()).setText("Repeat Formatting");
        this.buttonPane.add(this.insertButton, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null, 0, false));
        (this.styleSelector = new JComboBox()).setRenderer(new CustomCellRenderer());
        this.buttonPane.add(this.styleSelector, new GridConstraints(0, 1, 1, 1, 8, 1, 2, 0, null, null, null, 0, false));
        final JLabel label1 = new JLabel();
        label1.setText("Add Format Code: ");
        this.buttonPane.add(label1, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null, 0, false));
        final JScrollPane scrollPane1 = new JScrollPane();
        this.contentPane.add(scrollPane1, new GridConstraints(0, 0, 1, 1, 0, 3, 5, 5, null, null, null, 0, false));
        scrollPane1.setViewportView(this.textArea = new JTextArea());
        this.setContentPane(this.contentPane);
    }
    
    @Override
    public void actionPerformed(final ActionEvent e) {
        final String command = e.getActionCommand();
        if (command.equals("Finish")) {
            this.isFinished = true;
            this.dispose();
        }
        else if (command.equals("Repeat Formatting") || command.equals("comboBoxChanged")) {
            this.textArea.insert(this.styleSelector.getSelectedItem().toString(), this.textArea.getCaretPosition());
            this.text = this.textArea.getText();
            this.hasChanged = true;
        }
    }
    
    private class CustomCellRenderer extends JButton implements ListCellRenderer
    {
        boolean b;
        
        public CustomCellRenderer() {
            this.b = false;
            this.setOpaque(true);
        }
        
        @Override
        public void setBackground(final Color bg) {
            if (!this.b) {
                return;
            }
            super.setBackground(bg);
        }
        
        @Override
        public Component getListCellRendererComponent(final JList list, final Object value, final int index, final boolean isSelected, final boolean cellHasFocus) {
            this.b = true;
            if (value instanceof TextFormatting) {
                switch ((TextFormatting)value) {
                    case BLACK: {
                        this.setBackground(new Color(0));
                        break;
                    }
                    case DARK_BLUE: {
                        this.setBackground(new Color(170));
                        break;
                    }
                    case DARK_GREEN: {
                        this.setBackground(new Color(43520));
                        break;
                    }
                    case DARK_AQUA: {
                        this.setBackground(new Color(43690));
                        break;
                    }
                    case DARK_RED: {
                        this.setBackground(new Color(11141120));
                        break;
                    }
                    case DARK_PURPLE: {
                        this.setBackground(new Color(11141290));
                        break;
                    }
                    case GOLD: {
                        this.setBackground(new Color(16755200));
                        break;
                    }
                    case GRAY: {
                        this.setBackground(new Color(11184810));
                        break;
                    }
                    case DARK_GRAY: {
                        this.setBackground(new Color(5592405));
                        break;
                    }
                    case BLUE: {
                        this.setBackground(new Color(5592575));
                        break;
                    }
                    case GREEN: {
                        this.setBackground(new Color(5635925));
                        break;
                    }
                    case AQUA: {
                        this.setBackground(new Color(5636095));
                        break;
                    }
                    case RED: {
                        this.setBackground(new Color(16733525));
                        break;
                    }
                    case LIGHT_PURPLE: {
                        this.setBackground(new Color(16733695));
                        break;
                    }
                    case YELLOW: {
                        this.setBackground(new Color(16777045));
                        break;
                    }
                    case WHITE: {
                        this.setBackground(new Color(16777215));
                        break;
                    }
                    default: {
                        this.setBackground(new Color(16777215));
                        break;
                    }
                }
                this.setText(((TextFormatting)value).func_96297_d());
            }
            else {
                this.setText(value.toString());
            }
            this.b = false;
            return this;
        }
    }
}
