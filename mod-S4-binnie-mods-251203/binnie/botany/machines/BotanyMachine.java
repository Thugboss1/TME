// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.machines;

import binnie.design.api.IDesignerType;
import binnie.botany.machines.designer.PackageDesigner;
import binnie.botany.machines.designer.Tileworker;
import forestry.api.core.ForestryAPI;
import binnie.botany.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum BotanyMachine implements IMachineType
{
    Tileworker(() -> {
        if (ForestryAPI.moduleManager.isModuleEnabled("botany", "botany.ceramic")) {
            new PackageDesigner(new Tileworker());
            return;
        }
        else {
            return null;
        }
    });
    
    private final Supplier<MachinePackage> supplier;
    
    private BotanyMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack(ModuleMachine.blockMachine, i, this.ordinal());
    }
}
