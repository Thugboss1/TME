// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.BlockPlanks;
import java.util.ArrayList;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.client.renderer.ItemMeshDefinition;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.google.common.base.Function;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.chameleon.resources.IItemVariantProvider;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshResolver;

public class ItemBasicDrawers extends ItemDrawers implements IItemMeshResolver, IItemVariantProvider
{
    @SideOnly(Side.CLIENT)
    private MeshDefinition meshResolver;
    private Function nameFunction;
    
    public ItemBasicDrawers(final Block block) {
        this(block, (Function)new Function() {
            @Nullable
            public Object apply(final Object input) {
                final ItemStack stack = (ItemStack)input;
                return EnumBasicDrawer.byMetadata(stack.func_77960_j()).getUnlocalizedName();
            }
        });
    }
    
    protected ItemBasicDrawers(final Block block, final Function function) {
        super(block);
        this.func_77627_a(true);
        this.nameFunction = function;
    }
    
    @Override
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(@Nonnull final ItemStack stack) {
        return super.func_77658_a() + "." + this.nameFunction.apply((Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public ItemMeshDefinition getMeshResolver() {
        if (this.meshResolver == null) {
            this.meshResolver = new MeshDefinition();
        }
        return (ItemMeshDefinition)this.meshResolver;
    }
    
    public List<ResourceLocation> getItemVariants() {
        final ResourceLocation location = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)this);
        final List<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (final EnumBasicDrawer type : EnumBasicDrawer.values()) {
            for (final BlockPlanks.EnumType material : BlockPlanks.EnumType.values()) {
                variants.add(new ResourceLocation(location.func_110624_b(), location.func_110623_a() + '_' + type.func_176610_l() + '_' + material.func_176610_l()));
            }
        }
        return variants;
    }
    
    @SideOnly(Side.CLIENT)
    private class MeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(@Nonnull final ItemStack stack) {
            if (stack.func_190926_b()) {
                return null;
            }
            final EnumBasicDrawer drawer = EnumBasicDrawer.byMetadata(stack.func_77960_j());
            String material = "oak";
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("material")) {
                material = stack.func_77978_p().func_74779_i("material");
            }
            final String key = "storagedrawers:basicDrawers_" + drawer + "_" + material;
            return new ModelResourceLocation(key, "inventory");
        }
    }
}
