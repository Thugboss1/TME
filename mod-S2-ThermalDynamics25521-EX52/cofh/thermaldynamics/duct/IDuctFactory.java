// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.world.World;

public interface IDuctFactory
{
    TileGrid createTileEntity(final Duct p0, final World p1);
}
