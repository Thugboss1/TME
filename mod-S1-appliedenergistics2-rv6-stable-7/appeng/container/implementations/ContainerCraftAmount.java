// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import javax.annotation.Nonnull;
import appeng.me.helpers.PlayerSource;
import appeng.api.networking.security.IActionSource;
import net.minecraft.world.World;
import appeng.api.networking.security.IActionHost;
import appeng.api.networking.IGrid;
import appeng.api.config.SecurityPermissions;
import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotInaccessible;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.inventory.Slot;
import appeng.container.AEBaseContainer;

public class ContainerCraftAmount extends AEBaseContainer
{
    private final Slot craftingItem;
    private IAEItemStack itemToCreate;
    
    public ContainerCraftAmount(final InventoryPlayer ip, final ITerminalHost te) {
        super(ip, te);
        this.craftingItem = new SlotInaccessible((IItemHandler)new AppEngInternalInventory(null, 1), 0, 34, 53);
        this.func_75146_a(this.getCraftingItem());
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        this.verifyPermissions(SecurityPermissions.CRAFT, false);
    }
    
    public IGrid getGrid() {
        final IActionHost h = (IActionHost)this.getTarget();
        return h.getActionableNode().getGrid();
    }
    
    public World getWorld() {
        return this.getPlayerInv().field_70458_d.field_70170_p;
    }
    
    public IActionSource getActionSrc() {
        return new PlayerSource(this.getPlayerInv().field_70458_d, (IActionHost)this.getTarget());
    }
    
    public Slot getCraftingItem() {
        return this.craftingItem;
    }
    
    public IAEItemStack getItemToCraft() {
        return this.itemToCreate;
    }
    
    public void setItemToCraft(@Nonnull final IAEItemStack itemToCreate) {
        this.itemToCreate = itemToCreate;
    }
}
