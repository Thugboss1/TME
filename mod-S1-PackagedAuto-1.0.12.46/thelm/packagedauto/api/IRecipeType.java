// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import java.awt.Color;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.Optional;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import mezz.jei.api.gui.IRecipeLayout;
import java.util.Collections;
import java.util.List;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.util.ResourceLocation;

public interface IRecipeType
{
    ResourceLocation getName();
    
    String getLocalizedName();
    
    String getLocalizedNameShort();
    
    IRecipeInfo getNewRecipeInfo();
    
    IntSet getEnabledSlots();
    
    default boolean canSetOutput() {
        return false;
    }
    
    default boolean hasMachine() {
        return true;
    }
    
    default boolean isOrdered() {
        return false;
    }
    
    default List<String> getJEICategories() {
        return Collections.emptyList();
    }
    
    @Optional.Method(modid = "jei")
    default Int2ObjectMap<ItemStack> getRecipeTransferMap(final IRecipeLayout recipeLayout, final String category) {
        return (Int2ObjectMap<ItemStack>)Int2ObjectMaps.emptyMap();
    }
    
    @SideOnly(Side.CLIENT)
    Object getRepresentation();
    
    @SideOnly(Side.CLIENT)
    Color getSlotColor(final int p0);
}
