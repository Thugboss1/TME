// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import org.lwjgl.util.vector.Vector3f;
import com.zeitheron.hammercore.api.inconnect.IBlockConnectable;
import com.zeitheron.hammercore.utils.PositionedStateImplementation;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class BakedConnectModel implements IBakedModel
{
    public static final FaceBakery FACE_BAKERY;
    public final IBlockState state;
    
    public BakedConnectModel(final IBlockState state) {
        this.state = state;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        if (side != null && state instanceof PositionedStateImplementation) {
            final PositionedStateImplementation pstate = (PositionedStateImplementation)state;
            final IBlockAccess world = pstate.getWorld();
            final BlockPos pos = pstate.getPos();
            final Block block = state.func_177230_c();
            final IBlockConnectable ct = (block instanceof IBlockConnectable) ? block : null;
            if (world != null && pos != null && ct != null) {
                try {
                    final TextureAtlasSprite sprite = ct.getSpriteForFace(world, pos, state, side, rand, 0);
                    AxisAlignedBB aabb = ct.getBlockShape(world, pos, (IBlockState)pstate);
                    quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.BASE.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                    aabb = aabb.func_186662_g(0.001);
                    if (side.func_176740_k() == EnumFacing.Axis.X) {
                        boolean south = false;
                        boolean north = false;
                        boolean up = false;
                        boolean down = false;
                        final EnumFacing northf = (side == EnumFacing.EAST) ? EnumFacing.NORTH : EnumFacing.SOUTH;
                        final EnumFacing southf = northf.func_176734_d();
                        if (south = (world.func_180495_p(pos.func_177972_a(southf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_L.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north = (world.func_180495_p(pos.func_177972_a(northf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_R.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up = (world.func_180495_p(pos.func_177984_a()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_U.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down = (world.func_180495_p(pos.func_177977_b()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_D.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south || up || world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.UP)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north || up || world.func_180495_p(pos.func_177972_a(northf).func_177972_a(EnumFacing.UP)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down || north || world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(northf)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south || down || world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                    }
                    if (side.func_176740_k() == EnumFacing.Axis.Y) {
                        boolean west = false;
                        boolean east = false;
                        boolean north2 = false;
                        boolean south2 = false;
                        final EnumFacing northf = (side == EnumFacing.UP) ? EnumFacing.NORTH : EnumFacing.SOUTH;
                        final EnumFacing southf = northf.func_176734_d();
                        if (west = (world.func_180495_p(pos.func_177976_e()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_L.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east = (world.func_180495_p(pos.func_177974_f()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_R.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north2 = (world.func_180495_p(pos.func_177972_a(northf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_U.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south2 = (world.func_180495_p(pos.func_177972_a(southf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_D.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (west || north2 || world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(northf)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east || north2 || world.func_180495_p(pos.func_177972_a(EnumFacing.EAST).func_177972_a(northf)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south2 || east || world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.EAST)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (west || south2 || world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(southf)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                    }
                    if (side.func_176740_k() == EnumFacing.Axis.Z) {
                        boolean west = false;
                        boolean east = false;
                        boolean up = false;
                        boolean down = false;
                        final EnumFacing westf = (side == EnumFacing.SOUTH) ? EnumFacing.WEST : EnumFacing.EAST;
                        final EnumFacing eastf = westf.func_176734_d();
                        if (west = (world.func_180495_p(pos.func_177972_a(westf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_L.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east = (world.func_180495_p(pos.func_177972_a(eastf)).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_R.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up = (world.func_180495_p(pos.func_177984_a()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_U.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down = (world.func_180495_p(pos.func_177977_b()).func_177230_c() != block)) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.SIDE_D.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (west || up || world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.UP)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east || up || world.func_180495_p(pos.func_177972_a(eastf).func_177972_a(EnumFacing.UP)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down || east || world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(eastf)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (west || down || world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block) {
                            quads.add(BakedConnectModel.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV1Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                    }
                }
                catch (final Throwable err) {
                    err.printStackTrace();
                }
            }
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return true;
    }
    
    public TextureAtlasSprite func_177554_e() {
        String tx = "minecraft:misingno";
        if (this.state.func_177230_c() instanceof IBlockConnectable) {
            final IBlockConnectable c = (IBlockConnectable)this.state.func_177230_c();
            final TextureAtlasSprite tas = c.getParticleTexture(this.state);
            if (tas != null) {
                return tas;
            }
            tx = c.getTxMap().toString();
        }
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(tx);
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static {
        FACE_BAKERY = new FaceBakery();
    }
    
    enum EnumConnectedTextureV1Part
    {
        BASE(new float[] { 6.0f, 6.0f, 10.0f, 10.0f }), 
        CORNER_RD(new float[] { 2.0f, 2.0f, 6.0f, 6.0f }), 
        CORNER_LD(new float[] { 10.0f, 2.0f, 14.0f, 6.0f }), 
        CORNER_RU(new float[] { 2.0f, 10.0f, 6.0f, 14.0f }), 
        CORNER_LU(new float[] { 10.0f, 10.0f, 14.0f, 14.0f }), 
        SIDE_D(new float[] { 6.0f, 2.0f, 10.0f, 6.0f }), 
        SIDE_L(new float[] { 10.0f, 6.0f, 14.0f, 10.0f }), 
        SIDE_U(new float[] { 6.0f, 10.0f, 10.0f, 14.0f }), 
        SIDE_R(new float[] { 2.0f, 6.0f, 6.0f, 10.0f });
        
        final float[] uvs;
        BlockFaceUV bfuv;
        
        private EnumConnectedTextureV1Part(final float[] uvs) {
            this.uvs = uvs;
        }
        
        public float[] getUV() {
            return this.uvs;
        }
        
        public BlockFaceUV asFaceUV() {
            return (this.bfuv != null) ? this.bfuv : (this.bfuv = new BlockFaceUV(this.getUV(), 0));
        }
    }
}
