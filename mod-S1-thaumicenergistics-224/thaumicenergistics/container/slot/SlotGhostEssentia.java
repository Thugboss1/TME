// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import thaumicenergistics.util.AEUtil;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.inventory.IInventory;
import thaumicenergistics.util.EssentiaFilter;

public class SlotGhostEssentia extends SlotGhost
{
    private EssentiaFilter filter;
    
    public SlotGhostEssentia(final EssentiaFilter filter, final IInventory inventory, final int index, final int xPosition, final int yPosition, final int groupID) {
        super(inventory, index, xPosition, yPosition, groupID);
        this.filter = filter;
    }
    
    public SlotGhostEssentia(final EssentiaFilter filter, final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.filter = filter;
    }
    
    public EssentiaFilter getFilter() {
        return this.filter;
    }
    
    public Aspect getAspect() {
        return this.getFilter().getAspect(this.getSlotIndex());
    }
    
    public ItemStack func_75211_c() {
        if (this.getAspect() != null) {
            return AEUtil.getAEStackFromAspect(this.getAspect(), 0).asItemStackRepresentation();
        }
        return ItemStack.field_190927_a;
    }
}
