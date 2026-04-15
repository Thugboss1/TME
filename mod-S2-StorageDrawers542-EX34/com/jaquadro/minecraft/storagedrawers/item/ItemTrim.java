// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.item.Item;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrim;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockPlanks;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.chameleon.resources.IItemVariantProvider;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.item.ItemMultiTexture;

public class ItemTrim extends ItemMultiTexture implements IItemMeshMapper, IItemVariantProvider
{
    public ItemTrim(final Block block) {
        super(block, block, (ItemMultiTexture.Mapper)new ItemMultiTexture.Mapper() {
            @Nonnull
            public String apply(@Nonnull final ItemStack input) {
                return BlockPlanks.EnumType.func_176837_a(input.func_77960_j()).func_176840_c();
            }
        });
    }
    
    protected ItemTrim(final Block block, final ItemMultiTexture.Mapper mapper) {
        super(block, block, mapper);
    }
    
    public boolean doesSneakBypassUse(@Nonnull final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return block instanceof BlockDrawers && ((BlockDrawers)block).retrimType() != null;
    }
    
    public List<ResourceLocation> getItemVariants() {
        final ResourceLocation location = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)this);
        final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (final BlockPlanks.EnumType woodType : BlockPlanks.EnumType.values()) {
            variants.add(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + '_' + woodType.func_176610_l()));
        }
        return variants;
    }
    
    public List<Pair<ItemStack, ModelResourceLocation>> getMeshMappings() {
        final List<Pair<ItemStack, ModelResourceLocation>> mappings = new ArrayList<Pair<ItemStack, ModelResourceLocation>>();
        for (final BlockPlanks.EnumType woodType : BlockPlanks.EnumType.values()) {
            final IBlockState state = this.field_150939_a.func_176223_P().func_177226_a((IProperty)BlockTrim.VARIANT, (Comparable)woodType);
            final ModelResourceLocation location = new ModelResourceLocation(ModBlocks.trim.getRegistryName().toString() + '_' + woodType.func_176610_l(), "inventory");
            mappings.add((Pair<ItemStack, ModelResourceLocation>)Pair.of((Object)new ItemStack((Item)this, 1, this.field_150939_a.func_176201_c(state)), (Object)location));
        }
        return mappings;
    }
}
