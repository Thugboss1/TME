// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.fluids;

import forestry.core.utils.Translator;
import net.minecraft.item.EnumRarity;
import forestry.core.network.PacketBufferForestry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.network.IStreamable;
import net.minecraftforge.fluids.FluidTank;

public class StandardTank extends FluidTank implements IStreamable
{
    private static final int DEFAULT_COLOR = 16777215;
    private ITankUpdateHandler tankUpdateHandler;
    private int tankIndex;
    @SideOnly(Side.CLIENT)
    @Nullable
    protected ToolTip toolTip;
    
    public StandardTank(final int capacity, final boolean canFill, final boolean canDrain) {
        super(capacity);
        this.tankUpdateHandler = FakeTankUpdateHandler.instance;
        this.setCanFill(canFill);
        this.setCanDrain(canDrain);
    }
    
    public StandardTank(final int capacity) {
        super(capacity);
        this.tankUpdateHandler = FakeTankUpdateHandler.instance;
    }
    
    public void setTankIndex(final int index) {
        this.tankIndex = index;
    }
    
    public void setTankUpdateHandler(final TankManager tankUpdateHandler) {
        this.tankUpdateHandler = tankUpdateHandler;
    }
    
    public int getTankIndex() {
        return this.tankIndex;
    }
    
    public int getColor() {
        final Fluid f = this.getFluidType();
        if (f == null) {
            return 16777215;
        }
        return f.getColor(this.getFluid());
    }
    
    public boolean isEmpty() {
        return this.getFluid() == null || this.getFluid().amount <= 0;
    }
    
    public boolean isFull() {
        return this.getFluid() != null && this.getFluid().amount == this.getCapacity();
    }
    
    public int getRemainingSpace() {
        return this.capacity - this.getFluidAmount();
    }
    
    @Nullable
    public Fluid getFluidType() {
        return (this.getFluid() != null) ? this.getFluid().getFluid() : null;
    }
    
    public int fillInternal(final FluidStack resource, final boolean doFill) {
        final int filled = super.fillInternal(resource, doFill);
        if (doFill && filled > 0) {
            this.tankUpdateHandler.updateTankLevels(this);
        }
        return filled;
    }
    
    @Nullable
    public FluidStack drainInternal(final int maxDrain, final boolean doDrain) {
        final FluidStack drained = super.drainInternal(maxDrain, doDrain);
        if (doDrain && drained != null && drained.amount > 0) {
            this.tankUpdateHandler.updateTankLevels(this);
        }
        return drained;
    }
    
    public String toString() {
        return String.format("Tank: %s, %d/%d", (this.fluid != null && this.fluid.getFluid() != null) ? this.fluid.getFluid().getName() : "Empty", this.getFluidAmount(), this.getCapacity());
    }
    
    protected boolean hasFluid() {
        final FluidStack fluid = this.getFluid();
        return fluid != null && fluid.amount > 0 && fluid.getFluid() != null;
    }
    
    public void writeData(final PacketBufferForestry data) {
        data.writeFluidStack(this.fluid);
    }
    
    public void readData(final PacketBufferForestry data) {
        this.fluid = data.readFluidStack();
    }
    
    @SideOnly(Side.CLIENT)
    public ToolTip getToolTip() {
        if (this.toolTip == null) {
            this.toolTip = new TankToolTip(this);
        }
        return this.toolTip;
    }
    
    @SideOnly(Side.CLIENT)
    protected void refreshTooltip() {
        final ToolTip toolTip = this.getToolTip();
        toolTip.clear();
        int amount = 0;
        final FluidStack fluidStack = this.getFluid();
        if (fluidStack != null) {
            final Fluid fluidType = fluidStack.getFluid();
            EnumRarity rarity = fluidType.getRarity();
            if (rarity == null) {
                rarity = EnumRarity.COMMON;
            }
            toolTip.add(fluidType.getLocalizedName(this.getFluid()), rarity.field_77937_e);
            amount = this.getFluid().amount;
        }
        final String liquidAmount = Translator.translateToLocalFormatted("for.gui.tooltip.liquid.amount", amount, this.getCapacity());
        toolTip.add(liquidAmount);
    }
    
    @SideOnly(Side.CLIENT)
    private static class TankToolTip extends ToolTip
    {
        private final StandardTank standardTank;
        
        public TankToolTip(final StandardTank standardTank) {
            this.standardTank = standardTank;
        }
        
        @Override
        public void refresh() {
            this.standardTank.refreshTooltip();
        }
    }
}
