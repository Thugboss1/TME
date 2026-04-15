// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import binnie.core.util.I18N;
import binnie.core.ModId;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidStack;

public class TankSlot extends BaseSlot<FluidStack>
{
    private final FluidTank tank;
    
    @Deprecated
    public TankSlot(final int index, final String name, final int capacity) {
        this(index, new ResourceLocation("binniecore", "gui.tank." + name), capacity);
    }
    
    public TankSlot(final int index, final ResourceLocation name, final int capacity) {
        super(index, name);
        this.tank = new FluidTank(capacity);
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        final FluidStack liquid = FluidStack.loadFluidStackFromNBT(compound);
        this.setContent(liquid);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        if (this.getContent() != null) {
            this.getContent().writeToNBT(compound);
        }
        return compound;
    }
    
    @Override
    public FluidStack getContent() {
        return this.tank.getFluid();
    }
    
    private void setContent(@Nullable final FluidStack stack) {
        this.tank.setFluid(stack);
    }
    
    public FluidTank getTank() {
        return this.tank;
    }
    
    @Override
    public String getName() {
        final Validator<FluidStack> validator = this.getValidator();
        if (validator != null) {
            return I18N.localise(ModId.CORE, "gui.tank.validated", validator.getTooltip());
        }
        if (this.unlocLocation == null) {
            return "";
        }
        return I18N.localise(this.unlocLocation);
    }
}
