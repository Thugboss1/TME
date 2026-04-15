// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me.pathfinding;

import net.minecraft.util.math.BlockPos;
import appeng.api.networking.IGridHost;
import appeng.tile.networking.TileController;
import appeng.api.networking.IGridNode;
import appeng.api.networking.IGridVisitor;

public class ControllerValidator implements IGridVisitor
{
    private boolean isValid;
    private int found;
    private int minX;
    private int minY;
    private int minZ;
    private int maxX;
    private int maxY;
    private int maxZ;
    
    public ControllerValidator(final int x, final int y, final int z) {
        this.isValid = true;
        this.found = 0;
        this.minX = x;
        this.maxX = x;
        this.minY = y;
        this.maxY = y;
        this.minZ = z;
        this.maxZ = z;
    }
    
    @Override
    public boolean visitNode(final IGridNode n) {
        final IGridHost host = n.getMachine();
        if (!this.isValid() || !(host instanceof TileController)) {
            return false;
        }
        final TileController c = (TileController)host;
        final BlockPos pos = c.func_174877_v();
        this.minX = Math.min(pos.func_177958_n(), this.minX);
        this.maxX = Math.max(pos.func_177958_n(), this.maxX);
        this.minY = Math.min(pos.func_177956_o(), this.minY);
        this.maxY = Math.max(pos.func_177956_o(), this.maxY);
        this.minZ = Math.min(pos.func_177952_p(), this.minZ);
        this.maxZ = Math.max(pos.func_177952_p(), this.maxZ);
        if (this.maxX - this.minX < 7 && this.maxY - this.minY < 7 && this.maxZ - this.minZ < 7) {
            this.setFound(this.getFound() + 1);
            return true;
        }
        this.setValid(false);
        return this.isValid();
    }
    
    public boolean isValid() {
        return this.isValid;
    }
    
    private void setValid(final boolean isValid) {
        this.isValid = isValid;
    }
    
    public int getFound() {
        return this.found;
    }
    
    private void setFound(final int found) {
        this.found = found;
    }
}
