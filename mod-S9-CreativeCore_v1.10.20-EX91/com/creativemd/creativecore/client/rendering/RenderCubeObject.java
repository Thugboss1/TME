// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering;

import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.EnumFaceDirection;
import com.creativemd.creativecore.client.rendering.model.CreativeBakedQuad;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import java.util.ArrayList;
import java.util.Collections;
import javax.annotation.Nullable;
import com.creativemd.creativecore.client.mods.optifine.OptifineHelper;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.creativemd.creativecore.common.utils.mc.BlockUtils;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.utils.math.box.CubeObject;

@SideOnly(Side.CLIENT)
public class RenderCubeObject extends CubeObject
{
    public Block block;
    public int meta;
    public int color;
    public Object customData;
    public boolean keepVU;
    public boolean allowOverlap;
    private EnumSideRender renderEast;
    private EnumSideRender renderWest;
    private EnumSideRender renderUp;
    private EnumSideRender renderDown;
    private EnumSideRender renderSouth;
    private EnumSideRender renderNorth;
    private Object quadEast;
    private Object quadWest;
    private Object quadUp;
    private Object quadDown;
    private Object quadSouth;
    private Object quadNorth;
    public boolean doesNeedQuadUpdate;
    public boolean isEmissive;
    
    public void setQuad(final EnumFacing facing, final List<BakedQuad> quads) {
        final Object quad = (quads == null || quads.isEmpty()) ? null : ((quads.size() == 1) ? quads.get(0) : quads);
        switch (facing) {
            case DOWN: {
                this.quadDown = quad;
                break;
            }
            case EAST: {
                this.quadEast = quad;
                break;
            }
            case NORTH: {
                this.quadNorth = quad;
                break;
            }
            case SOUTH: {
                this.quadSouth = quad;
                break;
            }
            case UP: {
                this.quadUp = quad;
                break;
            }
            case WEST: {
                this.quadWest = quad;
                break;
            }
        }
    }
    
    public Object getQuad(final EnumFacing facing) {
        switch (facing) {
            case DOWN: {
                return this.quadDown;
            }
            case EAST: {
                return this.quadEast;
            }
            case NORTH: {
                return this.quadNorth;
            }
            case SOUTH: {
                return this.quadSouth;
            }
            case UP: {
                return this.quadUp;
            }
            case WEST: {
                return this.quadWest;
            }
            default: {
                return null;
            }
        }
    }
    
    public int getQuads() {
        int quads = 0;
        if (this.quadUp != null) {
            quads += ((this.quadUp instanceof List) ? ((List)this.quadUp).size() : 1);
        }
        if (this.quadDown != null) {
            quads += ((this.quadDown instanceof List) ? ((List)this.quadDown).size() : 1);
        }
        if (this.quadEast != null) {
            quads += ((this.quadEast instanceof List) ? ((List)this.quadEast).size() : 1);
        }
        if (this.quadWest != null) {
            quads += ((this.quadWest instanceof List) ? ((List)this.quadWest).size() : 1);
        }
        if (this.quadSouth != null) {
            quads += ((this.quadSouth instanceof List) ? ((List)this.quadSouth).size() : 1);
        }
        if (this.quadNorth != null) {
            quads += ((this.quadNorth instanceof List) ? ((List)this.quadNorth).size() : 1);
        }
        return quads;
    }
    
    public RenderCubeObject(final CubeObject cube, final RenderCubeObject cube2) {
        super(cube);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = EnumSideRender.INSIDE_RENDERED;
        this.renderWest = EnumSideRender.INSIDE_RENDERED;
        this.renderUp = EnumSideRender.INSIDE_RENDERED;
        this.renderDown = EnumSideRender.INSIDE_RENDERED;
        this.renderSouth = EnumSideRender.INSIDE_RENDERED;
        this.renderNorth = EnumSideRender.INSIDE_RENDERED;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
        this.doesNeedQuadUpdate = true;
        this.isEmissive = false;
        this.applyExtraCubeData(cube2);
    }
    
    public RenderCubeObject(final CubeObject cube, final Block block, final int meta) {
        super(cube);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = EnumSideRender.INSIDE_RENDERED;
        this.renderWest = EnumSideRender.INSIDE_RENDERED;
        this.renderUp = EnumSideRender.INSIDE_RENDERED;
        this.renderDown = EnumSideRender.INSIDE_RENDERED;
        this.renderSouth = EnumSideRender.INSIDE_RENDERED;
        this.renderNorth = EnumSideRender.INSIDE_RENDERED;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
        this.doesNeedQuadUpdate = true;
        this.isEmissive = false;
        this.block = block;
        this.meta = meta;
    }
    
    public RenderCubeObject(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final Block block) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = EnumSideRender.INSIDE_RENDERED;
        this.renderWest = EnumSideRender.INSIDE_RENDERED;
        this.renderUp = EnumSideRender.INSIDE_RENDERED;
        this.renderDown = EnumSideRender.INSIDE_RENDERED;
        this.renderSouth = EnumSideRender.INSIDE_RENDERED;
        this.renderNorth = EnumSideRender.INSIDE_RENDERED;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
        this.doesNeedQuadUpdate = true;
        this.isEmissive = false;
        this.block = block;
    }
    
    public RenderCubeObject(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final Block block, final int meta) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = EnumSideRender.INSIDE_RENDERED;
        this.renderWest = EnumSideRender.INSIDE_RENDERED;
        this.renderUp = EnumSideRender.INSIDE_RENDERED;
        this.renderDown = EnumSideRender.INSIDE_RENDERED;
        this.renderSouth = EnumSideRender.INSIDE_RENDERED;
        this.renderNorth = EnumSideRender.INSIDE_RENDERED;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
        this.doesNeedQuadUpdate = true;
        this.isEmissive = false;
        this.block = block;
        this.meta = meta;
    }
    
    @Override
    protected void applyExtraCubeData(final CubeObject cube) {
        if (cube instanceof RenderCubeObject) {
            this.block = ((RenderCubeObject)cube).block;
            this.meta = ((RenderCubeObject)cube).meta;
            this.color = ((RenderCubeObject)cube).color;
            this.renderEast = ((RenderCubeObject)cube).renderEast;
            this.renderWest = ((RenderCubeObject)cube).renderWest;
            this.renderUp = ((RenderCubeObject)cube).renderUp;
            this.renderDown = ((RenderCubeObject)cube).renderDown;
            this.renderSouth = ((RenderCubeObject)cube).renderSouth;
            this.renderNorth = ((RenderCubeObject)cube).renderNorth;
        }
    }
    
    public RenderCubeObject setColor(final Vec3i color) {
        this.setColor(ColorUtils.RGBToInt(color));
        return this;
    }
    
    public RenderCubeObject setColor(final int color) {
        this.color = color;
        return this;
    }
    
    public RenderCubeObject setKeepUV(final boolean keep) {
        this.keepVU = keep;
        return this;
    }
    
    public IBlockState getModelState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.block.getExtendedState(state, world, pos);
    }
    
    public IBlockState getBlockState() {
        if (this.meta != -1) {
            return BlockUtils.getState(this.block, this.meta);
        }
        return this.block.func_176223_P();
    }
    
    public IBlockState getBlockState(final Block block) {
        if (this.meta != -1) {
            return BlockUtils.getState(block, this.meta);
        }
        return block.func_176223_P();
    }
    
    public void setSideRender(final EnumFacing facing, final EnumSideRender renderer) {
        switch (facing) {
            case DOWN: {
                this.renderDown = renderer;
                break;
            }
            case EAST: {
                this.renderEast = renderer;
                break;
            }
            case NORTH: {
                this.renderNorth = renderer;
                break;
            }
            case SOUTH: {
                this.renderSouth = renderer;
                break;
            }
            case UP: {
                this.renderUp = renderer;
                break;
            }
            case WEST: {
                this.renderWest = renderer;
                break;
            }
        }
    }
    
    public EnumSideRender getSidedRendererType(final EnumFacing facing) {
        switch (facing) {
            case DOWN: {
                return this.renderDown;
            }
            case EAST: {
                return this.renderEast;
            }
            case NORTH: {
                return this.renderNorth;
            }
            case SOUTH: {
                return this.renderSouth;
            }
            case UP: {
                return this.renderUp;
            }
            case WEST: {
                return this.renderWest;
            }
            default: {
                return EnumSideRender.INSIDE_RENDERED;
            }
        }
    }
    
    public boolean shouldSideBeRendered(final EnumFacing facing) {
        switch (facing) {
            case DOWN: {
                return this.renderDown.shouldBeRendered;
            }
            case EAST: {
                return this.renderEast.shouldBeRendered;
            }
            case NORTH: {
                return this.renderNorth.shouldBeRendered;
            }
            case SOUTH: {
                return this.renderSouth.shouldBeRendered;
            }
            case UP: {
                return this.renderUp.shouldBeRendered;
            }
            case WEST: {
                return this.renderWest.shouldBeRendered;
            }
            default: {
                return true;
            }
        }
    }
    
    public boolean intersectsWithFace(final EnumFacing facing, final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final BlockPos offset) {
        switch (facing.func_176740_k()) {
            case X: {
                return maxY > this.minY - offset.func_177956_o() && minY < this.maxY - offset.func_177956_o() && maxZ > this.minZ - offset.func_177952_p() && minZ < this.maxZ - offset.func_177952_p();
            }
            case Y: {
                return maxX > this.minX - offset.func_177958_n() && minX < this.maxX - offset.func_177958_n() && maxZ > this.minZ - offset.func_177952_p() && minZ < this.maxZ - offset.func_177952_p();
            }
            case Z: {
                return maxX > this.minX - offset.func_177958_n() && minX < this.maxX - offset.func_177958_n() && maxY > this.minY - offset.func_177956_o() && minY < this.maxY - offset.func_177956_o();
            }
            default: {
                return false;
            }
        }
    }
    
    protected List<BakedQuad> getBakedQuad(final IBlockAccess world, final IBakedModel blockModel, final IBlockState state, final EnumFacing facing, final BlockPos pos, final BlockRenderLayer layer, final long rand) {
        return OptifineHelper.getRenderQuads(blockModel.func_188616_a(state, facing, rand), world, state, pos, facing, layer, rand);
    }
    
    public List<BakedQuad> getBakedQuad(final IBlockAccess world, @Nullable final BlockPos pos, final BlockPos offset, final IBlockState state, final IBakedModel blockModel, final EnumFacing facing, final BlockRenderLayer layer, final long rand, final boolean overrideTint, final int defaultColor) {
        final List<BakedQuad> blockQuads = this.getBakedQuad(world, blockModel, state, facing, pos, layer, rand);
        if (blockQuads.isEmpty()) {
            return Collections.emptyList();
        }
        final int color = (this.color != -1) ? this.color : defaultColor;
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        for (int i = 0; i < blockQuads.size(); ++i) {
            final BakedQuad oldQuad = blockQuads.get(i);
            if (!this.isEmissive && OptifineHelper.isEmissive(oldQuad.func_187508_a())) {
                this.isEmissive = true;
            }
            int index = 0;
            int uvIndex = index + oldQuad.getFormat().func_177344_b(0) / 4;
            final float tempMinX = Float.intBitsToFloat(oldQuad.func_178209_a()[index]);
            final float tempMinY = Float.intBitsToFloat(oldQuad.func_178209_a()[index + 1]);
            final float tempMinZ = Float.intBitsToFloat(oldQuad.func_178209_a()[index + 2]);
            final float tempU = Float.intBitsToFloat(oldQuad.func_178209_a()[uvIndex]);
            final float tempV = Float.intBitsToFloat(oldQuad.func_178209_a()[uvIndex + 1]);
            boolean uvInverted = false;
            index = 1 * oldQuad.getFormat().func_181719_f();
            uvIndex = index + oldQuad.getFormat().func_177344_b(0) / 4;
            if (tempMinX != Float.intBitsToFloat(oldQuad.func_178209_a()[index])) {
                if (tempU != Float.intBitsToFloat(oldQuad.func_178209_a()[uvIndex])) {
                    uvInverted = (EnumFacing.Axis.X != RotationUtils.getUAxisFromFacing(facing));
                }
                else {
                    uvInverted = (EnumFacing.Axis.X != RotationUtils.getVAxisFromFacing(facing));
                }
            }
            else if (tempMinY != Float.intBitsToFloat(oldQuad.func_178209_a()[index + 1])) {
                if (tempU != Float.intBitsToFloat(oldQuad.func_178209_a()[uvIndex])) {
                    uvInverted = (EnumFacing.Axis.Y != RotationUtils.getUAxisFromFacing(facing));
                }
                else {
                    uvInverted = (EnumFacing.Axis.Y != RotationUtils.getVAxisFromFacing(facing));
                }
            }
            else if (tempU != Float.intBitsToFloat(oldQuad.func_178209_a()[uvIndex])) {
                uvInverted = (EnumFacing.Axis.Z != RotationUtils.getUAxisFromFacing(facing));
            }
            else {
                uvInverted = (EnumFacing.Axis.Z != RotationUtils.getVAxisFromFacing(facing));
            }
            index = 2 * oldQuad.getFormat().func_181719_f();
            final float tempMaxX = Float.intBitsToFloat(oldQuad.func_178209_a()[index]);
            final float tempMaxY = Float.intBitsToFloat(oldQuad.func_178209_a()[index + 1]);
            final float tempMaxZ = Float.intBitsToFloat(oldQuad.func_178209_a()[index + 2]);
            final float minX = Math.min(tempMinX, tempMaxX);
            final float minY = Math.min(tempMinY, tempMaxY);
            final float minZ = Math.min(tempMinZ, tempMaxZ);
            final float maxX = Math.max(tempMinX, tempMaxX);
            final float maxY = Math.max(tempMinY, tempMaxY);
            final float maxZ = Math.max(tempMinZ, tempMaxZ);
            if (this.intersectsWithFace(facing, minX, minY, minZ, maxX, maxY, maxZ, offset)) {
                final float sizeX = maxX - minX;
                final float sizeY = maxY - minY;
                final float sizeZ = maxZ - minZ;
                final BakedQuad quad = new CreativeBakedQuad((BakedQuad)blockQuads.get(i), this, color, overrideTint && (defaultColor == -1 || blockQuads.get(i).func_178212_b()) && color != -1, facing);
                uvIndex = quad.getFormat().func_177344_b(0) / 4;
                final float u1 = Float.intBitsToFloat(quad.func_178209_a()[uvIndex]);
                final float v1 = Float.intBitsToFloat(quad.func_178209_a()[uvIndex + 1]);
                uvIndex = 2 * quad.getFormat().func_181719_f() + quad.getFormat().func_177344_b(0) / 4;
                final float u2 = Float.intBitsToFloat(quad.func_178209_a()[uvIndex]);
                final float v2 = Float.intBitsToFloat(quad.func_178209_a()[uvIndex + 1]);
                float sizeU;
                float sizeV;
                if (uvInverted) {
                    sizeU = ((RotationUtils.getVFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getVFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (u2 - u1) : (u1 - u2));
                    sizeV = ((RotationUtils.getUFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getUFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (v2 - v1) : (v1 - v2));
                }
                else {
                    sizeU = ((RotationUtils.getUFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getUFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (u2 - u1) : (u1 - u2));
                    sizeV = ((RotationUtils.getVFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getVFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (v2 - v1) : (v1 - v2));
                }
                final EnumFaceDirection direction = EnumFaceDirection.func_179027_a(facing);
                for (int k = 0; k < 4; ++k) {
                    final EnumFaceDirection.VertexInformation vertex = direction.func_179025_a(k);
                    index = k * quad.getFormat().func_181719_f();
                    final float x = (facing.func_176740_k() == EnumFacing.Axis.X || this.allowOverlap) ? (this.getVertexInformationPosition(vertex.field_179184_a) - offset.func_177958_n()) : MathHelper.func_76131_a(this.getVertexInformationPosition(vertex.field_179184_a) - offset.func_177958_n(), minX, maxX);
                    final float y = (facing.func_176740_k() == EnumFacing.Axis.Y || this.allowOverlap) ? (this.getVertexInformationPosition(vertex.field_179182_b) - offset.func_177956_o()) : MathHelper.func_76131_a(this.getVertexInformationPosition(vertex.field_179182_b) - offset.func_177956_o(), minY, maxY);
                    final float z = (facing.func_176740_k() == EnumFacing.Axis.Z || this.allowOverlap) ? (this.getVertexInformationPosition(vertex.field_179183_c) - offset.func_177952_p()) : MathHelper.func_76131_a(this.getVertexInformationPosition(vertex.field_179183_c) - offset.func_177952_p(), minZ, maxZ);
                    final float oldX = Float.intBitsToFloat(quad.func_178209_a()[index]);
                    final float oldY = Float.intBitsToFloat(quad.func_178209_a()[index + 1]);
                    final float oldZ = Float.intBitsToFloat(quad.func_178209_a()[index + 2]);
                    quad.func_178209_a()[index] = Float.floatToIntBits(x + offset.func_177958_n());
                    quad.func_178209_a()[index + 1] = Float.floatToIntBits(y + offset.func_177956_o());
                    quad.func_178209_a()[index + 2] = Float.floatToIntBits(z + offset.func_177952_p());
                    if (!this.keepVU) {
                        uvIndex = index + quad.getFormat().func_177344_b(0) / 4;
                        float uOffset;
                        float vOffset;
                        if (uvInverted) {
                            uOffset = (RotationUtils.getVFromFacing(facing, oldX, oldY, oldZ) - RotationUtils.getVFromFacing(facing, x, y, z)) / RotationUtils.getVFromFacing(facing, sizeX, sizeY, sizeZ) * sizeU;
                            vOffset = (RotationUtils.getUFromFacing(facing, oldX, oldY, oldZ) - RotationUtils.getUFromFacing(facing, x, y, z)) / RotationUtils.getUFromFacing(facing, sizeX, sizeY, sizeZ) * sizeV;
                        }
                        else {
                            uOffset = (RotationUtils.getUFromFacing(facing, oldX, oldY, oldZ) - RotationUtils.getUFromFacing(facing, x, y, z)) / RotationUtils.getUFromFacing(facing, sizeX, sizeY, sizeZ) * sizeU;
                            vOffset = (RotationUtils.getVFromFacing(facing, oldX, oldY, oldZ) - RotationUtils.getVFromFacing(facing, x, y, z)) / RotationUtils.getVFromFacing(facing, sizeX, sizeY, sizeZ) * sizeV;
                        }
                        quad.func_178209_a()[uvIndex] = Float.floatToRawIntBits(Float.intBitsToFloat(quad.func_178209_a()[uvIndex]) - uOffset);
                        quad.func_178209_a()[uvIndex + 1] = Float.floatToRawIntBits(Float.intBitsToFloat(quad.func_178209_a()[uvIndex + 1]) - vOffset);
                    }
                }
                quads.add(quad);
            }
        }
        return quads;
    }
    
    public void deleteQuadCache() {
        this.doesNeedQuadUpdate = true;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
    }
    
    public enum EnumSideRender
    {
        INSIDE_RENDERED(true, false), 
        INSIDE_NOT_RENDERED(false, false), 
        OUTSIDE_RENDERED(true, true), 
        OUTSIDE_NOT_RENDERD(false, true);
        
        public final boolean shouldBeRendered;
        public final boolean outside;
        
        private EnumSideRender(final boolean shouldBeRendered, final boolean outside) {
            this.shouldBeRendered = shouldBeRendered;
            this.outside = outside;
        }
    }
}
