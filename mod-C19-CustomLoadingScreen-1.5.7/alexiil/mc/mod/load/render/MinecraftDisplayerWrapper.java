// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import net.minecraftforge.common.config.Configuration;
import alexiil.mc.mod.load.ProgressDisplayer;

public class MinecraftDisplayerWrapper implements ProgressDisplayer.IDisplayer
{
    private MinecraftDisplayer mcDisp;
    private Configuration cfg;
    private boolean hasFailed;
    
    public MinecraftDisplayerWrapper() {
        this.hasFailed = false;
    }
    
    @Override
    public void open(final Configuration cfg) {
        this.cfg = cfg;
    }
    
    @Override
    public void updateProgress(final String text, final double percent) {
        if (this.mcDisp == null && !this.hasFailed) {
            try {
                (this.mcDisp = new MinecraftDisplayer()).open(this.cfg);
            }
            catch (final Throwable t) {
                System.out.println("Failed to load Minecraft Displayer!");
                t.printStackTrace();
                this.mcDisp = null;
                this.hasFailed = true;
            }
            this.cfg.save();
        }
        if (this.mcDisp != null) {
            this.mcDisp.updateProgress(text, percent);
        }
    }
    
    @Override
    public void close() {
        if (this.mcDisp != null) {
            this.mcDisp.close();
        }
    }
    
    public static void playFinishedSound() {
        MinecraftDisplayer.playFinishedSound();
    }
    
    @Override
    public void pause() {
        if (this.mcDisp != null) {
            this.mcDisp.pause();
        }
    }
    
    @Override
    public void resume() {
        if (this.mcDisp != null) {
            this.mcDisp.resume();
        }
    }
    
    @Override
    public void addFuture(final String text, final double percent) {
        if (this.mcDisp != null) {
            this.mcDisp.addFuture(text, percent);
        }
    }
    
    @Override
    public void pushProgress() {
        if (this.mcDisp != null) {
            this.mcDisp.pushProgress();
        }
    }
    
    @Override
    public void popProgress() {
        if (this.mcDisp != null) {
            this.mcDisp.popProgress();
        }
    }
}
