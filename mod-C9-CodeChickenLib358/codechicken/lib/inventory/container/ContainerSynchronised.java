// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import java.util.Collections;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.Container;
import codechicken.lib.packet.PacketCustom;
import java.util.ArrayList;

public abstract class ContainerSynchronised extends ContainerExtended
{
    private ArrayList<IContainerSyncVar> syncVars;
    
    public ContainerSynchronised() {
        this.syncVars = new ArrayList<IContainerSyncVar>();
    }
    
    public abstract PacketCustom createSyncPacket();
    
    public final void func_75142_b() {
        super.func_75142_b();
        for (int i = 0; i < this.syncVars.size(); ++i) {
            final IContainerSyncVar var = this.syncVars.get(i);
            if (var.changed()) {
                final PacketCustom packet = this.createSyncPacket();
                packet.writeByte(i);
                var.writeChange(packet);
                this.sendContainerPacket(packet);
                var.reset();
            }
        }
    }
    
    @Override
    public void sendContainerAndContentsToPlayer(final Container container, final NonNullList<ItemStack> list, final List<EntityPlayerMP> playerCrafters) {
        super.sendContainerAndContentsToPlayer(container, list, playerCrafters);
        for (int i = 0; i < this.syncVars.size(); ++i) {
            final IContainerSyncVar var = this.syncVars.get(i);
            final PacketCustom packet = this.createSyncPacket();
            packet.writeByte(i);
            var.writeChange(packet);
            var.reset();
            for (final EntityPlayerMP player : playerCrafters) {
                packet.sendToPlayer((EntityPlayer)player);
            }
        }
    }
    
    public void addSyncVar(final IContainerSyncVar var) {
        this.syncVars.add(var);
    }
    
    @Override
    public final void handleOutputPacket(final PacketCustom packet) {
        this.syncVars.get(packet.readUByte()).readChange(packet);
    }
    
    public List<IContainerSyncVar> getSyncedVars() {
        return Collections.unmodifiableList((List<? extends IContainerSyncVar>)this.syncVars);
    }
}
