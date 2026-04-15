// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.model.mc;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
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

public class BakedConnectV3Model implements IBakedModel
{
    public static final FaceBakery FACE_BAKERY;
    public final IBlockState state;
    
    public BakedConnectV3Model(final IBlockState state) {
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
                    final TextureAtlasSprite sprite2 = ct.getSpriteForFace(world, pos, state, side, rand, 1);
                    AxisAlignedBB aabb = ct.getBlockShape(world, pos, (IBlockState)pstate);
                    quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.BASE.asFaceUV()), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                    aabb = aabb.func_186662_g(0.001);
                    if (side.func_176740_k() == EnumFacing.Axis.X) {
                        final EnumFacing northf = (side == EnumFacing.EAST) ? EnumFacing.NORTH : EnumFacing.SOUTH;
                        final EnumFacing southf = northf.func_176734_d();
                        final boolean south = world.func_180495_p(pos.func_177972_a(southf)).func_177230_c() != block;
                        final boolean north = world.func_180495_p(pos.func_177972_a(northf)).func_177230_c() != block;
                        final boolean up = world.func_180495_p(pos.func_177984_a()).func_177230_c() != block;
                        final boolean down = world.func_180495_p(pos.func_177977_b()).func_177230_c() != block;
                        if (south) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_L.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_R.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_U.asFaceUV(!south || !north)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_D.asFaceUV(!south || !north)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = south;
                        boolean b = up;
                        boolean c = world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.UP)).func_177230_c() != block;
                        boolean i = !a && !b && c;
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list = quads;
                            final FaceBakery face_BAKERY = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f2 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing = null;
                            final int n = 0;
                            final String s = "#0";
                            BlockFaceUV faceUV;
                            if (!a && !c) {
                                final float[] array;
                                faceUV = new BlockFaceUV(array, 0);
                                array = new float[] { 12.0f, 4.0f, 16.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array2;
                                faceUV = new BlockFaceUV(array2, 0);
                                array2 = new float[] { 8.0f, 12.0f, 12.0f, 16.0f };
                            }
                            else {
                                faceUV = EnumConnectedTextureV3Part.CORNER_LU.asFaceUV();
                            }
                            list.add(face_BAKERY.func_178414_a(vector3f, vector3f2, new BlockPartFace(enumFacing, n, s, faceUV), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = north;
                        b = up;
                        c = (world.func_180495_p(pos.func_177972_a(northf).func_177972_a(EnumFacing.UP)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list2 = quads;
                            final FaceBakery face_BAKERY2 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f3 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f4 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing2 = null;
                            final int n2 = 0;
                            final String s2 = "#0";
                            BlockFaceUV faceUV2;
                            if (!a && !c) {
                                final float[] array3;
                                faceUV2 = new BlockFaceUV(array3, 0);
                                array3 = new float[] { 8.0f, 4.0f, 12.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array4;
                                faceUV2 = new BlockFaceUV(array4, 0);
                                array4 = new float[] { 0.0f, 12.0f, 4.0f, 16.0f };
                            }
                            else {
                                faceUV2 = EnumConnectedTextureV3Part.CORNER_RU.asFaceUV();
                            }
                            list2.add(face_BAKERY2.func_178414_a(vector3f3, vector3f4, new BlockPartFace(enumFacing2, n2, s2, faceUV2), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = down;
                        b = north;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(northf)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list3 = quads;
                            final FaceBakery face_BAKERY3 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f5 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f6 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing3 = null;
                            final int n3 = 0;
                            final String s3 = "#0";
                            BlockFaceUV faceUV3;
                            if (!a && !c) {
                                final float[] array5;
                                faceUV3 = new BlockFaceUV(array5, 0);
                                array5 = new float[] { 0.0f, 0.0f, 4.0f, 4.0f };
                            }
                            else if (!b && !c) {
                                final float[] array6;
                                faceUV3 = new BlockFaceUV(array6, 0);
                                array6 = new float[] { 8.0f, 8.0f, 12.0f, 12.0f };
                            }
                            else {
                                faceUV3 = EnumConnectedTextureV3Part.CORNER_RD.asFaceUV();
                            }
                            list3.add(face_BAKERY3.func_178414_a(vector3f5, vector3f6, new BlockPartFace(enumFacing3, n3, s3, faceUV3), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = south;
                        b = down;
                        c = (world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list4 = quads;
                            final FaceBakery face_BAKERY4 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f7 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f8 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing4 = null;
                            final int n4 = 0;
                            final String s4 = "#0";
                            BlockFaceUV faceUV4;
                            if (!a && !c) {
                                final float[] array7;
                                faceUV4 = new BlockFaceUV(array7, 0);
                                array7 = new float[] { 12.0f, 8.0f, 16.0f, 12.0f };
                            }
                            else if (!b && !c) {
                                final float[] array8;
                                faceUV4 = new BlockFaceUV(array8, 0);
                                array8 = new float[] { 8.0f, 0.0f, 12.0f, 4.0f };
                            }
                            else {
                                faceUV4 = EnumConnectedTextureV3Part.CORNER_LD.asFaceUV();
                            }
                            list4.add(face_BAKERY4.func_178414_a(vector3f7, vector3f8, new BlockPartFace(enumFacing4, n4, s4, faceUV4), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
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
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_L.asFaceUV(!south2 || !north2)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_R.asFaceUV(!south2 || !north2)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (north2) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_U.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (south2) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_D.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = west;
                        boolean b = north2;
                        boolean c = world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(northf)).func_177230_c() != block;
                        boolean i = !a && !b && c;
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list5 = quads;
                            final FaceBakery face_BAKERY5 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f9 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f10 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing5 = null;
                            final int n5 = 0;
                            final String s5 = "#0";
                            BlockFaceUV faceUV5;
                            if (!a && !c) {
                                final float[] array9;
                                faceUV5 = new BlockFaceUV(array9, 0);
                                array9 = new float[] { 12.0f, 4.0f, 16.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array10;
                                faceUV5 = new BlockFaceUV(array10, 0);
                                array10 = new float[] { 4.0f, 12.0f, 8.0f, 16.0f };
                            }
                            else {
                                faceUV5 = EnumConnectedTextureV3Part.CORNER_LU.asFaceUV();
                            }
                            list5.add(face_BAKERY5.func_178414_a(vector3f9, vector3f10, new BlockPartFace(enumFacing5, n5, s5, faceUV5), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = east;
                        b = north2;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.EAST).func_177972_a(northf)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list6 = quads;
                            final FaceBakery face_BAKERY6 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f11 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f12 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing6 = null;
                            final int n6 = 0;
                            final String s6 = "#0";
                            BlockFaceUV faceUV6;
                            if (!a && !c) {
                                final float[] array11;
                                faceUV6 = new BlockFaceUV(array11, 0);
                                array11 = new float[] { 8.0f, 4.0f, 12.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array12;
                                faceUV6 = new BlockFaceUV(array12, 0);
                                array12 = new float[] { 12.0f, 12.0f, 16.0f, 16.0f };
                            }
                            else {
                                faceUV6 = EnumConnectedTextureV3Part.CORNER_RU.asFaceUV();
                            }
                            list6.add(face_BAKERY6.func_178414_a(vector3f11, vector3f12, new BlockPartFace(enumFacing6, n6, s6, faceUV6), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = south2;
                        b = east;
                        c = (world.func_180495_p(pos.func_177972_a(southf).func_177972_a(EnumFacing.EAST)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list7 = quads;
                            final FaceBakery face_BAKERY7 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f13 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f14 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing7 = null;
                            final int n7 = 0;
                            final String s7 = "#0";
                            BlockFaceUV faceUV7;
                            if (!a && !c) {
                                final float[] array13;
                                faceUV7 = new BlockFaceUV(array13, 0);
                                array13 = new float[] { 0.0f, 0.0f, 4.0f, 4.0f };
                            }
                            else if (!b && !c) {
                                final float[] array14;
                                faceUV7 = new BlockFaceUV(array14, 0);
                                array14 = new float[] { 8.0f, 8.0f, 12.0f, 12.0f };
                            }
                            else {
                                faceUV7 = EnumConnectedTextureV3Part.CORNER_RD.asFaceUV();
                            }
                            list7.add(face_BAKERY7.func_178414_a(vector3f13, vector3f14, new BlockPartFace(enumFacing7, n7, s7, faceUV7), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = west;
                        b = south2;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.WEST).func_177972_a(southf)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list8 = quads;
                            final FaceBakery face_BAKERY8 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f15 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f16 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing8 = null;
                            final int n8 = 0;
                            final String s8 = "#0";
                            BlockFaceUV faceUV8;
                            if (!a && !c) {
                                final float[] array15;
                                faceUV8 = new BlockFaceUV(array15, 0);
                                array15 = new float[] { 12.0f, 8.0f, 16.0f, 12.0f };
                            }
                            else if (!b && !c) {
                                final float[] array16;
                                faceUV8 = new BlockFaceUV(array16, 0);
                                array16 = new float[] { 4.0f, 0.0f, 8.0f, 4.0f };
                            }
                            else {
                                faceUV8 = EnumConnectedTextureV3Part.CORNER_LD.asFaceUV();
                            }
                            list8.add(face_BAKERY8.func_178414_a(vector3f15, vector3f16, new BlockPartFace(enumFacing8, n8, s8, faceUV8), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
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
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_L.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (east) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_R.asFaceUV(!up || !down)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (up) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_U.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        if (down) {
                            quads.add(BakedConnectV3Model.FACE_BAKERY.func_178414_a(new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f), new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f), new BlockPartFace((EnumFacing)null, 0, "#0", EnumConnectedTextureV3Part.SIDE_D.asFaceUV(!west || !east)), sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        boolean a = west;
                        boolean b = up;
                        boolean c = world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.UP)).func_177230_c() != block;
                        boolean i = !a && !b && c;
                        if (((a && b) || (a && !c) || i || (b && !c)) && ((a && b) || (a && !c) || i || (b && !c))) {
                            final List<BakedQuad> list9 = quads;
                            final FaceBakery face_BAKERY9 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f17 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f18 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing9 = null;
                            final int n9 = 0;
                            final String s9 = "#0";
                            BlockFaceUV faceUV9;
                            if (!a && !c) {
                                final float[] array17;
                                faceUV9 = new BlockFaceUV(array17, 0);
                                array17 = new float[] { 12.0f, 4.0f, 16.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array18;
                                faceUV9 = new BlockFaceUV(array18, 0);
                                array18 = new float[] { 8.0f, 12.0f, 12.0f, 16.0f };
                            }
                            else {
                                faceUV9 = EnumConnectedTextureV3Part.CORNER_LU.asFaceUV();
                            }
                            list9.add(face_BAKERY9.func_178414_a(vector3f17, vector3f18, new BlockPartFace(enumFacing9, n9, s9, faceUV9), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = east;
                        b = up;
                        c = (world.func_180495_p(pos.func_177972_a(eastf).func_177972_a(EnumFacing.UP)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list10 = quads;
                            final FaceBakery face_BAKERY10 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f19 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f20 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing10 = null;
                            final int n10 = 0;
                            final String s10 = "#0";
                            BlockFaceUV faceUV10;
                            if (!a && !c) {
                                final float[] array19;
                                faceUV10 = new BlockFaceUV(array19, 0);
                                array19 = new float[] { 8.0f, 4.0f, 12.0f, 8.0f };
                            }
                            else if (!b && !c) {
                                final float[] array20;
                                faceUV10 = new BlockFaceUV(array20, 0);
                                array20 = new float[] { 0.0f, 12.0f, 4.0f, 16.0f };
                            }
                            else {
                                faceUV10 = EnumConnectedTextureV3Part.CORNER_RU.asFaceUV();
                            }
                            list10.add(face_BAKERY10.func_178414_a(vector3f19, vector3f20, new BlockPartFace(enumFacing10, n10, s10, faceUV10), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = down;
                        b = east;
                        c = (world.func_180495_p(pos.func_177972_a(EnumFacing.DOWN).func_177972_a(eastf)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list11 = quads;
                            final FaceBakery face_BAKERY11 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f21 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f22 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing11 = null;
                            final int n11 = 0;
                            final String s11 = "#0";
                            BlockFaceUV faceUV11;
                            if (!a && !c) {
                                final float[] array21;
                                faceUV11 = new BlockFaceUV(array21, 0);
                                array21 = new float[] { 0.0f, 0.0f, 4.0f, 4.0f };
                            }
                            else if (!b && !c) {
                                final float[] array22;
                                faceUV11 = new BlockFaceUV(array22, 0);
                                array22 = new float[] { 8.0f, 8.0f, 12.0f, 12.0f };
                            }
                            else {
                                faceUV11 = EnumConnectedTextureV3Part.CORNER_RD.asFaceUV();
                            }
                            list11.add(face_BAKERY11.func_178414_a(vector3f21, vector3f22, new BlockPartFace(enumFacing11, n11, s11, faceUV11), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
                        }
                        a = west;
                        b = down;
                        c = (world.func_180495_p(pos.func_177972_a(westf).func_177972_a(EnumFacing.DOWN)).func_177230_c() != block);
                        i = (!a && !b && c);
                        if ((a && b) || (a && !c) || i || (b && !c)) {
                            final List<BakedQuad> list12 = quads;
                            final FaceBakery face_BAKERY12 = BakedConnectV3Model.FACE_BAKERY;
                            final Vector3f vector3f23 = new Vector3f((float)aabb.field_72340_a * 16.0f, (float)aabb.field_72338_b * 16.0f, (float)aabb.field_72339_c * 16.0f);
                            final Vector3f vector3f24 = new Vector3f((float)aabb.field_72336_d * 16.0f, (float)aabb.field_72337_e * 16.0f, (float)aabb.field_72334_f * 16.0f);
                            final EnumFacing enumFacing12 = null;
                            final int n12 = 0;
                            final String s12 = "#0";
                            BlockFaceUV faceUV12;
                            if (!a && !c) {
                                final float[] array23;
                                faceUV12 = new BlockFaceUV(array23, 0);
                                array23 = new float[] { 12.0f, 8.0f, 16.0f, 12.0f };
                            }
                            else if (!b && !c) {
                                final float[] array24;
                                faceUV12 = new BlockFaceUV(array24, 0);
                                array24 = new float[] { 8.0f, 0.0f, 12.0f, 4.0f };
                            }
                            else {
                                faceUV12 = EnumConnectedTextureV3Part.CORNER_LD.asFaceUV();
                            }
                            list12.add(face_BAKERY12.func_178414_a(vector3f23, vector3f24, new BlockPartFace(enumFacing12, n12, s12, faceUV12), (i || ((!b || !a) && !c)) ? sprite2 : sprite, side, ModelRotation.X0_Y0, (BlockPartRotation)null, false, true));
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
    
    enum EnumConnectedTextureV3Part
    {
        BASE(new float[] { 0.0f, 0.0f, 4.0f, 4.0f }), 
        CORNER_RD(new float[] { 4.0f, 8.0f, 8.0f, 12.0f }), 
        CORNER_LD(new float[] { 0.0f, 8.0f, 4.0f, 12.0f }), 
        CORNER_RU(new float[] { 4.0f, 4.0f, 8.0f, 8.0f }), 
        CORNER_LU(new float[] { 0.0f, 4.0f, 4.0f, 8.0f }), 
        CORNER_IRD(new float[] { 4.0f, 8.0f, 8.0f, 12.0f }), 
        CORNER_ILD(new float[] { 0.0f, 8.0f, 4.0f, 12.0f }), 
        CORNER_IRU(new float[] { 4.0f, 4.0f, 8.0f, 8.0f }), 
        CORNER_ILU(new float[] { 0.0f, 4.0f, 4.0f, 8.0f }), 
        SIDE_U(new float[] { 8.0f, 0.0f, 12.0f, 4.0f }), 
        SIDE_L(new float[] { 8.0f, 4.0f, 12.0f, 8.0f }), 
        SIDE_D(new float[] { 8.0f, 8.0f, 12.0f, 12.0f }), 
        SIDE_R(new float[] { 8.0f, 12.0f, 12.0f, 16.0f }), 
        SIDE_UF(new float[] { 12.0f, 0.0f, 16.0f, 4.0f }), 
        SIDE_LF(new float[] { 12.0f, 4.0f, 16.0f, 8.0f }), 
        SIDE_DF(new float[] { 12.0f, 8.0f, 16.0f, 12.0f }), 
        SIDE_RF(new float[] { 12.0f, 12.0f, 16.0f, 16.0f });
        
        final float[] uvs;
        int sprite;
        EnumConnectedTextureV3Part full;
        BlockFaceUV bfuv;
        
        private EnumConnectedTextureV3Part(final float[] uvs) {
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
        
        public int getSprite() {
            return this.sprite;
        }
        
        public TextureAtlasSprite sprite(final IBlockConnectable c, final IBlockAccess world, final BlockPos pos) {
            ResourceLocation rl = c.getTx(this.sprite, world, pos);
            if (rl == null && (rl = c.getTx(0, world, pos)) == null) {
                return Minecraft.func_71410_x().func_147117_R().func_174944_f();
            }
            return Minecraft.func_71410_x().func_147117_R().func_110572_b(rl.toString());
        }
        
        static {
            EnumConnectedTextureV3Part.SIDE_U.full = EnumConnectedTextureV3Part.SIDE_UF;
            EnumConnectedTextureV3Part.SIDE_L.full = EnumConnectedTextureV3Part.SIDE_LF;
            EnumConnectedTextureV3Part.SIDE_D.full = EnumConnectedTextureV3Part.SIDE_DF;
            EnumConnectedTextureV3Part.SIDE_R.full = EnumConnectedTextureV3Part.SIDE_RF;
            EnumConnectedTextureV3Part.CORNER_ILD.sprite = 1;
            EnumConnectedTextureV3Part.CORNER_ILU.sprite = 1;
            EnumConnectedTextureV3Part.CORNER_IRD.sprite = 1;
            EnumConnectedTextureV3Part.CORNER_IRU.sprite = 1;
        }
    }
}
