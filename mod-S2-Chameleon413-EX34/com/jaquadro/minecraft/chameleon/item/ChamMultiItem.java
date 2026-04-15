// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.item;

import net.minecraft.util.IStringSerializable;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import java.util.function.IntFunction;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.chameleon.resources.IItemEnum;

public class ChamMultiItem<T extends Enum<T> & IItemEnum> extends Item implements IItemMeshMapper
{
    private final Class<T> clazz;
    private final IntFunction<T> metaLookup;
    
    public ChamMultiItem(final Class<T> clazz, final IntFunction<T> metaLookup) {
        this.clazz = clazz;
        this.metaLookup = metaLookup;
        this.func_77627_a(true);
        this.func_77656_e(0);
    }
    
    public String func_77667_c(final ItemStack itemStack) {
        final T material = this.metaLookup.apply(itemStack.func_77960_j());
        return super.func_77658_a() + "." + material.getUnlocalizedName();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTabs, final NonNullList<ItemStack> list) {
        if (this.func_194125_a(creativeTabs)) {
            for (final T entry : this.clazz.getEnumConstants()) {
                list.add((Object)new ItemStack((Item)this, 1, entry.getMetadata()));
            }
        }
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final T entry : this.clazz.getEnumConstants()) {
            final ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName().toString() + '_' + ((IStringSerializable)entry).func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, entry.getMetadata()), (Object)location));
        }
        return mappings;
    }
}
