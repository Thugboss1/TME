// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.item;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.properties.IProperty;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.block.properties.PropertyEnum;
import java.util.function.IntFunction;
import com.jaquadro.minecraft.chameleon.resources.IItemVariantProvider;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.item.ItemBlock;
import com.jaquadro.minecraft.chameleon.resources.IItemEnum;

public class ChamMultiItemBlock<T extends Enum<T> & IItemEnum> extends ItemBlock implements IItemMeshMapper, IItemVariantProvider
{
    private final Class<T> clazz;
    private final IntFunction<T> metaLookup;
    private final PropertyEnum<T> property;
    
    public ChamMultiItemBlock(final Block block, final PropertyEnum<T> property, final Class<T> clazz, final IntFunction<T> metaLookup) {
        super(block);
        this.property = property;
        this.clazz = clazz;
        this.metaLookup = metaLookup;
        this.setRegistryName(block.getRegistryName());
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack itemStack) {
        final T material = this.metaLookup.apply(itemStack.func_77960_j());
        return super.func_77658_a() + "." + material.getUnlocalizedName();
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final T entry : this.clazz.getEnumConstants()) {
            final IBlockState state = this.field_150939_a.func_176223_P().func_177226_a((IProperty)this.property, (Comparable)entry);
            final ModelResourceLocation location = new ModelResourceLocation(this.field_150939_a.getRegistryName().toString() + '_' + ((IStringSerializable)entry).func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, this.field_150939_a.func_176201_c(state)), (Object)location));
        }
        return mappings;
    }
    
    public List<ResourceLocation> getItemVariants() {
        final ResourceLocation location = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)this);
        final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (final T entry : this.clazz.getEnumConstants()) {
            variants.add(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + '_' + ((IStringSerializable)entry).func_176610_l()));
        }
        return variants;
    }
}
