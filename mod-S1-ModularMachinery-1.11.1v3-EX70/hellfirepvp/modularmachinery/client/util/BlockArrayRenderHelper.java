// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.Tuple;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.util.BlockCompatHelper;
import hellfirepvp.modularmachinery.client.ClientScheduler;
import com.google.common.collect.Lists;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.math.Vec3i;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import java.util.Optional;
import net.minecraft.util.math.Vec3d;
import hellfirepvp.modularmachinery.common.util.BlockArray;

public class BlockArrayRenderHelper
{
    private BlockArray blocks;
    private WorldBlockArrayRenderAccess renderAccess;
    private double rotX;
    private double rotY;
    private double rotZ;
    private double sliceTrX;
    private double sliceTrY;
    private double sliceTrZ;
    long sampleSnap;
    
    BlockArrayRenderHelper(final BlockArray blocks) {
        this.sampleSnap = -1L;
        this.blocks = blocks;
        this.renderAccess = new WorldBlockArrayRenderAccess(this, blocks);
        this.resetRotation();
    }
    
    WorldBlockArrayRenderAccess getRenderAccess() {
        return this.renderAccess;
    }
    
    void resetRotation() {
        this.rotX = -30.0;
        this.rotY = 45.0;
        this.rotZ = 0.0;
        this.sliceTrX = 0.0;
        this.sliceTrY = 0.0;
        this.sliceTrZ = 0.0;
    }
    
    void resetRotation2D() {
        this.rotX = -90.0;
        this.rotY = 0.0;
        this.rotZ = 0.0;
        this.sliceTrX = 0.0;
        this.sliceTrY = 0.0;
        this.sliceTrZ = 0.0;
    }
    
    BlockArray getBlocks() {
        return this.blocks;
    }
    
    public void translate(final double x, final double y, final double z) {
        this.sliceTrX += x;
        this.sliceTrY += y;
        this.sliceTrZ += z;
    }
    
    public void rotate(final double x, final double y, final double z) {
        this.rotX += x;
        this.rotY += y;
        this.rotZ += z;
    }
    
    public Vec3d getCurrentTranslation() {
        return new Vec3d(this.sliceTrX, this.sliceTrY, this.sliceTrZ);
    }
    
    public void render3DGUI(final double x, final double y, final float scaleMultiplier, final float pTicks) {
        this.render3DGUI(x, y, scaleMultiplier, pTicks, Optional.empty());
    }
    
    public void render3DGUI(final double x, final double y, final float scaleMultiplier, final float pTicks, final Optional<Integer> slice) {
        final GuiScreen scr = Minecraft.func_71410_x().field_71462_r;
        if (scr == null) {
            return;
        }
        GL11.glPushAttrib(1048575);
        GL11.glPushMatrix();
        final Vec3i max = this.blocks.getMax();
        final Vec3i min = this.blocks.getMin();
        final Vec3i move = new Vec3i(max.func_177958_n() - min.func_177958_n(), max.func_177956_o() - min.func_177956_o(), max.func_177952_p() - min.func_177952_p());
        final Minecraft mc = Minecraft.func_71410_x();
        final double sc = new ScaledResolution(mc).func_78325_e();
        GL11.glTranslated(x + 16.0 / sc, y + 16.0 / sc, 512.0);
        final double mul = scaleMultiplier * 7.0f;
        double size = 2.0;
        final double minSize = 0.5;
        if (!slice.isPresent()) {
            double maxLength = 0.0;
            double pointDst = max.func_177958_n() - min.func_177958_n();
            if (pointDst > maxLength) {
                maxLength = pointDst;
            }
            pointDst = max.func_177956_o() - min.func_177956_o();
            if (pointDst > maxLength) {
                maxLength = pointDst;
            }
            pointDst = max.func_177952_p() - min.func_177952_p();
            if (pointDst > maxLength) {
                maxLength = pointDst;
            }
            maxLength -= 5.0;
            if (maxLength > 0.0) {
                size = (size - minSize) * (1.0 - maxLength / 20.0);
            }
        }
        final double dr = -5.75 * size;
        GL11.glTranslated(dr, dr, dr);
        GL11.glRotated(this.rotX, 1.0, 0.0, 0.0);
        GL11.glRotated(this.rotY, 0.0, 1.0, 0.0);
        GL11.glRotated(this.rotZ, 0.0, 0.0, 1.0);
        GL11.glTranslated(-dr, -dr, -dr);
        GL11.glTranslated(this.sliceTrX, this.sliceTrY, this.sliceTrZ);
        GL11.glScaled(-size * mul, -size * mul, -size * mul);
        final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
        final VertexFormat blockFormat = DefaultVertexFormats.field_176600_a;
        this.renderAccess.respectRenderSlice = slice.isPresent();
        this.renderAccess.currentRenderSlice = slice.orElse(0);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        vb.func_181668_a(7, blockFormat);
        for (final Map.Entry<BlockPos, BakedBlockData> data : this.renderAccess.blockRenderData.entrySet()) {
            final BlockPos offset = data.getKey();
            if (slice.isPresent() && slice.get() != offset.func_177956_o()) {
                continue;
            }
            final BakedBlockData renderData = data.getValue();
            final SampleRenderState state = renderData.getSampleState();
            if (state.state.func_177230_c() == Blocks.field_150350_a) {
                continue;
            }
            final TileEntityRenderData terd = state.renderData;
            if (terd != null && terd.tileEntity != null) {
                terd.tileEntity.func_145834_a((World)Minecraft.func_71410_x().field_71441_e);
                terd.tileEntity.func_174878_a(offset);
            }
            try {
                IBlockState actRenderState = state.state;
                actRenderState = actRenderState.func_177230_c().func_176221_a(actRenderState, (IBlockAccess)this.renderAccess, offset);
                brd.func_175018_a(actRenderState, offset, (IBlockAccess)this.renderAccess, vb);
            }
            catch (final Exception exc) {
                brd.func_175019_b().func_178267_a((IBlockAccess)this.renderAccess, brd.func_175023_a().func_178126_b().func_174951_a(), state.state, offset, vb, true);
            }
        }
        tes.func_78381_a();
        for (final Map.Entry<BlockPos, BakedBlockData> data : this.renderAccess.blockRenderData.entrySet()) {
            final BlockPos offset = data.getKey();
            if (slice.isPresent() && slice.get() != offset.func_177956_o()) {
                continue;
            }
            final SampleRenderState state2 = data.getValue().getSampleState();
            final TileEntityRenderData terd2 = state2.renderData;
            if (terd2 == null || terd2.tileEntity == null || terd2.renderer == null) {
                continue;
            }
            terd2.tileEntity.func_145834_a((World)Minecraft.func_71410_x().field_71441_e);
            terd2.tileEntity.func_174878_a(offset);
            try {
                terd2.renderer.func_192841_a(terd2.tileEntity, (double)offset.func_177958_n(), (double)offset.func_177956_o(), (double)offset.func_177952_p(), pTicks, 0, 1.0f);
            }
            catch (final Exception ex) {}
        }
        this.renderAccess.respectRenderSlice = false;
        this.renderAccess.currentRenderSlice = 0;
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }
    
    static class BakedBlockData
    {
        private BlockArrayRenderHelper ref;
        private List<SampleRenderState> renderStates;
        
        private BakedBlockData(final BlockArrayRenderHelper ref, final List<BlockArray.IBlockStateDescriptor> states, @Nullable final NBTTagCompound matchTag, final BlockArray.TileInstantiateContext context) {
            this.renderStates = Lists.newArrayList();
            this.ref = ref;
            for (final BlockArray.IBlockStateDescriptor desc : states) {
                for (final IBlockState state : desc.applicable) {
                    this.renderStates.add(new SampleRenderState(state, matchTag, context));
                }
            }
        }
        
        SampleRenderState getSampleState() {
            int tickSpeed = 30;
            if (this.renderStates.size() > 10) {
                tickSpeed *= (int)0.6;
            }
            final int p = (int)(((this.ref.sampleSnap == -1L) ? ClientScheduler.getClientTick() : this.ref.sampleSnap) / tickSpeed);
            final int part = p % this.renderStates.size();
            return this.renderStates.get(part);
        }
    }
    
    static class SampleRenderState
    {
        IBlockState state;
        TileEntityRenderData renderData;
        
        private SampleRenderState(final IBlockState state, @Nullable final NBTTagCompound matchTag, final BlockArray.TileInstantiateContext context) {
            final Tuple<IBlockState, TileEntity> tt = BlockCompatHelper.transformState(state, matchTag, context);
            this.state = (IBlockState)tt.func_76341_a();
            final TileEntity te = (TileEntity)tt.func_76340_b();
            if (te != null) {
                this.renderData = new TileEntityRenderData(te);
            }
            else {
                this.renderData = null;
            }
        }
    }
    
    static class TileEntityRenderData
    {
        TileEntity tileEntity;
        TileEntitySpecialRenderer<TileEntity> renderer;
        
        private TileEntityRenderData(final TileEntity tileEntity) {
            this.tileEntity = tileEntity;
            this.renderer = (TileEntitySpecialRenderer<TileEntity>)TileEntityRendererDispatcher.field_147556_a.func_147547_b(tileEntity);
        }
    }
    
    public static class WorldBlockArrayRenderAccess implements IBlockAccess
    {
        Map<BlockPos, BakedBlockData> blockRenderData;
        private int currentRenderSlice;
        private boolean respectRenderSlice;
        private final BlockArray originalArray;
        
        private WorldBlockArrayRenderAccess(final BlockArrayRenderHelper ref, final BlockArray array) {
            this.blockRenderData = new HashMap<BlockPos, BakedBlockData>();
            this.currentRenderSlice = 0;
            this.respectRenderSlice = false;
            this.originalArray = array;
            for (final Map.Entry<BlockPos, BlockArray.BlockInformation> entry : array.getPattern().entrySet()) {
                final BlockPos offset = entry.getKey();
                final BlockArray.BlockInformation info = entry.getValue();
                final BlockArray.TileInstantiateContext context = new BlockArray.TileInstantiateContext((World)Minecraft.func_71410_x().field_71441_e, offset);
                this.blockRenderData.put(offset, new BakedBlockData(ref, (List)info.matchingStates, info.matchingTag, context));
            }
        }
        
        WorldBlockArrayRenderAccess build(final BlockArrayRenderHelper ref, final BlockArray array, final BlockPos toOffset) {
            return new WorldBlockArrayRenderAccess(ref, new BlockArray(array, (Vec3i)toOffset));
        }
        
        @Nullable
        public TileEntity func_175625_s(final BlockPos pos) {
            if (!this.isInBounds(pos)) {
                return null;
            }
            final SampleRenderState sample = this.getSample(pos);
            if (sample == null || sample.renderData == null) {
                return null;
            }
            return sample.renderData.tileEntity;
        }
        
        @SideOnly(Side.CLIENT)
        public int func_175626_b(final BlockPos pos, final int lightValue) {
            return 0;
        }
        
        @Nonnull
        public IBlockState func_180495_p(final BlockPos pos) {
            if (!this.isInBounds(pos)) {
                return Blocks.field_150350_a.func_176223_P();
            }
            final SampleRenderState sample = this.getSample(pos);
            if (sample == null) {
                return Blocks.field_150350_a.func_176223_P();
            }
            return sample.state;
        }
        
        public boolean func_175623_d(final BlockPos pos) {
            if (!this.isInBounds(pos)) {
                return true;
            }
            final SampleRenderState sample = this.getSample(pos);
            return sample == null || sample.state == null || sample.state.func_177230_c() == Blocks.field_150350_a;
        }
        
        @Nullable
        private SampleRenderState getSample(final BlockPos pos) {
            return this.blockRenderData.get(pos).getSampleState();
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public Biome func_180494_b(final BlockPos pos) {
            return Biomes.field_76772_c;
        }
        
        private boolean isInBounds(final BlockPos pos) {
            return (!this.respectRenderSlice || pos.func_177956_o() == this.currentRenderSlice) && this.blockRenderData.containsKey(pos);
        }
        
        public int func_175627_a(final BlockPos pos, final EnumFacing direction) {
            return 0;
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public WorldType func_175624_G() {
            return Minecraft.func_71410_x().field_71441_e.func_175624_G();
        }
        
        public boolean isSideSolid(final BlockPos pos, final EnumFacing side, final boolean _default) {
            return this.isInBounds(pos) ? this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side) : _default;
        }
    }
}
