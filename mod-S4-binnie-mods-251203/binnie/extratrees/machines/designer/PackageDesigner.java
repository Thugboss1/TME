// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.designer;

import binnie.design.gui.ComponentDesignerRecipe;
import binnie.design.gui.SlotValidatorDesignMaterial;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.design.gui.SlotValidatorDesignAdhesive;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.extratrees.gui.ExtraTreesGUID;
import binnie.extratrees.machines.ExtraTreeMachine;
import binnie.core.machines.Machine;
import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.design.api.IDesignerType;
import binnie.core.gui.minecraft.IMachineInformation;
import binnie.core.machines.MachinePackage;

public final class PackageDesigner extends MachinePackage implements IMachineInformation
{
    private final IDesignerType type;
    
    public PackageDesigner(final IDesignerType type) {
        super(type.getName());
        this.type = type;
    }
    
    @Override
    public TileEntity createTileEntity() {
        return new TileEntityMachine(this);
    }
    
    @Override
    public void createMachine(final Machine machine) {
        new ExtraTreeMachine.ComponentExtraTreeGUI(machine, ExtraTreesGUID.WOODWORKER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        inventory.addSlot(0, this.getSlotRL("polish")).setValidator(new SlotValidatorDesignAdhesive(this.type));
        inventory.addSlot(1, this.getSlotRL("wood")).setValidator(new SlotValidatorDesignMaterial(this.type));
        inventory.addSlot(2, this.getSlotRL("wood")).setValidator(new SlotValidatorDesignMaterial(this.type));
        new ComponentDesignerRecipe(machine, this.type);
    }
}
