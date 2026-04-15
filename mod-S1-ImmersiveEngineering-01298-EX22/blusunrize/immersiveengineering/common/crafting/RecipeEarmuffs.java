// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.item.EnumDyeColor;
import blusunrize.immersiveengineering.common.items.IEItemInterfaces;
import java.util.List;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import blusunrize.immersiveengineering.common.IEContent;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class RecipeEarmuffs extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_77569_a(final InventoryCrafting inv, final World world) {
        ItemStack earmuffs = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        final List<ItemStack> list = Lists.newArrayList();
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (earmuffs.func_190926_b() && IEContent.itemEarmuffs.equals(stackInSlot.func_77973_b())) {
                    earmuffs = stackInSlot;
                }
                else if (armor.func_190926_b() && stackInSlot.func_77973_b() instanceof ItemArmor && ((ItemArmor)stackInSlot.func_77973_b()).field_77881_a == EntityEquipmentSlot.HEAD && !IEContent.itemEarmuffs.equals(stackInSlot.func_77973_b())) {
                    armor = stackInSlot;
                }
                else {
                    if (!Utils.isDye(stackInSlot)) {
                        return false;
                    }
                    list.add(stackInSlot);
                }
            }
        }
        return (!earmuffs.func_190926_b() && (!armor.func_190926_b() || !list.isEmpty())) || (!armor.func_190926_b() && ItemNBTHelper.hasKey(armor, "IE:Earmuffs") && earmuffs.func_190926_b() && list.isEmpty());
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        ItemStack earmuffs = ItemStack.field_190927_a;
        ItemStack armor = ItemStack.field_190927_a;
        final int[] colourArray = new int[3];
        int j = 0;
        int totalColourSets = 0;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b()) {
                if (earmuffs.func_190926_b() && IEContent.itemEarmuffs.equals(stackInSlot.func_77973_b())) {
                    earmuffs = stackInSlot;
                    final int colour = ((IEItemInterfaces.IColouredItem)earmuffs.func_77973_b()).getColourForIEItem(earmuffs, 0);
                    final float r = (colour >> 16 & 0xFF) / 255.0f;
                    final float g = (colour >> 8 & 0xFF) / 255.0f;
                    final float b = (colour & 0xFF) / 255.0f;
                    j += (int)(Math.max(r, Math.max(g, b)) * 255.0f);
                    colourArray[0] += (int)(r * 255.0f);
                    colourArray[1] += (int)(g * 255.0f);
                    colourArray[2] += (int)(b * 255.0f);
                    ++totalColourSets;
                }
                else if (Utils.isDye(stackInSlot)) {
                    final float[] afloat = EntitySheep.func_175513_a(EnumDyeColor.func_176766_a(Utils.getDye(stackInSlot)));
                    final int r2 = (int)(afloat[0] * 255.0f);
                    final int g2 = (int)(afloat[1] * 255.0f);
                    final int b2 = (int)(afloat[2] * 255.0f);
                    j += Math.max(r2, Math.max(g2, b2));
                    final int[] array = colourArray;
                    final int n = 0;
                    array[n] += r2;
                    final int[] array2 = colourArray;
                    final int n2 = 1;
                    array2[n2] += g2;
                    final int[] array3 = colourArray;
                    final int n3 = 2;
                    array3[n3] += b2;
                    ++totalColourSets;
                }
                else if (armor.func_190926_b() && stackInSlot.func_77973_b() instanceof ItemArmor && ((ItemArmor)stackInSlot.func_77973_b()).field_77881_a == EntityEquipmentSlot.HEAD && !IEContent.itemEarmuffs.equals(stackInSlot.func_77973_b())) {
                    armor = stackInSlot;
                }
            }
        }
        if (!earmuffs.func_190926_b()) {
            if (totalColourSets > 1) {
                int r3 = colourArray[0] / totalColourSets;
                int g3 = colourArray[1] / totalColourSets;
                int b3 = colourArray[2] / totalColourSets;
                final float colourMod = j / (float)totalColourSets;
                final float highestColour = (float)Math.max(r3, Math.max(g3, b3));
                r3 = (int)(r3 * colourMod / highestColour);
                g3 = (int)(g3 * colourMod / highestColour);
                b3 = (int)(b3 * colourMod / highestColour);
                int newColour = (r3 << 8) + g3;
                newColour = (newColour << 8) + b3;
                ItemNBTHelper.setInt(earmuffs, "IE:EarmuffColour", newColour);
            }
            ItemStack output;
            if (!armor.func_190926_b()) {
                output = armor.func_77946_l();
                ItemNBTHelper.setItemStack(output, "IE:Earmuffs", earmuffs.func_77946_l());
            }
            else {
                output = earmuffs.func_77946_l();
            }
            return output;
        }
        if (!armor.func_190926_b() && ItemNBTHelper.hasKey(armor, "IE:Earmuffs")) {
            final ItemStack output = armor.func_77946_l();
            ItemNBTHelper.remove(output, "IE:Earmuffs");
            return output;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width >= 2 && height >= 2;
    }
    
    public ItemStack func_77571_b() {
        return new ItemStack((Item)IEContent.itemBullet, 1, 10);
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> remaining = (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
        for (int i = 0; i < remaining.size(); ++i) {
            final ItemStack stackInSlot = inv.func_70301_a(i);
            if (!stackInSlot.func_190926_b() && ItemNBTHelper.hasKey(stackInSlot, "IE:Earmuffs")) {
                remaining.set(i, (Object)ItemNBTHelper.getItemStack(stackInSlot, "IE:Earmuffs"));
            }
        }
        return remaining;
    }
}
