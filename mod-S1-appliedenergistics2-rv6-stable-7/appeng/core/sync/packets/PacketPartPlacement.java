// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.parts.PartPlacement;
import appeng.core.AppEng;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumHand;
import appeng.core.sync.AppEngPacket;

public class PacketPartPlacement extends AppEngPacket
{
    private int x;
    private int y;
    private int z;
    private int face;
    private float eyeHeight;
    private EnumHand hand;
    
    public PacketPartPlacement(final ByteBuf stream) {
        this.x = stream.readInt();
        this.y = stream.readInt();
        this.z = stream.readInt();
        this.face = stream.readByte();
        this.eyeHeight = stream.readFloat();
        this.hand = EnumHand.values()[stream.readByte()];
    }
    
    public PacketPartPlacement(final BlockPos pos, final EnumFacing face, final float eyeHeight, final EnumHand hand) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(pos.func_177958_n());
        data.writeInt(pos.func_177956_o());
        data.writeInt(pos.func_177952_p());
        data.writeByte(face.ordinal());
        data.writeFloat(eyeHeight);
        data.writeByte(hand.ordinal());
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final EntityPlayerMP sender = (EntityPlayerMP)player;
        AppEng.proxy.updateRenderMode((EntityPlayer)sender);
        PartPlacement.setEyeHeight(this.eyeHeight);
        PartPlacement.place(sender.func_184586_b(this.hand), new BlockPos(this.x, this.y, this.z), EnumFacing.field_82609_l[this.face], (EntityPlayer)sender, this.hand, sender.field_70170_p, PartPlacement.PlaceType.INTERACT_FIRST_PASS, 0);
        AppEng.proxy.updateRenderMode(null);
    }
}
