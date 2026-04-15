// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.util.BlockRenderLayer;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGeometry;
import com.jaquadro.minecraft.storagedrawers.client.model.component.DrawerDecoratorModel;
import java.util.Collection;
import java.util.Arrays;
import com.jaquadro.minecraft.chameleon.model.ProxyBuilderModel;
import com.jaquadro.minecraft.chameleon.model.CachedBuilderModel;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.jaquadro.minecraft.chameleon.resources.register.DefaultRegister;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import com.jaquadro.minecraft.storagedrawers.client.model.dynamic.CommonDrawerRenderer;
import com.jaquadro.minecraft.chameleon.Chameleon;
import com.jaquadro.minecraft.chameleon.resources.IconUtil;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockStandardDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.client.model.component.DrawerSealedModel;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawersCustom;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.MaterialModelData;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.DrawerStateModelData;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.jaquadro.minecraft.chameleon.model.ChamModel;

public class CustomDrawerModel extends ChamModel
{
    private static final int[] iconIndex;
    private TextureAtlasSprite iconParticle;
    private static final ItemHandler itemHandler;
    
    public static IBakedModel fromBlock(final IBlockState state) {
        if (!(state instanceof IExtendedBlockState)) {
            return (IBakedModel)new CustomDrawerModel(state, false);
        }
        final IExtendedBlockState xstate = (IExtendedBlockState)state;
        final DrawerStateModelData stateModel = (DrawerStateModelData)xstate.getValue((IUnlistedProperty)BlockDrawers.STATE_MODEL);
        final MaterialModelData matModel = (MaterialModelData)xstate.getValue((IUnlistedProperty)BlockDrawersCustom.MAT_MODEL);
        if (stateModel == null || matModel == null) {
            return (IBakedModel)new CustomDrawerModel(state, false);
        }
        final ItemStack effMatFront = matModel.getEffectiveMaterialFront();
        final ItemStack effMatSide = matModel.getEffectiveMaterialSide();
        final ItemStack effMatTrim = matModel.getEffectiveMaterialTrim();
        final ItemStack matFront = matModel.getMaterialFront();
        final ItemStack matSide = matModel.getMaterialSide();
        final ItemStack matTrim = matModel.getMaterialTrim();
        return (IBakedModel)new CustomDrawerModel(state, effMatFront, effMatSide, effMatTrim, matFront, matSide, matTrim, false);
    }
    
    public static IBakedModel fromItem(@Nonnull final ItemStack stack) {
        final IBlockState state = ModBlocks.customDrawers.func_176203_a(stack.func_77960_j());
        if (!stack.func_77942_o()) {
            return (IBakedModel)new CustomDrawerModel(state, true);
        }
        final NBTTagCompound tag = stack.func_77978_p();
        ItemStack matFront = ItemStack.field_190927_a;
        ItemStack matSide = ItemStack.field_190927_a;
        ItemStack matTrim = ItemStack.field_190927_a;
        if (tag.func_150297_b("MatF", 10)) {
            matFront = new ItemStack(tag.func_74775_l("MatF"));
        }
        if (tag.func_150297_b("MatS", 10)) {
            matSide = new ItemStack(tag.func_74775_l("MatS"));
        }
        if (tag.func_150297_b("MatT", 10)) {
            matTrim = new ItemStack(tag.func_74775_l("MatT"));
        }
        final ItemStack effMatFront = matFront.func_190926_b() ? matSide : matFront;
        final ItemStack effMatTrim = matTrim.func_190926_b() ? matSide : matTrim;
        final ItemStack effMatSide = matSide;
        final IBakedModel model = (IBakedModel)new CustomDrawerModel(state, effMatFront, effMatSide, effMatTrim, matFront, matSide, matTrim, true);
        if (!stack.func_77978_p().func_150297_b("tile", 10)) {
            return model;
        }
        return (IBakedModel)new DrawerSealedModel(model, state, true);
    }
    
    private CustomDrawerModel(final IBlockState state, final boolean mergeLayers) {
        this(state, ItemStack.field_190927_a, ItemStack.field_190927_a, ItemStack.field_190927_a, ItemStack.field_190927_a, ItemStack.field_190927_a, ItemStack.field_190927_a, mergeLayers);
    }
    
    private CustomDrawerModel(final IBlockState state, @Nonnull final ItemStack effMatFront, @Nonnull final ItemStack effMatSide, @Nonnull final ItemStack effMatTrim, @Nonnull final ItemStack matFront, @Nonnull final ItemStack matSide, @Nonnull final ItemStack matTrim, final boolean mergeLayers) {
        super(state, mergeLayers, new Object[] { effMatFront, effMatSide, effMatTrim, matFront, matSide, matTrim });
    }
    
    protected void renderMippedLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
        final int index = CustomDrawerModel.iconIndex[info.getDrawerCount()];
        final ItemStack itemFront = (ItemStack)args[0];
        final ItemStack itemSide = (ItemStack)args[1];
        final ItemStack itemTrim = (ItemStack)args[2];
        TextureAtlasSprite iconFront = itemFront.func_190926_b() ? null : IconUtil.getIconFromStack(itemFront);
        TextureAtlasSprite iconSide = itemSide.func_190926_b() ? null : IconUtil.getIconFromStack(itemSide);
        TextureAtlasSprite iconTrim = itemTrim.func_190926_b() ? null : IconUtil.getIconFromStack(itemTrim);
        if (iconFront == null) {
            iconFront = iconSide;
        }
        if (iconTrim == null) {
            iconTrim = iconSide;
        }
        if (iconFront == null) {
            iconFront = Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultFront[index]);
        }
        if (iconSide == null) {
            iconSide = Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide);
        }
        if (iconTrim == null) {
            iconTrim = Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide);
        }
        this.iconParticle = iconSide;
        final CommonDrawerRenderer drawerRenderer = new CommonDrawerRenderer(renderer);
        drawerRenderer.renderBasePass(null, state, BlockPos.field_177992_a, (EnumFacing)state.func_177229_b((IProperty)BlockDrawers.FACING), iconSide, iconTrim, iconFront);
    }
    
    protected void renderTransLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        final EnumBasicDrawer info = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
        final int index = CustomDrawerModel.iconIndex[info.getDrawerCount()];
        final TextureAtlasSprite iconOverlayFace = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayFace[index]);
        final TextureAtlasSprite iconOverlayHandle = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayHandle[index]);
        final ItemStack itemTrim = (ItemStack)args[5];
        final TextureAtlasSprite iconTrim = itemTrim.func_190926_b() ? null : IconUtil.getIconFromStack(itemTrim);
        TextureAtlasSprite iconOverlayTrim;
        if (iconTrim == null) {
            iconOverlayTrim = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayBoldTrim[index]);
        }
        else {
            iconOverlayTrim = Chameleon.instance.iconRegistry.getIcon(Register.iconOverlayTrim[index]);
        }
        final CommonDrawerRenderer drawerRenderer = new CommonDrawerRenderer(renderer);
        drawerRenderer.renderOverlayPass(null, state, BlockPos.field_177992_a, (EnumFacing)state.func_177229_b((IProperty)BlockDrawers.FACING), iconOverlayTrim, iconOverlayHandle, iconOverlayFace);
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.iconParticle;
    }
    
    static {
        iconIndex = new int[] { 0, 0, 1, 0, 2 };
        itemHandler = new ItemHandler();
    }
    
    public static class Register extends DefaultRegister
    {
        public static final ResourceLocation iconDefaultSide;
        public static final ResourceLocation[] iconDefaultFront;
        public static final ResourceLocation[] iconOverlayTrim;
        public static final ResourceLocation[] iconOverlayBoldTrim;
        public static final ResourceLocation[] iconOverlayFace;
        public static final ResourceLocation[] iconOverlayHandle;
        
        public Register() {
            super((Block)ModBlocks.customDrawers);
        }
        
        public List<IBlockState> getBlockStates() {
            final List<IBlockState> states = new ArrayList<IBlockState>();
            for (final EnumBasicDrawer drawer : EnumBasicDrawer.values()) {
                for (final EnumFacing dir : EnumFacing.field_176754_o) {
                    states.add(ModBlocks.customDrawers.func_176223_P().func_177226_a((IProperty)BlockStandardDrawers.BLOCK, (Comparable)drawer).func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)dir));
                }
            }
            return states;
        }
        
        public IBakedModel getModel(final IBlockState state, final IBakedModel existingModel) {
            return (IBakedModel)new CachedBuilderModel((ProxyBuilderModel)new Model());
        }
        
        public IBakedModel getModel(final ItemStack stack, final IBakedModel existingModel) {
            return (IBakedModel)new CachedBuilderModel((ProxyBuilderModel)new Model());
        }
        
        public List<ResourceLocation> getTextureResources() {
            final List<ResourceLocation> resource = new ArrayList<ResourceLocation>();
            resource.add(Register.iconDefaultSide);
            resource.addAll(Arrays.asList(Register.iconDefaultFront));
            resource.addAll(Arrays.asList(Register.iconOverlayTrim));
            resource.addAll(Arrays.asList(Register.iconOverlayBoldTrim));
            resource.addAll(Arrays.asList(Register.iconOverlayFace));
            resource.addAll(Arrays.asList(Register.iconOverlayHandle));
            return resource;
        }
        
        static {
            iconDefaultSide = new ResourceLocation("storagedrawers:blocks/drawers_raw_side");
            iconDefaultFront = new ResourceLocation[] { new ResourceLocation("storagedrawers:blocks/drawers_raw_front_1"), new ResourceLocation("storagedrawers:blocks/drawers_raw_front_2"), new ResourceLocation("storagedrawers:blocks/drawers_raw_front_4") };
            iconOverlayTrim = new ResourceLocation[] { new ResourceLocation("storagedrawers:blocks/overlay/shading_trim_1"), new ResourceLocation("storagedrawers:blocks/overlay/shading_trim_2"), new ResourceLocation("storagedrawers:blocks/overlay/shading_trim_4") };
            iconOverlayBoldTrim = new ResourceLocation[] { new ResourceLocation("storagedrawers:blocks/overlay/shading_boldtrim_1"), new ResourceLocation("storagedrawers:blocks/overlay/shading_boldtrim_2"), new ResourceLocation("storagedrawers:blocks/overlay/shading_boldtrim_4") };
            iconOverlayFace = new ResourceLocation[] { new ResourceLocation("storagedrawers:blocks/overlay/shading_face_1"), new ResourceLocation("storagedrawers:blocks/overlay/shading_face_2"), new ResourceLocation("storagedrawers:blocks/overlay/shading_face_4") };
            iconOverlayHandle = new ResourceLocation[] { new ResourceLocation("storagedrawers:blocks/overlay/handle_1"), new ResourceLocation("storagedrawers:blocks/overlay/handle_2"), new ResourceLocation("storagedrawers:blocks/overlay/handle_4") };
        }
    }
    
    public static class Model extends ProxyBuilderModel
    {
        public Model() {
            super(Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide));
        }
        
        protected IBakedModel buildModel(final IBlockState state, final IBakedModel parent) {
            try {
                final IBakedModel mainModel = CustomDrawerModel.fromBlock(state);
                if (!(state instanceof IExtendedBlockState)) {
                    return mainModel;
                }
                final IExtendedBlockState xstate = (IExtendedBlockState)state;
                final DrawerStateModelData stateModel = (DrawerStateModelData)xstate.getValue((IUnlistedProperty)BlockDrawers.STATE_MODEL);
                try {
                    if (!DrawerDecoratorModel.shouldHandleState(stateModel)) {
                        return mainModel;
                    }
                    final EnumBasicDrawer drawer = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
                    final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockDrawers.FACING);
                    final DrawerDecoratorModel decModel = new DrawerDecoratorModel(mainModel, xstate, drawer, dir, stateModel);
                    decModel.addBaseRenderLayer(BlockRenderLayer.TRANSLUCENT);
                    return (IBakedModel)decModel;
                }
                catch (final Throwable t) {
                    return mainModel;
                }
            }
            catch (final Throwable t2) {
                return parent;
            }
        }
        
        public ItemOverrideList func_188617_f() {
            return CustomDrawerModel.itemHandler;
        }
        
        public List<Object> getKey(final IBlockState state) {
            try {
                final List<Object> key = new ArrayList<Object>();
                final IExtendedBlockState xstate = (IExtendedBlockState)state;
                key.add(xstate.getValue((IUnlistedProperty)BlockDrawers.STATE_MODEL));
                key.add(xstate.getValue((IUnlistedProperty)BlockDrawersCustom.MAT_MODEL));
                return key;
            }
            catch (final Throwable t) {
                return super.getKey(state);
            }
        }
    }
    
    private static class ItemHandler extends ItemOverrideList
    {
        public ItemHandler() {
            super((List)ImmutableList.of());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, @Nonnull final ItemStack stack, final World world, final EntityLivingBase entity) {
            return CustomDrawerModel.fromItem(stack);
        }
    }
}
