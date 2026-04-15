// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.PlayerDataController;
import noppes.npcs.NpcMiscInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import noppes.npcs.controllers.data.PlayerBankData;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerNPCBankInterface extends ContainerNpcInterface
{
    public InventoryNPC currencyMatrix;
    private EntityPlayer player;
    public SlotNpcBankCurrency currency;
    public int slot;
    public int bankid;
    private PlayerBankData data;
    
    public ContainerNPCBankInterface(final EntityPlayer player, final int slot, final int bankid) {
        super(player);
        this.slot = 0;
        this.bankid = bankid;
        this.slot = slot;
        this.player = player;
        this.currencyMatrix = new InventoryNPC("currency", 1, this);
        if (!this.isAvailable() || this.canBeUpgraded()) {
            this.func_75146_a((Slot)(this.currency = new SlotNpcBankCurrency(this, (IInventory)this.currencyMatrix, 0, 80, 29)));
        }
        NpcMiscInventory items = new NpcMiscInventory(54);
        if (!player.field_70170_p.field_72995_K) {
            this.data = PlayerDataController.instance.getBankData(player, bankid);
            items = this.data.getBankOrDefault(bankid).itemSlots.get(slot);
        }
        int xOffset = this.xOffset();
        for (int j = 0; j < this.getRowNumber(); ++j) {
            for (int i1 = 0; i1 < 9; ++i1) {
                final int id = i1 + j * 9;
                this.func_75146_a(new Slot((IInventory)items, id, 8 + i1 * 18, 17 + xOffset + j * 18));
            }
        }
        if (this.isUpgraded()) {
            xOffset += 54;
        }
        for (int k = 0; k < 3; ++k) {
            for (int j2 = 0; j2 < 9; ++j2) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j2 + k * 9 + 9, 8 + j2 * 18, 86 + xOffset + k * 18));
            }
        }
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, l, 8 + l * 18, 144 + xOffset));
        }
    }
    
    public synchronized void setCurrency(final ItemStack item) {
        this.currency.item = item;
    }
    
    public int getRowNumber() {
        return 0;
    }
    
    public int xOffset() {
        return 0;
    }
    
    public void func_75130_a(final IInventory inv) {
    }
    
    public boolean isAvailable() {
        return false;
    }
    
    public boolean isUpgraded() {
        return false;
    }
    
    public boolean canBeUpgraded() {
        return false;
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        if (!entityplayer.field_70170_p.field_72995_K) {
            final ItemStack var3 = this.currencyMatrix.func_70301_a(0);
            this.currencyMatrix.func_70299_a(0, ItemStack.field_190927_a);
            if (!NoppesUtilServer.IsItemStackNull(var3)) {
                entityplayer.func_71019_a(var3, false);
            }
        }
    }
}
