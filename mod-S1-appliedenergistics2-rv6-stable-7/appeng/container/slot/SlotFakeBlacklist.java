// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraftforge.items.IItemHandler;

public class SlotFakeBlacklist extends SlotFakeTypeOnly
{
    public SlotFakeBlacklist(final IItemHandler inv, final int idx, final int x, final int y) {
        super(inv, idx, x, y);
    }
    
    @Override
    public float getOpacityOfIcon() {
        return 0.8f;
    }
    
    @Override
    public boolean renderIconWithItem() {
        return true;
    }
    
    @Override
    public int getIcon() {
        if (this.func_75216_d()) {
            return (this.func_75211_c().func_190916_E() > 0) ? 30 : 14;
        }
        return -1;
    }
}
