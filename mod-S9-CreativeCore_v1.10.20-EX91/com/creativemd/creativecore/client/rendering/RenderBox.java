// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering;

import javax.vecmath.Vector3f;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.VertexFormat;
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
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import com.creativemd.creativecore.client.rendering.face.FaceRenderType;
import com.creativemd.creativecore.client.rendering.face.IFaceRenderType;
import net.minecraft.block.Block;
import com.creativemd.creativecore.common.utils.math.vec.VectorFan;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.utils.math.box.AlignedBox;

@SideOnly(Side.CLIENT)
public class RenderBox extends AlignedBox
{
    private static final VectorFan DOWN;
    private static final VectorFan UP;
    private static final VectorFan NORTH;
    private static final VectorFan SOUTH;
    private static final VectorFan WEST;
    private static final VectorFan EAST;
    public Block block;
    public int meta;
    public int color;
    public Object customData;
    public boolean keepVU;
    public boolean allowOverlap;
    private IFaceRenderType renderEast;
    private IFaceRenderType renderWest;
    private IFaceRenderType renderUp;
    private IFaceRenderType renderDown;
    private IFaceRenderType renderSouth;
    private IFaceRenderType renderNorth;
    private Object quadEast;
    private Object quadWest;
    private Object quadUp;
    private Object quadDown;
    private Object quadSouth;
    private Object quadNorth;
    public boolean doesNeedQuadUpdate;
    public boolean isEmissive;
    
    public RenderBox(final AlignedBox cube, final RenderBox box) {
        super(cube);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = FaceRenderType.INSIDE_RENDERED;
        this.renderWest = FaceRenderType.INSIDE_RENDERED;
        this.renderUp = FaceRenderType.INSIDE_RENDERED;
        this.renderDown = FaceRenderType.INSIDE_RENDERED;
        this.renderSouth = FaceRenderType.INSIDE_RENDERED;
        this.renderNorth = FaceRenderType.INSIDE_RENDERED;
        this.quadEast = null;
        this.quadWest = null;
        this.quadUp = null;
        this.quadDown = null;
        this.quadSouth = null;
        this.quadNorth = null;
        this.doesNeedQuadUpdate = true;
        this.isEmissive = false;
        this.block = box.block;
        this.meta = box.meta;
        this.color = box.color;
        this.renderEast = box.renderEast;
        this.renderWest = box.renderWest;
        this.renderUp = box.renderUp;
        this.renderDown = box.renderDown;
        this.renderSouth = box.renderSouth;
        this.renderNorth = box.renderNorth;
    }
    
    public RenderBox(final AlignedBox cube, final Block block, final int meta) {
        super(cube);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = FaceRenderType.INSIDE_RENDERED;
        this.renderWest = FaceRenderType.INSIDE_RENDERED;
        this.renderUp = FaceRenderType.INSIDE_RENDERED;
        this.renderDown = FaceRenderType.INSIDE_RENDERED;
        this.renderSouth = FaceRenderType.INSIDE_RENDERED;
        this.renderNorth = FaceRenderType.INSIDE_RENDERED;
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
    
    public RenderBox(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final Block block) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = FaceRenderType.INSIDE_RENDERED;
        this.renderWest = FaceRenderType.INSIDE_RENDERED;
        this.renderUp = FaceRenderType.INSIDE_RENDERED;
        this.renderDown = FaceRenderType.INSIDE_RENDERED;
        this.renderSouth = FaceRenderType.INSIDE_RENDERED;
        this.renderNorth = FaceRenderType.INSIDE_RENDERED;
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
    
    public RenderBox(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ, final Block block, final int meta) {
        super(minX, minY, minZ, maxX, maxY, maxZ);
        this.meta = 0;
        this.color = -1;
        this.customData = null;
        this.keepVU = false;
        this.allowOverlap = false;
        this.renderEast = FaceRenderType.INSIDE_RENDERED;
        this.renderWest = FaceRenderType.INSIDE_RENDERED;
        this.renderUp = FaceRenderType.INSIDE_RENDERED;
        this.renderDown = FaceRenderType.INSIDE_RENDERED;
        this.renderSouth = FaceRenderType.INSIDE_RENDERED;
        this.renderNorth = FaceRenderType.INSIDE_RENDERED;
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
    
    public RenderBox setColor(final int color) {
        this.color = color;
        return this;
    }
    
    public RenderBox setKeepUV(final boolean keep) {
        this.keepVU = keep;
        return this;
    }
    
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
    
    public int countQuads() {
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
    
    public void setType(final EnumFacing facing, final IFaceRenderType renderer) {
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
    
    public IFaceRenderType getType(final EnumFacing facing) {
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
                return FaceRenderType.INSIDE_RENDERED;
            }
        }
    }
    
    public boolean renderSide(final EnumFacing facing) {
        switch (facing) {
            case DOWN: {
                return this.renderDown.shouldRender();
            }
            case EAST: {
                return this.renderEast.shouldRender();
            }
            case NORTH: {
                return this.renderNorth.shouldRender();
            }
            case SOUTH: {
                return this.renderSouth.shouldRender();
            }
            case UP: {
                return this.renderUp.shouldRender();
            }
            case WEST: {
                return this.renderWest.shouldRender();
            }
            default: {
                return true;
            }
        }
    }
    
    public boolean intersectsWithFace(final EnumFacing facing, final RenderInformationHolder holder, final BlockPos offset) {
        switch (facing.func_176740_k()) {
            case X: {
                return holder.maxY > this.minY - offset.func_177956_o() && holder.minY < this.maxY - offset.func_177956_o() && holder.maxZ > this.minZ - offset.func_177952_p() && holder.minZ < this.maxZ - offset.func_177952_p();
            }
            case Y: {
                return holder.maxX > this.minX - offset.func_177958_n() && holder.minX < this.maxX - offset.func_177958_n() && holder.maxZ > this.minZ - offset.func_177952_p() && holder.minZ < this.maxZ - offset.func_177952_p();
            }
            case Z: {
                return holder.maxX > this.minX - offset.func_177958_n() && holder.minX < this.maxX - offset.func_177958_n() && holder.maxY > this.minY - offset.func_177956_o() && holder.minY < this.maxY - offset.func_177956_o();
            }
            default: {
                return false;
            }
        }
    }
    
    protected Object getRenderQuads(final EnumFacing facing) {
        if (this.getType(facing).hasCachedFans()) {
            return this.getType(facing).getCachedFans();
        }
        switch (facing) {
            case DOWN: {
                return RenderBox.DOWN;
            }
            case EAST: {
                return RenderBox.EAST;
            }
            case NORTH: {
                return RenderBox.NORTH;
            }
            case SOUTH: {
                return RenderBox.SOUTH;
            }
            case UP: {
                return RenderBox.UP;
            }
            case WEST: {
                return RenderBox.WEST;
            }
            default: {
                return null;
            }
        }
    }
    
    protected List<BakedQuad> getBakedQuad(final IBlockAccess world, final IBakedModel blockModel, final IBlockState state, final EnumFacing facing, final BlockPos pos, final BlockRenderLayer layer, final long rand) {
        return OptifineHelper.getRenderQuads(blockModel.func_188616_a(state, facing, rand), world, state, pos, facing, layer, rand);
    }
    
    protected float getOffsetX() {
        return this.minX;
    }
    
    protected float getOffsetY() {
        return this.minY;
    }
    
    protected float getOffsetZ() {
        return this.minZ;
    }
    
    protected float getOverallScale(final EnumFacing facing) {
        return this.getType(facing).getScale();
    }
    
    protected float getScaleX() {
        return this.maxX - this.minX;
    }
    
    protected float getScaleY() {
        return this.maxY - this.minY;
    }
    
    protected float getScaleZ() {
        return this.maxZ - this.minZ;
    }
    
    protected boolean scaleAndOffsetQuads(final EnumFacing facing) {
        return true;
    }
    
    protected boolean onlyScaleOnceNoOffset(final EnumFacing facing) {
        return this.getType(facing).hasCachedFans();
    }
    
    public List<BakedQuad> getBakedQuad(final IBlockAccess world, @Nullable final BlockPos pos, final BlockPos offset, final IBlockState state, final IBakedModel blockModel, final EnumFacing facing, final BlockRenderLayer layer, final long rand, final boolean overrideTint, final int defaultColor) {
        final List<BakedQuad> blockQuads = this.getBakedQuad(world, blockModel, state, facing, pos, layer, rand);
        if (blockQuads.isEmpty()) {
            return Collections.emptyList();
        }
        final RenderInformationHolder holder = new RenderInformationHolder(facing, (this.color != -1) ? this.color : defaultColor);
        holder.offset = offset;
        final List<BakedQuad> quads = new ArrayList<BakedQuad>();
        for (int i = 0; i < blockQuads.size(); ++i) {
            holder.setQuad(blockQuads.get(i), overrideTint, defaultColor);
            if (!this.isEmissive && OptifineHelper.isEmissive(holder.quad.func_187508_a())) {
                this.isEmissive = true;
            }
            final VertexFormat format = holder.quad.getFormat();
            final int[] data = holder.quad.func_178209_a();
            int index = 0;
            int uvIndex = index + format.func_177344_b(0) / 4;
            final float tempMinX = Float.intBitsToFloat(data[index]);
            final float tempMinY = Float.intBitsToFloat(data[index + 1]);
            final float tempMinZ = Float.intBitsToFloat(data[index + 2]);
            final float tempU = Float.intBitsToFloat(data[uvIndex]);
            final float tempV = Float.intBitsToFloat(data[uvIndex + 1]);
            holder.uvInverted = false;
            index = 1 * format.func_181719_f();
            uvIndex = index + format.func_177344_b(0) / 4;
            if (tempMinX != Float.intBitsToFloat(data[index])) {
                if (tempU != Float.intBitsToFloat(data[uvIndex])) {
                    holder.uvInverted = (EnumFacing.Axis.X != RotationUtils.getUAxisFromFacing(facing));
                }
                else {
                    holder.uvInverted = (EnumFacing.Axis.X != RotationUtils.getVAxisFromFacing(facing));
                }
            }
            else if (tempMinY != Float.intBitsToFloat(data[index + 1])) {
                if (tempU != Float.intBitsToFloat(data[uvIndex])) {
                    holder.uvInverted = (EnumFacing.Axis.Y != RotationUtils.getUAxisFromFacing(facing));
                }
                else {
                    holder.uvInverted = (EnumFacing.Axis.Y != RotationUtils.getVAxisFromFacing(facing));
                }
            }
            else if (tempU != Float.intBitsToFloat(data[uvIndex])) {
                holder.uvInverted = (EnumFacing.Axis.Z != RotationUtils.getUAxisFromFacing(facing));
            }
            else {
                holder.uvInverted = (EnumFacing.Axis.Z != RotationUtils.getVAxisFromFacing(facing));
            }
            index = 2 * format.func_181719_f();
            final float tempMaxX = Float.intBitsToFloat(data[index]);
            final float tempMaxY = Float.intBitsToFloat(data[index + 1]);
            final float tempMaxZ = Float.intBitsToFloat(data[index + 2]);
            holder.setBounds(tempMinX, tempMinY, tempMinZ, tempMaxX, tempMaxY, tempMaxZ);
            if (this.intersectsWithFace(facing, holder, offset)) {
                uvIndex = format.func_177344_b(0) / 4;
                final float u1 = Float.intBitsToFloat(data[uvIndex]);
                final float v1 = Float.intBitsToFloat(data[uvIndex + 1]);
                uvIndex = 2 * format.func_181719_f() + format.func_177344_b(0) / 4;
                final float u2 = Float.intBitsToFloat(data[uvIndex]);
                final float v2 = Float.intBitsToFloat(data[uvIndex + 1]);
                if (holder.uvInverted) {
                    holder.sizeU = ((RotationUtils.getVFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getVFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (u2 - u1) : (u1 - u2));
                    holder.sizeV = ((RotationUtils.getUFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getUFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (v2 - v1) : (v1 - v2));
                }
                else {
                    holder.sizeU = ((RotationUtils.getUFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getUFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (u2 - u1) : (u1 - u2));
                    holder.sizeV = ((RotationUtils.getVFromFacing(facing, tempMinX, tempMinY, tempMinZ) < RotationUtils.getVFromFacing(facing, tempMaxX, tempMaxY, tempMaxZ)) ? (v2 - v1) : (v1 - v2));
                }
                final Object renderQuads = this.getRenderQuads(holder.facing);
                if (renderQuads instanceof List) {
                    for (int j = 0; j < ((List)renderQuads).size(); ++j) {
                        ((List)renderQuads).get(j).generate(holder, quads);
                    }
                }
                else if (renderQuads instanceof VectorFan) {
                    ((VectorFan)renderQuads).generate(holder, quads);
                }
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
    
    protected void setupPreviewRendering(final double x, final double y, final double z) {
        GlStateManager.func_179137_b(x + this.minX, y + this.minY, z + this.minZ);
        GlStateManager.func_179152_a(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
    }
    
    public void renderPreview(final double x, final double y, final double z, final int alpha) {
        final int red = ColorUtils.getRed(this.color);
        final int green = ColorUtils.getGreen(this.color);
        final int blue = ColorUtils.getBlue(this.color);
        GlStateManager.func_179094_E();
        this.setupPreviewRendering(x, y, z);
        for (int i = 0; i < EnumFacing.field_82609_l.length; ++i) {
            final Object renderQuads = this.getRenderQuads(EnumFacing.field_82609_l[i]);
            if (renderQuads instanceof List) {
                for (int j = 0; j < ((List)renderQuads).size(); ++j) {
                    ((List)renderQuads).get(j).renderPreview(red, green, blue, alpha);
                }
            }
            else if (renderQuads instanceof VectorFan) {
                ((VectorFan)renderQuads).renderPreview(red, green, blue, alpha);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public void renderLines(final double x, final double y, final double z, final int alpha) {
        int red = ColorUtils.getRed(this.color);
        int green = ColorUtils.getGreen(this.color);
        int blue = ColorUtils.getBlue(this.color);
        if (red == 1 && green == 1 && blue == 1) {
            green = (red = (blue = 0));
        }
        GlStateManager.func_179094_E();
        if (this.scaleAndOffsetQuads(null)) {
            GlStateManager.func_179137_b(x + this.minX, y + this.minY, z + this.minZ);
            GlStateManager.func_179152_a(this.maxX - this.minX, this.maxY - this.minY, this.maxZ - this.minZ);
        }
        else {
            GlStateManager.func_179137_b(x, y, z);
        }
        for (int i = 0; i < EnumFacing.field_82609_l.length; ++i) {
            final Object renderQuads = this.getRenderQuads(EnumFacing.field_82609_l[i]);
            if (renderQuads instanceof List) {
                for (int j = 0; j < ((List)renderQuads).size(); ++j) {
                    ((List)renderQuads).get(j).renderLines(red, green, blue, alpha);
                }
            }
            else if (renderQuads instanceof VectorFan) {
                ((VectorFan)renderQuads).renderLines(red, green, blue, alpha);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public boolean isTranslucent() {
        return ColorUtils.isTransparent(this.color) || !this.getBlockState().func_185904_a().func_76228_b() || !this.getBlockState().func_185904_a().func_76220_a() || !this.getBlockState().func_185914_p();
    }
    
    static {
        DOWN = new VectorFan(new Vector3f[] { new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(1.0f, 0.0f, 1.0f) });
        UP = new VectorFan(new Vector3f[] { new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 1.0f, 1.0f), new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(1.0f, 1.0f, 0.0f) });
        NORTH = new VectorFan(new Vector3f[] { new Vector3f(1.0f, 1.0f, 0.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 1.0f, 0.0f) });
        SOUTH = new VectorFan(new Vector3f[] { new Vector3f(0.0f, 1.0f, 1.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 1.0f, 1.0f) });
        WEST = new VectorFan(new Vector3f[] { new Vector3f(0.0f, 1.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 1.0f), new Vector3f(0.0f, 1.0f, 1.0f) });
        EAST = new VectorFan(new Vector3f[] { new Vector3f(1.0f, 1.0f, 1.0f), new Vector3f(1.0f, 0.0f, 1.0f), new Vector3f(1.0f, 0.0f, 0.0f), new Vector3f(1.0f, 1.0f, 0.0f) });
    }
    
    public enum SideRenderType
    {
        INSIDE_RENDERED(true, false), 
        INSIDE_NOT_RENDERED(false, false), 
        OUTSIDE_RENDERED(true, true), 
        OUTSIDE_NOT_RENDERD(false, true);
        
        public final boolean shouldBeRendered;
        public final boolean outside;
        
        private SideRenderType(final boolean shouldBeRendered, final boolean outside) {
            this.shouldBeRendered = shouldBeRendered;
            this.outside = outside;
        }
    }
    
    public class RenderInformationHolder
    {
        public final EnumFacing facing;
        public final int color;
        public BlockPos offset;
        public boolean shouldOverrideColor;
        public BakedQuad quad;
        public final boolean scaleAndOffset;
        public final float offsetX;
        public final float offsetY;
        public final float offsetZ;
        public final float scaleX;
        public final float scaleY;
        public final float scaleZ;
        public float minX;
        public float minY;
        public float minZ;
        public float maxX;
        public float maxY;
        public float maxZ;
        public float sizeX;
        public float sizeY;
        public float sizeZ;
        public boolean uvInverted;
        public float sizeU;
        public float sizeV;
        
        public RenderInformationHolder(final EnumFacing facing, final int color) {
            this.color = color;
            this.facing = facing;
            final RenderBox box = this.getBox();
            this.scaleAndOffset = box.scaleAndOffsetQuads(facing);
            if (this.scaleAndOffset) {
                if (box.onlyScaleOnceNoOffset(facing)) {
                    final float offsetX = 0.0f;
                    this.offsetZ = offsetX;
                    this.offsetY = offsetX;
                    this.offsetX = offsetX;
                    final float overallScale = box.getOverallScale(facing);
                    this.scaleZ = overallScale;
                    this.scaleY = overallScale;
                    this.scaleX = overallScale;
                }
                else {
                    this.offsetX = box.getOffsetX();
                    this.offsetY = box.getOffsetY();
                    this.offsetZ = box.getOffsetZ();
                    this.scaleX = box.getScaleX();
                    this.scaleY = box.getScaleY();
                    this.scaleZ = box.getScaleZ();
                }
            }
            else {
                final float offsetX2 = 0.0f;
                this.offsetZ = offsetX2;
                this.offsetY = offsetX2;
                this.offsetX = offsetX2;
                final float scaleX = 0.0f;
                this.scaleZ = scaleX;
                this.scaleY = scaleX;
                this.scaleX = scaleX;
            }
        }
        
        public void setQuad(final BakedQuad quad, final boolean overrideTint, final int defaultColor) {
            this.quad = quad;
            this.shouldOverrideColor = (overrideTint && (defaultColor == -1 || quad.func_178212_b()) && this.color != -1);
        }
        
        public void setBounds(final float minX, final float minY, final float minZ, final float maxX, final float maxY, final float maxZ) {
            this.minX = Math.min(minX, maxX);
            this.minY = Math.min(minY, maxY);
            this.minZ = Math.min(minZ, maxZ);
            this.maxX = Math.max(minX, maxX);
            this.maxY = Math.max(minY, maxY);
            this.maxZ = Math.max(minZ, maxZ);
            this.sizeX = this.maxX - this.minX;
            this.sizeY = this.maxY - this.minY;
            this.sizeZ = this.maxZ - this.minZ;
        }
        
        public RenderBox getBox() {
            return RenderBox.this;
        }
    }
}
