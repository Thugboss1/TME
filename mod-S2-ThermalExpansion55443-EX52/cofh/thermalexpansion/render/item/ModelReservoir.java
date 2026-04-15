// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render.item;

import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.client.model.ItemTextureQuadConverter;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import cofh.core.render.TextureHelper;
import net.minecraftforge.fluids.FluidStack;
import java.util.Collection;
import codechicken.lib.model.ItemQuadBakery;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.LinkedList;
import cofh.thermalexpansion.init.TEItems;
import cofh.core.util.helpers.ColorHelper;
import cofh.core.item.ItemMulti;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import codechicken.lib.model.bakery.generation.IItemBakery;

public class ModelReservoir implements IItemBakery
{
    private static final float NORTH_Z_FLUID = 0.468625f;
    private static final float SOUTH_Z_FLUID = 0.531375f;
    public static final ModelReservoir INSTANCE;
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null) {
            final int index = ItemMulti.isCreative(stack) ? 5 : stack.func_77960_j();
            final boolean hasColor = ColorHelper.hasColor0(stack);
            final boolean active = TEItems.itemReservoir.isActive(stack);
            final int mode = TEItems.itemReservoir.getMode(stack);
            final List<TextureAtlasSprite> sprites = new LinkedList<TextureAtlasSprite>();
            sprites.add((index >= TETextures.RESERVOIR.length) ? TextureUtils.getMissingSprite() : TETextures.RESERVOIR[index]);
            sprites.add(TETextures.RESERVOIR_MODE[(active ? 1 : 0) << 1 | mode]);
            if (hasColor) {
                sprites.add(TETextures.RESERVOIR_COLOR_0);
            }
            quads.addAll(ItemQuadBakery.bakeItem((List)sprites));
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Fluid")) {
                final FluidStack fluid_stack = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("Fluid"));
                if (fluid_stack != null) {
                    final Fluid fluid = fluid_stack.getFluid();
                    final TextureAtlasSprite fluidSprite = TextureHelper.getTexture(fluid.getStill(fluid_stack));
                    quads.addAll(ItemTextureQuadConverter.convertTexture(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), TETextures.RESERVOIR_MASK, fluidSprite, 0.468625f, EnumFacing.NORTH, fluid.getColor(fluid_stack)));
                    quads.addAll(ItemTextureQuadConverter.convertTexture(DefaultVertexFormats.field_176599_b, TRSRTransformation.identity(), TETextures.RESERVOIR_MASK, fluidSprite, 0.531375f, EnumFacing.SOUTH, fluid.getColor(fluid_stack)));
                }
            }
        }
        return quads;
    }
    
    public ModelProperties.PerspectiveProperties getModelProperties(final ItemStack stack) {
        return ModelProperties.PerspectiveProperties.DEFAULT_ITEM;
    }
    
    static {
        INSTANCE = new ModelReservoir();
    }
}
