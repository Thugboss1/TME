// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.util.EnumActionResult;
import net.minecraft.stats.StatList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import biomesoplenty.common.entities.projectiles.EntityMudball;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemMudball extends Item
{
    public ItemMudball() {
        this.field_77777_bU = 16;
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190920_e(stack.func_190916_E() - 1);
        }
        world.func_184133_a(player, player.func_180425_c(), SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 0.5f, 0.4f / (ItemMudball.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (!world.field_72995_K) {
            final EntityMudball mudball = new EntityMudball(world, (EntityLivingBase)player);
            mudball.func_184538_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, 1.5f, 1.0f);
            world.func_72838_d((Entity)mudball);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
