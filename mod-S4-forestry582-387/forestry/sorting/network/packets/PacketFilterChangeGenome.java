// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.GeneticCapabilities;
import forestry.api.genetics.IFilterLogic;
import forestry.api.genetics.AlleleManager;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketFilterChangeGenome extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final EnumFacing facing;
    private final short index;
    private final boolean active;
    @Nullable
    private final IAllele allele;
    
    public PacketFilterChangeGenome(final BlockPos pos, final EnumFacing facing, final short index, final boolean active, @Nullable final IAllele allele) {
        this.pos = pos;
        this.facing = facing;
        this.index = index;
        this.active = active;
        this.allele = allele;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeShort(this.facing.func_176745_a());
        data.writeShort((int)this.index);
        data.writeBoolean(this.active);
        if (this.allele != null) {
            data.writeBoolean(true);
            data.func_180714_a(this.allele.getUID());
        }
        else {
            data.writeBoolean(false);
        }
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.FILTER_CHANGE_GENOME;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final BlockPos pos = data.func_179259_c();
            final EnumFacing facing = EnumFacing.func_82600_a((int)data.readShort());
            final short index = data.readShort();
            final boolean active = data.readBoolean();
            IAllele allele;
            if (data.readBoolean()) {
                allele = AlleleManager.alleleRegistry.getAllele(data.readString());
            }
            else {
                allele = null;
            }
            final IFilterLogic logic = TileUtil.getInterface(player.field_70170_p, pos, GeneticCapabilities.FILTER_LOGIC, null);
            if (logic != null && logic.setGenomeFilter(facing, index, active, allele)) {
                logic.getNetworkHandler().sendToPlayers(logic, player.func_71121_q(), (EntityPlayer)player);
            }
        }
    }
}
