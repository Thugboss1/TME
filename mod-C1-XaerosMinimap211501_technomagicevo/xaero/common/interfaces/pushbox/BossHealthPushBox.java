// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.pushbox;

public class BossHealthPushBox extends PushBox implements IBossHealthPushBox
{
    public BossHealthPushBox() {
        super(-92, 0, 184, 0, 0.5f, 0.0f, 0);
    }
    
    @Override
    public void postUpdate() {
        super.postUpdate();
        this.h = 0;
        this.active = false;
    }
    
    @Override
    public void setLastBossHealthHeight(final int h) {
        this.h = h;
    }
}
