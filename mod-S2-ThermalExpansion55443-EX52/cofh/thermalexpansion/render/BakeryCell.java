// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import codechicken.lib.vec.Cuboid6;
import net.minecraft.util.BlockRenderLayer;
import java.util.Collection;
import cofh.thermalexpansion.block.storage.BlockCell;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.init.TEProps;
import cofh.thermalexpansion.block.storage.TileCell;
import net.minecraftforge.common.property.IUnlistedProperty;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import cofh.redstoneflux.api.IEnergyContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermalexpansion.init.TETextures;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.CCModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

@SideOnly(Side.CLIENT)
public class BakeryCell implements ILayeredBlockBakery
{
    public static final BakeryCell INSTANCE;
    static CCModel modelCenter;
    static CCModel modelFrame;
    
    public void renderCenter(final CCRenderState ccrs) {
        BakeryCell.modelCenter.render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.CELL_CENTER_1) });
    }
    
    public void renderFrame(final CCRenderState ccrs, final boolean creative, int level, final byte[] sideCache, final int facing, final TextureAtlasSprite faceTexture) {
        if (creative) {
            level = 5;
        }
        for (int i = 0; i < 6; ++i) {
            BakeryCell.modelFrame.render(ccrs, i * 4, i * 4 + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.CELL_SIDE[level]) });
            BakeryCell.modelFrame.render(ccrs, i * 4 + 24, i * 4 + 28, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.CELL_INNER[level]) });
        }
        if (sideCache != null) {
            for (final EnumFacing face : EnumFacing.field_82609_l) {
                BakeryCell.modelFrame.render(ccrs, face.ordinal() * 4, face.ordinal() * 4 + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(TETextures.CELL_CONFIG[sideCache[face.ordinal()]]) });
            }
            BakeryCell.modelFrame.render(ccrs, facing * 4, facing * 4 + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(faceTexture) });
        }
    }
    
    private int getScaledEnergyStored(final ItemStack container, final int scale) {
        final IEnergyContainerItem containerItem = (IEnergyContainerItem)container.func_77973_b();
        return (int)(containerItem.getEnergyStored(container) * (long)scale / containerItem.getMaxEnergyStored(container));
    }
    
    public IExtendedBlockState handleState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Null tile. Position: %s", new Object[] { pos }));
        }
        if (!(tile instanceof TileCell)) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Tile is not an instance of TileCell, was %s. Pos: %s", new Object[] { tile.getClass().getName(), pos }));
        }
        state = state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.OK);
        state = state.withProperty((IUnlistedProperty)TEProps.TILE_CELL, (Object)tile);
        return state;
    }
    
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null && !stack.func_190926_b()) {
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            final boolean creative = BlockCell.itemBlock.isCreative(stack);
            final int level = BlockCell.itemBlock.getLevel(stack);
            final int scale = Math.min(8, this.getScaledEnergyStored(stack, 9));
            this.renderFrame(ccrs, creative, level, null, 0, null);
            ccrs.brightness = 160 + scale * 10;
            this.renderCenter(ccrs);
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null && state != null) {
            final TileCell cell = (TileCell)state.getValue((IUnlistedProperty)TEProps.TILE_CELL);
            final boolean creative = cell.isCreative;
            final int level = cell.getLevel();
            final int scale = cell.getLightValue();
            final TextureAtlasSprite meter = creative ? TETextures.CELL_METER_C : TETextures.CELL_METER[scale];
            final int facing = cell.getFacing();
            final byte[] sideCache = cell.sideCache;
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            if (layer == BlockRenderLayer.CUTOUT) {
                this.renderFrame(ccrs, creative, level, sideCache, facing, meter);
            }
            else if (layer == BlockRenderLayer.TRANSLUCENT) {
                ccrs.brightness = 160 + scale * 10;
                this.renderCenter(ccrs);
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    static {
        INSTANCE = new BakeryCell();
        BakeryCell.modelCenter = CCModel.quadModel(24);
        BakeryCell.modelFrame = CCModel.quadModel(48);
        BakeryCell.modelCenter.generateBlock(0, 0.15, 0.15, 0.15, 0.85, 0.85, 0.85).computeNormals();
        final Cuboid6 box = new Cuboid6(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        final double inset = 0.1875;
        BakeryCell.modelFrame.generateBlock(0, box);
        CCModel.generateBackface(BakeryCell.modelFrame, 0, BakeryCell.modelFrame, 24, 24);
        BakeryCell.modelFrame.computeNormals();
        for (int i = 24; i < 48; ++i) {
            BakeryCell.modelFrame.verts[i].vec.add(BakeryCell.modelFrame.normals()[i].copy().multiply(inset));
        }
        BakeryCell.modelFrame.shrinkUVs(0.001953125);
    }
}
