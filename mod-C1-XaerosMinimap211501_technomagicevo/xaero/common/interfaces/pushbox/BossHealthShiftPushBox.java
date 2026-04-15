// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.pushbox;

public class BossHealthShiftPushBox extends FullHeightShiftPushBox implements IBossHealthPushBox
{
    public int lastBossHealthHeight;
    
    public BossHealthShiftPushBox() {
        super(-92, 184, 0.5f);
    }
    
    @Override
    protected int getShift() {
        return this.lastBossHealthHeight;
    }
    
    @Override
    public void postUpdate() {
        super.postUpdate();
        this.lastBossHealthHeight = 0;
        this.active = false;
    }
    
    @Override
    public void setLastBossHealthHeight(final int h) {
        this.lastBossHealthHeight = h;
    }
}
