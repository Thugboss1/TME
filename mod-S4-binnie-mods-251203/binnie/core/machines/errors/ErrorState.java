// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.errors;

import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.entity.player.InventoryPlayer;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import java.util.ArrayList;
import binnie.core.machines.inventory.SlotValidator;
import binnie.core.machines.inventory.InventorySlot;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import binnie.core.gui.minecraft.CustomSlot;
import binnie.core.machines.inventory.Validator;
import java.util.HashSet;
import binnie.core.gui.minecraft.ContainerCraftGUI;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.core.INbtWritable;
import forestry.api.core.INbtReadable;

public class ErrorState implements INbtReadable, INbtWritable
{
    private IErrorStateDefinition nameDefinition;
    private IErrorStateDefinition definition;
    private int[] data;
    private boolean itemError;
    private boolean tankError;
    private boolean powerError;
    
    public ErrorState(final IErrorStateDefinition definition) {
        this(definition, definition);
    }
    
    public ErrorState(final IErrorStateDefinition definition, final int[] data) {
        this(definition, definition, data);
    }
    
    public ErrorState(final IErrorStateDefinition definition, final int data) {
        this(definition, definition, new int[] { data });
    }
    
    public ErrorState(final IErrorStateDefinition nameDefinition, final IErrorStateDefinition definition) {
        this(nameDefinition, definition, new int[0]);
    }
    
    public ErrorState(final IErrorStateDefinition nameDefinition, final IErrorStateDefinition definition, final int[] data) {
        final EnumErrorType type = definition.getType();
        this.data = data;
        this.itemError = type.isItemError();
        this.tankError = type.isTankError();
        this.powerError = type.isPowerError();
        this.nameDefinition = nameDefinition;
        this.definition = definition;
    }
    
    public ErrorState(final NBTTagCompound nbtTagCompound) {
        this.data = new int[0];
        this.itemError = false;
        this.tankError = false;
        this.powerError = false;
        this.definition = CoreErrorCode.UNKNOWN;
        this.nameDefinition = CoreErrorCode.UNKNOWN;
        this.readFromNBT(nbtTagCompound);
    }
    
    @Override
    public String toString() {
        return this.nameDefinition.getName();
    }
    
    public String getTooltip() {
        return this.definition.getDescription();
    }
    
    public String getTooltip(final ContainerCraftGUI container) {
        final Collection<CustomSlot> slots = this.getCustomSlots(container);
        final Set<Validator<?>> validators = new HashSet<Validator<?>>();
        for (final CustomSlot slot : slots) {
            final InventorySlot inventorySlot = slot.getInventorySlot();
            if (inventorySlot != null) {
                final SlotValidator validator = inventorySlot.getValidator();
                if (validator == null) {
                    continue;
                }
                validators.add(validator);
            }
        }
        return this.definition.getDescription(validators);
    }
    
    public int[] getData() {
        return this.data;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.nameDefinition = ErrorStateRegistry.getErrorState(nbt.func_74779_i("name"));
        this.definition = ErrorStateRegistry.getErrorState(nbt.func_74779_i("desc"));
        this.data = nbt.func_74759_k("data");
        this.itemError = nbt.func_74767_n("item");
        this.tankError = nbt.func_74767_n("tank");
        this.powerError = nbt.func_74767_n("power");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("name", this.nameDefinition.getUID());
        nbt.func_74778_a("desc", this.definition.getUID());
        nbt.func_74783_a("data", this.data);
        if (this.isItemError()) {
            nbt.func_74757_a("item", true);
        }
        if (this.isTankError()) {
            nbt.func_74757_a("tank", true);
        }
        if (this.isPowerError()) {
            nbt.func_74757_a("power", true);
        }
        return nbt;
    }
    
    public boolean isItemError() {
        return this.itemError;
    }
    
    public boolean isTankError() {
        return this.tankError;
    }
    
    public boolean isPowerError() {
        return this.powerError;
    }
    
    public Collection<CustomSlot> getCustomSlots(final ContainerCraftGUI container) {
        final Collection<CustomSlot> slots = new ArrayList<CustomSlot>();
        if (this.isItemError()) {
            final IntSet slotNumbers = (IntSet)new IntArraySet(this.getData());
            for (final CustomSlot cslot : container.getCustomSlots()) {
                if (!(cslot.field_75224_c instanceof InventoryPlayer) && slotNumbers.contains(cslot.getSlotIndex())) {
                    slots.add(cslot);
                }
            }
        }
        return slots;
    }
}
