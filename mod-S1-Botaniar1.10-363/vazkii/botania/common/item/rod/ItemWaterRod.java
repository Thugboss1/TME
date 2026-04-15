// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.Botania;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBucket;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.IManaUsingItem;
import vazkii.botania.common.item.ItemMod;

public class ItemWaterRod extends ItemMod implements IManaUsingItem
{
    public static final int COST = 75;
    
    public ItemWaterRod() {
        super("waterRod");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        if (ManaItemHandler.requestManaExactForTool(stack, player, 75, false) && !world.field_73011_w.func_177500_n()) {
            final RayTraceResult mop = this.func_77621_a(world, player, false);
            if (mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
                final BlockPos hitPos = mop.func_178782_a();
                if (!world.func_175660_a(player, hitPos)) {
                    return EnumActionResult.FAIL;
                }
                final BlockPos placePos = hitPos.func_177972_a(mop.field_178784_b);
                if (player.func_175151_a(placePos, mop.field_178784_b, stack) && ManaItemHandler.requestManaExactForTool(stack, player, 75, true) && ((ItemBucket)Items.field_151131_as).func_180616_a(player, world, placePos)) {
                    for (int i = 0; i < 6; ++i) {
                        Botania.proxy.sparkleFX(pos.func_177958_n() + side.func_82601_c() + Math.random(), pos.func_177956_o() + side.func_96559_d() + Math.random(), pos.func_177952_p() + side.func_82599_e() + Math.random(), 0.2f, 0.2f, 1.0f, 1.0f, 5);
                    }
                    return EnumActionResult.SUCCESS;
                }
            }
            return EnumActionResult.FAIL;
        }
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
