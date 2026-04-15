// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraftforge.fluids.FluidUtil;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.genetics.api.analyst.IBehaviourPlugin;
import binnie.genetics.api.analyst.IBiologyPlugin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.gui.analyst.tree.AnalystPageClimate;
import binnie.core.api.gui.ITitledWidget;
import binnie.genetics.api.analyst.IClimatePlugin;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.genetics.api.analyst.IAnalystIcons;
import binnie.core.util.UniqueFluidStackSet;
import binnie.core.util.UniqueItemStackSet;
import binnie.genetics.Genetics;
import binnie.core.util.FluidStackUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Iterator;
import forestry.api.genetics.IIndividual;
import java.util.ArrayList;
import binnie.genetics.api.analyst.IProducePlugin;
import binnie.genetics.api.analyst.IAnalystPagePlugin;
import java.util.Collection;
import binnie.genetics.api.analyst.IAnalystManager;

public class AnalystManager implements IAnalystManager
{
    private final Collection<IAnalystPagePlugin> analystPagePlugins;
    private final Collection<IProducePlugin> producePlugins;
    
    public AnalystManager() {
        this.analystPagePlugins = new ArrayList<IAnalystPagePlugin>();
        this.producePlugins = new ArrayList<IProducePlugin>();
    }
    
    @Override
    public void registerAnalystPagePlugin(final IAnalystPagePlugin<?> analystPageFactory) {
        this.analystPagePlugins.add(analystPageFactory);
    }
    
    @Nullable
    @Override
    public <T extends IIndividual> IAnalystPagePlugin<T> getAnalystPagePlugin(final T individual) {
        for (final IAnalystPagePlugin plugin : this.analystPagePlugins) {
            if (plugin.handles(individual)) {
                return plugin;
            }
        }
        return null;
    }
    
    @Override
    public void registerProducePlugin(final IProducePlugin producePlugin) {
        this.producePlugins.add(producePlugin);
    }
    
    @Override
    public Collection<IProducePlugin> getProducePlugins() {
        return Collections.unmodifiableCollection((Collection<? extends IProducePlugin>)this.producePlugins);
    }
    
    @Override
    public NonNullList<ItemStack> getAllProducts(final ItemStack key) {
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final IProducePlugin plugin : this.getProducePlugins()) {
            plugin.getItems(key, products);
        }
        return products;
    }
    
    @Override
    public NonNullList<FluidStack> getAllFluidsFromItems(final Collection<ItemStack> itemStacks) {
        final NonNullList<FluidStack> allFluids = (NonNullList<FluidStack>)NonNullList.func_191196_a();
        for (final ItemStack itemStack : itemStacks) {
            for (final IProducePlugin producePlugin : this.getProducePlugins()) {
                producePlugin.getFluids(itemStack, allFluids);
            }
        }
        return FluidStackUtil.removeEqualFluids((Collection<FluidStack>)allFluids);
    }
    
    @Override
    public NonNullList<FluidStack> getAllFluidsFromFluids(final Collection<FluidStack> fluidStacks) {
        final NonNullList<FluidStack> allFluids = (NonNullList<FluidStack>)NonNullList.func_191196_a();
        for (final FluidStack itemStack : fluidStacks) {
            for (final IProducePlugin producePlugin : Genetics.getAnalystManager().getProducePlugins()) {
                producePlugin.getFluids(itemStack, allFluids);
            }
        }
        return FluidStackUtil.removeEqualFluids((Collection<FluidStack>)allFluids);
    }
    
    @Override
    public Collection<ItemStack> getAllProductsAndFluids(final Collection<ItemStack> collection) {
        final Collection<ItemStack> products = new UniqueItemStackSet();
        for (final ItemStack stack : collection) {
            products.addAll((Collection<? extends ItemStack>)this.getAllProducts(stack));
        }
        final Collection<ItemStack> products2 = new UniqueItemStackSet();
        for (final ItemStack stack2 : products) {
            products2.addAll((Collection<? extends ItemStack>)this.getAllProducts(stack2));
        }
        final Collection<ItemStack> products3 = new UniqueItemStackSet();
        for (final ItemStack stack3 : products2) {
            products3.addAll((Collection<? extends ItemStack>)this.getAllProducts(stack3));
        }
        products.addAll(products2);
        products.addAll(products3);
        final Collection<FluidStack> allFluids = new UniqueFluidStackSet();
        allFluids.addAll((Collection<? extends FluidStack>)this.getAllFluidsFromItems(collection));
        final Collection<FluidStack> fluids2 = new UniqueFluidStackSet();
        fluids2.addAll((Collection<? extends FluidStack>)this.getAllFluidsFromFluids(allFluids));
        final Collection<FluidStack> fluids3 = new UniqueFluidStackSet();
        fluids3.addAll((Collection<? extends FluidStack>)this.getAllFluidsFromFluids(fluids2));
        allFluids.addAll(fluids2);
        allFluids.addAll(fluids3);
        for (final FluidStack fluid : allFluids) {
            final ItemStack container = FluidStackUtil.getContainer(fluid);
            if (container != null) {
                products.add(container);
            }
        }
        return products;
    }
    
    @Override
    public IAnalystIcons getIcons() {
        return Genetics.getIcons();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public <T extends IIndividual> ITitledWidget createClimatePage(final IWidget parent, final IArea area, final T ind, final IClimatePlugin<T> plugin) {
        return new AnalystPageClimate<Object>(parent, area, ind, plugin);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public <T extends IIndividual> ITitledWidget createBiologyPage(final IWidget parent, final IArea area, final T ind, final IBiologyPlugin<T> plugin) {
        return new AnalystPageBiology<Object>(parent, area, ind, plugin, this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public <T extends IIndividual> ITitledWidget createBehaviorPage(final IWidget parent, final IArea area, final T ind, final IBehaviourPlugin<T> behaviourPlugin) {
        return new AnalystPageBehaviour<Object>(parent, area, ind, behaviourPlugin);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int drawRefined(final IWidget parent, final String string, int y, final Collection<ItemStack> products) {
        new ControlTextCentered(parent, y, string).setColor(parent.getColor());
        y += 10;
        final int maxBiomePerLine = (parent.getWidth() + 2 - 16) / 18;
        final int biomeListX = (parent.getWidth() - (Math.min(maxBiomePerLine, products.size()) * 18 - 2)) / 2;
        int dx = 0;
        int dy = 0;
        for (final ItemStack soilStack : products) {
            if (dx >= 18 * maxBiomePerLine) {
                dx = 0;
                dy += 18;
            }
            final FluidStack fluid = FluidUtil.getFluidContained(soilStack);
            soilStack.func_190920_e(1);
            final ControlItemDisplay display = new ControlItemDisplay(parent, biomeListX + dx, y + dy, soilStack, fluid == null);
            if (fluid != null) {
                display.addTooltip(fluid.getLocalizedName());
            }
            dx += 18;
        }
        if (dx != 0) {
            dy += 18;
        }
        y += dy;
        return y;
    }
}
