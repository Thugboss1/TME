// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import blusunrize.immersiveengineering.common.Config;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipePowerpack extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        ItemStack powerpack = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (powerpack.func_190926_b() && IEContent.itemPowerpack.equals(stackInSlot.func_77973_b())) {
                    powerpack = stackInSlot;
                }
                else {
                    if (!armor.func_190926_b() || !this.isValidArmor(stackInSlot)) {
                        return false;
                    }
                    armor = stackInSlot;
                }
            }
        }
        return (!powerpack.func_190926_b() && !armor.func_190926_b() && !ItemNBTHelper.hasKey(armor, "IE:Powerpack")) || (!armor.func_190926_b() && ItemNBTHelper.hasKey(armor, "IE:Powerpack") && powerpack.func_190926_b());
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack powerpack = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (powerpack.func_190926_b() && IEContent.itemPowerpack.equals(stackInSlot.func_77973_b())) {
                    powerpack = stackInSlot;
                }
                else if (armor.func_190926_b() && this.isValidArmor(stackInSlot)) {
                    armor = stackInSlot;
                }
            }
        }
        if (!powerpack.func_190926_b() && !armor.func_190926_b() && !ItemNBTHelper.hasKey(armor, "IE:Powerpack")) {
            final ItemStack output = armor.func_77946_l();
            ItemNBTHelper.setItemStack(output, "IE:Powerpack", powerpack.func_77946_l());
            return output;
        }
        if (!armor.func_190926_b() && ItemNBTHelper.hasKey(armor, "IE:Powerpack")) {
            final ItemStack output = armor.func_77946_l();
            ItemNBTHelper.remove(output, "IE:Powerpack");
            return output;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return new ItemStack(IEContent.itemPowerpack, 1, 0);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
        for (int i = 0; i < remaining.size(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b() && ItemNBTHelper.hasKey(stackInSlot, "IE:Powerpack")) {
                remaining.set(i, (Object)ItemNBTHelper.getItemStack(stackInSlot, "IE:Powerpack"));
            }
        }
        return remaining;
    }
    
    private boolean isValidArmor(final ItemStack stack) {
        if (!(stack.func_77973_b() instanceof ItemArmor) || ((ItemArmor)stack.func_77973_b()).field_77881_a != EntityEquipmentSlot.CHEST) {
            return false;
        }
        if (stack.func_77973_b() == IEContent.itemPowerpack) {
            return false;
        }
        final String regName = stack.func_77973_b().getRegistryName().toString();
        for (final String s : Config.IEConfig.Tools.powerpack_whitelist) {
            if (regName.equals(s)) {
                return true;
            }
        }
        for (final String s : Config.IEConfig.Tools.powerpack_blacklist) {
            if (regName.equals(s)) {
                return false;
            }
        }
        return true;
    }
}
