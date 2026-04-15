// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.progress;

import alexiil.mc.mod.load.ModLoadingListener;

public class ProgressSectionInfo
{
    public final SingleProgressBarTracker.ReloadPart reloadPart;
    public final ModLoadingListener.LoaderStage modState;
    public final String modId;
    public long time;
    
    public ProgressSectionInfo(final SingleProgressBarTracker.ReloadPart reloadPart, final long time) {
        this.reloadPart = reloadPart;
        this.modState = null;
        this.modId = null;
        this.time = time;
    }
    
    public ProgressSectionInfo(final ModLoadingListener.LoaderStage modState, final String modId, final long time) {
        this.reloadPart = null;
        this.modState = modState;
        this.modId = modId;
        this.time = time;
    }
    
    @Override
    public String toString() {
        String pre;
        if (this.reloadPart != null) {
            pre = this.reloadPart.toString();
        }
        else {
            pre = this.modState + ": " + this.modId;
        }
        return pre + " took " + this.time + "ms";
    }
}
