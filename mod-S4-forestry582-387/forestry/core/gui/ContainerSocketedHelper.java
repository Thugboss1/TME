// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import forestry.core.circuits.ISolderingIron;
import forestry.core.network.packets.PacketSolderingIronClick;
import forestry.api.circuits.ICircuitBoard;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketSocketUpdate;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketChipsetClick;
import forestry.core.circuits.ISocketable;
import net.minecraft.tileentity.TileEntity;

public class ContainerSocketedHelper<T extends TileEntity & ISocketable> implements IContainerSocketed
{
    private final T tile;
    
    public ContainerSocketedHelper(final T tile) {
        this.tile = tile;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleChipsetClick(final int slot) {
        NetworkUtil.sendToServer(new PacketChipsetClick(slot));
    }
    
    @Override
    public void handleChipsetClickServer(final int slot, final EntityPlayerMP player, final ItemStack itemstack) {
        if (!this.tile.getSocket(slot).func_190926_b()) {
            return;
        }
        if (!ChipsetManager.circuitRegistry.isChipset(itemstack)) {
            return;
        }
        final ICircuitBoard circuitBoard = ChipsetManager.circuitRegistry.getCircuitBoard(itemstack);
        if (circuitBoard == null) {
            return;
        }
        if (!this.tile.getSocketType().equals(circuitBoard.getSocketType())) {
            return;
        }
        final ItemStack toSocket = itemstack.func_77946_l();
        toSocket.func_190920_e(1);
        this.tile.setSocket(slot, toSocket);
        final ItemStack stack = player.field_71071_by.func_70445_o();
        stack.func_190918_g(1);
        player.func_71113_k();
        final PacketSocketUpdate packet = new PacketSocketUpdate((T)this.tile);
        NetworkUtil.sendToPlayer(packet, (EntityPlayer)player);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleSolderingIronClick(final int slot) {
        NetworkUtil.sendToServer(new PacketSolderingIronClick(slot));
    }
    
    @Override
    public void handleSolderingIronClickServer(final int slot, final EntityPlayerMP player, final ItemStack itemstack) {
        final ItemStack socket = this.tile.getSocket(slot);
        if (socket.func_190926_b() || !(itemstack.func_77973_b() instanceof ISolderingIron)) {
            return;
        }
        if (!InventoryUtil.stowInInventory(socket, (IInventory)player.field_71071_by, false)) {
            return;
        }
        this.tile.setSocket(slot, ItemStack.field_190927_a);
        InventoryUtil.stowInInventory(socket, (IInventory)player.field_71071_by, true);
        itemstack.func_77972_a(1, (EntityLivingBase)player);
        player.func_71113_k();
        final PacketSocketUpdate packet = new PacketSocketUpdate((T)this.tile);
        NetworkUtil.sendToPlayer(packet, (EntityPlayer)player);
    }
}
