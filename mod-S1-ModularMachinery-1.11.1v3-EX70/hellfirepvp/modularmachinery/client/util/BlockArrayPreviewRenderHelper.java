// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.util;

import java.util.HashMap;
import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import java.util.Optional;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.List;
import java.util.Map;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import hellfirepvp.modularmachinery.common.util.MiscUtils;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import hellfirepvp.modularmachinery.common.block.BlockController;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;
import hellfirepvp.modularmachinery.common.machine.DynamicMachine;
import net.minecraft.util.math.Vec3i;
import hellfirepvp.modularmachinery.common.util.BlockArray;

public class BlockArrayPreviewRenderHelper
{
    private BlockArrayRenderHelper renderHelper;
    private BlockArray matchArray;
    private Vec3i renderHelperOffset;
    private DynamicMachine machine;
    private BlockPos attachedPosition;
    private int renderedLayer;
    private static int hash;
    private static int batchDList;
    
    public BlockArrayPreviewRenderHelper() {
        this.renderHelper = null;
        this.matchArray = null;
        this.renderHelperOffset = null;
        this.machine = null;
        this.attachedPosition = null;
        this.renderedLayer = -1;
    }
    
    public boolean startPreview(final DynamicMachineRenderContext currentContext) {
        if (currentContext.getShiftSnap() != -1L) {
            this.renderHelper = currentContext.getRender();
            this.matchArray = this.renderHelper.getBlocks();
            this.renderHelper.sampleSnap = currentContext.getShiftSnap();
            this.renderHelperOffset = currentContext.getMoveOffset();
            this.machine = currentContext.getDisplayedMachine();
            this.attachedPosition = null;
            if (Minecraft.func_71410_x().field_71439_g != null) {
                Minecraft.func_71410_x().field_71439_g.func_145747_a((ITextComponent)new TextComponentTranslation("gui.blueprint.popout.place", new Object[0]));
            }
            return true;
        }
        return false;
    }
    
    public boolean placePreview() {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null && this.renderHelper != null && this.attachedPosition == null) {
            final RayTraceResult lookBlock = this.getLookBlock((Entity)player, false, true, 20.0);
            if (lookBlock != null && lookBlock.field_72313_a == RayTraceResult.Type.BLOCK) {
                BlockPos attachPos = lookBlock.func_178782_a();
                final IBlockState lookState = Minecraft.func_71410_x().field_71441_e.func_180495_p(attachPos);
                if (lookState.func_177230_c() instanceof BlockController) {
                    final EnumFacing rotate = (EnumFacing)lookState.func_177229_b((IProperty)BlockController.FACING);
                    final BlockPos moveDir = MiscUtils.rotateYCCWNorthUntil(new BlockPos(this.renderHelperOffset), rotate);
                    attachPos = attachPos.func_177973_b((Vec3i)moveDir);
                    this.matchArray = MiscUtils.rotateYCCWNorthUntil(this.matchArray, rotate);
                }
                else {
                    attachPos = attachPos.func_177972_a(lookBlock.field_178784_b);
                }
                this.attachedPosition = attachPos;
                this.updateLayers();
                return true;
            }
        }
        return false;
    }
    
    public void tick() {
        if (this.attachedPosition != null) {
            if (Minecraft.func_71410_x().field_71439_g != null && Minecraft.func_71410_x().field_71439_g.func_174831_c(this.attachedPosition) >= 1024.0) {
                this.clearSelection();
            }
            if (Minecraft.func_71410_x().field_71441_e != null && this.renderHelper != null) {
                if (this.hasLowerLayer() && !this.doesPlacedLayerMatch(this.renderedLayer - 1)) {
                    this.updateLayers();
                }
                else if (this.doesPlacedLayerMatch(this.renderedLayer)) {
                    if (!this.matchArray.matches((World)Minecraft.func_71410_x().field_71441_e, this.attachedPosition, true, this.machine.getModifiersAsMatchingReplacements())) {
                        this.updateLayers();
                    }
                    else {
                        this.clearSelection();
                    }
                }
            }
        }
    }
    
    void renderTranslucentBlocks() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        final float partialTicks = Minecraft.func_71410_x().func_184121_ak();
        Entity rView = Minecraft.func_71410_x().func_175606_aa();
        if (rView == null) {
            rView = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        final Entity entity = rView;
        final double tx = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double ty = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double tz = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        GlStateManager.func_179137_b(-tx, -ty, -tz);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (BlockArrayPreviewRenderHelper.batchDList == -1) {
            this.batchBlocks();
            BlockArrayPreviewRenderHelper.hash = this.hashBlocks();
        }
        else {
            final int currentHash = this.hashBlocks();
            if (BlockArrayPreviewRenderHelper.hash != currentHash) {
                GLAllocation.func_74523_b(BlockArrayPreviewRenderHelper.batchDList);
                this.batchBlocks();
                BlockArrayPreviewRenderHelper.hash = currentHash;
            }
        }
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        Blending.ALPHA.applyStateManager();
        GlStateManager.func_179148_o(BlockArrayPreviewRenderHelper.batchDList);
        Blending.DEFAULT.applyStateManager();
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    private int hashBlocks() {
        int hash = 80238287;
        if (this.renderHelper != null && Minecraft.func_71410_x().field_71439_g != null) {
            final Vec3i move = (Vec3i)this.getRenderOffset();
            if (move != null) {
                final BlockArray render = new BlockArray(this.matchArray, move);
                for (final Map.Entry<BlockPos, BlockArray.BlockInformation> entry : render.getPattern().entrySet()) {
                    if (Minecraft.func_71410_x().field_71441_e != null && entry.getValue().matches((World)Minecraft.func_71410_x().field_71441_e, entry.getKey(), false)) {
                        continue;
                    }
                    final int layer = entry.getKey().func_177973_b(move).func_177956_o();
                    if (this.attachedPosition != null && this.renderedLayer != layer) {
                        continue;
                    }
                    hash = (hash << 4 ^ hash >> 28 ^ entry.getKey().func_177958_n() * 5449 % 130651);
                    hash = (hash << 4 ^ hash >> 28 ^ entry.getKey().func_177956_o() * 5449 % 130651);
                    hash = (hash << 4 ^ hash >> 28 ^ entry.getKey().func_177952_p() * 5449 % 130651);
                    hash = (hash << 4 ^ hash >> 28 ^ entry.getValue().getSampleState(Optional.of(this.renderHelper.sampleSnap)).hashCode() * 5449 % 130651);
                }
            }
        }
        return hash % 75327403;
    }
    
    private void batchBlocks() {
        BlockPos move = this.getRenderOffset();
        if (move == null || this.renderHelper == null) {
            if (BlockArrayPreviewRenderHelper.batchDList != -1) {
                GlStateManager.func_187449_e(BlockArrayPreviewRenderHelper.batchDList, 1);
                BlockArrayPreviewRenderHelper.batchDList = -1;
            }
            return;
        }
        GlStateManager.func_187423_f(BlockArrayPreviewRenderHelper.batchDList = GLAllocation.func_74526_a(1), 4864);
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        BlockArray matchPattern = this.matchArray;
        if (this.attachedPosition == null) {
            final IBlockState lookState = Minecraft.func_71410_x().field_71441_e.func_180495_p(move);
            if (lookState.func_177230_c() instanceof BlockController) {
                final EnumFacing rotate = (EnumFacing)lookState.func_177229_b((IProperty)BlockController.FACING);
                final BlockPos moveDir = MiscUtils.rotateYCCWNorthUntil(new BlockPos(this.renderHelperOffset), rotate);
                move = move.func_177973_b((Vec3i)moveDir);
                matchPattern = MiscUtils.rotateYCCWNorthUntil(matchPattern, rotate);
            }
        }
        final BlockArrayRenderHelper.WorldBlockArrayRenderAccess access = this.renderHelper.getRenderAccess().build(this.renderHelper, matchPattern, move);
        final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
        final VertexFormat blockFormat = DefaultVertexFormats.field_176600_a;
        for (final Map.Entry<BlockPos, BlockArrayRenderHelper.BakedBlockData> data : access.blockRenderData.entrySet()) {
            final BlockPos offset = data.getKey();
            final int layer = offset.func_177973_b((Vec3i)move).func_177956_o();
            if (this.attachedPosition != null && this.renderedLayer != layer) {
                continue;
            }
            final BlockArrayRenderHelper.BakedBlockData renderData = data.getValue();
            final BlockArrayRenderHelper.SampleRenderState state = renderData.getSampleState();
            if (Minecraft.func_71410_x().field_71441_e != null && matchPattern.getPattern().get(offset.func_177973_b((Vec3i)move)).matches((World)Minecraft.func_71410_x().field_71441_e, offset, false)) {
                continue;
            }
            if (state.state.func_177230_c() == Blocks.field_150350_a) {
                continue;
            }
            final BlockArrayRenderHelper.TileEntityRenderData terd = state.renderData;
            if (terd != null && terd.tileEntity != null) {
                terd.tileEntity.func_145834_a((World)Minecraft.func_71410_x().field_71441_e);
                terd.tileEntity.func_174878_a(offset);
            }
            IBlockState actRenderState = state.state;
            actRenderState = actRenderState.func_177230_c().func_176221_a(actRenderState, (IBlockAccess)access, offset);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p());
            GlStateManager.func_179137_b(0.125, 0.125, 0.125);
            GlStateManager.func_179139_a(0.75, 0.75, 0.75);
            vb.func_181668_a(7, blockFormat);
            brd.func_175018_a(actRenderState, BlockPos.field_177992_a, (IBlockAccess)access, vb);
            tes.func_78381_a();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_187415_K();
    }
    
    private BlockPos getRenderOffset() {
        final BlockPos move = this.attachedPosition;
        if (move == null) {
            final RayTraceResult res = this.getLookBlock((Entity)Minecraft.func_71410_x().field_71439_g, false, true, 20.0);
            if (res != null && res.field_72313_a == RayTraceResult.Type.BLOCK) {
                final IBlockState state = Minecraft.func_71410_x().field_71441_e.func_180495_p(res.func_178782_a());
                if (state.func_177230_c() instanceof BlockController) {
                    return res.func_178782_a();
                }
                return res.func_178782_a().func_177972_a(res.field_178784_b);
            }
        }
        return move;
    }
    
    @Nullable
    private RayTraceResult getLookBlock(final Entity e, final boolean stopTraceOnLiquids, final boolean ignoreBlockWithoutBoundingBox, final double range) {
        final float pitch = e.field_70125_A;
        final float yaw = e.field_70177_z;
        final Vec3d entityVec = new Vec3d(e.field_70165_t, e.field_70163_u + e.func_70047_e(), e.field_70161_v);
        final float f2 = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f4 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f5 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        final float f6 = f3 * f4;
        final float f7 = f2 * f4;
        final Vec3d vec3d1 = entityVec.func_72441_c(f6 * range, f5 * range, f7 * range);
        final RayTraceResult rtr = e.func_130014_f_().func_147447_a(entityVec, vec3d1, stopTraceOnLiquids, ignoreBlockWithoutBoundingBox, false);
        if (rtr == null || rtr.field_72313_a != RayTraceResult.Type.BLOCK) {
            return null;
        }
        return rtr;
    }
    
    private boolean doesPlacedLayerMatch(final int slice) {
        if (this.attachedPosition != null) {
            final World world = (World)Minecraft.func_71410_x().field_71441_e;
            if (world != null) {
                final DynamicMachine.ModifierReplacementMap replacements = this.machine.getModifiersAsMatchingReplacements();
                final Map<BlockPos, BlockArray.BlockInformation> patternSlice = this.matchArray.getPatternSlice(slice);
            Label_0050:
                for (final Map.Entry<BlockPos, BlockArray.BlockInformation> data : patternSlice.entrySet()) {
                    final BlockPos offset = data.getKey();
                    final BlockPos actualPosition = offset.func_177971_a((Vec3i)this.attachedPosition);
                    final BlockArray.BlockInformation info = this.matchArray.getPattern().get(offset);
                    if (info.matches(world, actualPosition, false)) {
                        continue;
                    }
                    if (replacements.containsKey(offset)) {
                        for (final BlockArray.BlockInformation bi : ((HashMap<K, List>)replacements).get(offset)) {
                            if (bi.matches(world, actualPosition, false)) {
                                continue Label_0050;
                            }
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    
    private boolean hasLowerLayer() {
        return this.attachedPosition != null && this.matchArray.getMin().func_177956_o() <= this.renderedLayer - 1;
    }
    
    private void updateLayers() {
        this.renderedLayer = -1;
        if (this.attachedPosition != null) {
            final BlockArray matchingArray = this.renderHelper.getBlocks();
            final int lowestSlice = matchingArray.getMin().func_177956_o();
            for (int maxSlice = matchingArray.getMax().func_177956_o(), y = lowestSlice; y <= maxSlice; ++y) {
                if (!this.doesPlacedLayerMatch(y)) {
                    this.renderedLayer = y;
                    return;
                }
            }
        }
    }
    
    private void clearSelection() {
        this.renderHelper = null;
        this.matchArray = null;
        this.renderHelperOffset = null;
        this.attachedPosition = null;
        this.machine = null;
    }
    
    public void unloadWorld() {
        this.clearSelection();
    }
    
    static {
        BlockArrayPreviewRenderHelper.hash = -1;
        BlockArrayPreviewRenderHelper.batchDList = -1;
    }
}
