// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite;

import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.ref.ItemName;
import com.chocohead.gravisuite.items.ItemCraftingThings;
import com.chocohead.gravisuite.items.ItemVajra;
import com.chocohead.gravisuite.items.ItemGraviTool;
import com.chocohead.gravisuite.items.ItemAdvancedChainsaw;
import com.chocohead.gravisuite.items.ItemAdvancedDrill;
import com.chocohead.gravisuite.items.ItemGraviChestplate;
import com.chocohead.gravisuite.items.ItemUltimateLappack;
import com.chocohead.gravisuite.items.ItemAdvancedNanoChestplate;
import com.chocohead.gravisuite.items.ItemAdvancedElectricJetpack;
import com.chocohead.gravisuite.items.ItemAdvancedLappack;
import net.minecraftforge.fml.relauncher.Side;
import ic2.core.ref.IMultiItem;
import net.minecraft.item.ItemStack;
import ic2.core.block.state.IIdProvider;
import ic2.core.ref.IItemModelProvider;
import net.minecraft.item.Item;

public enum GS_Items
{
    ADVANCED_LAPPACK, 
    ADVANCED_JETPACK, 
    ADVANCED_NANO_CHESTPLATE, 
    ULTIMATE_LAPPACK, 
    GRAVI_CHESTPLATE, 
    ADVANCED_DRILL, 
    ADVANCED_CHAINSAW, 
    GRAVITOOL, 
    VAJRA, 
    CRAFTING;
    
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
        GS_Items.ADVANCED_LAPPACK.setInstance(new ItemAdvancedLappack());
        GS_Items.ADVANCED_JETPACK.setInstance(new ItemAdvancedElectricJetpack());
        GS_Items.ADVANCED_NANO_CHESTPLATE.setInstance(new ItemAdvancedNanoChestplate());
        GS_Items.ULTIMATE_LAPPACK.setInstance(new ItemUltimateLappack());
        GS_Items.GRAVI_CHESTPLATE.setInstance(new ItemGraviChestplate());
        GS_Items.ADVANCED_DRILL.setInstance(new ItemAdvancedDrill());
        GS_Items.ADVANCED_CHAINSAW.setInstance(new ItemAdvancedChainsaw());
        GS_Items.GRAVITOOL.setInstance(new ItemGraviTool());
        GS_Items.VAJRA.setInstance(new ItemVajra());
        GS_Items.CRAFTING.setInstance(new ItemCraftingThings());
        if (side == Side.CLIENT) {
            doModelGuf();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static void doModelGuf() {
        for (final GS_Items item : values()) {
            item.getInstance().registerModels((ItemName)null);
        }
    }
}
