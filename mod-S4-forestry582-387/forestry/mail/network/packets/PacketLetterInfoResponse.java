// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import java.io.IOException;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import forestry.mail.TradeStationInfo;
import forestry.api.mail.PostManager;
import java.util.UUID;
import forestry.mail.gui.ILetterInfoReceiver;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import com.mojang.authlib.GameProfile;
import forestry.api.mail.EnumTradeStationState;
import com.google.common.base.Preconditions;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.api.mail.IMailAddress;
import javax.annotation.Nullable;
import forestry.api.mail.ITradeStationInfo;
import forestry.api.mail.EnumAddressee;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketLetterInfoResponse extends ForestryPacket implements IForestryPacketClient
{
    public final EnumAddressee type;
    @Nullable
    public final ITradeStationInfo tradeInfo;
    @Nullable
    public final IMailAddress address;
    
    public PacketLetterInfoResponse(final EnumAddressee type, @Nullable final ITradeStationInfo info, @Nullable final IMailAddress address) {
        this.type = type;
        if (type == EnumAddressee.TRADER) {
            this.tradeInfo = info;
            this.address = null;
        }
        else {
            if (type != EnumAddressee.PLAYER) {
                throw new IllegalArgumentException("Unknown addressee type: " + type);
            }
            this.tradeInfo = info;
            this.address = address;
        }
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.LETTER_INFO_RESPONSE;
    }
    
    public void writeData(final PacketBufferForestry data) {
        data.writeEnum(this.type, EnumAddressee.values());
        if (this.type == EnumAddressee.PLAYER) {
            Preconditions.checkNotNull((Object)this.address);
            final GameProfile profile = this.address.getPlayerProfile();
            data.writeLong(profile.getId().getMostSignificantBits());
            data.writeLong(profile.getId().getLeastSignificantBits());
            data.func_180714_a(profile.getName());
        }
        else if (this.type == EnumAddressee.TRADER) {
            if (this.tradeInfo == null) {
                data.writeBoolean(false);
            }
            else {
                data.writeBoolean(true);
                data.func_180714_a(this.tradeInfo.getAddress().getName());
                data.writeLong(this.tradeInfo.getOwner().getId().getMostSignificantBits());
                data.writeLong(this.tradeInfo.getOwner().getId().getLeastSignificantBits());
                data.func_180714_a(this.tradeInfo.getOwner().getName());
                data.func_150788_a(this.tradeInfo.getTradegood());
                data.writeItemStacks(this.tradeInfo.getRequired());
                data.writeEnum(this.tradeInfo.getState(), EnumTradeStationState.values());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final Container container = player.field_71070_bA;
            if (container instanceof ILetterInfoReceiver) {
                final EnumAddressee type = data.readEnum(EnumAddressee.values());
                ITradeStationInfo tradeInfo = null;
                IMailAddress address = null;
                if (type == EnumAddressee.PLAYER) {
                    final GameProfile profile = new GameProfile(new UUID(data.readLong(), data.readLong()), data.readString());
                    address = PostManager.postRegistry.getMailAddress(profile);
                }
                else if (type == EnumAddressee.TRADER) {
                    if (data.readBoolean()) {
                        address = PostManager.postRegistry.getMailAddress(data.readString());
                        final GameProfile owner = new GameProfile(new UUID(data.readLong(), data.readLong()), data.readString());
                        final ItemStack tradegood = data.func_150791_c();
                        final NonNullList<ItemStack> required = data.readItemStacks();
                        final EnumTradeStationState state = data.readEnum(EnumTradeStationState.values());
                        tradeInfo = new TradeStationInfo(address, owner, tradegood, required, state);
                    }
                    else {
                        tradeInfo = null;
                    }
                }
                ((ILetterInfoReceiver)container).handleLetterInfoUpdate(type, address, tradeInfo);
            }
        }
    }
}
