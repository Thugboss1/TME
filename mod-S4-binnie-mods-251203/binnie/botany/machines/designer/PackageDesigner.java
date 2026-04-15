// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.machines.designer;

import binnie.core.machines.inventory.InventorySlot;
import binnie.design.gui.ComponentDesignerRecipe;
import binnie.design.gui.SlotValidatorDesignMaterial;
import net.minecraft.item.ItemStack;
import binnie.core.machines.inventory.Validator;
import binnie.design.gui.SlotValidatorDesignAdhesive;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.IMachine;
import binnie.core.machines.inventory.ComponentInventorySlots;
import binnie.botany.gui.BotanyGUI;
import binnie.botany.machines.ComponentBotanyGUI;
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
        new ComponentBotanyGUI(machine, BotanyGUI.TILEWORKER);
        final ComponentInventorySlots inventory = new ComponentInventorySlots(machine);
        final InventorySlot mortarSlot = inventory.addSlot(0, new ResourceLocation("botany", "gui.slot.mortar"));
        mortarSlot.setValidator(new SlotValidatorDesignAdhesive(this.type));
        final InventorySlot ceramicSlot1 = inventory.addSlot(1, new ResourceLocation("botany", "gui.slot.ceramic"));
        ceramicSlot1.setValidator(new SlotValidatorDesignMaterial(this.type));
        final InventorySlot ceramicSlot2 = inventory.addSlot(2, new ResourceLocation("botany", "gui.slot.ceramic"));
        ceramicSlot2.setValidator(new SlotValidatorDesignMaterial(this.type));
        new ComponentDesignerRecipe(machine, this.type);
    }
}
