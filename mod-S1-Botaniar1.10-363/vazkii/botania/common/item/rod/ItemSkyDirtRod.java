// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.rod;

import net.minecraft.util.EnumActionResult;
import vazkii.botania.common.Botania;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemSkyDirtRod extends ItemDirtRod
{
    public ItemSkyDirtRod() {
        super("skyDirtRod");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K && ManaItemHandler.requestManaExactForTool(stack, player, 150, false)) {
            final Vector3 playerVec = Vector3.fromEntityCenter((Entity)player);
            final Vector3 lookVec = new Vector3(player.func_70040_Z()).multiply(3.0);
            final Vector3 placeVec = playerVec.add(lookVec);
            final int x = MathHelper.func_76128_c(placeVec.x);
            final int y = MathHelper.func_76128_c(placeVec.y) + 1;
            final int z = MathHelper.func_76128_c(placeVec.z);
            final int entities = world.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB((double)x, (double)y, (double)z, (double)(x + 1), (double)(y + 1), (double)(z + 1))).size();
            if (entities == 0) {
                final ItemStack stackToPlace = new ItemStack(Blocks.field_150346_d);
                player.func_184611_a(hand, stackToPlace);
                stackToPlace.func_179546_a(player, world, new BlockPos(x, y, z), hand, EnumFacing.DOWN, 0.0f, 0.0f, 0.0f);
                player.func_184611_a(hand, stack);
                if (stackToPlace.func_190926_b()) {
                    ManaItemHandler.requestManaExactForTool(stack, player, 150, true);
                    for (int i = 0; i < 6; ++i) {
                        Botania.proxy.sparkleFX(x + Math.random(), y + Math.random(), z + Math.random(), 0.35f, 0.2f, 0.05f, 1.0f, 5);
                    }
                }
            }
        }
        if (world.field_72995_K) {
            player.func_184609_a(hand);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
