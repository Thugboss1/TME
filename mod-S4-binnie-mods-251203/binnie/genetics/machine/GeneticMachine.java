// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine;

import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.genetics.machine.inoculator.PackageInoculator;
import binnie.genetics.machine.polymeriser.PackagePolymeriser;
import binnie.genetics.machine.sequencer.PackageSequencer;
import binnie.genetics.machine.isolator.PackageIsolator;
import net.minecraft.block.Block;
import binnie.genetics.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum GeneticMachine implements IMachineType
{
    Isolator((Supplier<MachinePackage>)PackageIsolator::new), 
    Sequencer((Supplier<MachinePackage>)PackageSequencer::new), 
    Polymeriser((Supplier<MachinePackage>)PackagePolymeriser::new), 
    Inoculator((Supplier<MachinePackage>)PackageInoculator::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private GeneticMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack((Block)ModuleMachine.getPackageGenetic().getBlock(), i, this.ordinal());
    }
    
    public abstract static class PackageGeneticBase extends MachinePackage
    {
        private final int colour;
        
        protected PackageGeneticBase(final String uid, final int flashColour) {
            super(uid);
            this.colour = flashColour;
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileEntityMachine(this);
        }
    }
}
