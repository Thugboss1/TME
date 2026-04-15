// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.ingredients.fluid;

import com.google.common.base.MoreObjects;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.fluids.Fluid;
import java.util.Collections;
import mezz.jei.color.ColorGetter;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredientHelper;

public class FluidStackHelper implements IIngredientHelper<FluidStack>
{
    @Nullable
    @Override
    public FluidStack getMatch(final Iterable<FluidStack> ingredients, final FluidStack toMatch) {
        for (final FluidStack fluidStack : ingredients) {
            if (toMatch.getFluid() == fluidStack.getFluid()) {
                return fluidStack;
            }
        }
        return null;
    }
    
    @Override
    public String getDisplayName(final FluidStack ingredient) {
        return ingredient.getLocalizedName();
    }
    
    @Override
    public String getUniqueId(final FluidStack ingredient) {
        if (ingredient.tag != null) {
            return "fluid:" + ingredient.getFluid().getName() + ":" + ingredient.tag;
        }
        return "fluid:" + ingredient.getFluid().getName();
    }
    
    @Override
    public String getWildcardId(final FluidStack ingredient) {
        return this.getUniqueId(ingredient);
    }
    
    @Override
    public String getModId(final FluidStack ingredient) {
        final String defaultFluidName = FluidRegistry.getDefaultFluidName(ingredient.getFluid());
        if (defaultFluidName == null) {
            return "";
        }
        final ResourceLocation fluidResourceName = new ResourceLocation(defaultFluidName);
        return fluidResourceName.func_110624_b();
    }
    
    @Override
    public Iterable<Color> getColors(final FluidStack ingredient) {
        final Fluid fluid = ingredient.getFluid();
        final TextureMap textureMapBlocks = Minecraft.func_71410_x().func_147117_R();
        final ResourceLocation fluidStill = fluid.getStill();
        if (fluidStill != null) {
            final TextureAtlasSprite fluidStillSprite = textureMapBlocks.getTextureExtry(fluidStill.toString());
            if (fluidStillSprite != null) {
                final int renderColor = ingredient.getFluid().getColor(ingredient);
                return ColorGetter.getColors(fluidStillSprite, renderColor, 1);
            }
        }
        return (Iterable<Color>)Collections.emptyList();
    }
    
    @Override
    public String getResourceId(final FluidStack ingredient) {
        final String defaultFluidName = FluidRegistry.getDefaultFluidName(ingredient.getFluid());
        if (defaultFluidName == null) {
            return "";
        }
        final ResourceLocation fluidResourceName = new ResourceLocation(defaultFluidName);
        return fluidResourceName.func_110623_a();
    }
    
    @Override
    public ItemStack getCheatItemStack(final FluidStack ingredient) {
        final Fluid fluid = ingredient.getFluid();
        if (fluid == FluidRegistry.WATER) {
            return new ItemStack(Items.field_151131_as);
        }
        if (fluid == FluidRegistry.LAVA) {
            return new ItemStack(Items.field_151129_at);
        }
        if (fluid.getName().equals("milk")) {
            return new ItemStack(Items.field_151117_aB);
        }
        if (FluidRegistry.isUniversalBucketEnabled()) {
            final ItemStack filledBucket = FluidUtil.getFilledBucket(ingredient);
            final FluidStack fluidContained = FluidUtil.getFluidContained(filledBucket);
            if (fluidContained != null && fluidContained.isFluidEqual(ingredient)) {
                return filledBucket;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public FluidStack copyIngredient(final FluidStack ingredient) {
        return ingredient.copy();
    }
    
    @Override
    public String getErrorInfo(@Nullable final FluidStack ingredient) {
        if (ingredient == null) {
            return "null";
        }
        final MoreObjects.ToStringHelper toStringHelper = MoreObjects.toStringHelper((Class)FluidStack.class);
        final Fluid fluid = ingredient.getFluid();
        if (fluid != null) {
            toStringHelper.add("Fluid", (Object)fluid.getLocalizedName(ingredient));
        }
        else {
            toStringHelper.add("Fluid", (Object)"null");
        }
        toStringHelper.add("Amount", ingredient.amount);
        if (ingredient.tag != null) {
            toStringHelper.add("Tag", (Object)ingredient.tag);
        }
        return toStringHelper.toString();
    }
}
