// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import cofh.thermalexpansion.init.TETextures;
import codechicken.lib.model.bakedmodels.ModelProperties;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collection;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.render.CCRenderState;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import codechicken.lib.model.bakery.generation.IItemBakery;

public class BakeryFrame implements IItemBakery
{
    public static final BakeryFrame INSTANCE;
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing dir, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (dir == null) {
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                final int i = face.ordinal();
                BakeryCell.modelFrame.render(ccrs, i * 4, i * 4 + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(this.getFrameTexture(face, stack)) });
                final TextureAtlasSprite inner = this.getInnerTexture(face, stack);
                if (inner != null) {
                    BakeryCell.modelFrame.render(ccrs, i * 4 + 24, i * 4 + 28, new IVertexOperation[] { (IVertexOperation)new IconTransformation(inner) });
                }
            }
            final TextureAtlasSprite center = this.getCenterTexture(stack);
            if (center != null) {
                BakeryCell.modelCenter.render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(center) });
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public ModelProperties.PerspectiveProperties getModelProperties(final ItemStack stack) {
        return ModelProperties.PerspectiveProperties.DEFAULT_BLOCK;
    }
    
    private TextureAtlasSprite getFrameTexture(final EnumFacing face, final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                if (face == EnumFacing.UP) {
                    return TETextures.MACHINE_FRAME_TOP;
                }
                if (face == EnumFacing.DOWN) {
                    return TETextures.MACHINE_FRAME_BOTTOM;
                }
                return TETextures.MACHINE_FRAME_SIDE;
            }
            case 64: {
                if (face == EnumFacing.UP) {
                    return TETextures.DEVICE_FRAME_TOP;
                }
                if (face == EnumFacing.DOWN) {
                    return TETextures.DEVICE_FRAME_BOTTOM;
                }
                return TETextures.DEVICE_FRAME_SIDE;
            }
            case 128: {
                return TETextures.CELL_SIDE_0;
            }
            case 129: {
                return TETextures.CELL_SIDE_1;
            }
            case 130:
            case 146: {
                return TETextures.CELL_SIDE_2;
            }
            case 131:
            case 147: {
                return TETextures.CELL_SIDE_3;
            }
            case 132:
            case 148: {
                return TETextures.CELL_SIDE_4;
            }
            case 160: {
                return TETextures.ILLUMINATOR_FRAME;
            }
            default: {
                return TETextures.MACHINE_OVERLAY_0;
            }
        }
    }
    
    private TextureAtlasSprite getInnerTexture(final EnumFacing face, final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                return TETextures.MACHINE_FRAME_INNER;
            }
            case 64: {
                return TETextures.DEVICE_FRAME_INNER;
            }
            case 128: {
                return TETextures.CELL_INNER_0;
            }
            case 129: {
                return TETextures.CELL_INNER_1;
            }
            case 130:
            case 146: {
                return TETextures.CELL_INNER_2;
            }
            case 131:
            case 147: {
                return TETextures.CELL_INNER_3;
            }
            case 132:
            case 148: {
                return TETextures.CELL_INNER_4;
            }
            default: {
                return null;
            }
        }
    }
    
    private TextureAtlasSprite getCenterTexture(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 146:
            case 147:
            case 148: {
                return TETextures.CELL_CENTER_1;
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        INSTANCE = new BakeryFrame();
    }
}
