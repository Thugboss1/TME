// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleFollower;

public class ContainerNPCFollower extends ContainerNpcInterface
{
    public InventoryNPC currencyMatrix;
    public RoleFollower role;
    
    public ContainerNPCFollower(final EntityNPCInterface npc, final EntityPlayer player) {
        super(player);
        this.role = (RoleFollower)npc.roleInterface;
        this.currencyMatrix = new InventoryNPC("currency", 1, this);
        this.func_75146_a((Slot)new SlotNpcMercenaryCurrency(this.role, (IInventory)this.currencyMatrix, 0, 26, 9));
        for (int j1 = 0; j1 < 9; ++j1) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1, 8 + j1 * 18, 142));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        if (!entityplayer.field_70170_p.field_72995_K) {
            final ItemStack itemstack = this.currencyMatrix.func_70304_b(0);
            if (!NoppesUtilServer.IsItemStackNull(itemstack) && !entityplayer.field_70170_p.field_72995_K) {
                entityplayer.func_70099_a(itemstack, 0.0f);
            }
        }
    }
}
