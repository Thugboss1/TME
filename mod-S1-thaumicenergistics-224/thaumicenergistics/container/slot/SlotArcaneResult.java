// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.container.ICraftingContainer;

public class SlotArcaneResult extends ThESlot
{
    private ICraftingContainer container;
    private EntityPlayer player;
    
    public SlotArcaneResult(final ICraftingContainer container, final EntityPlayer player, final int index, final int xPosition, final int yPosition) {
        super(container.getInventory("result"), index, xPosition, yPosition);
        this.player = player;
        this.container = container;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    @Override
    public void func_75215_d(final ItemStack stack) {
        super.func_75215_d(stack);
    }
}
