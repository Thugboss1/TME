// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.frame;

import alexiil.mc.mod.load.progress.SingleProgressBarTracker;
import java.awt.Component;
import java.awt.Container;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Rectangle;
import javax.swing.UIManager;
import javax.swing.JProgressBar;
import javax.swing.JFrame;

public class LoadingFrame extends JFrame
{
    private final JProgressBar jprogress;
    
    public static LoadingFrame openWindow() {
        final String clsName = UIManager.getSystemLookAndFeelClassName();
        try {
            UIManager.setLookAndFeel(clsName);
        }
        catch (final Throwable t) {
            t.printStackTrace();
        }
        try {
            final LoadingFrame frame = new LoadingFrame();
            frame.setBounds(getWindowBounds(frame));
            frame.setAlwaysOnTop(true);
            frame.setVisible(true);
            return frame;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Rectangle getWindowBounds(final LoadingFrame frame) {
        final Dimension size = Toolkit.getDefaultToolkit().getScreenSize();
        final Rectangle bounds = frame.getBounds();
        return new Rectangle((size.width - bounds.width) / 2, (size.height - bounds.height) / 2, bounds.width, bounds.height);
    }
    
    public LoadingFrame() {
        this.setTitle("Minecraft Loading");
        this.setDefaultCloseOperation(0);
        final JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        this.setContentPane(contentPane);
        contentPane.add(this.jprogress = new JProgressBar(0, 100), "Center");
        this.pack();
        this.setSize(400, this.getHeight());
    }
    
    public void setProgress() {
        String status;
        int progress;
        boolean isInReload;
        try (final SingleProgressBarTracker.LockUnlocker u = SingleProgressBarTracker.lockUpdate()) {
            status = SingleProgressBarTracker.getStatusText();
            final String subStatus = SingleProgressBarTracker.getSubStatus();
            progress = SingleProgressBarTracker.getProgress();
            isInReload = SingleProgressBarTracker.isInReload();
        }
        String subStatus;
        this.setTitle(isInReload ? status : (status + " - " + subStatus));
        final double p = progress / 1048576.0;
        this.jprogress.setValue((int)(p * 100.0));
        this.jprogress.repaint();
    }
}
