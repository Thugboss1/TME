// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import java.util.List;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemTreasure extends ItemModRelic
{
    public ItemTreasure() {
        super("treasurebox");
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        if (this.isRightPlayer(player, stack)) {
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187737_v, SoundCategory.PLAYERS, 0.5f, 0.4f / (world.field_73012_v.nextFloat() * 0.4f + 0.8f));
            player.func_70099_a(new ItemStack(ModItems.rewardbag, 20), 0.0f).func_174868_q();
            player.func_70099_a(new ItemStack(ModItems.rewardbag, 12, 1), 0.0f).func_174868_q();
            player.func_70099_a(new ItemStack(ModItems.rewardbag, 9, 2), 0.0f).func_174868_q();
            player.func_70099_a(new ItemStack(ModItems.rewardbag, 9, 3), 0.0f).func_174868_q();
            player.func_70099_a(new ItemStack(ModItems.material, 1, 3), 0.0f).func_174868_q();
            stack.func_190918_g(1);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
}
