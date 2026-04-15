// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.common.Botania;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemWorldSeed extends ItemMod
{
    public ItemWorldSeed() {
        super("worldSeed");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final BlockPos coords = world.func_175694_M();
        if (MathHelper.pointDistanceSpace(coords.func_177958_n() + 0.5, coords.func_177956_o() + 0.5, coords.func_177952_p() + 0.5, player.field_70165_t, player.field_70163_u, player.field_70161_v) > 24.0f) {
            player.field_70125_A = 0.0f;
            player.field_70177_z = 0.0f;
            player.func_70634_a(coords.func_177958_n() + 0.5, coords.func_177956_o() + 0.5, coords.func_177952_p() + 0.5);
            while (!world.func_184144_a((Entity)player, player.func_174813_aQ()).isEmpty()) {
                player.func_70634_a(player.field_70165_t, player.field_70163_u + 1.0, player.field_70161_v);
            }
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187534_aX, SoundCategory.PLAYERS, 1.0f, 1.0f);
            for (int i = 0; i < 50; ++i) {
                Botania.proxy.sparkleFX(player.field_70165_t + Math.random() * player.field_70130_N, player.field_70163_u - 1.6 + Math.random() * player.field_70131_O, player.field_70161_v + Math.random() * player.field_70130_N, 0.25f, 1.0f, 0.25f, 1.0f, 10);
            }
            stack.func_190918_g(1);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
}
