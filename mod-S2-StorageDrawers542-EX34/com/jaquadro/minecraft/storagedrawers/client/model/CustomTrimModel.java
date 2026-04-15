// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.jaquadro.minecraft.chameleon.model.ProxyBuilderModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.jaquadro.minecraft.chameleon.resources.register.DefaultRegister;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import com.jaquadro.minecraft.storagedrawers.client.model.dynamic.CommonTrimRenderer;
import com.jaquadro.minecraft.chameleon.Chameleon;
import com.jaquadro.minecraft.chameleon.resources.IconUtil;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.property.IUnlistedProperty;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrimCustom;
import com.jaquadro.minecraft.storagedrawers.block.modeldata.MaterialModelData;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.jaquadro.minecraft.chameleon.model.ChamModel;

public class CustomTrimModel extends ChamModel
{
    private TextureAtlasSprite iconParticle;
    private static final ItemHandler itemHandler;
    
    public static CustomTrimModel fromBlock(final IBlockState state) {
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState xstate = (IExtendedBlockState)state;
            final MaterialModelData matModel = (MaterialModelData)xstate.getValue((IUnlistedProperty)BlockTrimCustom.MAT_MODEL);
            if (matModel != null) {
                final ItemStack matSide = matModel.getEffectiveMaterialSide();
                final ItemStack matTrim = matModel.getEffectiveMaterialTrim();
                return new CustomTrimModel(state, matSide, matTrim, false);
            }
        }
        return new CustomTrimModel(state, false);
    }
    
    public static CustomTrimModel fromItem(@Nonnull final ItemStack stack) {
        final IBlockState state = ModBlocks.customTrim.func_176203_a(stack.func_77960_j());
        if (!stack.func_77942_o()) {
            return new CustomTrimModel(state, true);
        }
        final NBTTagCompound tag = stack.func_77978_p();
        ItemStack matSide = ItemStack.field_190927_a;
        ItemStack matTrim = ItemStack.field_190927_a;
        if (tag.func_150297_b("MatS", 10)) {
            matSide = new ItemStack(tag.func_74775_l("MatS"));
        }
        if (tag.func_150297_b("MatT", 10)) {
            matTrim = new ItemStack(tag.func_74775_l("MatT"));
        }
        return new CustomTrimModel(state, matSide, matTrim, true);
    }
    
    private CustomTrimModel(final IBlockState state, final boolean mergeLayers) {
        this(state, ItemStack.field_190927_a, ItemStack.field_190927_a, mergeLayers);
    }
    
    private CustomTrimModel(final IBlockState state, @Nonnull final ItemStack matSide, @Nonnull final ItemStack matTrim, final boolean mergeLayers) {
        super(state, mergeLayers, new Object[] { matSide, matTrim });
    }
    
    protected void renderMippedLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        final ItemStack itemSide = (ItemStack)args[0];
        final ItemStack itemTrim = (ItemStack)args[1];
        TextureAtlasSprite iconSide = itemSide.func_190926_b() ? null : IconUtil.getIconFromStack(itemSide);
        TextureAtlasSprite iconTrim = itemTrim.func_190926_b() ? null : IconUtil.getIconFromStack(itemTrim);
        if (iconTrim == null) {
            iconTrim = iconSide;
        }
        if (iconSide == null) {
            iconSide = Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide);
        }
        if (iconTrim == null) {
            iconTrim = Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide);
        }
        this.iconParticle = iconSide;
        final CommonTrimRenderer drawerRenderer = new CommonTrimRenderer(renderer);
        drawerRenderer.render(null, state, BlockPos.field_177992_a, iconSide, iconTrim);
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.iconParticle;
    }
    
    static {
        itemHandler = new ItemHandler();
    }
    
    public static class Register extends DefaultRegister
    {
        public static final ResourceLocation iconDefaultSide;
        
        public Register() {
            super((Block)ModBlocks.customTrim);
        }
        
        public List<IBlockState> getBlockStates() {
            final List<IBlockState> states = new ArrayList<IBlockState>();
            states.add(ModBlocks.customTrim.func_176223_P());
            return states;
        }
        
        public IBakedModel getModel(final IBlockState state, final IBakedModel existingModel) {
            return (IBakedModel)new Model();
        }
        
        public IBakedModel getModel(final ItemStack stack, final IBakedModel existingModel) {
            return (IBakedModel)new Model();
        }
        
        public List<ResourceLocation> getTextureResources() {
            final List<ResourceLocation> resource = new ArrayList<ResourceLocation>();
            resource.add(Register.iconDefaultSide);
            return resource;
        }
        
        static {
            iconDefaultSide = new ResourceLocation("storagedrawers:blocks/drawers_raw_side");
        }
    }
    
    public static class Model extends ProxyBuilderModel
    {
        public Model() {
            super(Chameleon.instance.iconRegistry.getIcon(Register.iconDefaultSide));
        }
        
        protected IBakedModel buildModel(final IBlockState state, final IBakedModel parent) {
            try {
                return (IBakedModel)CustomTrimModel.fromBlock(state);
            }
            catch (final Throwable t) {
                return parent;
            }
        }
        
        public ItemOverrideList func_188617_f() {
            return CustomTrimModel.itemHandler;
        }
    }
    
    private static class ItemHandler extends ItemOverrideList
    {
        public ItemHandler() {
            super((List)ImmutableList.of());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, @Nonnull final ItemStack stack, final World world, final EntityLivingBase entity) {
            return (IBakedModel)CustomTrimModel.fromItem(stack);
        }
    }
}
