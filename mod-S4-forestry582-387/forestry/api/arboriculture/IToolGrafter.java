// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IToolGrafter
{
    float getSaplingModifier(final ItemStack p0, final World p1, final EntityPlayer p2, final BlockPos p3);
}
