// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.farming;

import binnie.botany.api.genetics.IFlower;
import binnie.botany.api.genetics.IFlowerRoot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import binnie.botany.core.BotanyCore;
import net.minecraft.item.ItemStack;

public class FarmableVanillaFlower extends FarmableFlower
{
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return BotanyCore.getFlowerRoot().getConversion(itemstack) != null;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final IFlowerRoot flowerRoot = BotanyCore.getFlowerRoot();
        final IFlower flower = flowerRoot.getConversion(germling);
        return flowerRoot.plant(world, pos, flower, player.func_146103_bH());
    }
}
