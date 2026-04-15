// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.ref.ItemName;
import com.chocohead.advsolar.items.ItemDoubleSlab;
import com.chocohead.advsolar.items.ItemCraftingThings;
import com.chocohead.advsolar.items.ItemArmourSolarHelmet;
import net.minecraftforge.fml.relauncher.Side;
import ic2.core.ref.IMultiItem;
import net.minecraft.item.ItemStack;
import ic2.core.block.state.IIdProvider;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.Item;

public enum ASP_Items
{
    ADVANCED_SOLAR_HELMET, 
    HYBRID_SOLAR_HELMET, 
    ULTIMATE_HYBRID_SOLAR_HELMET, 
    CRAFTING, 
    DOUBLE_STONE_SLAB;
    
    private Item instance;
    
    public <T extends Item & IItemModelProvider> T getInstance() {
        return (T)this.instance;
    }
    
    public <T extends Enum<T> & IIdProvider> ItemStack getItemStack(final T variant) {
        if (this.instance == null) {
            return null;
        }
        if (this.instance instanceof IMultiItem) {
            final IMultiItem<T> multiItem = (IMultiItem<T>)this.instance;
            return multiItem.getItemStack((IIdProvider)variant);
        }
        if (variant == null) {
            return new ItemStack(this.instance);
        }
        throw new IllegalArgumentException("Not applicable");
    }
    
    public <T extends Item & IItemModelProvider> void setInstance(final T instance) {
        if (this.instance != null) {
            throw new IllegalStateException("Duplicate instances!");
        }
        this.instance = instance;
    }
    
    static void buildItems(final Side side) {
        ASP_Items.ADVANCED_SOLAR_HELMET.setInstance(new ItemArmourSolarHelmet(ItemArmourSolarHelmet.SolarHelmetTypes.ADVANCED));
        ASP_Items.HYBRID_SOLAR_HELMET.setInstance(new ItemArmourSolarHelmet(ItemArmourSolarHelmet.SolarHelmetTypes.HYBRID));
        ASP_Items.ULTIMATE_HYBRID_SOLAR_HELMET.setInstance(new ItemArmourSolarHelmet(ItemArmourSolarHelmet.SolarHelmetTypes.ULTIMATE));
        ASP_Items.CRAFTING.setInstance(new ItemCraftingThings());
        ASP_Items.DOUBLE_STONE_SLAB.setInstance(new ItemDoubleSlab());
        if (side == Side.CLIENT) {
            doModelGuf();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void doModelGuf() {
        for (final ASP_Items item : values()) {
            item.getInstance().registerModels((ItemName)null);
        }
    }
}
