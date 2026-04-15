// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine;

import binnie.genetics.machine.splicer.PackageSplicer;
import net.minecraft.block.Block;
import binnie.genetics.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum AdvGeneticMachine implements IMachineType
{
    Splicer((Supplier<MachinePackage>)PackageSplicer::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private AdvGeneticMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack((Block)ModuleMachine.getPackageAdvGenetic().getBlock(), i, this.ordinal());
    }
    
    public abstract static class PackageAdvGeneticBase extends GeneticMachine.PackageGeneticBase
    {
        protected PackageAdvGeneticBase(final String uid, final int flashColour, final boolean powered) {
            super(uid, flashColour);
        }
    }
}
