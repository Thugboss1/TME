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

public class BakedConnectV2Model implements IBakedModel
{
    public static final FaceBakery FACE_BAKERY;
    public final IBlockState state;
    
    public BakedConnectV2Model(final IBlockState state) {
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
                    quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.BASE.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                    aabb = aabb.func_186662_g(0.001);
                    if (side.func_176740_k() == EnumFacing.Axis.X) {
                        final EnumFacing northf = (side == EnumFacing.EAST) ? EnumFacing.NORTH : EnumFacing.SOUTH;
                        final EnumFacing southf = northf.func_176734_d();
                        final boolean south = world.func_180495_p(pos.func_177972_a(southf)).func_177230_c() != block;
                        final boolean north = world.func_180495_p(pos.func_177972_a(northf)).func_177230_c() != block;
                        final boolean up = world.func_180495_p(pos.func_177984_a()).func_177230_c() != block;
                        final boolean down = world.func_180495_p(pos.func_177977_b()).func_177230_c() != block;
                        if (south) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_L.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_R.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_U.asFaceUV(!south || !north)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_D.asFaceUV(!south || !north)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = south;
                        boolean b = up;
                        boolean c = world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.UP)).func_177230_c() != block;
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = north;
                        b = up;
                        c = (world.func_180495_p(pos.func_177972_a(northf).func_177972_a(EnumFacing.UP)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = down;
                        b = north;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(northf)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = south;
                        b = down;
                        c = (world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                    }
                    if (side.func_176740_k() == EnumFacing.Axis.Y) {
                        final EnumFacing northf = (side == EnumFacing.UP) ? EnumFacing.NORTH : EnumFacing.SOUTH;
                        final EnumFacing southf = northf.func_176734_d();
                        final boolean west = world.func_180495_p(pos.func_177976_e()).func_177230_c() != block;
                        final boolean east = world.func_180495_p(pos.func_177974_f()).func_177230_c() != block;
                        final boolean north2 = world.func_180495_p(pos.func_177972_a(northf)).func_177230_c() != block;
                        final boolean south2 = world.func_180495_p(pos.func_177972_a(southf)).func_177230_c() != block;
                        if (west) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_L.asFaceUV(!south2 || !north2)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_R.asFaceUV(!south2 || !north2)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north2) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_U.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south2) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_D.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = west;
                        boolean b = north2;
                        boolean c = world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(northf)).func_177230_c() != block;
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = east;
                        b = north2;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.EAST).func_177972_a(northf)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = south2;
                        b = east;
                        c = (world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.EAST)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = west;
                        b = south2;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(southf)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                    }
                    if (side.func_176740_k() == EnumFacing.Axis.Z) {
                        final EnumFacing westf = (side == EnumFacing.SOUTH) ? EnumFacing.WEST : EnumFacing.EAST;
                        final EnumFacing eastf = westf.func_176734_d();
                        final boolean west = world.func_180495_p(pos.func_177972_a(westf)).func_177230_c() != block;
                        final boolean east = world.func_180495_p(pos.func_177972_a(eastf)).func_177230_c() != block;
                        final boolean up = world.func_180495_p(pos.func_177984_a()).func_177230_c() != block;
                        final boolean down = world.func_180495_p(pos.func_177977_b()).func_177230_c() != block;
                        if (west) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_L.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_R.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_U.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.SIDE_D.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = west;
                        boolean b = up;
                        boolean c = world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.UP)).func_177230_c() != block;
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = east;
                        b = up;
                        c = (world.func_180495_p(pos.func_177972_a(eastf).func_177972_a(EnumFacing.UP)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RU.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = down;
                        b = east;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(eastf)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_RD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = west;
                        b = down;
                        c = (world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block);
                        if ((a && b) || (a && !c) || (!a && !b && c) || (b && !c)) {
                            quads.add(BakedConnectV2Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV2Part.CORNER_LD.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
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
    
    enum EnumConnectedTextureV2Part
    {
        BASE(new float[] { 0.0f, 0.0f, 4.0f, 4.0f }), 
        CORNER_RD(new float[] { 4.0f, 8.0f, 8.0f, 12.0f }), 
        CORNER_LD(new float[] { 0.0f, 8.0f, 4.0f, 12.0f }), 
        CORNER_RU(new float[] { 4.0f, 4.0f, 8.0f, 8.0f }), 
        CORNER_LU(new float[] { 0.0f, 4.0f, 4.0f, 8.0f }), 
        SIDE_U(new float[] { 8.0f, 0.0f, 12.0f, 4.0f }), 
        SIDE_L(new float[] { 8.0f, 4.0f, 12.0f, 8.0f }), 
        SIDE_D(new float[] { 8.0f, 8.0f, 12.0f, 12.0f }), 
        SIDE_R(new float[] { 8.0f, 12.0f, 12.0f, 16.0f }), 
        SIDE_UF(new float[] { 12.0f, 0.0f, 16.0f, 4.0f }), 
        SIDE_LF(new float[] { 12.0f, 4.0f, 16.0f, 8.0f }), 
        SIDE_DF(new float[] { 12.0f, 8.0f, 16.0f, 12.0f }), 
        SIDE_RF(new float[] { 12.0f, 12.0f, 16.0f, 16.0f });
        
        final float[] uvs;
        EnumConnectedTextureV2Part full;
        BlockFaceUV bfuv;
        
        private EnumConnectedTextureV2Part(final float[] uvs) {
            this.uvs = uvs;
        }
        
        public float[] getUV() {
            return this.uvs;
        }
        
        public BlockFaceUV asFaceUV(final boolean f) {
            return ((f && this.full != null) ? this.full : this).asFaceUV();
        }
        
        public BlockFaceUV asFaceUV() {
            return (this.bfuv != null) ? this.bfuv : (this.bfuv = new BlockFaceUV(this.getUV(), 0));
        }
        
        static {
            EnumConnectedTextureV2Part.SIDE_U.full = EnumConnectedTextureV2Part.SIDE_UF;
            EnumConnectedTextureV2Part.SIDE_L.full = EnumConnectedTextureV2Part.SIDE_LF;
            EnumConnectedTextureV2Part.SIDE_D.full = EnumConnectedTextureV2Part.SIDE_DF;
            EnumConnectedTextureV2Part.SIDE_R.full = EnumConnectedTextureV2Part.SIDE_RF;
        }
    }
}
