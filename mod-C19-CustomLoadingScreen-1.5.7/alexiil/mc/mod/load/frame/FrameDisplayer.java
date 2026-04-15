// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.frame;

import java.util.TimerTask;
import java.util.Timer;

public class FrameDisplayer
{
    public final LoadingFrame frame;
    private Timer timer;
    
    public FrameDisplayer() {
        this.frame = LoadingFrame.openWindow();
    }
    
    public void start() {
        if (this.frame == null) {
            return;
        }
        final Timer t = new Timer("CLS-frame-updater");
        final TimerTask task = new TimerTask() {
            @Override
            public void run() {
                FrameDisplayer.this.frame.setProgress();
            }
        };
        t.schedule(task, 0L, 10L);
    }
    
    public void finish() {
        if (this.timer != null) {
            this.timer.cancel();
        }
        if (this.frame != null) {
            this.frame.dispose();
        }
    }
}
