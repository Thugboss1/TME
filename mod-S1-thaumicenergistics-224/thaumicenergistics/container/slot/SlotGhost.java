// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotGhost extends Slot implements ISlotOptional
{
    private boolean slotEnabled;
    private int groupID;
    
    public SlotGhost(final IInventory inventory, final int index, final int xPosition, final int yPosition, final int groupID) {
        this(inventory, index, xPosition, yPosition);
        this.groupID = groupID;
    }
    
    public SlotGhost(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.slotEnabled = true;
        this.groupID = 0;
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_111238_b() {
        return this.isSlotEnabled();
    }
    
    public boolean isSlotEnabled() {
        return this.slotEnabled;
    }
    
    public void setSlotEnabled(final boolean enabled) {
        this.slotEnabled = enabled;
    }
    
    public int getSlotGroup() {
        return this.groupID;
    }
}
