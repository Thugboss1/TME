// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.quartz;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import appeng.util.Platform;
import appeng.api.util.DimensionalCoord;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Optional;
import cofh.api.item.IToolHammer;
import appeng.api.implementations.items.IAEWrench;
import appeng.items.AEBaseItem;

@Optional.Interface(iface = "cofh.api.item.IToolHammer", modid = "cofhcore")
public class ToolQuartzWrench extends AEBaseItem implements IAEWrench, IToolHammer
{
    public ToolQuartzWrench() {
        this.func_77625_d(1);
        this.setHarvestLevel("wrench", 0);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final Block b = world.func_180495_p(pos).func_177230_c();
        if (b != null && !player.func_70093_af() && Platform.hasPermissions(new DimensionalCoord(world, pos), player)) {
            if (Platform.isClient()) {
                return world.field_72995_K ? EnumActionResult.PASS : EnumActionResult.SUCCESS;
            }
            if (b.rotateBlock(world, pos, side)) {
                player.func_184609_a(hand);
                return world.field_72995_K ? EnumActionResult.FAIL : EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    public boolean doesSneakBypassUse(final ItemStack itemstack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    @Override
    public boolean canWrench(final ItemStack wrench, final EntityPlayer player, final BlockPos pos) {
        return true;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        return true;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        return true;
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
    }
}
