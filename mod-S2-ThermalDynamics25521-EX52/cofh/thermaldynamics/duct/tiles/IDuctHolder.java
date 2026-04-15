// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.tiles;

import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;

public interface IDuctHolder
{
    @Nullable
     <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getDuct(final DuctToken<T, G, C> p0);
    
    boolean isSideBlocked(final int p0);
    
    @Nullable
    default <T extends DuctUnit<T, G, C>, G extends MultiBlockGrid<T>, C> T getTokenFromTile(final TileEntity tile, final DuctToken<T, G, C> token) {
        if (tile instanceof IDuctHolder) {
            return ((IDuctHolder)tile).getDuct(token);
        }
        return null;
    }
}
