// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.part;

import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import thaumicenergistics.part.PartSharedEssentiaBus;
import thaumicenergistics.part.PartEssentiaStorageBus;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerEssentiaStorageBus extends ContainerSharedEssentiaBus
{
    public ContainerEssentiaStorageBus(final EntityPlayer player, final PartEssentiaStorageBus part) {
        super(player, part);
        this.bindContainerInventory(this.getEssentiaFilter(), (IInventory)new InventoryBasic("null", false, 63), 8, 29, 7, 9);
        this.bindUpgradesInventory(this.part.getInventoryByName("upgrades"), 187, 8, 5);
        this.bindPlayerInventory((IItemHandler)new PlayerMainInvWrapper(player.field_71071_by), 0, 167);
    }
    
    @Override
    protected int calculateSlotGroup(final int index) {
        if (index < 18) {
            return 0;
        }
        if (index < 27) {
            return 1;
        }
        if (index < 36) {
            return 2;
        }
        if (index < 45) {
            return 3;
        }
        if (index < 54) {
            return 4;
        }
        if (index < 63) {
            return 5;
        }
        return 0;
    }
}
