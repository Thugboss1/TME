// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.part;

import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import thaumicenergistics.part.PartSharedEssentiaBus;
import thaumicenergistics.part.PartEssentiaExportBus;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerEssentiaExportBus extends ContainerSharedEssentiaBus
{
    public ContainerEssentiaExportBus(final EntityPlayer player, final PartEssentiaExportBus part) {
        super(player, part);
        this.bindContainerInventory(this.getEssentiaFilter(), (IInventory)new InventoryBasic("null", false, 9), 62, 22, 3, 3);
        this.bindUpgradesInventory(this.part.getInventoryByName("upgrades"), 187, 8, 4);
        this.bindPlayerInventory((IItemHandler)new PlayerMainInvWrapper(player.field_71071_by), 0, 100);
    }
    
    @Override
    protected int calculateSlotGroup(final int index) {
        switch (index) {
            case 1:
            case 3:
            case 5:
            case 7: {
                return 1;
            }
            case 0:
            case 2:
            case 6:
            case 8: {
                return 2;
            }
            default: {
                return 0;
            }
        }
    }
}
