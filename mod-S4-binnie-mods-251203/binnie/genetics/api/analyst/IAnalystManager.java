// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import binnie.core.api.gui.ITitledWidget;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import forestry.api.genetics.IIndividual;

public interface IAnalystManager
{
    void registerAnalystPagePlugin(final IAnalystPagePlugin<?> p0);
    
     <T extends IIndividual> IAnalystPagePlugin<T> getAnalystPagePlugin(final T p0);
    
    void registerProducePlugin(final IProducePlugin p0);
    
    Collection<IProducePlugin> getProducePlugins();
    
    NonNullList<ItemStack> getAllProducts(final ItemStack p0);
    
    NonNullList<FluidStack> getAllFluidsFromItems(final Collection<ItemStack> p0);
    
    NonNullList<FluidStack> getAllFluidsFromFluids(final Collection<FluidStack> p0);
    
    Collection<ItemStack> getAllProductsAndFluids(final Collection<ItemStack> p0);
    
    @SideOnly(Side.CLIENT)
    IAnalystIcons getIcons();
    
    @SideOnly(Side.CLIENT)
     <T extends IIndividual> ITitledWidget createClimatePage(final IWidget p0, final IArea p1, final T p2, final IClimatePlugin<T> p3);
    
    @SideOnly(Side.CLIENT)
     <T extends IIndividual> ITitledWidget createBiologyPage(final IWidget p0, final IArea p1, final T p2, final IBiologyPlugin<T> p3);
    
    @SideOnly(Side.CLIENT)
     <T extends IIndividual> ITitledWidget createBehaviorPage(final IWidget p0, final IArea p1, final T p2, final IBehaviourPlugin<T> p3);
    
    @SideOnly(Side.CLIENT)
    int drawRefined(final IWidget p0, final String p1, final int p2, final Collection<ItemStack> p3);
}
