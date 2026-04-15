// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine;

import binnie.genetics.machine.acclimatiser.PackageAcclimatiser;
import binnie.genetics.machine.genepool.PackageGenepool;
import binnie.genetics.machine.incubator.PackageIncubator;
import binnie.genetics.machine.analyser.PackageAnalyser;
import binnie.genetics.machine.lab.PackageLabMachine;
import net.minecraft.block.Block;
import binnie.genetics.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum LaboratoryMachine implements IMachineType
{
    LabMachine((Supplier<MachinePackage>)PackageLabMachine::new), 
    Analyser((Supplier<MachinePackage>)PackageAnalyser::new), 
    Incubator((Supplier<MachinePackage>)PackageIncubator::new), 
    Genepool((Supplier<MachinePackage>)PackageGenepool::new), 
    Acclimatiser((Supplier<MachinePackage>)PackageAcclimatiser::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private LaboratoryMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int amount) {
        return new ItemStack((Block)ModuleMachine.getPackageLabMachine().getBlock(), amount, this.ordinal());
    }
}
