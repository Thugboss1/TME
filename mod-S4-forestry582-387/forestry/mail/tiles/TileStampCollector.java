// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.tiles;

import forestry.mail.gui.ContainerStampCollector;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.mail.gui.GuiStampCollector;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import forestry.core.utils.InventoryUtil;
import forestry.api.mail.IStamps;
import forestry.api.mail.PostManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.mail.inventory.InventoryStampCollector;
import net.minecraft.inventory.IInventory;
import forestry.core.tiles.TileBase;

public class TileStampCollector extends TileBase implements IInventory
{
    public TileStampCollector() {
        this.setInternalInventory(new InventoryStampCollector(this));
    }
    
    public void updateServerSide() {
        if (!this.updateOnInterval(20)) {
            return;
        }
        ItemStack stamp = null;
        final IInventoryAdapter inventory = this.getInternalInventory();
        if (inventory.func_70301_a(0).func_190926_b()) {
            stamp = PostManager.postRegistry.getPostOffice(this.field_145850_b).getAnyStamp(1);
        }
        else {
            final ItemStack filter = inventory.func_70301_a(0);
            if (filter.func_77973_b() instanceof IStamps) {
                stamp = PostManager.postRegistry.getPostOffice(this.field_145850_b).getAnyStamp(((IStamps)filter.func_77973_b()).getPostage(filter), 1);
            }
        }
        if (stamp == null) {
            return;
        }
        InventoryUtil.stowInInventory(stamp, (IInventory)inventory, true, 1, 27);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiStampCollector(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerStampCollector(player.field_71071_by, this);
    }
}
