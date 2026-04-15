// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.kitchen;

import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.extratrees.modules.ModuleKitchen;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum KitchenMachine implements IMachineType
{
    Worktop(() -> null), 
    Cupboard(() -> null), 
    BottleRack((Supplier<MachinePackage>)binnie.extratrees.kitchen.BottleRack.PackageBottleRack::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private KitchenMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack(ModuleKitchen.blockKitchen, i, this.ordinal());
    }
    
    public abstract static class PackageKitchenMachine extends MachinePackage
    {
        protected PackageKitchenMachine(final String uid) {
            super(uid);
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileEntityMachine(this);
        }
    }
}
