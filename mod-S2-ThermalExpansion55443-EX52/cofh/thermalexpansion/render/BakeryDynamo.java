// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import net.minecraft.block.properties.IProperty;
import net.minecraft.util.BlockRenderLayer;
import java.util.Collection;
import cofh.thermalexpansion.block.dynamo.BlockDynamo;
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
import cofh.thermalexpansion.block.dynamo.TileDynamoBase;
import net.minecraftforge.common.property.IUnlistedProperty;
import codechicken.lib.model.bakery.ModelErrorStateProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermalexpansion.init.TETextures;
import codechicken.lib.vec.Translation;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.vec.Vector3;
import codechicken.lib.render.CCModel;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

public class BakeryDynamo implements ILayeredBlockBakery
{
    public static final BakeryDynamo INSTANCE;
    private static CCModel[][] modelCoil;
    private static CCModel[][] modelBase;
    private static CCModel[][] modelBaseOverlay;
    private static CCModel[] modelCoilAnimation;
    private static CCModel[] modelBaseAnimation;
    
    private static void generateModels() {
        final double d1 = 0.001953125;
        final double d2 = 0.375;
        final double d3 = 0.625;
        final double d4 = 0.25;
        final double d5 = 0.75;
        BakeryDynamo.modelCoil[0][1] = CCModel.quadModel(48).generateBox(0, -4.0, 0.0, -4.0, 8.0, 8.0 - d1, 8.0, 0.0, 0.0, 32.0, 32.0, 16.0);
        BakeryDynamo.modelCoil[1][1] = CCModel.quadModel(48).generateBox(0, -4.0, 0.0, -4.0, 8.0, 8.0 - d1, 8.0, 0.0, 16.0, 32.0, 32.0, 16.0);
        CCModel.generateBackface(BakeryDynamo.modelCoil[0][1], 0, BakeryDynamo.modelCoil[0][1], 24, 24);
        CCModel.generateBackface(BakeryDynamo.modelCoil[1][1], 0, BakeryDynamo.modelCoil[1][1], 24, 24);
        BakeryDynamo.modelCoil[0][1].computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelCoil[1][1].computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelBase[0][1] = CCModel.quadModel(24).generateBox(0, -8.0, -8.0, -8.0, 16.0, 10.0, 16.0, 0.0, 0.0, 64.0, 64.0, 16.0).computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelBase[1][1] = CCModel.quadModel(24).generateBox(0, -8.0, -8.0, -8.0, 16.0, 10.0, 16.0, 0.0, 32.0, 64.0, 64.0, 16.0).computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelBaseOverlay[0][1] = CCModel.quadModel(24).generateBox(0, -8.0 - d1, -8.0 - d1, -8.0 - d1, 16.0 + 2.0 * d1, 10.0 + 2.0 * d1, 16.0 + 2.0 * d1, 0.0, 0.0, 64.0, 64.0, 16.0).computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelBaseOverlay[1][1] = CCModel.quadModel(24).generateBox(0, -8.0 - d1, -8.0 - d1, -8.0 - d1, 16.0 + 2.0 * d1, 10.0 + 2.0 * d1, 16.0 + 2.0 * d1, 0.0, 32.0, 64.0, 64.0, 16.0).computeNormals().shrinkUVs(d1);
        BakeryDynamo.modelCoilAnimation[0] = CCModel.quadModel(16).generateBlock(0, d4 + d1, d1, d4 + d1, d5 - d1, 1.0 - d1, d5 - d1, 3).computeNormals();
        BakeryDynamo.modelCoilAnimation[1] = CCModel.quadModel(16).generateBlock(0, d4 + d1, d1, d4 + d1, d5 - d1, 1.0 - d1, d5 - d1, 3).computeNormals();
        BakeryDynamo.modelCoilAnimation[2] = CCModel.quadModel(16).generateBlock(0, d4 + d1, d4 + d1, d1, d5 - d1, d5 - d1, 1.0 - d1, 12).computeNormals();
        BakeryDynamo.modelCoilAnimation[3] = CCModel.quadModel(16).generateBlock(0, d4 + d1, d4 + d1, d1, d5 - d1, d5 - d1, 1.0 - d1, 12).computeNormals();
        BakeryDynamo.modelCoilAnimation[4] = CCModel.quadModel(16).generateBlock(0, d1, d4 + d1, d4 + d1, 1.0 - d1, d5 - d1, d5 - d1, 48).computeNormals();
        BakeryDynamo.modelCoilAnimation[5] = CCModel.quadModel(16).generateBlock(0, d1, d4 + d1, d4 + d1, 1.0 - d1, d5 - d1, d5 - d1, 48).computeNormals();
        BakeryDynamo.modelBaseAnimation[0] = CCModel.quadModel(16).generateBlock(0, d1, d2 + d1, d1, 1.0 - d1, 1.0 - d1, 1.0 - d1, 3).computeNormals();
        BakeryDynamo.modelBaseAnimation[1] = CCModel.quadModel(16).generateBlock(0, d1, d1, d1, 1.0 - d1, d3 - d1, 1.0 - d1, 3).computeNormals();
        BakeryDynamo.modelBaseAnimation[2] = CCModel.quadModel(16).generateBlock(0, d1, d1, d2 + d1, 1.0 - d1, 1.0 - d1, 1.0 - d1, 12).computeNormals();
        BakeryDynamo.modelBaseAnimation[3] = CCModel.quadModel(16).generateBlock(0, d1, d1, d1, 1.0 - d1, 1.0 - d1, d3 - d1, 12).computeNormals();
        BakeryDynamo.modelBaseAnimation[4] = CCModel.quadModel(16).generateBlock(0, d2 + d1, d1, d1, 1.0 - d1, 1.0 - d1, 1.0 - d1, 48).computeNormals();
        BakeryDynamo.modelBaseAnimation[5] = CCModel.quadModel(16).generateBlock(0, d1, d1, d1, d3 - d1, 1.0 - d1, 1.0 - d1, 48).computeNormals();
        for (final CCModel[] model : BakeryDynamo.modelCoil) {
            CCModel.generateSidedModels(model, 1, new Vector3());
        }
        for (final CCModel[] model : BakeryDynamo.modelBase) {
            CCModel.generateSidedModels(model, 1, new Vector3());
        }
        for (final CCModel[] model : BakeryDynamo.modelBaseOverlay) {
            CCModel.generateSidedModels(model, 1, new Vector3());
        }
    }
    
    protected void renderCoil(final CCRenderState ccrs, final int facing, final boolean active, final int type) {
        if (active) {
            BakeryDynamo.modelCoil[0][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(TETextures.DYNAMO_COIL[type]) });
        }
        else {
            BakeryDynamo.modelCoil[1][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(TETextures.DYNAMO_COIL[type]) });
        }
    }
    
    protected void renderBase(final CCRenderState ccrs, final int facing, final boolean active, final int type) {
        if (active) {
            BakeryDynamo.modelBase[0][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(TETextures.DYNAMO[type]) });
        }
        else {
            BakeryDynamo.modelBase[1][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(TETextures.DYNAMO[type]) });
        }
    }
    
    protected void renderBaseOverlay(final CCRenderState ccrs, final int facing, final boolean active, final TextureAtlasSprite texture) {
        if (texture != null) {
            if (active) {
                BakeryDynamo.modelBaseOverlay[0][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(texture) });
            }
            else {
                BakeryDynamo.modelBaseOverlay[1][facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new Translation(0.5, 0.5, 0.5), (IVertexOperation)new IconTransformation(texture) });
            }
        }
    }
    
    protected void renderCoilAnimation(final CCRenderState ccrs, final int facing, final boolean active, final TextureAtlasSprite texture) {
        if (active) {
            BakeryDynamo.modelCoilAnimation[facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(texture) });
        }
    }
    
    protected void renderBaseAnimation(final CCRenderState ccrs, final int facing, final boolean active, final TextureAtlasSprite texture) {
        if (active) {
            BakeryDynamo.modelBaseAnimation[facing].render(ccrs, new IVertexOperation[] { (IVertexOperation)new IconTransformation(texture) });
        }
    }
    
    private static TextureAtlasSprite getOverlaySprite(final int level) {
        if (level == 0) {
            return null;
        }
        return TETextures.DYNAMO_OVERLAY[level];
    }
    
    public IExtendedBlockState handleState(IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile == null) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Null tile. Position: %s", new Object[] { pos }));
        }
        if (!(tile instanceof TileDynamoBase)) {
            return state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.of("Tile is not an instance of TileDynamoBase, was %s. Pos: %s", new Object[] { tile.getClass().getName(), pos }));
        }
        state = state.withProperty((IUnlistedProperty)ModelErrorStateProperty.ERROR_STATE, (Object)ModelErrorStateProperty.ErrorState.OK);
        state = state.withProperty((IUnlistedProperty)TEProps.TILE_DYNAMO, (Object)tile);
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
            final boolean creative = BlockDynamo.itemBlock.isCreative(stack);
            final int level = BlockDynamo.itemBlock.getLevel(stack);
            this.renderCoil(ccrs, 1, false, 0);
            this.renderBase(ccrs, 1, false, stack.func_77960_j());
            if (TEProps.renderDynamoOverlay && level > 0) {
                this.renderBaseOverlay(ccrs, 1, false, creative ? TETextures.DYNAMO_OVERLAY_C : getOverlaySprite(level));
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    public List<BakedQuad> bakeLayerFace(final EnumFacing face, final BlockRenderLayer layer, final IExtendedBlockState state) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (face == null && state != null) {
            final TileDynamoBase dynamo = (TileDynamoBase)state.getValue((IUnlistedProperty)TEProps.TILE_DYNAMO);
            final boolean creative = dynamo.isCreative;
            final boolean active = dynamo.isActive;
            final int level = dynamo.getLevel();
            final int facing = dynamo.getFacing();
            final int coil = dynamo.getCoil();
            final int type = ((BlockDynamo.Type)state.func_177229_b((IProperty)BlockDynamo.VARIANT)).getMetadata();
            final TextureAtlasSprite coilUnderlay = dynamo.getCoilUnderlayTexture();
            final TextureAtlasSprite baseUnderlay = dynamo.getBaseUnderlayTexture();
            final BakingVertexBuffer buffer = BakingVertexBuffer.create();
            buffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.bind((BufferBuilder)buffer);
            if (layer == BlockRenderLayer.SOLID) {
                this.renderBaseAnimation(ccrs, facing, active, baseUnderlay);
            }
            else if (layer == BlockRenderLayer.CUTOUT) {
                this.renderCoil(ccrs, facing, active, coil);
                this.renderBase(ccrs, facing, active, type);
                if (TEProps.renderDynamoOverlay && level > 0) {
                    this.renderBaseOverlay(ccrs, facing, active, creative ? TETextures.DYNAMO_OVERLAY_C : getOverlaySprite(level));
                }
            }
            else if (TileDynamoBase.COIL_UNDERLAY[coil]) {
                this.renderCoilAnimation(ccrs, facing, active, coilUnderlay);
            }
            buffer.func_178977_d();
            quads.addAll(buffer.bake());
        }
        return quads;
    }
    
    static {
        INSTANCE = new BakeryDynamo();
        BakeryDynamo.modelCoil = new CCModel[2][6];
        BakeryDynamo.modelBase = new CCModel[2][6];
        BakeryDynamo.modelBaseOverlay = new CCModel[2][6];
        BakeryDynamo.modelCoilAnimation = new CCModel[6];
        BakeryDynamo.modelBaseAnimation = new CCModel[6];
        generateModels();
    }
}
