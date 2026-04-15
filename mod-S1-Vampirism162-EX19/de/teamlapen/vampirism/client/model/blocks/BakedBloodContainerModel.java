// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model.blocks;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.minecraftforge.common.property.IUnlistedProperty;
import de.teamlapen.vampirism.blocks.BlockBloodContainer;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class BakedBloodContainerModel implements IBakedModel
{
    public static final int FLUID_LEVELS = 14;
    public static final HashMap<String, IBakedModel>[] FLUID_MODELS;
    private static final ItemOverrideList overrideList;
    private final IBakedModel baseModel;
    private String fluidNameItem;
    private int fluidLevelItem;
    
    public BakedBloodContainerModel(final IBakedModel baseModel) {
        this.baseModel = baseModel;
    }
    
    public BakedBloodContainerModel(final IBakedModel baseModel, final String fluidName, final int fluidLevel) {
        this(baseModel);
        this.fluidNameItem = fluidName;
        this.fluidLevelItem = fluidLevel;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return BakedBloodContainerModel.overrideList;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = new LinkedList<BakedQuad>();
        try {
            final IExtendedBlockState extendedState = (IExtendedBlockState)state;
            final String fluidName = (String)((extendedState == null) ? this.fluidNameItem : extendedState.getValue((IUnlistedProperty)BlockBloodContainer.FLUID_NAME));
            final int fluidLevel = (int)((extendedState == null) ? this.fluidLevelItem : extendedState.getValue((IUnlistedProperty)BlockBloodContainer.FLUID_LEVEL));
            quads.addAll(this.baseModel.func_188616_a(state, side, rand));
            if (fluidLevel > 0 && fluidLevel <= 14) {
                final HashMap<String, IBakedModel> fluidModels = BakedBloodContainerModel.FLUID_MODELS[fluidLevel - 1];
                if (fluidModels.containsKey(fluidName)) {
                    quads.addAll(fluidModels.get(fluidName).func_188616_a(state, side, rand));
                }
            }
        }
        catch (final NullPointerException ex) {}
        return quads;
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_188618_c() {
        return this.baseModel.func_188618_c();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    static {
        FLUID_MODELS = new HashMap[14];
        overrideList = new CustomItemOverride();
        for (int x = 0; x < 14; ++x) {
            BakedBloodContainerModel.FLUID_MODELS[x] = new HashMap<String, IBakedModel>();
        }
    }
    
    private static class CustomItemOverride extends ItemOverrideList
    {
        CustomItemOverride() {
            super((List)new LinkedList());
        }
        
        public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
            if (originalModel instanceof BakedBloodContainerModel && stack.func_77942_o() && stack.func_77978_p().func_74764_b("fluid")) {
                final FluidStack fluid = FluidStack.loadFluidStackFromNBT(stack.func_77978_p().func_74775_l("fluid"));
                if (fluid != null) {
                    final float amount = fluid.amount / 900.0f;
                    return (IBakedModel)new BakedBloodContainerModel(originalModel, fluid.getFluid().getName(), (amount > 0.0f && amount < 1.0f) ? 1 : ((int)amount));
                }
            }
            return originalModel;
        }
    }
}
