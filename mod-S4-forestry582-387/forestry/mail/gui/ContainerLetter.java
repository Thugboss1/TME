// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.api.mail.ITradeStation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketServer;
import forestry.mail.network.packets.PacketLetterTextSet;
import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.mail.network.packets.PacketLetterInfoResponse;
import forestry.core.utils.Log;
import java.util.Iterator;
import forestry.api.mail.IPostalCarrier;
import forestry.api.mail.PostManager;
import forestry.api.mail.IMailAddress;
import forestry.api.mail.ILetter;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import forestry.api.mail.ITradeStationInfo;
import forestry.api.mail.EnumAddressee;
import forestry.mail.inventory.ItemInventoryLetter;
import forestry.core.gui.ContainerItemInventory;

public class ContainerLetter extends ContainerItemInventory<ItemInventoryLetter> implements ILetterInfoReceiver
{
    private EnumAddressee carrierType;
    @Nullable
    private ITradeStationInfo tradeInfo;
    
    public ContainerLetter(final EntityPlayer player, final ItemInventoryLetter inventory) {
        super(inventory, player.field_71071_by, 17, 145);
        this.carrierType = EnumAddressee.PLAYER;
        this.tradeInfo = null;
        for (int i = 0; i < 4; ++i) {
            this.func_75146_a(new SlotFiltered((T)inventory, 18 + i, 150, 14 + i * 19).setStackLimit(1));
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new SlotFiltered((T)inventory, 0 + j + i * 9, 17 + j * 18, 98 + i * 18));
            }
        }
        if (!player.field_70170_p.field_72995_K && inventory.getLetter().isProcessed()) {
            inventory.onLetterOpened();
        }
        final ILetter letter = inventory.getLetter();
        final IMailAddress recipient = letter.getRecipient();
        if (recipient != null) {
            this.carrierType = recipient.getType();
        }
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        if (!entityplayer.field_70170_p.field_72995_K) {
            final ILetter letter = ((ItemInventoryLetter)this.inventory).getLetter();
            if (!letter.isProcessed()) {
                final IMailAddress sender = PostManager.postRegistry.getMailAddress(entityplayer.func_146103_bH());
                letter.setSender(sender);
            }
        }
        ((ItemInventoryLetter)this.inventory).onLetterClosed();
        super.func_75134_a(entityplayer);
    }
    
    public ILetter getLetter() {
        return ((ItemInventoryLetter)this.inventory).getLetter();
    }
    
    public void setCarrierType(final EnumAddressee type) {
        this.carrierType = type;
    }
    
    public EnumAddressee getCarrierType() {
        return this.carrierType;
    }
    
    public void advanceCarrierType() {
        final Iterator<IPostalCarrier> it = PostManager.postRegistry.getRegisteredCarriers().values().iterator();
        while (it.hasNext() && !it.next().getType().equals(this.carrierType)) {}
        IPostalCarrier postal;
        if (it.hasNext()) {
            postal = it.next();
        }
        else {
            postal = PostManager.postRegistry.getRegisteredCarriers().values().iterator().next();
        }
        this.setCarrierType(postal.getType());
    }
    
    public void handleRequestLetterInfo(final EntityPlayer player, final String recipientName, final EnumAddressee type) {
        final MinecraftServer server = player.func_184102_h();
        if (server == null) {
            Log.error("Could not get server", new Object[0]);
            return;
        }
        final IMailAddress recipient = getRecipient(server, recipientName, type);
        this.getLetter().setRecipient(recipient);
        if (recipient == null || recipient.getType() == EnumAddressee.TRADER) {
            this.updateTradeInfo(player.field_70170_p, recipient);
        }
        NetworkUtil.sendToPlayer(new PacketLetterInfoResponse(type, this.tradeInfo, recipient), player);
    }
    
    @Nullable
    private static IMailAddress getRecipient(final MinecraftServer minecraftServer, final String recipientName, final EnumAddressee type) {
        switch (type) {
            case PLAYER: {
                final GameProfile gameProfile = minecraftServer.func_152358_ax().func_152655_a(recipientName);
                if (gameProfile == null) {
                    return null;
                }
                return PostManager.postRegistry.getMailAddress(gameProfile);
            }
            case TRADER: {
                return PostManager.postRegistry.getMailAddress(recipientName);
            }
            default: {
                return null;
            }
        }
    }
    
    @Nullable
    public IMailAddress getRecipient() {
        return this.getLetter().getRecipient();
    }
    
    public String getText() {
        return this.getLetter().getText();
    }
    
    @SideOnly(Side.CLIENT)
    public void setText(final String text) {
        this.getLetter().setText(text);
        NetworkUtil.sendToServer(new PacketLetterTextSet(text));
    }
    
    public void handleSetText(final String text) {
        this.getLetter().setText(text);
    }
    
    private void updateTradeInfo(final World world, @Nullable final IMailAddress address) {
        if (world.field_72995_K) {
            return;
        }
        if (address == null) {
            this.setTradeInfo(null);
            return;
        }
        final ITradeStation station = PostManager.postRegistry.getTradeStation(world, address);
        if (station == null) {
            this.setTradeInfo(null);
            return;
        }
        this.setTradeInfo(station.getTradeInfo());
    }
    
    @Override
    public void handleLetterInfoUpdate(final EnumAddressee type, @Nullable final IMailAddress address, @Nullable final ITradeStationInfo tradeInfo) {
        this.carrierType = type;
        if (type == EnumAddressee.PLAYER) {
            this.getLetter().setRecipient(address);
        }
        else if (type == EnumAddressee.TRADER) {
            this.setTradeInfo(tradeInfo);
        }
    }
    
    @Nullable
    public ITradeStationInfo getTradeInfo() {
        return this.tradeInfo;
    }
    
    private void setTradeInfo(@Nullable final ITradeStationInfo info) {
        this.tradeInfo = info;
        if (this.tradeInfo == null) {
            this.getLetter().setRecipient(null);
        }
        else {
            this.getLetter().setRecipient(this.tradeInfo.getAddress());
        }
    }
}
