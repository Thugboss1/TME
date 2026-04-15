// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Arrays;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.stream.Collector;
import blusunrize.immersiveengineering.common.util.Utils;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import java.util.function.Consumer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityStructuralArm extends TileEntityIEBase implements IOBJModelCallback<IBlockState>, IEBlockInterfaces.INeighbourChangeTile, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IAdvancedCollisionBounds, IEBlockInterfaces.IAdvancedSelectionBounds
{
    private int totalLength;
    private int slopePosition;
    private EnumFacing facing;
    private boolean onCeiling;
    private List<AxisAlignedBB> bounds;
    private static final Matrix4 SHRINK;
    
    public TileEntityStructuralArm() {
        this.totalLength = 1;
        this.slopePosition = 0;
        this.facing = EnumFacing.NORTH;
        this.onCeiling = false;
        this.bounds = null;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        final int oldLength = this.totalLength;
        final int oldPos = this.slopePosition;
        this.totalLength = nbt.func_74762_e("totalLength");
        this.slopePosition = nbt.func_74762_e("slopePosition");
        this.onCeiling = nbt.func_74767_n("onCeiling");
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K && (oldLength != this.totalLength || this.slopePosition != oldPos)) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            this.bounds = null;
        }
        this.facing = EnumFacing.field_82609_l[nbt.func_74762_e("facing")];
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("totalLength", this.totalLength);
        nbt.func_74768_a("slopePosition", this.slopePosition);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("onCeiling", this.onCeiling);
    }
    
    @Override
    public void onNeighborBlockChange(final BlockPos otherPos) {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        boolean positive;
        if (otherPos.equals((Object)this.field_174879_c.func_177967_a(this.facing, 1))) {
            positive = true;
        }
        else {
            if (!otherPos.equals((Object)this.field_174879_c.func_177967_a(this.facing, -1))) {
                return;
            }
            positive = false;
        }
        TileEntityStructuralArm slope = null;
        final TileEntity atOther = this.field_145850_b.func_175625_s(otherPos);
        if (atOther instanceof TileEntityStructuralArm) {
            final TileEntityStructuralArm tmp = (TileEntityStructuralArm)atOther;
            final IBlockState stateHere = this.field_145850_b.func_180495_p(this.field_174879_c);
            final IBlockState stateThere = this.field_145850_b.func_180495_p(otherPos);
            final BlockTypes_MetalDecoration2 typeHere = (BlockTypes_MetalDecoration2)stateHere.func_177229_b((IProperty)IEContent.blockMetalDecoration2.property);
            final BlockTypes_MetalDecoration2 typeOther = (BlockTypes_MetalDecoration2)stateThere.func_177229_b((IProperty)IEContent.blockMetalDecoration2.property);
            if (tmp.facing == this.facing && typeHere == typeOther) {
                slope = (TileEntityStructuralArm)atOther;
            }
        }
        final boolean atEnd = this.isAtEnd(positive);
        if (atEnd == (slope == null)) {
            return;
        }
        if (slope == null) {
            final int toEnd = this.blocksToEnd(positive);
            this.forEachSlopeBlockBeyond(positive, false, true, other -> {
                other.totalLength = toEnd - 1;
                if (positive) {
                    other.slopePosition -= this.slopePosition + 2;
                }
                other.bounds = null;
                this.updateNoNeighbours(other.field_174879_c);
                return;
            });
            this.forEachSlopeBlockBeyond(!positive, true, true, other -> {
                other.totalLength = this.totalLength - toEnd;
                if (!positive) {
                    other.slopePosition -= this.slopePosition;
                }
                other.bounds = null;
                this.updateNoNeighbours(other.field_174879_c);
                return;
            });
        }
        else {
            final int oldLength = this.totalLength;
            if (!positive) {
                this.slopePosition += slope.totalLength;
            }
            this.totalLength += slope.totalLength;
            this.forEachSlopeBlockBeyond(positive, false, false, other -> {
                other.totalLength = this.totalLength;
                if (positive) {
                    other.slopePosition += oldLength;
                }
                other.bounds = null;
                this.updateNoNeighbours(other.field_174879_c);
                return;
            });
            this.forEachSlopeBlockBeyond(!positive, false, false, other -> {
                other.totalLength = this.totalLength;
                if (!positive) {
                    other.slopePosition += this.totalLength - oldLength;
                }
                other.bounds = null;
                this.updateNoNeighbours(other.field_174879_c);
                return;
            });
            this.bounds = null;
        }
        this.updateNoNeighbours(this.field_174879_c);
    }
    
    private boolean isAtEnd(final boolean positive) {
        if (positive) {
            return this.slopePosition == this.totalLength - 1;
        }
        return this.slopePosition == 0;
    }
    
    private int blocksToEnd(final boolean positive) {
        if (positive) {
            return this.totalLength - this.slopePosition - 1;
        }
        return this.slopePosition;
    }
    
    private void forEachSlopeBlockBeyond(final boolean positive, final boolean includeThis, final boolean removing, final Consumer<TileEntityStructuralArm> out) {
        if (positive) {
            for (int i = 1; i < this.totalLength - this.slopePosition; ++i) {
                this.acceptIfValid(i, removing, out);
            }
        }
        else {
            for (int i = -1; i >= -this.slopePosition; --i) {
                this.acceptIfValid(i, removing, out);
            }
        }
        if (includeThis) {
            out.accept(this);
        }
    }
    
    private void acceptIfValid(final int offsetToHere, final boolean removing, final Consumer<TileEntityStructuralArm> out) {
        final BlockPos posI = this.field_174879_c.func_177967_a(this.facing, offsetToHere);
        final TileEntity teAtI = this.field_145850_b.func_175625_s(posI);
        if (teAtI instanceof TileEntityStructuralArm) {
            final TileEntityStructuralArm slope = (TileEntityStructuralArm)teAtI;
            final int offsetAtPos = this.slopePosition + offsetToHere;
            final IBlockState stateHere = this.field_145850_b.func_180495_p(this.field_174879_c);
            final IBlockState otherState = this.field_145850_b.func_180495_p(posI);
            final BlockTypes_MetalDecoration2 typeHere = (BlockTypes_MetalDecoration2)stateHere.func_177229_b((IProperty)IEContent.blockMetalDecoration2.property);
            final BlockTypes_MetalDecoration2 typeOther = (BlockTypes_MetalDecoration2)otherState.func_177229_b((IProperty)IEContent.blockMetalDecoration2.property);
            if ((!removing || (slope.totalLength == this.totalLength && slope.slopePosition == offsetAtPos && slope.onCeiling == this.onCeiling)) && typeHere == typeOther && slope.facing == this.facing) {
                out.accept(slope);
            }
        }
    }
    
    private void updateNoNeighbours(final BlockPos pos) {
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        this.field_145850_b.func_184138_a(pos, state, state, 3);
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
        this.totalLength = 1;
        this.slopePosition = 0;
        this.bounds = null;
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), true);
        }
    }
    
    @Override
    public EnumFacing getFacingForPlacement(final EntityLivingBase placer, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.onCeiling = (side == EnumFacing.DOWN || (side != EnumFacing.UP && hitY > 0.5));
        return super.getFacingForPlacement(placer, pos, side, hitX, hitY, hitZ);
    }
    
    @Override
    public int getFacingLimitation() {
        return 2;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return side.func_176740_k() == EnumFacing.Axis.Y;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return axis.func_176740_k() == EnumFacing.Axis.Y;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        return this.getBounds();
    }
    
    @Override
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return this.getBounds();
    }
    
    private List<AxisAlignedBB> getBounds() {
        if (this.bounds == null) {
            final double lowerH = (this.slopePosition + 0.5) / this.totalLength;
            final double upperH = (this.slopePosition + 1.0) / this.totalLength;
            List<AxisAlignedBB> basic;
            if (!this.onCeiling) {
                basic = (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, lowerH, 1.0), (Object)new AxisAlignedBB(0.0, lowerH, 0.0, 1.0, upperH, 0.5));
            }
            else {
                basic = (List<AxisAlignedBB>)ImmutableList.of((Object)new AxisAlignedBB(0.0, 1.0 - lowerH, 0.0, 1.0, 1.0, 1.0), (Object)new AxisAlignedBB(0.0, 1.0 - upperH, 0.0, 1.0, 1.0 - lowerH, 0.5));
            }
            this.bounds = basic.stream().map(aabb -> Utils.transformAABB(aabb, this.facing).func_186670_a(this.field_174879_c)).collect((Collector<? super Object, Object, List<AxisAlignedBB>>)ImmutableList.toImmutableList());
        }
        return this.bounds;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public List<BakedQuad> modifyQuads(final IBlockState object, List<BakedQuad> quads) {
        final float lowerHeight = this.slopePosition / (float)this.totalLength;
        final float upperHeight = (this.slopePosition + 1.0f) / this.totalLength;
        final double lowerV = 16.0f * lowerHeight;
        final double upperV = 16.0f * upperHeight;
        final TextureAtlasSprite tas = quads.get(0).func_187508_a();
        final VertexFormat format = quads.get(0).getFormat();
        quads = new ArrayList<BakedQuad>();
        final Matrix4 mat = new Matrix4(this.facing);
        final float y03 = this.onCeiling ? 1.0f : upperHeight;
        final float y4 = this.onCeiling ? 1.0f : lowerHeight;
        final float y5 = this.onCeiling ? (1.0f - upperHeight) : 0.0f;
        final float y6 = this.onCeiling ? (1.0f - lowerHeight) : 0.0f;
        final Vector3f[] vertices = { new Vector3f(0.0f, y03, 0.0f), new Vector3f(0.0f, y4, 1.0f), new Vector3f(1.0f, y4, 1.0f), new Vector3f(1.0f, y03, 0.0f), new Vector3f(0.0f, y5, 0.0f), new Vector3f(0.0f, y6, 1.0f), new Vector3f(1.0f, y6, 1.0f), new Vector3f(1.0f, y5, 0.0f) };
        for (int i = 0; i < vertices.length; ++i) {
            vertices[i] = mat.apply(vertices[i]);
        }
        this.addCulledQuad(quads, format, Arrays.copyOf(vertices, 4), EnumFacing.UP, tas, new double[] { 0.0, 0.0, 16.0, 16.0 }, new float[] { 1.0f, 1.0f, 1.0f, 1.0f });
        this.addCulledQuad(quads, format, this.getArrayByIndices(vertices, 7, 6, 5, 4), EnumFacing.DOWN, tas, new double[] { 0.0, 0.0, 16.0, 16.0 }, new float[] { 1.0f, 1.0f, 1.0f, 1.0f });
        this.addSides(quads, vertices, tas, lowerV, upperV, false);
        this.addSides(quads, vertices, tas, lowerV, upperV, true);
        if (this.isAtEnd(true)) {
            this.addCulledQuad(quads, format, this.getArrayByIndices(vertices, 0, 3, 7, 4), EnumFacing.NORTH, tas, new double[] { 0.0, 0.0, 16.0, 16.0 }, new float[] { 1.0f, 1.0f, 1.0f, 1.0f });
        }
        return quads;
    }
    
    private void addCulledQuad(final List<BakedQuad> quads, final VertexFormat format, final Vector3f[] vertices, EnumFacing side, final TextureAtlasSprite tas, final double[] uvs, final float[] alpha) {
        side = Utils.rotateFacingTowardsDir(side, this.facing);
        quads.add(ClientUtils.createBakedQuad(format, vertices, side, tas, uvs, alpha, false));
        for (int i = 0; i < vertices.length; ++i) {
            vertices[i] = TileEntityStructuralArm.SHRINK.apply(vertices[i]);
        }
        quads.add(ClientUtils.createBakedQuad(format, vertices, side.func_176734_d(), tas, uvs, alpha, true));
    }
    
    private void addSides(final List<BakedQuad> quads, final Vector3f[] vertices, final TextureAtlasSprite tas, final double lowerV, final double upperV, final boolean invert) {
        if (invert) {
            for (int i = 0; i < vertices.length; ++i) {
                vertices[i] = TileEntityStructuralArm.SHRINK.apply(vertices[i]);
            }
        }
        quads.add(this.createSide(DefaultVertexFormats.field_176599_b, this.getArrayByIndices(vertices, 5, 1, 0, 4), EnumFacing.WEST, tas, lowerV, upperV, invert));
        quads.add(this.createSide(DefaultVertexFormats.field_176599_b, this.getArrayByIndices(vertices, 7, 3, 2, 6), EnumFacing.EAST, tas, upperV, lowerV, invert));
    }
    
    @SideOnly(Side.CLIENT)
    private BakedQuad createSide(final VertexFormat format, final Vector3f[] vertices, EnumFacing facing, final TextureAtlasSprite sprite, double leftV, double rightV, final boolean invert) {
        facing = Utils.rotateFacingTowardsDir(facing, this.facing);
        if (invert) {
            final double tmp = leftV;
            leftV = rightV;
            rightV = tmp;
        }
        if (invert) {
            facing = facing.func_176734_d();
        }
        final float[] colour = { 1.0f, 1.0f, 1.0f, 1.0f };
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(format);
        builder.setQuadOrientation(facing);
        builder.setTexture(sprite);
        final OBJModel.Normal faceNormal = new OBJModel.Normal((float)facing.func_176730_m().func_177958_n(), (float)facing.func_176730_m().func_177956_o(), (float)facing.func_176730_m().func_177952_p());
        int vertexId = invert ? 3 : 0;
        double v = this.onCeiling ? (16.0 - leftV) : 0.0;
        ClientUtils.putVertexData(format, builder, vertices[vertexId], faceNormal, (vertexId > 1) ? 16.0 : 0.0, v, sprite, colour, 1.0f);
        vertexId = (invert ? 2 : 1);
        v = (this.onCeiling ? 16.0 : leftV);
        ClientUtils.putVertexData(format, builder, vertices[vertexId], faceNormal, (vertexId > 1) ? 16.0 : 0.0, v, sprite, colour, 1.0f);
        vertexId = (invert ? 1 : 2);
        v = (this.onCeiling ? 16.0 : rightV);
        ClientUtils.putVertexData(format, builder, vertices[vertexId], faceNormal, (vertexId > 1) ? 16.0 : 0.0, v, sprite, colour, 1.0f);
        vertexId = (invert ? 0 : 3);
        v = (this.onCeiling ? (16.0 - rightV) : 0.0);
        ClientUtils.putVertexData(format, builder, vertices[vertexId], faceNormal, (vertexId > 1) ? 16.0 : 0.0, v, sprite, colour, 1.0f);
        return (BakedQuad)builder.build();
    }
    
    private Vector3f[] getArrayByIndices(final Vector3f[] in, final int... indices) {
        final Vector3f[] ret = new Vector3f[indices.length];
        for (int i = 0; i < indices.length; ++i) {
            ret[i] = in[indices[i]];
        }
        return ret;
    }
    
    @Override
    public String getCacheKey(final IBlockState object) {
        return this.totalLength + "," + this.slopePosition + "," + this.facing.name() + "," + (this.onCeiling ? "1" : "0");
    }
    
    public float[] getBlockBounds() {
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, (this.slopePosition + 0.5f) / this.totalLength, 1.0f };
    }
    
    static {
        (SHRINK = new Matrix4()).translate(0.5, 0.5, 0.5);
        TileEntityStructuralArm.SHRINK.scale(0.999, 0.999, 0.999);
        TileEntityStructuralArm.SHRINK.translate(-0.5, -0.5, -0.5);
    }
}
