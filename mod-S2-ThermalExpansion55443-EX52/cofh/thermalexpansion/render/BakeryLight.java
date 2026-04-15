// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import codechicken.lib.vec.Cuboid6;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.block.properties.IProperty;
import cofh.thermalexpansion.block.light.BlockLight;
import net.minecraft.util.BlockRenderLayer;
import java.util.Collection;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.init.TEProps;
import cofh.thermalexpansion.block.light.TileLightBase;
import net.minecraftforge.common.property.IUnlistedProperty;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.CCModel;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

public class BakeryLight implements ILayeredBlockBakery
{
    public static final BakeryLight INSTANCE;
    static CCModel modelCenter;
    static CCModel modelFrame;
    static CCModel modelHalo;
    
    public void renderCenter(final CCRenderState ccrs, final int color, final TextureAtlasSprite texture) {
        if (texture != null) {
            BakeryLight.modelCenter.setColour(color);
            BakeryLight.modelCenter.render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(texture) });
            BakeryLight.modelCenter.setColour(-1);
        }
    }
    
    public void renderFrame(final CCRenderState ccrs, final int color, final TextureAtlasSprite texture) {
        if (texture != null) {
            BakeryLight.modelFrame.setColour(color);
            BakeryLight.modelFrame.render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(texture) });
            BakeryLight.modelFrame.setColour(-1);
        }
    }
    
    public void renderHalo(final CCRenderState ccrs, final int color, final TextureAtlasSprite texture) {
        if (texture != null) {
            BakeryLight.modelHalo.setColour(color & 0xFFFFFF7F);
            BakeryLight.modelHalo.render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(texture) });
            BakeryLight.modelHalo.setColour(-1);
        }
    }
    
    public IExtendedBlockState handleState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Null tile. Position: %s", new Object[] { pos }));
        }
        if (!(tile instanceof TileLightBase)) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Tile is not an instance of TileLightBase, was %s. Pos: %s", new Object[] { tile.getClass().getName(), pos }));
        }
        state = state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.OK);
        state = state.withProperty((IUnlistedProperty)TEProps.TILE_LIGHT, (Object)tile);
        return state;
    }
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face != null && !stack.func_190926_b()) {
            int color = -1;
            boolean modified = false;
            if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("Color")) {
                final int stackColor = stack.func_77978_p().func_74762_e("Color");
                if (stackColor != -1) {
                    color = (stackColor << 8) + 255;
                    modified = true;
                }
            }
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            final CCRenderState ccrs = CCRenderState.instance();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            final int metadata = ItemHelper.getItemDamage(stack);
            this.renderCenter(ccrs, color, this.getCenterTexture(metadata, modified));
            this.renderFrame(ccrs, color, this.getFrameTexture(metadata));
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face != null && state != null) {
            final TileLightBase light = (TileLightBase)state.getValue((IUnlistedProperty)TEProps.TILE_LIGHT);
            final boolean modified = false;
            final int color = -1;
            final int type = ((BlockLight.Type)state.func_177229_b((IProperty)BlockLight.VARIANT)).getMetadata();
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            if (layer == BlockRenderLayer.SOLID) {
                this.renderCenter(ccrs, color, this.getCenterTexture(type, modified));
            }
            else if (layer == BlockRenderLayer.CUTOUT) {
                this.renderFrame(ccrs, color, this.getFrameTexture(type));
            }
            else if (layer == BlockRenderLayer.TRANSLUCENT) {
                this.renderHalo(ccrs, color, this.getHaloTexture(type));
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    private TextureAtlasSprite getCenterTexture(final int metadata, final boolean modified) {
        switch (metadata) {
            case 0: {
                return modified ? TETextures.ILLUMINATOR_CENTER_1 : TETextures.ILLUMINATOR_CENTER_0;
            }
            case 1:
            case 2: {
                return null;
            }
            default: {
                return null;
            }
        }
    }
    
    private TextureAtlasSprite getFrameTexture(final int metadata) {
        switch (metadata) {
            case 0: {
                return TETextures.ILLUMINATOR_FRAME;
            }
            case 1:
            case 2: {
                return TETextures.LAMP_CENTER;
            }
            default: {
                return null;
            }
        }
    }
    
    private TextureAtlasSprite getHaloTexture(final int metadata) {
        switch (metadata) {
            case 0:
            case 1: {
                return null;
            }
            case 2: {
                return TETextures.LAMP_HALO;
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        INSTANCE = new BakeryLight();
        BakeryLight.modelCenter = CCModel.quadModel(24);
        BakeryLight.modelFrame = CCModel.quadModel(24);
        BakeryLight.modelHalo = CCModel.quadModel(24);
        BakeryLight.modelCenter.generateBlock(0, Cuboid6.full.expand(-0.001953125));
        BakeryLight.modelCenter.computeNormals();
        BakeryLight.modelCenter.shrinkUVs(0.001953125);
        BakeryLight.modelFrame.generateBlock(0, Cuboid6.full);
        BakeryLight.modelFrame.computeNormals();
        BakeryLight.modelFrame.shrinkUVs(0.001953125);
        BakeryLight.modelHalo.generateBlock(0, Cuboid6.full.expand(0.125));
        BakeryLight.modelHalo.computeNormals();
        BakeryLight.modelHalo.shrinkUVs(0.001953125);
    }
}
