// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.tiles;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.core.fluids.ITankManager;
import forestry.core.tiles.ILiquidTankTile;

public class TileFarmValve extends TileFarm implements ILiquidTankTile
{
    @Override
    public ITankManager getTankManager() {
        return this.getMultiblockLogic().getController().getTankManager();
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return super.hasCapability((Capability)capability, facing) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (super.hasCapability((Capability)capability, facing)) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.getTankManager());
        }
        return null;
    }
}
