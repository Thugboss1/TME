// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.swing;

import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.util.StringUtils;
import javax.swing.JOptionPane;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import java.awt.event.ActionEvent;
import java.util.Iterator;
import java.awt.Container;
import javax.swing.ComboBoxModel;
import com.brandon3055.draconicevolution.integration.ModHelper;
import javax.swing.DefaultComboBoxModel;
import com.intellij.uiDesigner.core.Spacer;
import java.awt.Font;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.Component;
import com.intellij.uiDesigner.core.GridConstraints;
import java.awt.Dimension;
import java.awt.LayoutManager;
import com.intellij.uiDesigner.core.GridLayoutManager;
import java.awt.Insets;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JPanel;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import java.awt.event.ActionListener;
import javax.swing.JFrame;

public class UIAddModBranch extends JFrame implements ActionListener
{
    private TreeBranchRoot parentBranch;
    private JPanel contentPane;
    private JPanel buttonPanel;
    private JButton cancelButton;
    private JPanel textPane;
    private JLabel idLabel;
    private JTextField idField;
    private JLabel nameLabel;
    private JTextField nameField;
    private JLabel selectLabel;
    private JComboBox selectorBox;
    private JButton createButton;
    
    public UIAddModBranch(final TreeBranchRoot branch) {
        this.parentBranch = branch;
        this.setupUI();
        this.setTitle("Add Mod");
        this.setDefaultCloseOperation(2);
        this.createButton.addActionListener(this);
        this.cancelButton.addActionListener(this);
        this.selectorBox.addActionListener(this);
    }
    
    private void setupUI() {
        (this.contentPane = new JPanel()).setLayout(new GridLayoutManager(3, 1, new Insets(10, 10, 10, 10), -1, -1));
        this.contentPane.setMaximumSize(new Dimension(600, 145));
        this.contentPane.setMinimumSize(new Dimension(600, 145));
        this.contentPane.setPreferredSize(new Dimension(600, 145));
        (this.textPane = new JPanel()).setLayout(new GridLayoutManager(5, 3, new Insets(0, 0, 0, 0), -1, -1));
        this.textPane.setDoubleBuffered(true);
        this.textPane.setOpaque(true);
        this.textPane.setVisible(true);
        this.contentPane.add(this.textPane, new GridConstraints(0, 0, 1, 1, 0, 3, 1, 1, null, null, null, 0, false));
        this.textPane.setBorder(BorderFactory.createTitledBorder(null, "", 0, 0, null, new Color(-4473925)));
        (this.idLabel = new JLabel()).setText("Mod ID (Lowercase)");
        this.textPane.add(this.idLabel, new GridConstraints(0, 0, 1, 1, 8, 0, 0, 0, null, null, null, 0, false));
        this.idField = new JTextField();
        this.textPane.add(this.idField, new GridConstraints(1, 0, 1, 2, 8, 1, 4, 0, null, new Dimension(150, -1), null, 0, false));
        final Spacer spacer1 = new Spacer();
        this.textPane.add(spacer1, new GridConstraints(4, 0, 1, 3, 0, 2, 1, 4, null, null, null, 0, false));
        (this.nameLabel = new JLabel()).setText("Mod Name");
        this.textPane.add(this.nameLabel, new GridConstraints(2, 0, 1, 1, 8, 0, 0, 0, null, null, null, 0, false));
        this.nameField = new JTextField();
        this.textPane.add(this.nameField, new GridConstraints(3, 0, 1, 3, 8, 1, 4, 0, null, new Dimension(150, -1), null, 0, false));
        (this.selectLabel = new JLabel()).setText("Select From Installed");
        this.textPane.add(this.selectLabel, new GridConstraints(0, 1, 1, 2, 4, 0, 0, 0, null, null, null, 0, false));
        this.selectorBox = new JComboBox();
        final DefaultComboBoxModel defaultComboBoxModel1 = new DefaultComboBoxModel();
        this.selectorBox.setMaximumRowCount(20);
        for (final String modid : ModHelper.getLoadedMods().keySet()) {
            defaultComboBoxModel1.addElement(modid);
        }
        this.selectorBox.setModel(defaultComboBoxModel1);
        this.textPane.add(this.selectorBox, new GridConstraints(1, 2, 1, 1, 8, 1, 2, 0, null, null, null, 0, false));
        final Spacer spacer2 = new Spacer();
        this.textPane.add(spacer2, new GridConstraints(2, 1, 1, 1, 0, 1, 4, 1, null, null, null, 0, false));
        (this.buttonPanel = new JPanel()).setLayout(new GridLayoutManager(1, 3, new Insets(0, 0, 0, 0), -1, -1));
        this.contentPane.add(this.buttonPanel, new GridConstraints(2, 0, 1, 1, 0, 3, 3, 3, null, null, null, 0, false));
        final Spacer spacer3 = new Spacer();
        this.buttonPanel.add(spacer3, new GridConstraints(0, 0, 1, 1, 0, 1, 4, 1, null, null, null, 0, false));
        (this.createButton = new JButton()).setText("Create");
        this.buttonPanel.add(this.createButton, new GridConstraints(0, 1, 1, 1, 0, 1, 3, 0, null, null, null, 0, false));
        (this.cancelButton = new JButton()).setText("Cancel");
        this.buttonPanel.add(this.cancelButton, new GridConstraints(0, 2, 1, 1, 0, 1, 3, 0, null, null, null, 0, false));
        final Spacer spacer4 = new Spacer();
        this.contentPane.add(spacer4, new GridConstraints(1, 0, 1, 1, 0, 2, 1, 4, null, null, null, 0, false));
        this.setContentPane(this.contentPane);
    }
    
    @Override
    public void actionPerformed(final ActionEvent e) {
        final String command = e.getActionCommand();
        if (command.equals("comboBoxChanged")) {
            final String selected = this.selectorBox.getSelectedItem().toString();
            this.idField.setText(selected.toLowerCase());
            this.nameField.setText(ModHelper.getLoadedMods().get(selected));
        }
        if (command.equals("Create")) {
            if (WikiDocManager.modDocMap.containsKey(this.idField.getText())) {
                JOptionPane.showMessageDialog(this, "There is already documentation for that mod! Just add to the existing documentation.", "Error", 0);
            }
            else if (StringUtils.func_151246_b(this.idField.getText()) || StringUtils.func_151246_b(this.nameField.getText())) {
                JOptionPane.showMessageDialog(this, "Please fill in both the id and name fields", "Error", 0);
            }
            else {
                try {
                    WikiDocManager.createNewModEntry(this.idField.getText(), this.nameField.getText(), "en_US");
                    this.dispose();
                }
                catch (final Exception e2) {
                    LogHelper.error((Object)"####################################################################################################################################################################################");
                    LogHelper.error((Object)("Looks like something went wrong! Error: [" + e2.getMessage() + "]"));
                    LogHelper.error((Object)"");
                    e2.printStackTrace();
                    LogHelper.error((Object)"");
                    LogHelper.error((Object)"####################################################################################################################################################################################");
                    String trace = "";
                    int lines = 0;
                    for (final Object o : e2.getStackTrace()) {
                        ++lines;
                        trace = trace + o.toString() + "\n";
                        if (lines > 5) {
                            trace += "....";
                            break;
                        }
                    }
                    JOptionPane.showMessageDialog(this, "An exception occurred when creating the mod xml.\n\nMessage:\n" + e2.getMessage() + "\n\nTrace: (" + e2.getClass().getName() + ")\n" + trace, "Error", 0);
                }
            }
        }
        if (command.equals("Cancel")) {
            this.dispose();
        }
    }
}
