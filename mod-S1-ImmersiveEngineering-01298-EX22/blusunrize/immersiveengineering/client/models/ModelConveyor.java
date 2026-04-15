// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import org.apache.commons.lang3.tuple.Pair;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.util.vector.Vector3f;
import javax.vecmath.Matrix4f;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.common.blocks.metal.BlockConveyor;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class ModelConveyor implements IBakedModel
{
    static List<BakedQuad> emptyQuads;
    public static HashMap<String, List<BakedQuad>> modelCache;
    public static ResourceLocation[] rl_casing;
    @Nullable
    final ConveyorHandler.IConveyorBelt defaultBelt;
    TextureAtlasSprite tex_particle;
    static HashMap<String, IBakedModel> itemModelCache;
    ItemOverrideList overrideList;
    static HashMap<ItemCameraTransforms.TransformType, Matrix4> transformationMap;
    
    public ModelConveyor(final ConveyorHandler.IConveyorBelt defaultBelt) {
        this.overrideList = new ItemOverrideList((List)new ArrayList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                final String key = ItemNBTHelper.getString(stack, "conveyorType");
                IBakedModel model = ModelConveyor.itemModelCache.get(key);
                if (model == null) {
                    model = (IBakedModel)new ModelConveyor(ConveyorHandler.getConveyor(new ResourceLocation(key), null));
                    ModelConveyor.itemModelCache.put(key, model);
                }
                return model;
            }
        };
        this.defaultBelt = defaultBelt;
    }
    
    public ModelConveyor() {
        this(null);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState blockState, @Nullable final EnumFacing side, final long rand) {
        TileEntity tile = null;
        String key = "default";
        EnumFacing facing = EnumFacing.NORTH;
        ConveyorHandler.IConveyorBelt conveyor = this.defaultBelt;
        if (blockState == null) {
            key = ((conveyor != null) ? ConveyorHandler.reverseClassRegistry.get(conveyor.getClass()).toString() : "immersiveengineering:conveyor");
        }
        else {
            facing = (EnumFacing)blockState.func_177229_b((IProperty)IEProperties.FACING_ALL);
            if (blockState instanceof IExtendedBlockState) {
                final IExtendedBlockState exState = (IExtendedBlockState)blockState;
                if (exState.getUnlistedNames().contains(BlockConveyor.ICONEYOR_PASSTHROUGH)) {
                    conveyor = (ConveyorHandler.IConveyorBelt)((IExtendedBlockState)blockState).getValue((IUnlistedProperty)BlockConveyor.ICONEYOR_PASSTHROUGH);
                }
                if (exState.getUnlistedNames().contains(IEProperties.TILEENTITY_PASSTHROUGH)) {
                    tile = (TileEntity)((IExtendedBlockState)blockState).getValue((IUnlistedProperty)IEProperties.TILEENTITY_PASSTHROUGH);
                }
                if (conveyor != null && tile != null) {
                    key = conveyor.getModelCacheKey(tile, facing);
                }
            }
        }
        List<BakedQuad> cachedQuads = ModelConveyor.modelCache.get(key);
        if (cachedQuads != null) {
            return (List<BakedQuad>)ImmutableList.copyOf((Collection)cachedQuads);
        }
        if (conveyor == null) {
            conveyor = ConveyorHandler.getConveyor(new ResourceLocation(key), tile);
        }
        cachedQuads = Collections.synchronizedList((List<BakedQuad>)Lists.newArrayList());
        Matrix4f facingMatrix = TRSRTransformation.getMatrix(facing);
        if (conveyor != null) {
            facingMatrix = conveyor.modifyBaseRotationMatrix(facingMatrix, tile, facing);
        }
        final Matrix4 matrix = new Matrix4(facingMatrix);
        final ConveyorHandler.ConveyorDirection conDir = (conveyor != null) ? conveyor.getConveyorDirection() : ConveyorHandler.ConveyorDirection.HORIZONTAL;
        final boolean[] walls = (conveyor != null && tile != null) ? new boolean[] { conveyor.renderWall(tile, facing, 0), conveyor.renderWall(tile, facing, 1) } : new boolean[] { true, true };
        TextureAtlasSprite tex_conveyor = ClientUtils.mc().func_147117_R().func_174944_f();
        TextureAtlasSprite tex_conveyor_colour = null;
        int colourStripes = -1;
        if (conveyor != null) {
            tex_conveyor = ClientUtils.getSprite((tile != null) ? (conveyor.isActive(tile) ? conveyor.getActiveTexture() : conveyor.getInactiveTexture()) : conveyor.getActiveTexture());
            if ((colourStripes = conveyor.getDyeColour()) >= 0) {
                tex_conveyor_colour = ClientUtils.getSprite(conveyor.getColouredStripesTexture());
            }
        }
        cachedQuads.addAll(getBaseConveyor(facing, 1.0f, matrix, conDir, tex_conveyor, walls, new boolean[] { true, true }, tex_conveyor_colour, colourStripes));
        if (conveyor != null) {
            cachedQuads = conveyor.modifyQuads(cachedQuads, tile, facing);
        }
        ModelConveyor.modelCache.put(key, (List<BakedQuad>)ImmutableList.copyOf((Collection)cachedQuads));
        return (List<BakedQuad>)ImmutableList.copyOf((Collection)cachedQuads);
    }
    
    public static List<BakedQuad> getBaseConveyor(final EnumFacing facing, final float length, final Matrix4 matrix, final ConveyorHandler.ConveyorDirection conDir, final TextureAtlasSprite tex_conveyor, final boolean[] walls, final boolean[] corners, final TextureAtlasSprite tex_conveyor_colour, final int stripeColour) {
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        Vector3f[] vertices = { new Vector3f(0.0625f, 0.0f, 1.0f - length), new Vector3f(0.0625f, 0.0f, 1.0f), new Vector3f(0.9375f, 0.0f, 1.0f), new Vector3f(0.9375f, 0.0f, 1.0f - length) };
        final TextureAtlasSprite tex_casing0 = ClientUtils.getSprite(ModelConveyor.rl_casing[0]);
        final TextureAtlasSprite tex_casing2 = ClientUtils.getSprite(ModelConveyor.rl_casing[1]);
        final TextureAtlasSprite tex_casing3 = ClientUtils.getSprite(ModelConveyor.rl_casing[2]);
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        final float[] colourStripes = { (stripeColour >> 16 & 0xFF) / 255.0f, (stripeColour >> 8 & 0xFF) / 255.0f, (stripeColour & 0xFF) / 255.0f, 1.0f };
        for (int i = 0; i < 4; ++i) {
            if (i == 0 || i == 3) {
                if (conDir != ConveyorHandler.ConveyorDirection.UP) {
                    continue;
                }
            }
            else if (conDir != ConveyorHandler.ConveyorDirection.DOWN) {
                continue;
            }
            vertices[i].translate(0.0f, length, 0.0f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.DOWN, facing), tex_conveyor, new double[] { 1.0, 0.0, 15.0, length * 16.0f }, colour, true));
        for (final Vector3f v : vertices) {
            v.setX((v.getX() < 0.5f) ? 0.0f : 1.0f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.DOWN, facing), tex_casing3, new double[] { 0.0, 0.0, 16.0, length * 16.0f }, colour, true));
        for (final Vector3f v : vertices) {
            v.translate(0.0f, 0.125f, 0.0f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_conveyor, new double[] { 0.0, length * 16.0f, 16.0, 0.0 }, colour, false));
        if (corners[0]) {
            vertices = new Vector3f[] { new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(0.0f, 0.1875f, 1.0f), new Vector3f(1.0f, 0.1875f, 1.0f), new Vector3f(1.0f, 0.1875f, 0.9375f) };
            for (int i = 0; i < 4; ++i) {
                vertices[i].translate(0.0f, (i == 0 || i == 3) ? ((conDir == ConveyorHandler.ConveyorDirection.UP) ? 0.0625f : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? (length - 0.0625f) : 0.0f)) : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? length : 0.0f), 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_casing0, new double[] { 0.0, 1.0, 16.0, 0.0 }, colour, false));
        }
        if (corners[1]) {
            vertices = new Vector3f[] { new Vector3f(0.0f, 0.1875f, 1.0f - length), new Vector3f(0.0f, 0.1875f, 1.0625f - length), new Vector3f(1.0f, 0.1875f, 1.0625f - length), new Vector3f(1.0f, 0.1875f, 1.0f - length) };
            for (int i = 0; i < 4; ++i) {
                vertices[i].translate(0.0f, (i == 1 || i == 2) ? ((conDir == ConveyorHandler.ConveyorDirection.UP) ? (length - 0.0625f) : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? 0.0625f : 0.0f)) : ((conDir == ConveyorHandler.ConveyorDirection.UP) ? length : 0.0f), 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_casing0, new double[] { 0.0, 1.0, 16.0, 0.0 }, colour, false));
        }
        vertices = new Vector3f[] { new Vector3f(0.0f, 0.0f, 1.0f - length), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(0.0f, 0.125f, 1.0f), new Vector3f(0.0f, 0.125f, 1.0f - length) };
        for (int i = 0; i < 4; ++i) {
            if (i == 0 || i == 3) {
                if (conDir != ConveyorHandler.ConveyorDirection.UP) {
                    continue;
                }
            }
            else if (conDir != ConveyorHandler.ConveyorDirection.DOWN) {
                continue;
            }
            vertices[i].translate(0.0f, length, 0.0f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing2, new double[] { 0.0, 0.0, 2.0, length * 16.0f }, colour, false));
        for (int i = 0; i < 4; ++i) {
            vertices[i].setY(vertices[i].getY() + ((i == 0 || i == 1) ? 0.125f : 0.0625f));
        }
        for (int i = 0; i < 4; ++i) {
            vertices[i].set(1.0f, vertices[i].getY() - ((i == 0 || i == 1) ? 0.125f : 0.0625f));
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing2, new double[] { 0.0, 0.0, 2.0, length * 16.0f }, colour, true));
        for (int i = 0; i < 4; ++i) {
            vertices[i].setY(vertices[i].getY() + ((i == 0 || i == 1) ? 0.125f : 0.0625f));
        }
        if (corners[0]) {
            vertices = new Vector3f[] { new Vector3f(0.0f, 0.125f, 0.9375f), new Vector3f(0.0f, 0.125f, 1.0f), new Vector3f(0.0f, 0.1875f, 1.0f), new Vector3f(0.0f, 0.1875f, 0.9375f) };
            if (conDir != ConveyorHandler.ConveyorDirection.HORIZONTAL) {
                for (int i = 0; i < 4; ++i) {
                    vertices[i].translate(0.0f, (i == 0 || i == 3) ? ((conDir == ConveyorHandler.ConveyorDirection.UP) ? 0.0625f : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? (length - 0.0625f) : 0.0f)) : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? length : 0.0f), 0.0f);
                }
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing0, new double[] { 0.0, 0.0, 1.0, 1.0 }, colour, false));
            for (final Vector3f v : vertices) {
                v.translate(0.0625f, 0.0f, 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing0, new double[] { 0.0, 0.0, 1.0, 1.0 }, colour, true));
            for (final Vector3f v : vertices) {
                v.setX(1.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing0, new double[] { 0.0, 0.0, 1.0, 1.0 }, colour, true));
            for (final Vector3f v : vertices) {
                v.translate(-0.0625f, 0.0f, 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing0, new double[] { 0.0, 0.0, 1.0, 1.0 }, colour, false));
        }
        if (corners[1]) {
            vertices = new Vector3f[] { new Vector3f(0.0f, 0.125f, 1.0f - length), new Vector3f(0.0f, 0.125f, 1.0625f - length), new Vector3f(0.0f, 0.1875f, 1.0625f - length), new Vector3f(0.0f, 0.1875f, 1.0f - length) };
            if (conDir != ConveyorHandler.ConveyorDirection.HORIZONTAL) {
                for (int i = 0; i < 4; ++i) {
                    vertices[i].translate(0.0f, (i == 1 || i == 2) ? ((conDir == ConveyorHandler.ConveyorDirection.UP) ? (length - 0.0625f) : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? 0.0625f : 0.0f)) : ((conDir == ConveyorHandler.ConveyorDirection.UP) ? length : 0.0f), 0.0f);
                }
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing0, new double[] { 0.0, 15.0, 1.0, 16.0 }, colour, false));
            for (final Vector3f v : vertices) {
                v.translate(0.0625f, 0.0f, 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing0, new double[] { 0.0, 15.0, 1.0, 16.0 }, colour, true));
            for (final Vector3f v : vertices) {
                v.setX(1.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing0, new double[] { 0.0, 15.0, 1.0, 16.0 }, colour, true));
            for (final Vector3f v : vertices) {
                v.translate(-0.0625f, 0.0f, 0.0f);
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing0, new double[] { 0.0, 15.0, 1.0, 16.0 }, colour, false));
        }
        vertices = new Vector3f[] { new Vector3f(0.0625f, 0.0f, 1.0f - length), new Vector3f(0.0625f, 0.125f, 1.0f - length), new Vector3f(0.9375f, 0.125f, 1.0f - length), new Vector3f(0.9375f, 0.0f, 1.0f - length) };
        if (conDir == ConveyorHandler.ConveyorDirection.UP) {
            for (final Vector3f v : vertices) {
                v.translate(0.0f, length, 0.0f);
            }
        }
        final double frontUMax = (1.0f - length) * 16.0f;
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing, tex_conveyor, new double[] { 1.0, frontUMax + 2.0, 15.0, frontUMax }, colour, false));
        for (int j = 0; j < 4; ++j) {
            vertices[j].set((vertices[j].getX() < 0.5f) ? 0.0f : 1.0f, vertices[j].getY() + ((j == 1 || j == 2) ? 0.0625f : 0.0f));
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing, tex_casing3, new double[] { 0.0, 3.0, 16.0, 0.0 }, colour, false));
        for (final Vector3f v2 : vertices) {
            v2.translate(0.0f, (conDir == ConveyorHandler.ConveyorDirection.UP) ? -0.0625f : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? 0.0625f : 0.0f), 0.0625f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing, tex_casing3, new double[] { 0.0, 3.0, 16.0, 0.0 }, colour, true));
        for (int j = 0; j < 4; ++j) {
            final Vector3f v = vertices[j];
            v.setX((v.getX() < 0.5f) ? 0.0625f : 0.9375f);
            v.setY(v.getY() - ((j == 1 || j == 2) ? 0.0625f : 0.0f));
            if (conDir == ConveyorHandler.ConveyorDirection.UP) {
                v.translate(0.0f, -(length - 0.0625f), 0.0f);
            }
            if (conDir == ConveyorHandler.ConveyorDirection.DOWN) {
                v.translate(0.0f, length - 0.0625f, 0.0f);
            }
            v.translate(0.0f, 0.0f, length - 0.0625f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing.func_176734_d(), tex_conveyor, new double[] { 1.0, 0.0, 15.0, 2.0 }, colour, true));
        for (int j = 0; j < 4; ++j) {
            vertices[j].set((vertices[j].getX() < 0.5f) ? 0.0f : 1.0f, vertices[j].getY() + ((j == 1 || j == 2) ? 0.0625f : 0.0f));
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing.func_176734_d(), tex_casing3, new double[] { 0.0, 0.0, 16.0, 3.0 }, colour, true));
        for (final Vector3f v2 : vertices) {
            v2.translate(0.0f, (conDir == ConveyorHandler.ConveyorDirection.UP) ? 0.0625f : ((conDir == ConveyorHandler.ConveyorDirection.DOWN) ? -0.0625f : 0.0f), -0.0625f);
        }
        quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), facing.func_176734_d(), tex_casing3, new double[] { 0.0, 0.0, 16.0, 3.0 }, colour, false));
        final float wallLength = length - 0.125f;
        vertices = new Vector3f[] { new Vector3f(0.0f, 0.1875f, 0.9375f - wallLength), new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(0.0625f, 0.1875f, 0.9375f), new Vector3f(0.0625f, 0.1875f, 0.9375f - wallLength) };
        final Vector3f[] vertices2 = { new Vector3f(0.0f, 0.125f, 0.9375f - wallLength), new Vector3f(0.0f, 0.125f, 0.9375f), new Vector3f(0.0f, 0.1875f, 0.9375f), new Vector3f(0.0f, 0.1875f, 0.9375f - wallLength) };
        final Vector3f[] vertices3 = { new Vector3f(0.0625f, 0.125f, 0.9375f - wallLength), new Vector3f(0.0625f, 0.125f, 0.9375f), new Vector3f(0.0625f, 0.1875f, 0.9375f), new Vector3f(0.0625f, 0.1875f, 0.9375f - wallLength) };
        final Vector3f[] verticesColour = { new Vector3f(0.0f, 0.1876f, corners[1] ? (1.0f - length) : (0.9375f - wallLength)), new Vector3f(0.0f, 0.1876f, corners[0] ? 1.0f : 0.9375f), new Vector3f(0.0625f, 0.1876f, corners[0] ? 1.0f : 0.9375f), new Vector3f(0.0625f, 0.1876f, corners[1] ? (1.0f - length) : (0.9375f - wallLength)) };
        for (int k = 0; k < 4; ++k) {
            if (conDir != ConveyorHandler.ConveyorDirection.HORIZONTAL) {
                final float f = (k == 0 || k == 3) ? ((conDir == ConveyorHandler.ConveyorDirection.UP) ? (length - 0.0625f) : 0.0625f) : ((conDir == ConveyorHandler.ConveyorDirection.UP) ? 0.0625f : (length - 0.0625f));
                vertices[k].translate(0.0f, f, 0.0f);
                vertices2[k].translate(0.0f, f, 0.0f);
                vertices3[k].translate(0.0f, f, 0.0f);
                verticesColour[k].translate(0.0f, f, 0.0f);
            }
        }
        if (walls[0]) {
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_casing3, new double[] { 0.0, 15.0, 1.0, 1.0 }, colour, false));
            if (tex_conveyor_colour != null && stripeColour >= 0) {
                quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, verticesColour), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_conveyor_colour, new double[] { 0.0, 15.0, 1.0, 1.0 }, colourStripes, false));
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices2), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing2, new double[] { 2.0, 15.0, 3.0, 1.0 }, colour, false));
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices3), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing2, new double[] { 2.0, 15.0, 3.0, 1.0 }, colour, true));
        }
        for (int k = 0; k < 4; ++k) {
            vertices[k].translate(0.9375f, 0.0f, 0.0f);
            vertices2[k].translate(0.9375f, 0.0f, 0.0f);
            vertices3[k].translate(0.9375f, 0.0f, 0.0f);
            verticesColour[k].translate(0.9375f, 0.0f, 0.0f);
        }
        if (walls[1]) {
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_casing3, new double[] { 15.0, 15.0, 16.0, 1.0 }, colour, false));
            if (tex_conveyor_colour != null && stripeColour >= 0) {
                quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, verticesColour), Utils.rotateFacingTowardsDir(EnumFacing.UP, facing), tex_conveyor_colour, new double[] { 15.0, 15.0, 16.0, 1.0 }, colourStripes, false));
            }
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices2), Utils.rotateFacingTowardsDir(EnumFacing.WEST, facing), tex_casing2, new double[] { 2.0, 15.0, 3.0, 1.0 }, colour, false));
            quads.add(ClientUtils.createBakedQuad(DefaultVertexFormats.field_176599_b, ClientUtils.applyMatrixToVertices(matrix, vertices3), Utils.rotateFacingTowardsDir(EnumFacing.EAST, facing), tex_casing2, new double[] { 2.0, 15.0, 3.0, 1.0 }, colour, true));
        }
        return quads;
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return true;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        if (this.tex_particle == null) {
            this.tex_particle = ClientUtils.getSprite(new ResourceLocation("immersiveengineering", "blocks/conveyor_off"));
        }
        return this.tex_particle;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        final Matrix4 matrix = ModelConveyor.transformationMap.containsKey(cameraTransformType) ? ModelConveyor.transformationMap.get(cameraTransformType) : new Matrix4();
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)matrix.toMatrix4f());
    }
    
    static {
        ModelConveyor.emptyQuads = Lists.newArrayList();
        ModelConveyor.modelCache = new HashMap<String, List<BakedQuad>>();
        ModelConveyor.rl_casing = new ResourceLocation[] { new ResourceLocation("immersiveengineering", "blocks/conveyor_casing_top"), new ResourceLocation("immersiveengineering", "blocks/conveyor_casing_side"), new ResourceLocation("immersiveengineering", "blocks/conveyor_casing_walls") };
        ModelConveyor.itemModelCache = new HashMap<String, IBakedModel>();
        (ModelConveyor.transformationMap = new HashMap<ItemCameraTransforms.TransformType, Matrix4>()).put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, new Matrix4().scale(0.5, 0.5, 0.5).translate(0.0, 0.25, 0.0).rotate(Math.toRadians(-45.0), 0.0, 1.0, 0.0));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, new Matrix4().scale(0.5, 0.5, 0.5).translate(0.0, 0.25, 0.0).rotate(Math.toRadians(-45.0), 0.0, 1.0, 0.0));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, new Matrix4().translate(0.0, 0.0625, -0.125).scale(0.3125, 0.3125, 0.3125).rotate(Math.toRadians(30.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(130.0), 0.0, 1.0, 0.0));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, new Matrix4().translate(0.0, 0.0625, -0.125).scale(0.3125, 0.3125, 0.3125).rotate(Math.toRadians(30.0), 1.0, 0.0, 0.0).rotate(Math.toRadians(130.0), 0.0, 1.0, 0.0));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.GUI, new Matrix4().scale(0.625, 0.625, 0.625).rotate(Math.toRadians(-45.0), 0.0, 1.0, 0.0).rotate(Math.toRadians(-20.0), 0.0, 0.0, 1.0).rotate(Math.toRadians(20.0), 1.0, 0.0, 0.0));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.FIXED, new Matrix4().scale(0.625, 0.625, 0.625).rotate(3.141592653589793, 0.0, 1.0, 0.0).translate(0.0, 0.0, 0.3125));
        ModelConveyor.transformationMap.put(ItemCameraTransforms.TransformType.GROUND, new Matrix4().scale(0.25, 0.25, 0.25));
    }
}
