// 
// Decompiled by Procyon v0.6.0
// 

package optifine;

import javax.swing.JFileChooser;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Container;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.LayoutManager;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import javax.swing.JScrollPane;
import java.awt.Font;
import java.awt.Component;
import javax.swing.UIManager;
import java.io.File;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JFrame;

public class InstallerFrame extends JFrame
{
    private JLabel ivjLabelOfVersion;
    private JLabel ivjLabelMcVersion;
    private JPanel ivjPanelCenter;
    private JButton ivjButtonInstall;
    private JButton ivjButtonClose;
    private JPanel ivjPanelBottom;
    private JPanel ivjPanelContentPane;
    IvjEventHandler ivjEventHandler;
    private JTextArea ivjTextArea;
    private JButton ivjButtonExtract;
    private JLabel ivjLabelFolder;
    private JTextField ivjFieldFolder;
    private JButton ivjButtonFolder;
    
    public InstallerFrame() {
        this.ivjLabelOfVersion = null;
        this.ivjLabelMcVersion = null;
        this.ivjPanelCenter = null;
        this.ivjButtonInstall = null;
        this.ivjButtonClose = null;
        this.ivjPanelBottom = null;
        this.ivjPanelContentPane = null;
        this.ivjEventHandler = new IvjEventHandler();
        this.ivjTextArea = null;
        this.ivjButtonExtract = null;
        this.ivjLabelFolder = null;
        this.ivjFieldFolder = null;
        this.ivjButtonFolder = null;
        this.initialize();
    }
    
    private void customInit() {
        try {
            this.pack();
            this.setDefaultCloseOperation(3);
            final File dirMc = Utils.getWorkingDirectory();
            this.getFieldFolder().setText(dirMc.getPath());
            this.getButtonInstall().setEnabled(false);
            this.getButtonExtract().setEnabled(false);
            final String ofVer = Installer.getOptiFineVersion();
            Utils.dbg("OptiFine Version: " + ofVer);
            final String[] ofVers = Utils.tokenize(ofVer, "_");
            final String mcVer = ofVers[1];
            Utils.dbg("Minecraft Version: " + mcVer);
            final String ofEd = Installer.getOptiFineEdition(ofVers);
            Utils.dbg("OptiFine Edition: " + ofEd);
            String ofEdClear = ofEd.replace("_", " ");
            ofEdClear = ofEdClear.replace(" U ", " Ultra ");
            ofEdClear = ofEdClear.replace("L ", "Light ");
            this.getLabelOfVersion().setText("OptiFine " + ofEdClear);
            this.getLabelMcVersion().setText("for Minecraft " + mcVer);
            this.getButtonInstall().setEnabled(true);
            this.getButtonExtract().setEnabled(true);
            this.getButtonInstall().requestFocus();
            if (!Installer.isPatchFile()) {
                this.getButtonExtract().setVisible(false);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(final String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            final InstallerFrame frm = new InstallerFrame();
            Utils.centerWindow(frm, null);
            frm.show();
        }
        catch (final Exception e) {
            final String msg = e.getMessage();
            if (msg != null && msg.equals("QUIET")) {
                return;
            }
            e.printStackTrace();
            String str = Utils.getExceptionStackTrace(e);
            str = str.replace("\t", "  ");
            final JTextArea textArea = new JTextArea(str);
            textArea.setEditable(false);
            final Font f = textArea.getFont();
            final Font f2 = new Font("Monospaced", f.getStyle(), f.getSize());
            textArea.setFont(f2);
            final JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(600, 400));
            JOptionPane.showMessageDialog(null, scrollPane, "Error", 0);
        }
    }
    
    private void handleException(final Throwable e) {
        final String msg = e.getMessage();
        if (msg != null && msg.equals("QUIET")) {
            return;
        }
        e.printStackTrace();
        String str = Utils.getExceptionStackTrace(e);
        str = str.replace("\t", "  ");
        final JTextArea textArea = new JTextArea(str);
        textArea.setEditable(false);
        final Font f = textArea.getFont();
        final Font f2 = new Font("Monospaced", f.getStyle(), f.getSize());
        textArea.setFont(f2);
        final JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        JOptionPane.showMessageDialog(null, scrollPane, "Error", 0);
    }
    
    private JLabel getLabelOfVersion() {
        if (this.ivjLabelOfVersion == null) {
            try {
                (this.ivjLabelOfVersion = new JLabel()).setName("LabelOfVersion");
                this.ivjLabelOfVersion.setBounds(2, 5, 385, 42);
                this.ivjLabelOfVersion.setFont(new Font("Dialog", 1, 18));
                this.ivjLabelOfVersion.setHorizontalAlignment(0);
                this.ivjLabelOfVersion.setPreferredSize(new Dimension(385, 42));
                this.ivjLabelOfVersion.setText("OptiFine ...");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabelOfVersion;
    }
    
    private JLabel getLabelMcVersion() {
        if (this.ivjLabelMcVersion == null) {
            try {
                (this.ivjLabelMcVersion = new JLabel()).setName("LabelMcVersion");
                this.ivjLabelMcVersion.setBounds(2, 38, 385, 25);
                this.ivjLabelMcVersion.setFont(new Font("Dialog", 1, 14));
                this.ivjLabelMcVersion.setHorizontalAlignment(0);
                this.ivjLabelMcVersion.setPreferredSize(new Dimension(385, 25));
                this.ivjLabelMcVersion.setText("for Minecraft ...");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabelMcVersion;
    }
    
    private JPanel getPanelCenter() {
        if (this.ivjPanelCenter == null) {
            try {
                (this.ivjPanelCenter = new JPanel()).setName("PanelCenter");
                this.ivjPanelCenter.setLayout(null);
                this.ivjPanelCenter.add(this.getLabelOfVersion(), this.getLabelOfVersion().getName());
                this.ivjPanelCenter.add(this.getLabelMcVersion(), this.getLabelMcVersion().getName());
                this.ivjPanelCenter.add(this.getTextArea(), this.getTextArea().getName());
                this.ivjPanelCenter.add(this.getLabelFolder(), this.getLabelFolder().getName());
                this.ivjPanelCenter.add(this.getFieldFolder(), this.getFieldFolder().getName());
                this.ivjPanelCenter.add(this.getButtonFolder(), this.getButtonFolder().getName());
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPanelCenter;
    }
    
    private JButton getButtonInstall() {
        if (this.ivjButtonInstall == null) {
            try {
                (this.ivjButtonInstall = new JButton()).setName("ButtonInstall");
                this.ivjButtonInstall.setPreferredSize(new Dimension(100, 26));
                this.ivjButtonInstall.setText("Install");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjButtonInstall;
    }
    
    private JButton getButtonClose() {
        if (this.ivjButtonClose == null) {
            try {
                (this.ivjButtonClose = new JButton()).setName("ButtonClose");
                this.ivjButtonClose.setPreferredSize(new Dimension(100, 26));
                this.ivjButtonClose.setText("Cancel");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjButtonClose;
    }
    
    private JPanel getPanelBottom() {
        if (this.ivjPanelBottom == null) {
            try {
                (this.ivjPanelBottom = new JPanel()).setName("PanelBottom");
                this.ivjPanelBottom.setLayout(new FlowLayout(1, 15, 10));
                this.ivjPanelBottom.setPreferredSize(new Dimension(390, 55));
                this.ivjPanelBottom.add(this.getButtonInstall(), this.getButtonInstall().getName());
                this.ivjPanelBottom.add(this.getButtonExtract(), this.getButtonExtract().getName());
                this.ivjPanelBottom.add(this.getButtonClose(), this.getButtonClose().getName());
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPanelBottom;
    }
    
    private JPanel getPanelContentPane() {
        if (this.ivjPanelContentPane == null) {
            try {
                (this.ivjPanelContentPane = new JPanel()).setName("PanelContentPane");
                this.ivjPanelContentPane.setLayout(new BorderLayout(5, 5));
                this.ivjPanelContentPane.setPreferredSize(new Dimension(394, 203));
                this.ivjPanelContentPane.add(this.getPanelCenter(), "Center");
                this.ivjPanelContentPane.add(this.getPanelBottom(), "South");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjPanelContentPane;
    }
    
    private void initialize() {
        try {
            this.setName("InstallerFrame");
            this.setSize(404, 236);
            this.setDefaultCloseOperation(0);
            this.setResizable(false);
            this.setTitle("OptiFine Installer");
            this.setContentPane(this.getPanelContentPane());
            this.initConnections();
        }
        catch (final Throwable ivjExc) {
            this.handleException(ivjExc);
        }
        this.customInit();
    }
    
    public void onInstall() {
        try {
            final File dirMc = new File(this.getFieldFolder().getText());
            if (!dirMc.exists()) {
                Utils.showErrorMessage("Folder not found: " + dirMc.getPath());
                return;
            }
            if (!dirMc.isDirectory()) {
                Utils.showErrorMessage("Not a folder: " + dirMc.getPath());
                return;
            }
            Installer.doInstall(dirMc);
            Utils.showMessage("OptiFine is successfully installed.");
            this.dispose();
        }
        catch (final Exception e) {
            this.handleException(e);
        }
    }
    
    public void onExtract() {
        try {
            final File dirMc = new File(this.getFieldFolder().getText());
            if (!dirMc.exists()) {
                Utils.showErrorMessage("Folder not found: " + dirMc.getPath());
                return;
            }
            if (!dirMc.isDirectory()) {
                Utils.showErrorMessage("Not a folder: " + dirMc.getPath());
                return;
            }
            final boolean ok = Installer.doExtract(dirMc);
            if (ok) {
                Utils.showMessage("OptiFine is successfully extracted.");
                this.dispose();
            }
        }
        catch (final Exception e) {
            this.handleException(e);
        }
    }
    
    public void onClose() {
        this.dispose();
    }
    
    private void connEtoC1(final ActionEvent arg1) {
        try {
            this.onInstall();
        }
        catch (final Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }
    
    private void connEtoC2(final ActionEvent arg1) {
        try {
            this.onClose();
        }
        catch (final Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }
    
    private void initConnections() throws Exception {
        this.getButtonFolder().addActionListener(this.ivjEventHandler);
        this.getButtonInstall().addActionListener(this.ivjEventHandler);
        this.getButtonExtract().addActionListener(this.ivjEventHandler);
        this.getButtonClose().addActionListener(this.ivjEventHandler);
    }
    
    private JTextArea getTextArea() {
        if (this.ivjTextArea == null) {
            try {
                (this.ivjTextArea = new JTextArea()).setName("TextArea");
                this.ivjTextArea.setBounds(15, 66, 365, 44);
                this.ivjTextArea.setEditable(false);
                this.ivjTextArea.setEnabled(true);
                this.ivjTextArea.setFont(new Font("Dialog", 0, 12));
                this.ivjTextArea.setLineWrap(true);
                this.ivjTextArea.setOpaque(false);
                this.ivjTextArea.setPreferredSize(new Dimension(365, 44));
                this.ivjTextArea.setText("This installer will install OptiFine in the official Minecraft launcher and will create a new profile \"OptiFine\" for it.");
                this.ivjTextArea.setWrapStyleWord(true);
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjTextArea;
    }
    
    private JButton getButtonExtract() {
        if (this.ivjButtonExtract == null) {
            try {
                (this.ivjButtonExtract = new JButton()).setName("ButtonExtract");
                this.ivjButtonExtract.setPreferredSize(new Dimension(100, 26));
                this.ivjButtonExtract.setText("Extract");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjButtonExtract;
    }
    
    private void connEtoC3(final ActionEvent arg1) {
        try {
            this.onExtract();
        }
        catch (final Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }
    
    private JLabel getLabelFolder() {
        if (this.ivjLabelFolder == null) {
            try {
                (this.ivjLabelFolder = new JLabel()).setName("LabelFolder");
                this.ivjLabelFolder.setBounds(15, 116, 47, 16);
                this.ivjLabelFolder.setPreferredSize(new Dimension(47, 16));
                this.ivjLabelFolder.setText("Folder");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjLabelFolder;
    }
    
    private JTextField getFieldFolder() {
        if (this.ivjFieldFolder == null) {
            try {
                (this.ivjFieldFolder = new JTextField()).setName("FieldFolder");
                this.ivjFieldFolder.setBounds(62, 114, 287, 20);
                this.ivjFieldFolder.setEditable(false);
                this.ivjFieldFolder.setPreferredSize(new Dimension(287, 20));
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjFieldFolder;
    }
    
    private JButton getButtonFolder() {
        if (this.ivjButtonFolder == null) {
            try {
                (this.ivjButtonFolder = new JButton()).setName("ButtonFolder");
                this.ivjButtonFolder.setBounds(350, 114, 25, 20);
                this.ivjButtonFolder.setMargin(new Insets(2, 2, 2, 2));
                this.ivjButtonFolder.setPreferredSize(new Dimension(25, 20));
                this.ivjButtonFolder.setText("...");
            }
            catch (final Throwable ivjExc) {
                this.handleException(ivjExc);
            }
        }
        return this.ivjButtonFolder;
    }
    
    public void onFolderSelect() {
        final File dirMc = new File(this.getFieldFolder().getText());
        final JFileChooser jfc = new JFileChooser(dirMc);
        jfc.setFileSelectionMode(1);
        jfc.setAcceptAllFileFilterUsed(false);
        if (jfc.showOpenDialog(this) == 0) {
            final File dir = jfc.getSelectedFile();
            this.getFieldFolder().setText(dir.getPath());
        }
    }
    
    private void connEtoC4(final ActionEvent arg1) {
        try {
            this.onFolderSelect();
        }
        catch (final Throwable ivjExc) {
            this.handleException(ivjExc);
        }
    }
    
    class IvjEventHandler implements ActionListener
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            if (e.getSource() == InstallerFrame.this.getButtonClose()) {
                InstallerFrame.this.connEtoC2(e);
            }
            if (e.getSource() == InstallerFrame.this.getButtonExtract()) {
                InstallerFrame.this.connEtoC3(e);
            }
            if (e.getSource() == InstallerFrame.this.getButtonFolder()) {
                InstallerFrame.this.connEtoC4(e);
            }
            if (e.getSource() == InstallerFrame.this.getButtonInstall()) {
                InstallerFrame.this.connEtoC1(e);
            }
        }
    }
}
