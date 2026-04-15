// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;

public final class InventoryCraftingFalse extends InventoryCrafting
{
    private static final NullContainer nullContainer;
    
    public InventoryCraftingFalse(final int width, final int height) {
        super((Container)InventoryCraftingFalse.nullContainer, width, height);
    }
    
    static {
        nullContainer = new NullContainer();
    }
    
    public static class NullContainer extends Container
    {
        public void func_75130_a(final IInventory inventory) {
        }
        
        public boolean func_75145_c(final EntityPlayer player) {
            return false;
        }
    }
}
