// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import net.minecraft.util.ResourceLocation;
import com.jaquadro.minecraft.chameleon.resources.register.DefaultRegister;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import com.jaquadro.minecraft.storagedrawers.client.model.dynamic.CommonFramingRenderer;
import com.jaquadro.minecraft.chameleon.Chameleon;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockFramingTable;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import org.lwjgl.util.vector.Vector3f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.jaquadro.minecraft.chameleon.model.ChamModel;

public class FramingTableModel extends ChamModel
{
    private TextureAtlasSprite iconParticle;
    ItemTransformVec3f transformGui;
    ItemTransformVec3f transformFirstRight;
    ItemTransformVec3f transformFirstLeft;
    ItemTransformVec3f transformThirdRight;
    ItemTransformVec3f transformThirdLeft;
    ItemTransformVec3f transformHead;
    ItemTransformVec3f transformFixed;
    ItemTransformVec3f transformGround;
    ItemCameraTransforms transform;
    
    public FramingTableModel(final IBlockState state) {
        this(state, false);
    }
    
    protected FramingTableModel(final IBlockState state, final boolean mergeLayers) {
        super(state, mergeLayers, new Object[0]);
        this.transformGui = new ItemTransformVec3f(new Vector3f(30.0f, 225.0f, 0.0f), new Vector3f(0.15f, 0.0f, 0.0f), new Vector3f(0.45f, 0.45f, 0.45f));
        this.transformFirstRight = new ItemTransformVec3f(new Vector3f(0.0f, -30.0f, 0.0f), new Vector3f(-0.15f, 0.05f, 0.0f), new Vector3f(0.3f, 0.3f, 0.3f));
        this.transformFirstLeft = new ItemTransformVec3f(new Vector3f(0.0f, 150.0f, 0.0f), new Vector3f(-0.15f, 0.05f, 0.0f), new Vector3f(0.3f, 0.3f, 0.3f));
        this.transformThirdRight = new ItemTransformVec3f(new Vector3f(75.0f, -30.0f, 0.0f), new Vector3f(-0.2f, 0.2f, -0.15f), new Vector3f(0.3f, 0.3f, 0.3f));
        this.transformThirdLeft = new ItemTransformVec3f(new Vector3f(75.0f, 150.0f, 0.0f), new Vector3f(-0.2f, 0.2f, -0.15f), new Vector3f(0.3f, 0.3f, 0.3f));
        this.transformHead = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.5f, 0.5f, 0.5f));
        this.transformFixed = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.5f, 0.5f, 0.5f));
        this.transformGround = new ItemTransformVec3f(new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.0f, 0.0f, 0.0f), new Vector3f(0.25f, 0.25f, 0.25f));
        this.transform = new ItemCameraTransforms(this.transformThirdLeft, this.transformThirdRight, this.transformFirstLeft, this.transformFirstRight, this.transformHead, this.transformGui, this.transformGround, this.transformFixed);
    }
    
    protected void renderStart(final ChamRender renderer, final IBlockState state, final Object... args) {
        renderer.state.setRotateTransform(3, ((EnumFacing)state.func_177229_b((IProperty)BlockFramingTable.FACING)).func_176745_a());
    }
    
    protected void renderEnd(final ChamRender renderer, final IBlockState state, final Object... args) {
        renderer.state.clearRotateTransform();
    }
    
    protected void renderSolidLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        final TextureAtlasSprite iconBase = Chameleon.instance.iconRegistry.getIcon(Register.iconBaseOak);
        final TextureAtlasSprite iconTrim = Chameleon.instance.iconRegistry.getIcon(Register.iconTrimOak);
        this.renderSolidLayer(state, new CommonFramingRenderer(renderer), iconBase, iconTrim);
        this.iconParticle = iconBase;
    }
    
    protected void renderTransLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        final TextureAtlasSprite iconOverlayLeft = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayLeft);
        final TextureAtlasSprite iconOverlayRight = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayRight);
        this.renderTransLayer(state, new CommonFramingRenderer(renderer), iconOverlayLeft, iconOverlayRight);
    }
    
    protected void renderSolidLayer(final IBlockState state, final CommonFramingRenderer common, final TextureAtlasSprite iconBase, final TextureAtlasSprite iconTrim) {
        if (state.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE)) {
            common.renderRight(null, state, BlockPos.field_177992_a, iconBase, iconTrim);
        }
        else {
            common.renderLeft(null, state, BlockPos.field_177992_a, iconBase, iconTrim);
        }
    }
    
    protected void renderTransLayer(final IBlockState state, final CommonFramingRenderer common, final TextureAtlasSprite iconLeft, final TextureAtlasSprite iconRight) {
        if (state.func_177229_b((IProperty)BlockFramingTable.RIGHT_SIDE)) {
            common.renderOverlayRight(null, state, BlockPos.field_177992_a, iconRight);
        }
        else {
            common.renderOverlayLeft(null, state, BlockPos.field_177992_a, iconLeft);
        }
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.iconParticle;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.transform;
    }
    
    public static class Register extends DefaultRegister
    {
        public static final ResourceLocation iconBaseOak;
        public static final ResourceLocation iconTrimOak;
        public static final ResourceLocation iconOverlayLeft;
        public static final ResourceLocation iconOverlayRight;
        
        public Register() {
            super((Block)ModBlocks.framingTable);
        }
        
        public List<IBlockState> getBlockStates() {
            final List<IBlockState> states = new ArrayList<IBlockState>();
            for (final EnumFacing dir : EnumFacing.field_176754_o) {
                for (final Boolean side : new Boolean[] { false, true }) {
                    states.add(ModBlocks.framingTable.func_176223_P().func_177226_a((IProperty)BlockFramingTable.FACING, (Comparable)dir).func_177226_a((IProperty)BlockFramingTable.RIGHT_SIDE, (Comparable)side));
                }
            }
            return states;
        }
        
        public List<ResourceLocation> getTextureResources() {
            return Arrays.asList(Register.iconBaseOak, Register.iconTrimOak, Register.iconOverlayLeft, Register.iconOverlayRight);
        }
        
        public IBakedModel getModel(final IBlockState state, final IBakedModel existingModel) {
            return (IBakedModel)new FramingTableModel(state);
        }
        
        public IBakedModel getModel(final ItemStack stack, final IBakedModel existingModel) {
            return (IBakedModel)new ItemModel(stack);
        }
        
        static {
            iconBaseOak = new ResourceLocation("storagedrawers:blocks/base/base_oak");
            iconTrimOak = new ResourceLocation("storagedrawers:blocks/base/trim_oak");
            iconOverlayLeft = new ResourceLocation("storagedrawers:blocks/overlay/shading_worktable_left");
            iconOverlayRight = new ResourceLocation("storagedrawers:blocks/overlay/shading_worktable_right");
        }
    }
    
    public static class ItemModel extends FramingTableModel
    {
        public ItemModel(@Nonnull final ItemStack stack) {
            super(ModBlocks.framingTable.func_176203_a(stack.func_77960_j()), true);
        }
        
        @Override
        protected void renderSolidLayer(final IBlockState state, final CommonFramingRenderer common, final TextureAtlasSprite iconBase, final TextureAtlasSprite iconTrim) {
            common.renderRight(null, state, BlockPos.field_177992_a, iconBase, iconTrim);
            common.renderLeft(null, state, BlockPos.field_177992_a.func_177974_f(), iconBase, iconTrim);
        }
        
        @Override
        protected void renderTransLayer(final IBlockState state, final CommonFramingRenderer common, final TextureAtlasSprite iconLeft, final TextureAtlasSprite iconRight) {
            common.renderOverlayRight(null, state, BlockPos.field_177992_a, iconRight);
            common.renderOverlayLeft(null, state, BlockPos.field_177992_a.func_177974_f(), iconLeft);
        }
    }
}
