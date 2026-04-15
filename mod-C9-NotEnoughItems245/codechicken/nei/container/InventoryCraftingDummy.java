// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;

public class InventoryCraftingDummy extends InventoryCrafting
{
    public InventoryCraftingDummy() {
        super((Container)new Container() {
            public boolean func_75145_c(final EntityPlayer entityplayer) {
                return true;
            }
        }, 3, 3);
    }
}
