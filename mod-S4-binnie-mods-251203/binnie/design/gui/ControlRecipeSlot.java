// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.gui;

import binnie.core.machines.Machine;
import binnie.core.machines.component.IComponentRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.machines.TileEntityMachine;
import binnie.core.gui.minecraft.Window;
import net.minecraft.tileentity.TileEntity;
import binnie.core.gui.events.EventMouse;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.minecraft.control.ControlSlotBase;

public class ControlRecipeSlot extends ControlSlotBase
{
    public ControlRecipeSlot(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 50);
        this.addSelfEventHandler(EventMouse.Down.class, event -> {
            final TileEntity tile = (TileEntity)Window.get(this.getWidget()).getInventory();
            if (!(tile instanceof TileEntityMachine)) {
                return;
            }
            else {
                final NBTTagCompound nbt = new NBTTagCompound();
                Window.get(this.getWidget()).sendClientAction("recipe", nbt);
                return;
            }
        });
        this.setRotating();
    }
    
    @Override
    public ItemStack getItemStack() {
        final IComponentRecipe recipe = Machine.getInterface(IComponentRecipe.class, Window.get(this).getInventory());
        if (recipe != null && recipe.isRecipe()) {
            return recipe.getProduct();
        }
        return ItemStack.field_190927_a;
    }
}
