// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.misc;

import appeng.util.Platform;
import net.minecraft.util.ITickable;
import appeng.tile.AEBaseTile;

public class TileLightDetector extends AEBaseTile implements ITickable
{
    private int lastCheck;
    private int lastLight;
    
    public TileLightDetector() {
        this.lastCheck = 30;
        this.lastLight = 0;
    }
    
    public boolean isReady() {
        return this.lastLight > 0;
    }
    
    public void func_73660_a() {
        ++this.lastCheck;
        if (this.lastCheck > 30) {
            this.lastCheck = 0;
            this.updateLight();
        }
    }
    
    public void updateLight() {
        final int val = this.field_145850_b.func_175699_k(this.field_174879_c);
        if (this.lastLight != val) {
            this.lastLight = val;
            Platform.notifyBlocksOfNeighbors(this.field_145850_b, this.field_174879_c);
        }
    }
    
    @Override
    public boolean canBeRotated() {
        return false;
    }
}
