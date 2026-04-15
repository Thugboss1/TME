// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import vazkii.botania.api.mana.TileSignature;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public interface IManaNetwork
{
    void clear();
    
    TileEntity getClosestCollector(final BlockPos p0, final World p1, final int p2);
    
    TileEntity getClosestPool(final BlockPos p0, final World p1, final int p2);
    
    Set<TileSignature> getAllCollectorsInWorld(final World p0);
    
    Set<TileSignature> getAllPoolsInWorld(final World p0);
}
