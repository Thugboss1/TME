// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mekanism.common.MekanismItems;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.tier.BinTier;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.NonNullList;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.item.ItemProxy;
import mekanism.common.inventory.InventoryBin;
import net.minecraft.inventory.IInventory;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class BinRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe
{
    private static boolean registered;
    
    public BinRecipe() {
        if (!BinRecipe.registered) {
            MinecraftForge.EVENT_BUS.register((Object)this);
            BinRecipe.registered = true;
        }
        this.setRegistryName("bin");
    }
    
    public boolean func_77569_a(@Nonnull final InventoryCrafting inv, @Nonnull final World world) {
        return !this.func_77572_b(inv).func_190926_b();
    }
    
    private boolean isBin(final ItemStack itemStack) {
        return !itemStack.func_190926_b() && BlockStateBasic.BasicBlockType.get(itemStack) == BlockStateBasic.BasicBlockType.BIN && itemStack.func_190916_E() <= 1;
    }
    
    @Nonnull
    public ItemStack func_77572_b(@Nonnull final InventoryCrafting inv) {
        return this.getResult((IInventory)inv);
    }
    
    public ItemStack getResult(final IInventory inv) {
        ItemStack bin = ItemStack.field_190927_a;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (this.isBin(stack)) {
                if (!bin.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                bin = stack.func_77946_l();
            }
        }
        if (bin.func_190926_b() || bin.func_190916_E() > 1) {
            return ItemStack.field_190927_a;
        }
        ItemStack addStack = ItemStack.field_190927_a;
        for (int j = 0; j < 9; ++j) {
            final ItemStack stack2 = inv.func_70301_a(j);
            if (!stack2.func_190926_b() && !this.isBin(stack2)) {
                if (!addStack.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                addStack = stack2.func_77946_l();
            }
        }
        final InventoryBin binInv = new InventoryBin(bin);
        if (!addStack.func_190926_b()) {
            if (!(addStack.func_77973_b() instanceof ItemProxy)) {
                if (!binInv.getItemType().func_190926_b() && !ItemHandlerHelper.canItemStacksStack(binInv.getItemType(), addStack)) {
                    return ItemStack.field_190927_a;
                }
                binInv.add(addStack);
            }
            return bin;
        }
        return binInv.removeStack();
    }
    
    @Nonnull
    public ItemStack func_77571_b() {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_192399_d() {
        return true;
    }
    
    @Nonnull
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)ForgeHooks.defaultRecipeGetRemainingItems(inv);
    }
    
    @SubscribeEvent
    public void onCrafting(final PlayerEvent.ItemCraftedEvent event) {
        if (!this.getResult(event.craftMatrix).func_190926_b()) {
            if (!this.isBin(event.crafting)) {
                for (int i = 0; i < event.craftMatrix.func_70302_i_(); ++i) {
                    if (this.isBin(event.craftMatrix.func_70301_a(i))) {
                        final ItemStack bin = event.craftMatrix.func_70301_a(i);
                        final InventoryBin inv = new InventoryBin(bin.func_77946_l());
                        final int size = inv.getItemCount();
                        final ItemStack testRemove = inv.removeStack();
                        int newCount = size - testRemove.func_190916_E();
                        if (inv.getTier() == BinTier.CREATIVE) {
                            newCount = size;
                        }
                        ItemDataUtils.setInt(bin, "newCount", newCount);
                    }
                }
            }
            else {
                int bin2 = -1;
                int other = -1;
                for (int j = 0; j < event.craftMatrix.func_70302_i_(); ++j) {
                    if (this.isBin(event.craftMatrix.func_70301_a(j))) {
                        bin2 = j;
                    }
                    else if (!this.isBin(event.craftMatrix.func_70301_a(j)) && !event.craftMatrix.func_70301_a(j).func_190926_b()) {
                        other = j;
                    }
                }
                final ItemStack binStack = event.craftMatrix.func_70301_a(bin2);
                final ItemStack otherStack = event.craftMatrix.func_70301_a(other);
                final ItemStack testRemain = new InventoryBin(binStack.func_77946_l()).add(otherStack.func_77946_l());
                if (!testRemain.func_190926_b() && testRemain.func_190916_E() > 0) {
                    final ItemStack proxy = new ItemStack(MekanismItems.ItemProxy);
                    ((ItemProxy)proxy.func_77973_b()).setSavedItem(proxy, testRemain.func_77946_l());
                    event.craftMatrix.func_70299_a(other, proxy);
                }
                else {
                    event.craftMatrix.func_70299_a(other, ItemStack.field_190927_a);
                }
            }
        }
    }
    
    public boolean func_194133_a(final int width, final int height) {
        return width * height >= 1;
    }
}
