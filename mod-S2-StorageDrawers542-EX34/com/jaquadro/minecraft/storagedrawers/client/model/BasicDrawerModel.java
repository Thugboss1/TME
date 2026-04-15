// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGeometry;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.DrawerStateModelData;
import com.jaquadro.minecraft.chameleon.model.PassLimitedModel;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.common.property.IExtendedBlockState;
import com.jaquadro.minecraft.storagedrawers.client.model.component.DrawerSealedModel;
import com.jaquadro.minecraft.storagedrawers.client.model.component.DrawerDecoratorModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.chameleon.model.ProxyBuilderModel;
import com.jaquadro.minecraft.chameleon.model.CachedBuilderModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.jaquadro.minecraft.storagedrawers.block.BlockVariantDrawers;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import net.minecraft.block.properties.IProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockStandardDrawers;
import net.minecraft.block.BlockPlanks;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.api.storage.EnumBasicDrawer;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import com.jaquadro.minecraft.chameleon.resources.register.DefaultRegister;

public final class BasicDrawerModel
{
    private static final ItemHandler itemHandler;
    
    static {
        itemHandler = new ItemHandler();
    }
    
    public static class Register extends DefaultRegister
    {
        public Register() {
            super((Block)ModBlocks.basicDrawers);
        }
        
        public List<IBlockState> getBlockStates() {
            final List<IBlockState> states = new ArrayList<IBlockState>();
            for (final EnumBasicDrawer drawer : EnumBasicDrawer.values()) {
                for (final EnumFacing dir : EnumFacing.field_176754_o) {
                    for (final BlockPlanks.EnumType woodType : BlockPlanks.EnumType.values()) {
                        states.add(ModBlocks.basicDrawers.func_176223_P().func_177226_a((IProperty)BlockStandardDrawers.BLOCK, (Comparable)drawer).func_177226_a((IProperty)BlockDrawers.FACING, (Comparable)dir).func_177226_a((IProperty)BlockVariantDrawers.VARIANT, (Comparable)woodType));
                    }
                }
            }
            return states;
        }
        
        public IBakedModel getModel(final IBlockState state, final IBakedModel existingModel) {
            return (IBakedModel)new CachedBuilderModel((ProxyBuilderModel)new Model(existingModel));
        }
        
        public IBakedModel getModel(final ItemStack stack, final IBakedModel existingModel) {
            return (IBakedModel)new CachedBuilderModel((ProxyBuilderModel)new Model(existingModel));
        }
        
        public List<ResourceLocation> getTextureResources() {
            final List<ResourceLocation> resource = new ArrayList<ResourceLocation>();
            resource.add(DrawerDecoratorModel.iconClaim);
            resource.add(DrawerDecoratorModel.iconClaimLock);
            resource.add(DrawerDecoratorModel.iconLock);
            resource.add(DrawerDecoratorModel.iconShroudCover);
            resource.add(DrawerDecoratorModel.iconVoid);
            resource.add(DrawerSealedModel.iconTapeCover);
            return resource;
        }
    }
    
    public static class Model extends ProxyBuilderModel
    {
        public Model(final IBakedModel parent) {
            super(parent);
        }
        
        protected IBakedModel buildModel(final IBlockState state, final IBakedModel parent) {
            try {
                final EnumBasicDrawer drawer = (EnumBasicDrawer)state.func_177229_b((IProperty)BlockStandardDrawers.BLOCK);
                final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockDrawers.FACING);
                if (!(state instanceof IExtendedBlockState)) {
                    return (IBakedModel)new PassLimitedModel(parent, BlockRenderLayer.CUTOUT_MIPPED);
                }
                final IExtendedBlockState xstate = (IExtendedBlockState)state;
                final DrawerStateModelData stateModel = (DrawerStateModelData)xstate.getValue((IUnlistedProperty)BlockDrawers.STATE_MODEL);
                if (!DrawerDecoratorModel.shouldHandleState(stateModel)) {
                    return (IBakedModel)new PassLimitedModel(parent, BlockRenderLayer.CUTOUT_MIPPED);
                }
                return (IBakedModel)new DrawerDecoratorModel(parent, xstate, drawer, dir, stateModel);
            }
            catch (final Throwable t) {
                return (IBakedModel)new PassLimitedModel(parent, BlockRenderLayer.CUTOUT_MIPPED);
            }
        }
        
        public ItemOverrideList func_188617_f() {
            return BasicDrawerModel.itemHandler;
        }
        
        public List<Object> getKey(final IBlockState state) {
            try {
                final List<Object> key = new ArrayList<Object>();
                final IExtendedBlockState xstate = (IExtendedBlockState)state;
                key.add(xstate.getValue((IUnlistedProperty)BlockDrawers.STATE_MODEL));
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
        
        public IBakedModel handleItemState(final IBakedModel parent, @Nonnull final ItemStack stack, final World world, final EntityLivingBase entity) {
            if (stack.func_190926_b()) {
                return parent;
            }
            if (!stack.func_77942_o() || !stack.func_77978_p().func_150297_b("tile", 10)) {
                return parent;
            }
            final Block block = Block.func_149634_a(stack.func_77973_b());
            final IBlockState state = block.func_176203_a(stack.func_77960_j());
            return (IBakedModel)new DrawerSealedModel(parent, state, true);
        }
    }
}
