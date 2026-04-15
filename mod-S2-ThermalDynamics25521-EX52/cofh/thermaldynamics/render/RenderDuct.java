// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraft.client.renderer.texture.TextureMap;
import cofh.thermaldynamics.duct.attachments.cover.Cover;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraftforge.fluids.Fluid;
import codechicken.lib.vec.uv.UVTransformation;
import cofh.core.util.helpers.RenderHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.fluids.FluidStack;
import codechicken.lib.vec.uv.IconTransformation;
import cofh.thermaldynamics.init.TDTextures;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.thermaldynamics.block.BlockDuct;
import cofh.thermaldynamics.duct.Duct;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.lighting.LightModel;
import codechicken.lib.vec.Scale;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Translation;
import cofh.thermaldynamics.init.TDProps;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Cuboid6;
import cofh.core.render.TextureHelper;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.render.CCModel;
import codechicken.lib.render.block.ICCBlockRenderer;

public class RenderDuct implements ICCBlockRenderer
{
    public static final RenderDuct INSTANCE;
    static final int[] INV_CONNECTIONS;
    public static CCModel[][] modelConnection;
    public static CCModel[] modelOpaqueTubes;
    public static CCModel[] modelTransTubes;
    static TextureAtlasSprite textureCenterLine;
    static CCModel[][] modelFluid;
    static CCModel modelCenter;
    static CCModel[] modelLine;
    static CCModel modelLineCenter;
    static CCModel[] modelFrameConnection;
    static CCModel[] modelFrame;
    static CCModel[] modelTransportConnection;
    static CCModel[] modelTransport;
    private static CCModel[] modelFluidTubes;
    private static CCModel[] modelLargeTubes;
    
    public static void initialize() {
        RenderDuct.textureCenterLine = TextureHelper.getTexture(TFFluids.fluidSteam.getStill());
    }
    
    private static void generateFluidModels() {
        for (int i = 1; i < 7; ++i) {
            final double d1 = 0.47 - 0.025 * i;
            final double d2 = 0.53 + 0.025 * i;
            final double d3 = 0.32 + 0.06 * i;
            final double c1 = 0.32;
            final double c2 = 0.68;
            final double[][] boxes = { { d1, 0.0, d1, d2, c1, d2 }, { d1, d3, d1, d2, 1.0, d2 }, { c1, c1, 0.0, c2, d3, c1 }, { c1, c1, c2, c2, d3, 1.0 }, { 0.0, c1, c1, c1, d3, c2 }, { c2, c1, c1, 1.0, d3, c2 }, { c1, c1, c1, c2, d3, c2 } };
            for (int s = 0; s < 7; ++s) {
                RenderDuct.modelFluid[i - 1][s] = CCModel.quadModel(24).generateBlock(0, boxes[s][0], boxes[s][1], boxes[s][2], boxes[s][3], boxes[s][4], boxes[s][5]).computeNormals();
            }
        }
    }
    
    private static void generateModels() {
        RenderDuct.modelCenter = CCModel.quadModel(48).generateBox(0, -3.0, -3.0, -3.0, 6.0, 6.0, 6.0, 0.0, 0.0, 32.0, 32.0, 16.0);
        RenderDuct.modelConnection[0][1] = CCModel.quadModel(48).generateBlock(0, new Cuboid6(0.3125, 0.6875, 0.3125, 0.6875, 1.0, 0.6875).expand(-9.765625E-4));
        RenderDuct.modelConnection[1][1] = CCModel.quadModel(24).generateBox(0, -4.0, 4.0, -4.0, 8.0, 3.998046875, 8.0, 0.0, 0.0, 32.0, 32.0, 16.0).computeNormals();
        RenderDuct.modelConnection[2][1] = CCModel.quadModel(24).generateBox(0, -4.0, 4.0, -4.0, 8.0, 3.998046875, 8.0, 0.0, 16.0, 32.0, 32.0, 16.0).computeNormals();
        final double h = 0.4;
        RenderDuct.modelLineCenter = CCModel.quadModel(24).generateBlock(0, h, h, h, 1.0 - h, 1.0 - h, 1.0 - h).computeNormals();
        RenderDuct.modelLine[1] = CCModel.quadModel(16).generateBlock(0, h, 1.0 - h, h, 1.0 - h, 1.0, 1.0 - h, 3).computeNormals();
        CCModel.generateSidedModels(RenderDuct.modelLine, 1, Vector3.center);
        RenderDuct.modelOpaqueTubes = ModelHelper.StandardTubes.genModels(0.1875f, true);
        RenderDuct.modelTransTubes = ModelHelper.StandardTubes.genModels(0.1875f, false);
        RenderDuct.modelFluidTubes = ModelHelper.StandardTubes.genModels(0.1875f * TDProps.smallInnerModelScaling, false, false);
        RenderDuct.modelLargeTubes = ModelHelper.StandardTubes.genModels(0.21875f, true);
        RenderDuct.modelFrameConnection = new ModelHelper.OctagonalTubeGen(0.375, 0.1812, true).generateModels();
        RenderDuct.modelFrame = new ModelHelper.OctagonalTubeGen(0.375 * TDProps.largeInnerModelScaling, 0.1812, false).generateModels();
        RenderDuct.modelTransportConnection = new ModelHelper.OctagonalTubeGen(0.5 * TDProps.largeInnerModelScaling, 0.1812, true).generateModels();
        RenderDuct.modelTransport = new ModelHelper.OctagonalTubeGen(0.5 * TDProps.largeInnerModelScaling * TDProps.largeInnerModelScaling, 0.1812, false).generateModels();
        CCModel.generateBackface(RenderDuct.modelCenter, 0, RenderDuct.modelCenter, 24, 24);
        CCModel.generateBackface(RenderDuct.modelConnection[0][1], 0, RenderDuct.modelConnection[0][1], 24, 24);
        RenderDuct.modelConnection[0][1].apply((Transformation)new Translation(-0.5, -0.5, -0.5));
        for (final CCModel[] aModelConnection1 : RenderDuct.modelConnection) {
            CCModel.generateSidedModels(aModelConnection1, 1, Vector3.zero);
        }
        final Scale[] mirrors = { new Scale(1.0, -1.0, 1.0), new Scale(1.0, 1.0, -1.0), new Scale(-1.0, 1.0, 1.0) };
        for (final CCModel[] sideModels : RenderDuct.modelConnection) {
            for (int s = 2; s < 6; s += 2) {
                sideModels[s] = sideModels[0].sidedCopy(0, s, Vector3.zero);
            }
            for (int s = 1; s < 6; s += 2) {
                sideModels[s] = sideModels[s - 1].backfacedCopy().apply((Transformation)mirrors[s / 2]);
            }
        }
        RenderDuct.modelCenter.computeNormals().computeLighting(LightModel.standardLightModel).shrinkUVs(0.001953125);
        for (final CCModel[] array : RenderDuct.modelConnection) {
            final CCModel[] aModelConnection2 = array;
            for (final CCModel anAModelConnection : array) {
                anAModelConnection.computeNormals().computeLighting(LightModel.standardLightModel).shrinkUVs(0.001953125);
            }
        }
    }
    
    public boolean renderBase(final CCRenderState ccrs, final boolean invRender, final Duct ductType, final int[] connection, final Translation trans, final TextureAtlasSprite iconBaseTexture) {
        int c = 0;
        for (int s = 0; s < 6; ++s) {
            if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct()) {
                if (connection[s] == BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal()) {
                    final IconTransformation icon = RenderUtils.getIconTransformation(TDDucts.structure.iconBaseTexture);
                    RenderDuct.modelConnection[0][s].render(ccrs, 8, 24, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon });
                    RenderDuct.modelConnection[0][s].render(ccrs, 32, 48, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon });
                    if (ductType.iconConnectionTexture != null) {
                        RenderDuct.modelConnection[1][s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconConnectionTexture) });
                    }
                }
                else if (connection[s] == BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    final IconTransformation icon = RenderUtils.getIconTransformation(TDDucts.structure.iconBaseTexture);
                    RenderDuct.modelConnection[0][s].render(ccrs, 8, 24, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon });
                    RenderDuct.modelConnection[0][s].render(ccrs, 32, 48, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon });
                }
                else {
                    c |= 1 << s;
                    if (invRender && iconBaseTexture != null) {
                        final IconTransformation icon = RenderUtils.getIconTransformation(TDDucts.structureInvis.iconBaseTexture);
                        RenderDuct.modelConnection[0][s].render(ccrs, 4, 8, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon });
                    }
                    if (connection[s] == BlockDuct.ConnectionType.TILE_CONNECTION.ordinal() && ductType.iconConnectionTexture != null) {
                        RenderDuct.modelConnection[1][s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconConnectionTexture) });
                    }
                }
            }
        }
        if (iconBaseTexture != null) {
            final IconTransformation icon2 = RenderUtils.getIconTransformation(iconBaseTexture);
            (ductType.opaque ? RenderDuct.modelOpaqueTubes[c] : RenderDuct.modelTransTubes[c]).render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)icon2 });
        }
        if (ductType.iconFluidTexture != null && ductType.fluidTransparency == -1) {
            RenderDuct.modelFluidTubes[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFluidTexture) });
        }
        if (ductType.frameType == 1) {
            this.renderSideTubes(ccrs, 0, connection, trans, TDTextures.SIDE_DUCTS);
        }
        else if (ductType.frameType == 2 && ductType.iconFrameTexture != null) {
            c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                    if (invRender || connection[s] != BlockDuct.ConnectionType.DUCT.ordinal()) {
                        RenderDuct.modelFrameConnection[64 + s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameBandTexture) });
                        RenderDuct.modelFrame[70 + s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameTexture) });
                    }
                }
            }
            if (RenderDuct.modelFrameConnection[c].verts.length != 0) {
                RenderDuct.modelFrameConnection[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameTexture) });
            }
        }
        else if (ductType.frameType == 3 && ductType.iconFrameTexture != null) {
            c = 0;
            if (!invRender) {
                for (int s = 0; s < 6; ++s) {
                    if (BlockDuct.ConnectionType.VALUES[connection[s]] == BlockDuct.ConnectionType.CLEAN_DUCT) {
                        c |= 1 << s;
                    }
                }
            }
            RenderDuct.modelLargeTubes[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameTexture) });
        }
        else if (ductType.frameType == 4 && ductType.iconFrameTexture != null) {
            c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                    if (invRender || connection[s] != BlockDuct.ConnectionType.DUCT.ordinal()) {
                        RenderDuct.modelTransportConnection[64 + s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameBandTexture) });
                    }
                }
            }
            if (RenderDuct.modelTransportConnection[c].verts.length != 0) {
                RenderDuct.modelTransportConnection[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameTexture) });
            }
        }
        return true;
    }
    
    public boolean renderSideTubes(final CCRenderState ccrs, final int pass, final int[] connections, final Translation trans, final TextureAtlasSprite icon) {
        final CCModel[] models = (pass == 0) ? ModelHelper.SideTubeGen.standardTubes : ModelHelper.SideTubeGen.standardTubesInner;
        int c = 0;
        for (int i = 0; i < 6; ++i) {
            if (BlockDuct.ConnectionType.VALUES[connections[i]].renderDuct() && connections[i] != BlockDuct.ConnectionType.CLEAN_DUCT.ordinal()) {
                c |= 1 << i;
                if (connections[i] != BlockDuct.ConnectionType.DUCT.ordinal()) {
                    models[64 + i].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(icon) });
                }
            }
        }
        if (models[c].verts.length == 0) {
            return false;
        }
        models[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(icon) });
        return true;
    }
    
    public boolean renderWorldExtra(final CCRenderState ccrs, final boolean invRender, final Duct ductType, final int[] connection, final Translation trans) {
        final TextureAtlasSprite texture = ductType.iconFluidTexture;
        boolean flag = false;
        if (texture != null && ductType.fluidTransparency != -1) {
            int c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                }
            }
            RenderDuct.modelFluidTubes[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(texture) });
            flag = true;
        }
        if (ductType.frameType == 1 && ductType.iconFrameFluidTexture != null) {
            flag = (this.renderSideTubes(ccrs, 1, connection, trans, ductType.iconFrameFluidTexture) || flag);
        }
        if (ductType.frameType == 2 && ductType.iconFrameFluidTexture != null) {
            int c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                    if (invRender || connection[s] != BlockDuct.ConnectionType.DUCT.ordinal()) {
                        RenderDuct.modelFrame[70 + s].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameFluidTexture) });
                    }
                }
            }
            if (RenderDuct.modelFrame[c].verts.length != 0) {
                RenderDuct.modelFrame[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameFluidTexture) });
                flag = true;
            }
        }
        if (ductType.frameType == 4 && ductType.iconFrameFluidTexture != null) {
            int c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                }
            }
            if (RenderDuct.modelTransport[c].verts.length != 0) {
                RenderDuct.modelTransport[c].render(ccrs, new IVertexOperation[] { (IVertexOperation)trans, (IVertexOperation)RenderUtils.getIconTransformation(ductType.iconFrameFluidTexture) });
                flag = true;
            }
        }
        return flag;
    }
    
    public void renderFluid(final CCRenderState ccrs, final FluidStack stack, final int[] connection, int level, final double x, final double y, final double z) {
        if (stack == null || stack.amount <= 0 || level <= 0) {
            return;
        }
        ccrs.startDrawing(7, DefaultVertexFormats.field_181709_i);
        final Fluid fluid = stack.getFluid();
        ccrs.setFluidColour(stack);
        RenderHelper.bindTexture(RenderHelper.MC_BLOCK_SHEET);
        final TextureAtlasSprite fluidTex = RenderHelper.getFluidTexture(stack);
        if (fluid.isGaseous(stack)) {
            ccrs.alphaOverride = 32 + 32 * level;
            level = 6;
        }
        if (level < 6) {
            final CCModel[] models = RenderDuct.modelFluid[level - 1];
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    models[s].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(fluidTex));
                }
            }
            models[6].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(fluidTex));
        }
        else {
            int c = 0;
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connection[s]].renderDuct() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal() && connection[s] != BlockDuct.ConnectionType.STRUCTURE_CLEAN.ordinal()) {
                    c |= 1 << s;
                }
            }
            RenderDuct.modelFluidTubes[c].render(ccrs, x + 0.5, y + 0.5, z + 0.5, (UVTransformation)RenderUtils.getIconTransformation(fluidTex));
        }
        ccrs.draw();
    }
    
    public int[] getDuctConnections(final TileGrid tile) {
        final int[] connections = new int[6];
        for (int i = 0; i < 6; ++i) {
            connections[i] = tile.getVisualConnectionType(i).ordinal();
        }
        return connections;
    }
    
    public void handleRenderBlockDamage(final IBlockAccess world, final BlockPos pos, final IBlockState state, final TextureAtlasSprite sprite, final BufferBuilder buffer) {
    }
    
    public boolean renderBlock(final IBlockAccess world, final BlockPos pos, final IBlockState state, final BufferBuilder buffer) {
        final Translation trans = new Translation(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.bind(buffer);
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileGrid)) {
            return false;
        }
        final TileGrid theTile = (TileGrid)tile;
        ccrs.preRenderWorld(world, pos);
        final int[] connections = this.getDuctConnections(theTile);
        boolean flag = false;
        final BlockRenderLayer layer = MinecraftForgeClient.getRenderLayer();
        if (theTile.attachmentData != null) {
            for (final Attachment attachment : theTile.attachmentData.attachments) {
                if (attachment != null) {
                    flag = (attachment.render(world, layer, ccrs) || flag);
                }
            }
            for (final Cover cover : theTile.attachmentData.covers) {
                if (cover != null) {
                    flag = (cover.render(world, layer, ccrs) || flag);
                }
            }
        }
        if (layer == BlockRenderLayer.CUTOUT) {
            this.renderBase(ccrs, false, theTile.getDuctType(), connections, trans, theTile.getBaseIcon());
            flag = true;
        }
        else if (layer == BlockRenderLayer.TRANSLUCENT) {
            flag = (this.renderWorldExtra(ccrs, false, theTile.getDuctType(), connections, trans) || flag);
        }
        return flag;
    }
    
    public void renderBrightness(final IBlockState state, final float brightness) {
    }
    
    public void registerTextures(final TextureMap map) {
    }
    
    static {
        INSTANCE = new RenderDuct();
        INV_CONNECTIONS = new int[] { BlockDuct.ConnectionType.DUCT.ordinal(), BlockDuct.ConnectionType.DUCT.ordinal(), 0, 0, 0, 0 };
        RenderDuct.modelConnection = new CCModel[3][6];
        RenderDuct.modelFluid = new CCModel[6][7];
        RenderDuct.modelLine = new CCModel[6];
        RenderDuct.modelFrameConnection = new CCModel[64];
        RenderDuct.modelFrame = new CCModel[64];
        RenderDuct.modelTransportConnection = new CCModel[64];
        RenderDuct.modelTransport = new CCModel[64];
        generateModels();
        generateFluidModels();
    }
}
