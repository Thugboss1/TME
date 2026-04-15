// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines.transmission;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraft.tileentity.TileEntity;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraftforge.energy.IEnergyStorage;
import java.util.LinkedList;
import binnie.extrabees.machines.TileExtraBeeAlveary;
import binnie.core.machines.Machine;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import binnie.extrabees.utils.ComponentBeeModifier;

public class ComponentTransmission extends ComponentBeeModifier implements IBeeModifier, IBeeListener
{
    public ComponentTransmission(final Machine machine) {
        super(machine);
    }
    
    public void onUpdate() {
        super.onUpdate();
        int energy = this.getUtil().getPoweredMachine().getEnergyStored();
        if (energy == 0) {
            return;
        }
        final TileExtraBeeAlveary tile = (TileExtraBeeAlveary)this.getMachine().getTileEntity();
        final List<IEnergyStorage> handlers = new LinkedList<IEnergyStorage>();
        for (final IMultiblockComponent component : tile.getAlvearyBlocks()) {
            if (!(component instanceof TileEntity)) {
                continue;
            }
            final TileEntity alvearyTile = (TileEntity)component;
            if (alvearyTile == tile || !alvearyTile.hasCapability(CapabilityEnergy.ENERGY, EnumFacing.NORTH)) {
                continue;
            }
            handlers.add((IEnergyStorage)alvearyTile.getCapability(CapabilityEnergy.ENERGY, EnumFacing.NORTH));
        }
        if (handlers.isEmpty()) {
            return;
        }
        final int maxOutput = 500;
        int output = energy / handlers.size();
        if (output > 500) {
            output = 500;
        }
        if (output < 1) {
            output = 1;
        }
        for (final IEnergyStorage handler : handlers) {
            final int recieved = handler.receiveEnergy(output, false);
            this.getUtil().getPoweredMachine().receiveEnergy(-recieved, false);
            energy = this.getUtil().getPoweredMachine().getEnergyStored();
            if (energy <= 0) {
                return;
            }
        }
    }
}
