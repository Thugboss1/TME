// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IWireframeCoordinateListProvider
{
    List<BlockPos> getWireframesToDraw(final EntityPlayer p0, final ItemStack p1);
    
    BlockPos getSourceWireframe(final EntityPlayer p0, final ItemStack p1);
}
