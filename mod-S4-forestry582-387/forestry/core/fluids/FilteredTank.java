// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import net.minecraftforge.fluids.Fluid;
import java.util.HashSet;
import java.util.Set;

public class FilteredTank extends StandardTank
{
    private final Set<String> filters;
    
    public FilteredTank(final int capacity) {
        super(capacity);
        this.filters = new HashSet<String>();
    }
    
    public FilteredTank(final int capacity, final boolean canFill, final boolean canDrain) {
        super(capacity, canFill, canDrain);
        this.filters = new HashSet<String>();
    }
    
    public FilteredTank setFilters(final Fluid... filters) {
        return this.setFilters(Arrays.asList(filters));
    }
    
    public FilteredTank setFilters(final Collection<Fluid> filters) {
        this.filters.clear();
        for (final Fluid fluid : filters) {
            this.filters.add(fluid.getName());
        }
        return this;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        return this.fluidMatchesFilter(fluid);
    }
    
    public boolean canDrainFluidType(final FluidStack fluid) {
        return this.fluidMatchesFilter(fluid);
    }
    
    private boolean fluidMatchesFilter(final FluidStack resource) {
        return resource != null && resource.getFluid() != null && this.filters.contains(resource.getFluid().getName());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void refreshTooltip() {
        if (this.hasFluid()) {
            super.refreshTooltip();
            return;
        }
        final ToolTip toolTip = this.getToolTip();
        toolTip.clear();
        if (GuiScreen.func_146272_n() || this.filters.size() < 5) {
            for (final String filterName : this.filters) {
                final Fluid fluidFilter = FluidRegistry.getFluid(filterName);
                EnumRarity rarity = fluidFilter.getRarity();
                if (rarity == null) {
                    rarity = EnumRarity.COMMON;
                }
                final FluidStack filterFluidStack = FluidRegistry.getFluidStack(fluidFilter.getName(), 0);
                toolTip.add(fluidFilter.getLocalizedName(filterFluidStack), rarity.field_77937_e);
            }
        }
        else {
            toolTip.add(TextFormatting.ITALIC + "<" + Translator.translateToLocal("for.gui.tooltip.tmi") + ">");
        }
        final String liquidAmount = Translator.translateToLocalFormatted("for.gui.tooltip.liquid.amount", this.getFluidAmount(), this.getCapacity());
        toolTip.add(liquidAmount);
    }
}
