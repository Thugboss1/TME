// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockNBT extends ItemBlockForestry<Block>
{
    public ItemBlockNBT(final Block block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, @Nullable final World world, final List<String> info, final ITooltipFlag advanced) {
        super.func_77624_a(itemstack, world, info, advanced);
        if (itemstack.func_77978_p() != null) {
            info.add("There are still some scribbles on this.");
        }
    }
}
