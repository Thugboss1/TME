// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IHourglassTrigger
{
    void onTriggeredByHourglass(final World p0, final BlockPos p1, final TileEntity p2);
}
