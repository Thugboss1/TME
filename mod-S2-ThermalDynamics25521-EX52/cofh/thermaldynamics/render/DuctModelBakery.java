// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraftforge.common.model.IModelState;
import codechicken.lib.util.TransformUtils;
import codechicken.lib.model.bakedmodels.ModelProperties;
import cofh.thermaldynamics.duct.Duct;
import java.util.Collection;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Translation;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import codechicken.lib.render.CCRenderState;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import codechicken.lib.model.bakery.generation.IItemBakery;

public class DuctModelBakery implements IItemBakery
{
    public static final DuctModelBakery INSTANCE;
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null) {
            final CCRenderState ccrs = CCRenderState.instance();
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            final Block blockFromItem = Block.func_149634_a(stack.func_77973_b());
            final Duct ductType = TDDucts.getDuct(((BlockDuct)blockFromItem).offset + stack.func_77952_i());
            RenderDuct.INSTANCE.renderBase(ccrs, true, ductType, RenderDuct.INV_CONNECTIONS, Translation.CENTER, ductType.getBaseTexture(stack));
            RenderDuct.INSTANCE.renderWorldExtra(ccrs, true, ductType, RenderDuct.INV_CONNECTIONS, Vector3.center.copy().subtract(0.0, 0.001953125, 0.0).translation());
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public ModelProperties.PerspectiveProperties getModelProperties(final ItemStack stack) {
        return new ModelProperties.PerspectiveProperties((IModelState)TransformUtils.DEFAULT_BLOCK, true, false);
    }
    
    static {
        INSTANCE = new DuctModelBakery();
    }
}
