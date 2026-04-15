// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.advancements.PlayerAdvancements;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumHand;
import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;

public final class PlayerHelper
{
    public static boolean hasAnyHeldItem(final EntityPlayer player) {
        return !player.func_184614_ca().func_190926_b() || !player.func_184592_cb().func_190926_b();
    }
    
    public static boolean hasHeldItem(final EntityPlayer player, final Item item) {
        return (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == item) || (!player.func_184592_cb().func_190926_b() && player.func_184592_cb().func_77973_b() == item);
    }
    
    public static boolean hasHeldItemClass(final EntityPlayer player, final Item template) {
        return hasHeldItemClass(player, template.getClass());
    }
    
    public static boolean hasHeldItemClass(final EntityPlayer player, final Class<?> template) {
        return (!player.func_184614_ca().func_190926_b() && template.isAssignableFrom(player.func_184614_ca().func_77973_b().getClass())) || (!player.func_184592_cb().func_190926_b() && template.isAssignableFrom(player.func_184592_cb().func_77973_b().getClass()));
    }
    
    public static ItemStack getFirstHeldItem(final EntityPlayer player, final Item item) {
        final ItemStack main = player.func_184614_ca();
        final ItemStack offhand = player.func_184592_cb();
        if (!main.func_190926_b() && item == main.func_77973_b()) {
            return main;
        }
        if (!offhand.func_190926_b() && item == offhand.func_77973_b()) {
            return offhand;
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getFirstHeldItemClass(final EntityPlayer player, final Class<?> template) {
        final ItemStack main = player.func_184614_ca();
        final ItemStack offhand = player.func_184592_cb();
        if (!main.func_190926_b() && template.isAssignableFrom(main.func_77973_b().getClass())) {
            return main;
        }
        if (!offhand.func_190926_b() && template.isAssignableFrom(offhand.func_77973_b().getClass())) {
            return offhand;
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getAmmo(final EntityPlayer player, final Predicate<ItemStack> ammoFunc) {
        if (ammoFunc.test(player.func_184586_b(EnumHand.OFF_HAND))) {
            return player.func_184586_b(EnumHand.OFF_HAND);
        }
        if (ammoFunc.test(player.func_184586_b(EnumHand.MAIN_HAND))) {
            return player.func_184586_b(EnumHand.MAIN_HAND);
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (ammoFunc.test(itemstack)) {
                return itemstack;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean hasAmmo(final EntityPlayer player, final Predicate<ItemStack> ammoFunc) {
        return !getAmmo(player, ammoFunc).func_190926_b();
    }
    
    public static void consumeAmmo(final EntityPlayer player, final Predicate<ItemStack> ammoFunc) {
        final ItemStack ammo = getAmmo(player, ammoFunc);
        if (!ammo.func_190926_b()) {
            ammo.func_190918_g(1);
        }
    }
    
    public static boolean hasItem(final EntityPlayer player, final Predicate<ItemStack> itemFunc) {
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            if (itemFunc.test(player.field_71071_by.func_70301_a(i))) {
                return true;
            }
        }
        return false;
    }
    
    public static void grantCriterion(final EntityPlayerMP player, final ResourceLocation advancementId, final String criterion) {
        final PlayerAdvancements advancements = player.func_192039_O();
        final AdvancementManager manager = player.func_71121_q().func_191952_z();
        final Advancement advancement = manager.func_192778_a(advancementId);
        if (advancement != null) {
            advancements.func_192750_a(advancement, criterion);
        }
    }
    
    private PlayerHelper() {
    }
}
