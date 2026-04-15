// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.guisync.GuiSync;
import appeng.api.implementations.guiobjects.INetworkTool;
import appeng.container.AEBaseContainer;

public class ContainerNetworkTool extends AEBaseContainer
{
    private final INetworkTool toolInv;
    @GuiSync(1)
    public boolean facadeMode;
    
    public ContainerNetworkTool(final InventoryPlayer ip, final INetworkTool te) {
        super(ip, null, null);
        this.toolInv = te;
        this.lockPlayerInventorySlot(ip.field_70461_c);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.UPGRADES, te.getInventory(), y * 3 + x, 62 + x * 18, 19 + y * 18, this.getInventoryPlayer()));
            }
        }
        this.bindPlayerInventory(ip, 0, 84);
    }
    
    public void toggleFacadeMode() {
        final NBTTagCompound data = Platform.openNbtData(this.toolInv.getItemStack());
        data.func_74757_a("hideFacades", !data.func_74767_n("hideFacades"));
        this.func_75142_b();
    }
    
    @Override
    public void func_75142_b() {
        final ItemStack currentItem = this.getPlayerInv().func_70448_g();
        if (currentItem != this.toolInv.getItemStack()) {
            if (!currentItem.func_190926_b()) {
                if (ItemStack.func_179545_c(this.toolInv.getItemStack(), currentItem)) {
                    this.getPlayerInv().func_70299_a(this.getPlayerInv().field_70461_c, this.toolInv.getItemStack());
                }
                else {
                    this.setValidContainer(false);
                }
            }
            else {
                this.setValidContainer(false);
            }
        }
        if (this.isValidContainer()) {
            final NBTTagCompound data = Platform.openNbtData(currentItem);
            this.setFacadeMode(data.func_74767_n("hideFacades"));
        }
        super.func_75142_b();
    }
    
    public boolean isFacadeMode() {
        return this.facadeMode;
    }
    
    private void setFacadeMode(final boolean facadeMode) {
        this.facadeMode = facadeMode;
    }
}
