// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render.item;

import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.client.model.ItemTextureQuadConverter;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import cofh.core.render.TextureHelper;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import codechicken.lib.model.ItemQuadBakery;
import com.google.common.collect.ImmutableList;
import cofh.thermalexpansion.init.TETextures;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import codechicken.lib.model.bakery.generation.IItemBakery;

public final class ModelFlorb implements IItemBakery
{
    private static final float NORTH_Z_FLUID = 0.468625f;
    private static final float SOUTH_Z_FLUID = 0.531375f;
    public static final ModelFlorb INSTANCE;
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null) {
            final boolean magmatic = stack.func_77960_j() != 0;
            Fluid fluid = null;
            if (stack.func_77978_p() != null) {
                fluid = FluidRegistry.getFluid(stack.func_77978_p().func_74779_i("Fluid"));
            }
            quads.addAll(ItemQuadBakery.bakeItem((List)ImmutableList.of((Object)(magmatic ? TETextures.FLORB_MAGMATIC : TETextures.FLORB_STANDARD))));
            if (fluid != null) {
                final TextureAtlasSprite fluidSprite = TextureHelper.getTexture(fluid.getStill(new FluidStack(fluid, 1)));
                quads.addAll(ItemTextureQuadConverter.convertTexture(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), TETextures.FLORB_MASK, fluidSprite, 0.468625f, EnumFacing.NORTH, fluid.getColor()));
                quads.addAll(ItemTextureQuadConverter.convertTexture(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), TETextures.FLORB_MASK, fluidSprite, 0.531375f, EnumFacing.SOUTH, fluid.getColor()));
            }
        }
        return quads;
    }
    
    public ModelProperties.PerspectiveProperties getModelProperties(final ItemStack stack) {
        return ModelProperties.PerspectiveProperties.DEFAULT_ITEM;
    }
    
    static {
        INSTANCE = new ModelFlorb();
    }
}
