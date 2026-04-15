// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;

public interface IGridTile<T extends IGridTile<T, G>, G extends MultiBlockGrid<T>> extends ISingleTick
{
    G createGrid();
    
    G getGrid();
    
    void setGrid(@Nullable final G p0);
    
    void setInvalidForForming();
    
    void setValidForForming();
    
    boolean isValidForForming();
    
    IGridTile<T, G> getConnectedSide(final int p0);
    
    boolean isSideConnected(final byte p0);
    
    boolean tickPass(final int p0);
    
    boolean isNode();
    
    void onNeighborBlockChange();
    
    BlockPos pos();
    
    World world();
    
    default int x() {
        return this.pos().func_177958_n();
    }
    
    default int y() {
        return this.pos().func_177956_o();
    }
    
    default int z() {
        return this.pos().func_177952_p();
    }
}
