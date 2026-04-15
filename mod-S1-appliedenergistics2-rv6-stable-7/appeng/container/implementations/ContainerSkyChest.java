// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotNormal;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.tile.storage.TileSkyChest;
import appeng.container.AEBaseContainer;

public class ContainerSkyChest extends AEBaseContainer
{
    private final TileSkyChest chest;
    
    public ContainerSkyChest(final InventoryPlayer ip, final TileSkyChest chest) {
        super(ip, chest, null);
        this.chest = chest;
        for (int y = 0; y < 4; ++y) {
            for (int x = 0; x < 9; ++x) {
                this.func_75146_a(new SlotNormal(this.chest.getInternalInventory(), y * 9 + x, 8 + 18 * x, 24 + 18 * y));
            }
        }
        this.chest.openInventory(ip.field_70458_d);
        this.bindPlayerInventory(ip, 0, 113);
    }
    
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        super.func_75134_a(par1EntityPlayer);
        this.chest.closeInventory(par1EntityPlayer);
    }
}
