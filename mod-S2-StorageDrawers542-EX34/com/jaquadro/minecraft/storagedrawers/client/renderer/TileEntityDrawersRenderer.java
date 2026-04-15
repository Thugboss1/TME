// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.renderer;

import com.jaquadro.minecraft.storagedrawers.client.model.component.DrawerSealedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.chameleon.Chameleon;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawersComp;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStatus;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemBlock;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.tileentity.TileEntity;
import com.jaquadro.minecraft.storagedrawers.api.render.IRenderLabel;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.chameleon.geometry.Area2D;
import com.jaquadro.minecraft.storagedrawers.block.dynamic.StatusModelData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.entity.EntityPlayerSP;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.util.CountFormatter;
import net.minecraft.util.math.Vec3i;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.Tessellator;
import com.jaquadro.minecraft.chameleon.render.ChamRenderManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import com.jaquadro.minecraft.storagedrawers.block.BlockStandardDrawers;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class TileEntityDrawersRenderer extends TileEntitySpecialRenderer<TileEntityDrawers>
{
    private boolean[] renderAsBlock;
    private ItemStack[] renderStacks;
    private RenderItem renderItem;
    private static final float[] sideRotationY2D;
    
    public TileEntityDrawersRenderer() {
        this.renderAsBlock = new boolean[4];
        this.renderStacks = new ItemStack[4];
    }
    
    public void render(final TileEntityDrawers tile, final double x, final double y, final double z, final float partialTickTime, final int destroyStage, final float par7) {
        if (tile == null) {
            return;
        }
        float depth = 1.0f;
        final IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
        if (state == null) {
            return;
        }
        final Block block = state.func_177230_c();
        if (block instanceof BlockDrawers) {
            if (state.func_177228_b().containsKey((Object)BlockStandardDrawers.BLOCK)) {
                final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
                depth = (info.isHalfDepth() ? 0.5f : 1.0f);
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            this.renderItem = Minecraft.func_71410_x().func_175599_af();
            final EnumFacing side = EnumFacing.func_82600_a(tile.getDirection());
            final int ambLight = this.func_178459_a().func_175626_b(tile.func_174877_v().func_177972_a(side), 0);
            final int lu = ambLight % 65536;
            final int lv = ambLight / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lu / 1.0f, lv / 1.0f);
            final ChamRender renderer = ChamRenderManager.instance.getRenderer(Tessellator.func_178181_a().func_178180_c());
            final Minecraft mc = Minecraft.func_71410_x();
            final boolean cache = mc.field_71474_y.field_74347_j;
            mc.field_71474_y.field_74347_j = true;
            this.renderUpgrades(renderer, tile, state);
            if (!tile.getDrawerAttributes().isConcealed() && !tile.isSealed()) {
                this.renderFastItemSet(renderer, tile, state, side, depth, partialTickTime);
            }
            mc.field_71474_y.field_74347_j = cache;
            GlStateManager.func_179145_e();
            GlStateManager.func_179085_a(0);
            GlStateManager.func_179085_a(1);
            GlStateManager.func_179142_g();
            GlStateManager.func_179104_a(1032, 5634);
            GlStateManager.func_179101_C();
            GlStateManager.func_179133_A();
            GlStateManager.func_179084_k();
            GlStateManager.func_179121_F();
            ChamRenderManager.instance.releaseRenderer(renderer);
        }
    }
    
    private void renderFastItemSet(final ChamRender renderer, final TileEntityDrawers tile, final IBlockState state, final EnumFacing side, final float depth, final float partialTickTime) {
        final int drawerCount = tile.getDrawerCount();
        for (int i = 0; i < drawerCount; ++i) {
            this.renderStacks[i] = ItemStack.field_190927_a;
            final IDrawer drawer = tile.getDrawer(i);
            if (drawer.isEnabled()) {
                if (!drawer.isEmpty()) {
                    final ItemStack itemStack = drawer.getStoredItemPrototype();
                    this.renderStacks[i] = itemStack;
                    this.renderAsBlock[i] = this.isItemBlockType(itemStack);
                }
            }
        }
        for (int i = 0; i < drawerCount; ++i) {
            if (!this.renderStacks[i].func_190926_b() && !this.renderAsBlock[i]) {
                this.renderFastItem(renderer, this.renderStacks[i], tile, state, i, side, depth, partialTickTime);
            }
        }
        for (int i = 0; i < drawerCount; ++i) {
            if (!this.renderStacks[i].func_190926_b() && this.renderAsBlock[i]) {
                this.renderFastItem(renderer, this.renderStacks[i], tile, state, i, side, depth, partialTickTime);
            }
        }
        if (tile.getDrawerAttributes().isShowingQuantity()) {
            final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
            final BlockPos blockPos = tile.func_174877_v().func_177963_a(0.5, 0.5, 0.5);
            final double distance = Math.sqrt(blockPos.func_177951_i((Vec3i)player.func_180425_c()));
            float alpha = 1.0f;
            if (distance > 4.0) {
                alpha = Math.max(1.0f - (float)((distance - 4.0) / 6.0), 0.05f);
            }
            if (distance < 10.0) {
                for (int j = 0; j < drawerCount; ++j) {
                    this.renderText(CountFormatter.format(this.func_147498_b(), tile.getDrawer(j)), tile, state, j, side, depth, alpha);
                }
            }
        }
    }
    
    private void renderText(final String text, final TileEntityDrawers tile, final IBlockState state, final int slot, final EnumFacing side, final float depth, final float alpha) {
        if (text == null || text.isEmpty()) {
            return;
        }
        final BlockDrawers block = (BlockDrawers)state.func_177230_c();
        final StatusModelData statusInfo = block.getStatusInfo(state);
        final float frontDepth = (float)statusInfo.getFrontDepth() * 0.0625f;
        final int textWidth = this.func_147498_b().func_78256_a(text);
        final Area2D statusArea = statusInfo.getSlot(slot).getLabelArea();
        final float x = (float)(statusArea.getX() + statusArea.getWidth() / 2.0);
        final float y = 16.0f - (float)statusArea.getY() - (float)statusArea.getHeight();
        GlStateManager.func_179094_E();
        this.alignRendering(side);
        this.moveRendering(0.125f, x, y, 1.0f - depth + frontDepth - 0.005f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179088_q();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179136_a(-1.0f, -20.0f);
        this.func_147498_b().func_78276_b(text, -textWidth / 2, 0, (int)(255.0f * alpha) << 24 | 0xFF0000 | 0xFF00 | 0xFF);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179113_r();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    private void renderFastItem(final ChamRender renderer, @Nonnull final ItemStack itemStack, final TileEntityDrawers tile, final IBlockState state, final int slot, final EnumFacing side, final float depth, final float partialTickTime) {
        final int drawerCount = tile.getDrawerCount();
        final float size = (drawerCount == 1) ? 0.5f : 0.25f;
        final BlockDrawers block = (BlockDrawers)state.func_177230_c();
        final StatusModelData statusInfo = block.getStatusInfo(state);
        final float frontDepth = (float)statusInfo.getFrontDepth() * 0.0625f;
        final Area2D slotArea = statusInfo.getSlot(slot).getSlotArea();
        GlStateManager.func_179094_E();
        final float xCenter = (float)slotArea.getX() + (float)slotArea.getWidth() / 2.0f - 8.0f * size;
        final float yCenter = 16.0f - (float)slotArea.getY() - (float)slotArea.getHeight() / 2.0f - 8.0f * size;
        this.alignRendering(side);
        this.moveRendering(size, xCenter, yCenter, 1.0f - depth + frontDepth - 0.005f);
        final List<IRenderLabel> renderHandlers = StorageDrawers.renderRegistry.getRenderHandlers();
        for (final IRenderLabel renderHandler : renderHandlers) {
            renderHandler.render((TileEntity)tile, tile.getGroup(), slot, 0.0f, partialTickTime);
        }
        GlStateManager.func_179094_E();
        if (drawerCount == 1) {
            GlStateManager.func_179152_a(2.6f, 2.6f, 1.0f);
            GlStateManager.func_179114_b(171.6f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(84.9f, 1.0f, 0.0f, 0.0f);
        }
        else {
            GlStateManager.func_179152_a(1.92f, 1.92f, 1.0f);
            GlStateManager.func_179114_b(169.2f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(79.0f, 1.0f, 0.0f, 0.0f);
        }
        RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
        GlStateManager.func_179089_o();
        GlStateManager.func_179101_C();
        GlStateManager.func_179088_q();
        GlStateManager.func_179136_a(-1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179101_C();
        GlStateManager.func_179123_a();
        GlStateManager.func_179091_B();
        GlStateManager.func_179099_b();
        try {
            this.renderItem.func_175042_a(itemStack, 0, 0);
        }
        catch (final Exception ex) {}
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179113_r();
        GlStateManager.func_179121_F();
    }
    
    private boolean isItemBlockType(@Nonnull final ItemStack itemStack) {
        return itemStack.func_77973_b() instanceof ItemBlock && this.renderItem.func_175050_a(itemStack);
    }
    
    private void alignRendering(final EnumFacing side) {
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(this.getRotationYForSide2D(side), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
    }
    
    private void moveRendering(final float size, final float offsetX, final float offsetY, final float offsetZ) {
        GlStateManager.func_179109_b(0.0f, 1.0f, 1.0f - offsetZ);
        GlStateManager.func_179139_a(0.0625, -0.0625, 1.0E-5);
        GlStateManager.func_179137_b((double)offsetX, (double)offsetY, 0.0);
        GlStateManager.func_179152_a(size, size, 1.0f);
    }
    
    private float getRotationYForSide2D(final EnumFacing side) {
        return TileEntityDrawersRenderer.sideRotationY2D[side.ordinal()] * 90.0f;
    }
    
    private void renderUpgrades(final ChamRender renderer, final TileEntityDrawers tile, final IBlockState state) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179141_d();
        this.renderIndicator(renderer, tile, state, tile.getDirection(), tile.upgrades().getStatusType());
        this.renderTape(renderer, tile, state, tile.getDirection(), tile.isSealed());
    }
    
    private void renderIndicator(final ChamRender renderer, final TileEntityDrawers tile, final IBlockState blockState, final int side, final EnumUpgradeStatus level) {
        if (level == null || side < 2 || side > 5) {
            return;
        }
        final BlockDrawers block = (BlockDrawers)blockState.func_177230_c();
        final StatusModelData statusInfo = block.getStatusInfo(blockState);
        if (statusInfo == null) {
            return;
        }
        final double depth = block.isHalfDepth(blockState) ? 0.5 : 1.0;
        final int count = (tile instanceof TileEntityDrawersComp) ? 1 : block.getDrawerCount(blockState);
        final double unit = 0.0625;
        final double frontDepth = statusInfo.getFrontDepth() * unit;
        for (int i = 0; i < count; ++i) {
            final IDrawer drawer = tile.getDrawer(i);
            if (drawer != null) {
                if (!tile.getDrawerAttributes().isConcealed()) {
                    final TextureAtlasSprite iconOff = Chameleon.instance.iconRegistry.getIcon(statusInfo.getSlot(i).getOffResource(level));
                    final TextureAtlasSprite iconOn = Chameleon.instance.iconRegistry.getIcon(statusInfo.getSlot(i).getOnResource(level));
                    final Area2D statusArea = statusInfo.getSlot(i).getStatusArea();
                    final Area2D activeArea = statusInfo.getSlot(i).getStatusActiveArea();
                    GlStateManager.func_179088_q();
                    GlStateManager.func_179136_a(-1.0f, -1.0f);
                    renderer.setRenderBounds(statusArea.getX() * unit, statusArea.getY() * unit, 0.0, (statusArea.getX() + statusArea.getWidth()) * unit, (statusArea.getY() + statusArea.getHeight()) * unit, depth - frontDepth);
                    renderer.state.setRotateTransform(3, side);
                    renderer.renderFace(ChamRender.FACE_ZPOS, (IBlockAccess)null, blockState, BlockPos.field_177992_a, iconOff, 1.0f, 1.0f, 1.0f);
                    renderer.state.clearRotateTransform();
                    GlStateManager.func_179136_a(-1.0f, -10.0f);
                    if (level == EnumUpgradeStatus.LEVEL1 && !drawer.isEmpty() && drawer.getRemainingCapacity() == 0) {
                        renderer.setRenderBounds(statusArea.getX() * unit, statusArea.getY() * unit, 0.0, (statusArea.getX() + statusArea.getWidth()) * unit, (statusArea.getY() + statusArea.getHeight()) * unit, depth - frontDepth);
                        renderer.state.setRotateTransform(3, side);
                        renderer.renderFace(ChamRender.FACE_ZPOS, (IBlockAccess)null, blockState, BlockPos.field_177992_a, iconOn, 1.0f, 1.0f, 1.0f);
                        renderer.state.clearRotateTransform();
                    }
                    else if (level == EnumUpgradeStatus.LEVEL2) {
                        final int stepX = statusInfo.getSlot(i).getActiveStepsX();
                        final int stepY = statusInfo.getSlot(i).getActiveStepsY();
                        final double indXStart = activeArea.getX();
                        final double indXEnd = activeArea.getX() + activeArea.getWidth();
                        double indXCur = (stepX == 0) ? indXEnd : this.getIndEnd(block, tile, i, indXStart, activeArea.getWidth(), stepX);
                        final double indYStart = activeArea.getY();
                        final double indYEnd = activeArea.getY() + activeArea.getHeight();
                        double indYCur = (stepY == 0) ? indYEnd : this.getIndEnd(block, tile, i, indYStart, activeArea.getHeight(), stepY);
                        if (indXCur > indXStart && indYCur > indYStart) {
                            indXCur = Math.min(indXCur, indXEnd);
                            indYCur = Math.min(indYCur, indYEnd);
                            renderer.setRenderBounds(indXStart * unit, indYStart * unit, 0.0, indXCur * unit, indYCur * unit, depth - frontDepth);
                            renderer.state.setRotateTransform(3, side);
                            renderer.renderFace(ChamRender.FACE_ZPOS, (IBlockAccess)null, blockState, BlockPos.field_177992_a, iconOn, 1.0f, 1.0f, 1.0f);
                            renderer.state.clearRotateTransform();
                        }
                    }
                    GlStateManager.func_179113_r();
                }
            }
        }
    }
    
    private void renderTape(final ChamRender renderer, final TileEntityDrawers tile, final IBlockState blockState, final int side, final boolean taped) {
        if (!taped || side < 2 || side > 5) {
            return;
        }
        final BlockDrawers block = (BlockDrawers)blockState.func_177230_c();
        final double depth = block.isHalfDepth(blockState) ? 0.5 : 1.0;
        final TextureAtlasSprite iconTape = Chameleon.instance.iconRegistry.getIcon(DrawerSealedModel.iconTapeCover);
        GlStateManager.func_179088_q();
        GlStateManager.func_179136_a(-1.0f, -1.0f);
        renderer.setRenderBounds(0.0, 0.0, 0.0, 1.0, 1.0, depth);
        renderer.state.setRotateTransform(3, side);
        renderer.renderPartialFace(ChamRender.FACE_ZPOS, (IBlockAccess)null, blockState, BlockPos.field_177992_a, iconTape, 0.0, 0.0, 1.0, 1.0, 1.0f, 1.0f, 1.0f);
        renderer.state.clearRotateTransform();
        GlStateManager.func_179113_r();
    }
    
    private double getIndEnd(final BlockDrawers block, final TileEntityDrawers tile, final int slot, final double x, final double w, final int step) {
        final IDrawer drawer = tile.getDrawer(slot);
        if (drawer == null) {
            return x;
        }
        final int cap = drawer.getMaxCapacity();
        final int count = drawer.getStoredItemCount();
        if (cap == 0 || count == 0) {
            return x;
        }
        final float fillAmt = step * count / cap / (float)step;
        return x + w * fillAmt;
    }
    
    static {
        sideRotationY2D = new float[] { 0.0f, 0.0f, 2.0f, 0.0f, 3.0f, 1.0f };
    }
}
