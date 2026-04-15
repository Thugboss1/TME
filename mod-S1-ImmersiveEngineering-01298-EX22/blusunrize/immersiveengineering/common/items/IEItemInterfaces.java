// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public class IEItemInterfaces
{
    public interface IColouredItem
    {
        default boolean hasCustomItemColours() {
            return false;
        }
        
        default int getColourForIEItem(final ItemStack stack, final int pass) {
            return 16777215;
        }
    }
    
    public interface IAdvancedFluidItem
    {
        int getCapacity(final ItemStack p0, final int p1);
        
        default boolean allowFluid(final ItemStack container, final FluidStack fluid) {
            return true;
        }
        
        default FluidStack getFluid(final ItemStack container) {
            return FluidUtil.getFluidContained(container);
        }
    }
    
    public interface IBulletContainer
    {
        NonNullList<ItemStack> getBullets(final ItemStack p0, final boolean p1);
        
        default NonNullList<ItemStack> getBullets(final ItemStack container) {
            return this.getBullets(container, FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT);
        }
        
        int getBulletCount(final ItemStack p0);
    }
    
    public interface IItemDamageableIE
    {
        int getMaxDamageIE(final ItemStack p0);
        
        int getItemDamageIE(final ItemStack p0);
    }
    
    public interface ITextureOverride
    {
        @SideOnly(Side.CLIENT)
        String getModelCacheKey(final ItemStack p0);
        
        @SideOnly(Side.CLIENT)
        List<ResourceLocation> getTextures(final ItemStack p0, final String p1);
    }
    
    public interface IGuiItem
    {
        int getGuiID(final ItemStack p0);
    }
}
