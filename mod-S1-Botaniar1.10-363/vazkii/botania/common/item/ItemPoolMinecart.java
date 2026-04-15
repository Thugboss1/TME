// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nonnull;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityPoolMinecart;
import net.minecraft.block.BlockRailBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemPoolMinecart extends ItemMod
{
    public ItemPoolMinecart() {
        super("poolMinecart");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (BlockRailBase.func_176563_d(world.func_180495_p(pos))) {
            if (!world.field_72995_K) {
                final EntityMinecart entityminecart = new EntityPoolMinecart(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
                if (stack.func_82837_s()) {
                    entityminecart.func_96094_a(stack.func_82833_r());
                }
                world.func_72838_d((Entity)entityminecart);
            }
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
