// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model.component;

import com.jaquadro.minecraft.chameleon.geometry.Area2D;
import com.jaquadro.minecraft.storagedrawers.block.dynamic.StatusModelData;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import java.util.Collection;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.BufferBuilder;
import com.jaquadro.minecraft.chameleon.render.ChamRenderManager;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import java.util.HashSet;
import net.minecraft.util.BlockRenderLayer;
import java.util.Set;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.DrawerStateModelData;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGeometry;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class DrawerDecoratorModel implements IBakedModel
{
    public static final ResourceLocation iconLock;
    public static final ResourceLocation iconClaim;
    public static final ResourceLocation iconClaimLock;
    public static final ResourceLocation iconVoid;
    public static final ResourceLocation iconShroudCover;
    private IBakedModel baseModel;
    private IExtendedBlockState blockState;
    private IDrawerGeometry drawer;
    private EnumFacing dir;
    private DrawerStateModelData modelData;
    private Set<BlockRenderLayer> renderLayers;
    
    public DrawerDecoratorModel(final IBakedModel baseModel, final IExtendedBlockState blockState, final IDrawerGeometry drawer, final EnumFacing dir, final DrawerStateModelData modelData) {
        this.baseModel = baseModel;
        this.blockState = blockState;
        this.drawer = drawer;
        this.dir = dir;
        this.modelData = modelData;
        (this.renderLayers = new HashSet<BlockRenderLayer>()).add(BlockRenderLayer.CUTOUT_MIPPED);
    }
    
    public void addBaseRenderLayer(final BlockRenderLayer layer) {
        this.renderLayers.add(layer);
    }
    
    public static boolean shouldHandleState(final DrawerStateModelData stateModel) {
        return stateModel != null && (stateModel.isShrouded() || stateModel.isVoid() || stateModel.isItemLocked() || stateModel.getOwner() != null);
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        final BlockRenderLayer renderLayer = MinecraftForgeClient.getRenderLayer();
        final ChamRender renderer = ChamRenderManager.instance.getRenderer((BufferBuilder)null);
        renderer.startBaking(DefaultVertexFormats.field_176599_b);
        if (renderLayer == BlockRenderLayer.TRANSLUCENT) {
            if (this.modelData.isShrouded()) {
                this.buildShroudGeometry(renderer);
            }
        }
        else if (renderLayer == BlockRenderLayer.CUTOUT_MIPPED) {
            if (this.modelData.isItemLocked() || this.modelData.getOwner() != null) {
                this.buildLockGeometry(renderer);
            }
            if (this.modelData.isVoid()) {
                this.buildVoidGeometry(renderer);
            }
        }
        renderer.stopBaking();
        final List<BakedQuad> quads = renderer.takeBakedQuads((EnumFacing)null);
        if (this.renderLayers.contains(renderLayer)) {
            quads.addAll(this.baseModel.func_188616_a(state, side, rand));
        }
        ChamRenderManager.instance.releaseRenderer(renderer);
        return quads;
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.baseModel.func_188617_f();
    }
    
    private void buildLockGeometry(final ChamRender renderer) {
        final double depth = this.drawer.isHalfDepth() ? 0.5 : 1.0;
        TextureAtlasSprite lockIcon;
        if (this.modelData.isItemLocked() && this.modelData.getOwner() != null) {
            lockIcon = Chameleon.instance.iconRegistry.getIcon(DrawerDecoratorModel.iconClaimLock);
        }
        else if (this.modelData.isItemLocked()) {
            lockIcon = Chameleon.instance.iconRegistry.getIcon(DrawerDecoratorModel.iconLock);
        }
        else {
            if (this.modelData.getOwner() == null) {
                return;
            }
            lockIcon = Chameleon.instance.iconRegistry.getIcon(DrawerDecoratorModel.iconClaim);
        }
        renderer.setRenderBounds(0.46875, 0.9375, 0.0, 0.53125, 1.0, depth + 0.003);
        renderer.state.setRotateTransform(3, this.dir.func_176745_a());
        renderer.bakePartialFace(ChamRender.FACE_ZPOS, (IBlockState)this.blockState, lockIcon, 0.0, 0.0, 1.0, 1.0, false, 1.0f, 1.0f, 1.0f);
        renderer.state.clearRotateTransform();
    }
    
    private void buildVoidGeometry(final ChamRender renderer) {
        final double depth = this.drawer.isHalfDepth() ? 0.5 : 1.0;
        final TextureAtlasSprite icon = Chameleon.instance.iconRegistry.getIcon(DrawerDecoratorModel.iconVoid);
        renderer.setRenderBounds(0.9375, 0.9375, 0.0, 1.0, 1.0, depth + 0.003);
        renderer.state.setRotateTransform(3, this.dir.func_176745_a());
        renderer.bakePartialFace(ChamRender.FACE_ZPOS, (IBlockState)this.blockState, icon, 0.0, 0.0, 1.0, 1.0, false, 1.0f, 1.0f, 1.0f);
        renderer.state.clearRotateTransform();
    }
    
    private void buildShroudGeometry(final ChamRender renderer) {
        if (!(this.blockState.func_177230_c() instanceof BlockDrawers)) {
            return;
        }
        final BlockDrawers block = (BlockDrawers)this.blockState.func_177230_c();
        final StatusModelData data = block.getStatusInfo((IBlockState)this.blockState);
        final int count = this.drawer.getDrawerCount();
        final double depth = this.drawer.isHalfDepth() ? 0.5 : 1.0;
        final double unit = 0.0625;
        final double frontDepth = data.getFrontDepth() * unit;
        final TextureAtlasSprite iconCover = Chameleon.instance.iconRegistry.getIcon(StorageDrawers.proxy.iconConcealmentOverlayResource);
        for (int i = 0; i < count; ++i) {
            if (!this.modelData.isDrawerEmpty(i)) {
                final StatusModelData.Slot slot = data.getSlot(i);
                final Area2D bounds = slot.getIconArea();
                renderer.setRenderBounds(bounds.getX() * unit, bounds.getY() * unit, 0.0, (bounds.getX() + bounds.getWidth()) * unit, (bounds.getY() + bounds.getHeight()) * unit, depth - frontDepth + 0.003);
                renderer.state.setRotateTransform(3, this.dir.func_176745_a());
                renderer.bakeFace(ChamRender.FACE_ZPOS, (IBlockState)this.blockState, iconCover, false, 1.0f, 1.0f, 1.0f);
                renderer.state.clearRotateTransform();
            }
        }
    }
    
    static {
        iconLock = new ResourceLocation("storagedrawers:blocks/indicator/lock_icon");
        iconClaim = new ResourceLocation("storagedrawers:blocks/indicator/claim_icon");
        iconClaimLock = new ResourceLocation("storagedrawers:blocks/indicator/claim_lock_icon");
        iconVoid = new ResourceLocation("storagedrawers:blocks/indicator/void_icon");
        iconShroudCover = new ResourceLocation("storagedrawers:blocks/drawers_oak_trim");
    }
}
