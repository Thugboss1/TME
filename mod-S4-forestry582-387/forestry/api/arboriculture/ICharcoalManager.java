// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

public interface ICharcoalManager
{
    void registerWall(final Block p0, final int p1);
    
    void registerWall(final IBlockState p0, final int p1);
    
    void registerWall(final ICharcoalPileWall p0);
    
    boolean removeWall(final Block p0);
    
    boolean removeWall(final IBlockState p0);
    
    Collection<ICharcoalPileWall> getWalls();
}
