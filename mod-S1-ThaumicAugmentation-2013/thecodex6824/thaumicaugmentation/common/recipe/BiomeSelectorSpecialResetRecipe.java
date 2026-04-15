// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.recipe;

import java.util.Iterator;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityBiomeSelector;
import thecodex6824.thaumicaugmentation.api.item.IBiomeSelector;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BiomeSelectorSpecialResetRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 2;
    }
    
    public boolean func_77569_a(final InventoryCrafting inv, final World worldIn) {
        boolean pearl = false;
        boolean biome = false;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                final IBiomeSelector b = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
                if (b != null && b.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                    if (biome) {
                        return false;
                    }
                    biome = true;
                }
                else {
                    if (stack.func_77973_b() != ItemsTC.primordialPearl) {
                        return false;
                    }
                    if (pearl) {
                        return false;
                    }
                    pearl = true;
                }
            }
        }
        return pearl && biome;
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inv) {
        boolean pearl = false;
        ItemStack biome = ItemStack.field_190927_a;
        for (int i = 0; i < Math.min(inv.func_70302_i_(), 9); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (stack != null && !stack.func_190926_b()) {
                final IBiomeSelector b = (IBiomeSelector)stack.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null);
                if (b != null && b.getBiomeID().equals((Object)IBiomeSelector.EMPTY)) {
                    if (!biome.func_190926_b()) {
                        return ItemStack.field_190927_a;
                    }
                    biome = stack;
                }
                else {
                    if (stack.func_77973_b() != ItemsTC.primordialPearl) {
                        return ItemStack.field_190927_a;
                    }
                    if (pearl) {
                        return ItemStack.field_190927_a;
                    }
                    pearl = true;
                }
            }
        }
        if (pearl && !biome.func_190926_b()) {
            final ItemStack output = biome.func_77946_l();
            ((IBiomeSelector)output.getCapability((Capability)CapabilityBiomeSelector.BIOME_SELECTOR, (EnumFacing)null)).setBiomeID(IBiomeSelector.RESET);
            return output;
        }
        return ItemStack.field_190927_a;
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        final NonNullList<ItemStack> ret = (NonNullList<ItemStack>)super.func_179532_b(inv);
        boolean foundPearl = false;
        for (final ItemStack s : ret) {
            if (s.func_77973_b() == ItemsTC.primordialPearl) {
                s.func_77964_b(s.func_77952_i() - 1);
                foundPearl = true;
                break;
            }
        }
        if (!foundPearl) {
            ret.set(ret.indexOf((Object)ItemStack.field_190927_a), (Object)new ItemStack(ItemsTC.primordialPearl, 1, 7));
        }
        return ret;
    }
    
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
}
