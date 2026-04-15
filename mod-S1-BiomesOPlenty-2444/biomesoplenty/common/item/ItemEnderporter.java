// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemEnderporter extends Item
{
    public ItemEnderporter() {
        this.field_77777_bU = 1;
        this.func_77656_e(9);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_184187_bx() != null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (world.field_73011_w.func_76569_d()) {
            stack.func_77972_a(1, (EntityLivingBase)player);
            player.func_70690_d(new PotionEffect(MobEffects.field_76440_q, 30, 999));
            player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 200, 999));
            player.func_70690_d(new PotionEffect(MobEffects.field_76439_r, 100, 999));
            player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 200, 3));
            player.func_70107_b((double)world.func_175694_M().func_177958_n(), 250.0, (double)world.func_175694_M().func_177952_p());
            world.func_184133_a(player, player.func_180425_c(), SoundEvents.field_187802_ec, SoundCategory.NEUTRAL, 1.0f, 5.0f);
        }
        else if (!world.field_72995_K) {
            final TextComponentTranslation msg = new TextComponentTranslation("enderporter.prevent", new Object[0]);
            msg.func_150256_b().func_150238_a(TextFormatting.DARK_PURPLE);
            player.func_145747_a((ITextComponent)msg);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}
