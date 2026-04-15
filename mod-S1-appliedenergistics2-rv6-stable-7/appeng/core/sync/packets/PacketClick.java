// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.block.Block;
import appeng.api.definitions.IComparableDefinition;
import appeng.api.definitions.IItems;
import net.minecraft.item.ItemStack;
import appeng.items.tools.powered.ToolColorApplicator;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.implementations.items.MemoryCardMessages;
import appeng.api.implementations.items.IMemoryCard;
import appeng.items.tools.ToolNetworkTool;
import net.minecraft.util.math.Vec3d;
import appeng.block.networking.BlockCableBus;
import appeng.api.AEApi;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import net.minecraft.util.math.BlockPos;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import appeng.core.sync.AppEngPacket;

public class PacketClick extends AppEngPacket
{
    private final int x;
    private final int y;
    private final int z;
    private EnumFacing side;
    private final float hitX;
    private final float hitY;
    private final float hitZ;
    private EnumHand hand;
    private final boolean leftClick;
    
    public PacketClick(final ByteBuf stream) {
        this.x = stream.readInt();
        this.y = stream.readInt();
        this.z = stream.readInt();
        final byte side = stream.readByte();
        if (side != -1) {
            this.side = EnumFacing.values()[side];
        }
        else {
            this.side = null;
        }
        this.hitX = stream.readFloat();
        this.hitY = stream.readFloat();
        this.hitZ = stream.readFloat();
        this.hand = EnumHand.values()[stream.readByte()];
        this.leftClick = stream.readBoolean();
    }
    
    public PacketClick(final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        this(pos, side, hitX, hitY, hitZ, hand, false);
    }
    
    public PacketClick(final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand, final boolean leftClick) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(this.x = pos.func_177958_n());
        data.writeInt(this.y = pos.func_177956_o());
        data.writeInt(this.z = pos.func_177952_p());
        if (side == null) {
            data.writeByte(-1);
        }
        else {
            data.writeByte(side.ordinal());
        }
        data.writeFloat(this.hitX = hitX);
        data.writeFloat(this.hitY = hitY);
        data.writeFloat(this.hitZ = hitZ);
        data.writeByte(hand.ordinal());
        data.writeBoolean(this.leftClick = leftClick);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final ItemStack is = player.field_71071_by.func_70448_g();
        final IItems items = AEApi.instance().definitions().items();
        final IComparableDefinition maybeMemoryCard = items.memoryCard();
        final IComparableDefinition maybeColorApplicator = items.colorApplicator();
        final BlockPos pos = new BlockPos(this.x, this.y, this.z);
        if (this.leftClick) {
            final Block block = player.field_70170_p.func_180495_p(pos).func_177230_c();
            if (block instanceof BlockCableBus) {
                ((BlockCableBus)block).onBlockClickPacket(player.field_70170_p, pos, player, this.hand, new Vec3d((double)this.hitX, (double)this.hitY, (double)this.hitZ));
            }
        }
        else if (!is.func_190926_b()) {
            if (is.func_77973_b() instanceof ToolNetworkTool) {
                final ToolNetworkTool tnt = (ToolNetworkTool)is.func_77973_b();
                tnt.serverSideToolLogic(is, player, this.hand, player.field_70170_p, pos, this.side, this.hitX, this.hitY, this.hitZ);
            }
            else if (maybeMemoryCard.isSameAs(is)) {
                final IMemoryCard mem = (IMemoryCard)is.func_77973_b();
                mem.notifyUser(player, MemoryCardMessages.SETTINGS_CLEARED);
                is.func_77982_d((NBTTagCompound)null);
            }
            else if (maybeColorApplicator.isSameAs(is)) {
                final ToolColorApplicator mem2 = (ToolColorApplicator)is.func_77973_b();
                mem2.cycleColors(is, mem2.getColor(is), 1);
            }
        }
    }
}
