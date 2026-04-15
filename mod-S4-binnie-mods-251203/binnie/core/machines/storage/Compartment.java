// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import binnie.core.BinnieCore;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

enum Compartment implements IMachineType
{
    Compartment((Supplier<MachinePackage>)StandardCompartment.PackageCompartment::new), 
    CompartmentCopper((Supplier<MachinePackage>)StandardCompartment.PackageCompartmentCopper::new), 
    CompartmentBronze((Supplier<MachinePackage>)StandardCompartment.PackageCompartmentBronze::new), 
    CompartmentIron((Supplier<MachinePackage>)StandardCompartment.PackageCompartmentIron::new), 
    CompartmentGold((Supplier<MachinePackage>)StandardCompartment.PackageCompartmentGold::new), 
    CompartmentDiamond((Supplier<MachinePackage>)StandardCompartment.PackageCompartmentDiamond::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private Compartment(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack((Block)BinnieCore.getPackageCompartment().getBlock(), i, this.ordinal());
    }
    
    public abstract static class PackageCompartment extends MachinePackage
    {
        protected PackageCompartment(final String uid) {
            super(uid);
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileEntityMachine(this);
        }
    }
}
