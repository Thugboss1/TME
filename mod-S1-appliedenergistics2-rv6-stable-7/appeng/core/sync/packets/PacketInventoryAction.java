// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.item.ItemStack;
import appeng.core.AppEng;
import net.minecraft.tileentity.TileEntity;
import appeng.container.ContainerOpenContext;
import appeng.container.implementations.ContainerCraftAmount;
import appeng.core.sync.GuiBridge;
import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import appeng.util.Platform;
import java.io.IOException;
import appeng.util.item.AEItemStack;
import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEItemStack;
import appeng.helpers.InventoryAction;
import appeng.core.sync.AppEngPacket;

public class PacketInventoryAction extends AppEngPacket
{
    private final InventoryAction action;
    private final int slot;
    private final long id;
    private final IAEItemStack slotItem;
    
    public PacketInventoryAction(final ByteBuf stream) throws IOException {
        this.action = InventoryAction.values()[stream.readInt()];
        this.slot = stream.readInt();
        this.id = stream.readLong();
        final boolean hasItem = stream.readBoolean();
        if (hasItem) {
            this.slotItem = AEItemStack.fromPacket(stream);
        }
        else {
            this.slotItem = null;
        }
    }
    
    public PacketInventoryAction(final InventoryAction action, final int slot, final IAEItemStack slotItem) throws IOException {
        if (Platform.isClient()) {
            throw new IllegalStateException("invalid packet, client cannot post inv actions with stacks.");
        }
        this.action = action;
        this.slot = slot;
        this.id = 0L;
        this.slotItem = slotItem;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(action.ordinal());
        data.writeInt(slot);
        data.writeLong(this.id);
        if (slotItem == null) {
            data.writeBoolean(false);
        }
        else {
            data.writeBoolean(true);
            slotItem.writeToPacket(data);
        }
        this.configureWrite(data);
    }
    
    public PacketInventoryAction(final InventoryAction action, final int slot, final long id) {
        this.action = action;
        this.slot = slot;
        this.id = id;
        this.slotItem = null;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(action.ordinal());
        data.writeInt(slot);
        data.writeLong(id);
        data.writeBoolean(false);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final EntityPlayerMP sender = (EntityPlayerMP)player;
        if (sender.field_71070_bA instanceof AEBaseContainer) {
            final AEBaseContainer baseContainer = (AEBaseContainer)sender.field_71070_bA;
            if (this.action == InventoryAction.AUTO_CRAFT) {
                final ContainerOpenContext context = baseContainer.getOpenContext();
                if (context != null) {
                    final TileEntity te = context.getTile();
                    Platform.openGUI((EntityPlayer)sender, te, baseContainer.getOpenContext().getSide(), GuiBridge.GUI_CRAFTING_AMOUNT);
                    if (sender.field_71070_bA instanceof ContainerCraftAmount) {
                        final ContainerCraftAmount cca = (ContainerCraftAmount)sender.field_71070_bA;
                        if (baseContainer.getTargetStack() != null) {
                            cca.getCraftingItem().func_75215_d(baseContainer.getTargetStack().asItemStackRepresentation());
                            cca.setItemToCraft(baseContainer.getTargetStack());
                        }
                        cca.func_75142_b();
                    }
                }
            }
            else {
                baseContainer.doAction(sender, this.action, this.slot, this.id);
            }
        }
    }
    
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        if (this.action == InventoryAction.UPDATE_HAND) {
            if (this.slotItem == null) {
                AppEng.proxy.getPlayers().get(0).field_71071_by.func_70437_b(ItemStack.field_190927_a);
            }
            else {
                AppEng.proxy.getPlayers().get(0).field_71071_by.func_70437_b(this.slotItem.createItemStack());
            }
        }
    }
}
