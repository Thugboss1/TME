// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockKeyButton;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import com.jaquadro.minecraft.storagedrawers.block.EnumKeyType;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.chameleon.resources.IItemVariantProvider;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.item.ItemMultiTexture;

public class ItemKeyButton extends ItemMultiTexture implements IItemMeshMapper, IItemVariantProvider
{
    public ItemKeyButton(final Block block) {
        super(block, block, (ItemMultiTexture.Mapper)new ItemMultiTexture.Mapper() {
            @Nonnull
            public String apply(@Nonnull final ItemStack input) {
                return EnumKeyType.byMetadata(input.func_77960_j()).func_176610_l();
            }
        });
        this.func_77627_a(true);
    }
    
    public String func_77667_c(@Nonnull final ItemStack itemStack) {
        return super.func_77658_a() + "." + EnumKeyType.byMetadata(itemStack.func_77960_j()).func_176610_l();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final EnumKeyType keyType : EnumKeyType.values()) {
            final IBlockState state = this.field_150939_a.func_176223_P().func_177226_a((IProperty)BlockKeyButton.VARIANT, (Comparable)keyType);
            final ModelResourceLocation location = new ModelResourceLocation(ModBlocks.keyButton.getRegistryName().toString() + '_' + keyType.func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, this.field_150939_a.func_176201_c(state)), (Object)location));
        }
        return mappings;
    }
    
    public List<ResourceLocation> getItemVariants() {
        final ResourceLocation location = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)this);
        final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (final EnumKeyType keyType : EnumKeyType.values()) {
            variants.add(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + '_' + keyType.func_176610_l()));
        }
        return variants;
    }
}
