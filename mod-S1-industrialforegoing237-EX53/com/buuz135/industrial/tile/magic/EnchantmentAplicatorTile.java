// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.magic;

import net.minecraftforge.items.ItemHandlerHelper;
import com.buuz135.industrial.utils.WorkUtils;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemElytra;
import net.minecraft.item.ItemHoe;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class EnchantmentAplicatorTile extends CustomElectricMachine
{
    private ItemStackHandler inEnchantedBook;
    private ItemStackHandler inItem;
    private ItemStackHandler outEnchantedItem;
    private IFluidTank experienceTank;
    
    public EnchantmentAplicatorTile() {
        super(EnchantmentAplicatorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.initInputInv();
        this.initOutputInv();
    }
    
    private void initInputInv() {
        this.experienceTank = this.addFluidTank((Fluid)FluidsRegistry.ESSENCE, 32000, EnumDyeColor.LIME, "Experience tank", new BoundingRectangle(50, 25, 18, 54));
        this.inEnchantedBook = new ItemStackHandler(1) {
            protected void onContentsChanged(final int slot) {
                EnchantmentAplicatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.inEnchantedBook, EnumDyeColor.PURPLE, "Input enchanted books", 100, 25, 1, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return stack.func_77973_b().equals(Items.field_151134_bR);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.inEnchantedBook, "ench_aplic_in_book");
        this.inItem = new ItemStackHandler(1) {
            protected void onContentsChanged(final int slot) {
                EnchantmentAplicatorTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.inItem, EnumDyeColor.GREEN, "Input items", 136, 25, 1, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return (stack.func_77973_b().getItemEnchantability(stack) > 0 && (stack.func_77948_v() || stack.func_77956_u())) || stack.func_77973_b().equals(Items.field_151134_bR) || stack.func_77973_b() instanceof ItemHoe || stack.func_77973_b() instanceof ItemElytra;
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.inItem, "ench_aplic_in_item");
    }
    
    private void initOutputInv() {
        this.outEnchantedItem = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                EnchantmentAplicatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outEnchantedItem, EnumDyeColor.MAGENTA, "Enchanted items", 100, 61, 3, 1) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outEnchantedItem, "ench_aplic_out_item");
    }
    
    public double getLevels() {
        final ItemStack itemstack1 = this.inItem.getStackInSlot(0);
        final ItemStack itemstack2 = this.inEnchantedBook.getStackInSlot(0);
        final Map<Enchantment, Integer> map = EnchantmentHelper.func_82781_a(itemstack1);
        final Map<Enchantment, Integer> map2 = EnchantmentHelper.func_82781_a(itemstack2);
        int amount = 0;
        for (final Enchantment enchantment1 : map2.keySet()) {
            if (enchantment1 != null) {
                final int firstEnchantmentLevel = map.getOrDefault(enchantment1, 0);
                int secondEnchantmentLevel = map2.get(enchantment1);
                secondEnchantmentLevel = ((firstEnchantmentLevel == secondEnchantmentLevel) ? (secondEnchantmentLevel + 1) : Math.max(secondEnchantmentLevel, firstEnchantmentLevel));
                for (final Enchantment enchantment2 : map.keySet()) {
                    if (enchantment2 != enchantment1 && !enchantment1.func_191560_c(enchantment2)) {
                        ++amount;
                    }
                }
                if (secondEnchantmentLevel > enchantment1.func_77325_b()) {
                    secondEnchantmentLevel = enchantment1.func_77325_b();
                }
                map.put(enchantment1, secondEnchantmentLevel);
                int rarity = 0;
                switch (enchantment1.func_77324_c()) {
                    case COMMON: {
                        rarity = 1;
                        break;
                    }
                    case UNCOMMON: {
                        rarity = 2;
                        break;
                    }
                    case RARE: {
                        rarity = 4;
                        break;
                    }
                    case VERY_RARE: {
                        rarity = 8;
                        break;
                    }
                }
                amount += rarity * secondEnchantmentLevel;
            }
        }
        return amount / 2;
    }
    
    public boolean canWork() {
        return !this.inItem.getStackInSlot(0).func_190926_b() && !this.inEnchantedBook.getStackInSlot(0).func_190926_b();
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (!this.canWork()) {
            return 0.0f;
        }
        final int xp = (int)(this.getLevels() * 200.0);
        if (this.experienceTank.getFluidAmount() < xp || !ItemHandlerHelper.insertItem((IItemHandler)this.outEnchantedItem, this.inItem.getStackInSlot(0), true).func_190926_b()) {
            return 0.0f;
        }
        final Map<Enchantment, Integer> mapFirst = EnchantmentHelper.func_82781_a(this.inEnchantedBook.getStackInSlot(0));
        final Map<Enchantment, Integer> mapSecond = EnchantmentHelper.func_82781_a(this.inItem.getStackInSlot(0));
        int incompatibleAmount = 0;
        final ItemStack stack = this.inItem.getStackInSlot(0).func_77946_l();
        for (final Enchantment enchantmentFirst : mapFirst.keySet()) {
            boolean isIncompatible = false;
            for (final Enchantment enchantmentSecond : mapSecond.keySet()) {
                if (enchantmentFirst.equals(enchantmentSecond)) {
                    continue;
                }
                if (!enchantmentFirst.func_191560_c(enchantmentSecond) || !enchantmentFirst.canApplyAtEnchantingTable(stack)) {
                    isIncompatible = true;
                    ++incompatibleAmount;
                    break;
                }
            }
            if (isIncompatible) {
                continue;
            }
            if (enchantmentFirst == null) {
                continue;
            }
            if (mapSecond.containsKey(enchantmentFirst) && mapFirst.get(enchantmentFirst).equals(mapSecond.get(enchantmentFirst)) && mapFirst.get(enchantmentFirst) >= enchantmentFirst.func_77325_b()) {
                return 0.0f;
            }
            final int value = (mapSecond.containsKey(enchantmentFirst) && mapFirst.get(enchantmentFirst).equals(mapSecond.get(enchantmentFirst))) ? Math.min(mapFirst.get(enchantmentFirst) + 1, enchantmentFirst.func_77325_b()) : mapFirst.get(enchantmentFirst);
            if (mapSecond.replace(enchantmentFirst, value) != null) {
                continue;
            }
            mapSecond.put(enchantmentFirst, value);
        }
        if (incompatibleAmount == mapFirst.size()) {
            return 0.0f;
        }
        EnchantmentHelper.func_82782_a((Map)mapSecond, stack);
        ItemHandlerHelper.insertItem((IItemHandler)this.outEnchantedItem, stack, false);
        this.inItem.getStackInSlot(0).func_190920_e(0);
        this.inEnchantedBook.getStackInSlot(0).func_190920_e(0);
        this.experienceTank.drain(xp, true);
        return 1.0f;
    }
}
