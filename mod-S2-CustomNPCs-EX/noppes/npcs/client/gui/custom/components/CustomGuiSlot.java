// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom.components;

import net.minecraft.client.Minecraft;
import noppes.npcs.client.gui.custom.GuiCustom;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class CustomGuiSlot extends Slot
{
    boolean clientSide;
    
    public CustomGuiSlot(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final boolean clientSide) {
        super(inventoryIn, index, xPosition, yPosition);
        this.clientSide = clientSide;
    }
    
    public void func_75218_e() {
        if (this.clientSide) {
            ((GuiCustom)Minecraft.func_71410_x().field_71462_r).slotChange(this);
        }
        super.func_75218_e();
    }
}
