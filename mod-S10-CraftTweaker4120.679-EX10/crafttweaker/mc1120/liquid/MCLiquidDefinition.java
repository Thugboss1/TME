// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.liquid;

import java.util.Objects;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.block.IBlock;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.liquid.ILiquidStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import crafttweaker.api.liquid.ILiquidDefinition;

public class MCLiquidDefinition implements ILiquidDefinition
{
    private final Fluid fluid;
    
    public MCLiquidDefinition(final Fluid fluid) {
        this.fluid = fluid;
    }
    
    @Override
    public String getName() {
        return this.fluid.getName();
    }
    
    @Override
    public String getDisplayName() {
        return this.fluid.getLocalizedName(new FluidStack(this.fluid, 1000));
    }
    
    @Override
    public ILiquidStack asStack(final int millibuckets) {
        return new MCLiquidStack(new FluidStack(this.fluid, millibuckets));
    }
    
    @Override
    public int getLuminosity() {
        return this.fluid.getLuminosity();
    }
    
    @Override
    public void setLuminosity(final int value) {
        CraftTweakerAPI.apply(new ActionSetLuminosity(value));
    }
    
    @Override
    public int getDensity() {
        return this.fluid.getDensity();
    }
    
    @Override
    public void setDensity(final int density) {
        CraftTweakerAPI.apply(new ActionSetDensity(density));
    }
    
    @Override
    public int getTemperature() {
        return this.fluid.getTemperature();
    }
    
    @Override
    public void setTemperature(final int temperature) {
        CraftTweakerAPI.apply(new ActionSetTemperature(temperature));
    }
    
    @Override
    public int getViscosity() {
        return this.fluid.getViscosity();
    }
    
    @Override
    public void setViscosity(final int viscosity) {
        CraftTweakerAPI.apply(new ActionSetViscosity(viscosity));
    }
    
    @Override
    public boolean isGaseous() {
        return this.fluid.isGaseous();
    }
    
    @Override
    public void setGaseous(final boolean gaseous) {
        CraftTweakerAPI.apply(new ActionSetGaseous(gaseous));
    }
    
    @Override
    public IBlock getBlock() {
        return CraftTweakerMC.getBlock(this.fluid.getBlock(), 0);
    }
    
    @Override
    public Fluid getInternal() {
        return this.fluid;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCLiquidDefinition that = (MCLiquidDefinition)o;
        return Objects.equals(this.fluid, that.fluid);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.fluid);
    }
    
    private class ActionSetLuminosity implements IAction
    {
        private final int oldValue;
        private final int newValue;
        
        public ActionSetLuminosity(final int newValue) {
            this.oldValue = MCLiquidDefinition.this.getLuminosity();
            this.newValue = newValue;
        }
        
        @Override
        public void apply() {
            MCLiquidDefinition.this.fluid.setLuminosity(this.newValue);
        }
        
        @Override
        public String describe() {
            return "Setting " + MCLiquidDefinition.this.fluid.getName() + " luminosity from " + this.oldValue + " to " + this.newValue;
        }
    }
    
    private class ActionSetDensity implements IAction
    {
        private final int oldValue;
        private final int newValue;
        
        public ActionSetDensity(final int newValue) {
            this.oldValue = MCLiquidDefinition.this.getDensity();
            this.newValue = newValue;
        }
        
        @Override
        public void apply() {
            MCLiquidDefinition.this.fluid.setDensity(this.newValue);
        }
        
        @Override
        public String describe() {
            return "Setting " + MCLiquidDefinition.this.fluid.getName() + " density from " + this.oldValue + " to " + this.newValue;
        }
    }
    
    private class ActionSetTemperature implements IAction
    {
        private final int oldValue;
        private final int newValue;
        
        public ActionSetTemperature(final int newValue) {
            this.oldValue = MCLiquidDefinition.this.getTemperature();
            this.newValue = newValue;
        }
        
        @Override
        public void apply() {
            MCLiquidDefinition.this.fluid.setTemperature(this.newValue);
        }
        
        @Override
        public String describe() {
            return "Setting " + MCLiquidDefinition.this.fluid.getName() + " temperature from " + this.oldValue + " to " + this.newValue;
        }
    }
    
    private class ActionSetViscosity implements IAction
    {
        private final int oldValue;
        private final int newValue;
        
        public ActionSetViscosity(final int newValue) {
            this.oldValue = MCLiquidDefinition.this.getViscosity();
            this.newValue = newValue;
        }
        
        @Override
        public void apply() {
            MCLiquidDefinition.this.fluid.setViscosity(this.newValue);
        }
        
        @Override
        public String describe() {
            return "Setting " + MCLiquidDefinition.this.fluid.getName() + " viscosity from " + this.oldValue + " to " + this.newValue;
        }
    }
    
    private class ActionSetGaseous implements IAction
    {
        private final boolean oldValue;
        private final boolean newValue;
        
        public ActionSetGaseous(final boolean newValue) {
            this.oldValue = MCLiquidDefinition.this.isGaseous();
            this.newValue = newValue;
        }
        
        @Override
        public void apply() {
            MCLiquidDefinition.this.fluid.setGaseous(this.newValue);
        }
        
        @Override
        public String describe() {
            return "Setting " + MCLiquidDefinition.this.fluid.getName() + " gaseous from " + this.oldValue + " to " + this.newValue;
        }
    }
}
