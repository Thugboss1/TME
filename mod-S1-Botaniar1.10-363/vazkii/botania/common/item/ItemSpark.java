// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntitySpark;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.IManaGivingItem;

public class ItemSpark extends ItemMod implements IManaGivingItem
{
    public ItemSpark() {
        super("spark");
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xv, final float yv, final float zv) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof ISparkAttachable) {
            final ISparkAttachable attach = (ISparkAttachable)tile;
            final ItemStack stack = player.func_184586_b(hand);
            if (attach.canAttachSpark(stack) && attach.getAttachedSpark() == null) {
                if (!world.field_72995_K) {
                    stack.func_190918_g(1);
                    final EntitySpark spark = new EntitySpark(world);
                    spark.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.5, pos.func_177952_p() + 0.5);
                    world.func_72838_d((Entity)spark);
                    attach.attachSpark(spark);
                    VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
                }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
}
