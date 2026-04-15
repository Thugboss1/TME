// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.tools.IToolWrench;

@Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "buildcraftlib")
public class ItemWrench extends ItemForestry implements IToolWrench
{
    public ItemWrench() {
        this.setHarvestLevel("wrench", 0);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final Block block = worldIn.func_180495_p(pos).func_177230_c();
        if (block.rotateBlock(worldIn, pos, facing)) {
            player.func_184609_a(hand);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return true;
    }
    
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
}
