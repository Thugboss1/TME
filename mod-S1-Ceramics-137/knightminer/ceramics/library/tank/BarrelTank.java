// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.tank;

import knightminer.ceramics.tileentity.TileBarrel;

public class BarrelTank extends TileTank<TileBarrel>
{
    public int renderOffset;
    
    public BarrelTank(final int capacity, final TileBarrel parent) {
        super(capacity, parent);
    }
    
    public void onContentsChanged() {
        ((TileBarrel)this.parent).onTankContentsChanged();
    }
    
    @Override
    protected void sendUpdate(final int amount) {
        if (amount != 0) {
            this.renderOffset += amount;
        }
        super.sendUpdate(amount);
    }
    
    @Override
    public void setCapacity(final int capacity) {
        super.setCapacity(capacity);
        this.renderOffset = 0;
    }
}
