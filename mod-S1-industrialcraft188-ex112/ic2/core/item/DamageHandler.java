// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item;

import net.minecraft.entity.player.EntityPlayerMP;
import ic2.core.IC2;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import ic2.api.item.ICustomDamageItem;
import net.minecraft.item.ItemStack;

public class DamageHandler
{
    public static int getDamage(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item == null) {
            return 0;
        }
        if (item instanceof ICustomDamageItem) {
            return ((ICustomDamageItem)item).getCustomDamage(stack);
        }
        return stack.func_77952_i();
    }
    
    public static void setDamage(final ItemStack stack, final int damage, final boolean displayOnly) {
        final Item item = stack.func_77973_b();
        if (item == null) {
            return;
        }
        if (item instanceof ICustomDamageItem) {
            ((ICustomDamageItem)item).setCustomDamage(stack, damage);
        }
        else if (item instanceof IPseudoDamageItem) {
            if (!displayOnly) {
                throw new IllegalStateException("can't damage " + stack + " physically");
            }
            ((IPseudoDamageItem)item).setStackDamage(stack, damage);
        }
        else {
            stack.func_77964_b(damage);
        }
    }
    
    public static int getMaxDamage(final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (item == null) {
            return 0;
        }
        if (item instanceof ICustomDamageItem) {
            return ((ICustomDamageItem)item).getMaxCustomDamage(stack);
        }
        return stack.func_77958_k();
    }
    
    public static boolean damage(final ItemStack stack, final int damage, final EntityLivingBase src) {
        final Item item = stack.func_77973_b();
        if (item == null) {
            return false;
        }
        if (item instanceof ICustomDamageItem) {
            return ((ICustomDamageItem)item).applyCustomDamage(stack, damage, src);
        }
        if (src != null) {
            stack.func_77972_a(damage, src);
            return true;
        }
        return stack.func_96631_a(damage, IC2.random, (EntityPlayerMP)((src instanceof EntityPlayerMP) ? src : null));
    }
}
