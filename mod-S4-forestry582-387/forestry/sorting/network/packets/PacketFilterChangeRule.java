// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.GeneticCapabilities;
import forestry.api.genetics.IFilterLogic;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.api.genetics.AlleleManager;
import forestry.core.network.PacketBufferForestry;
import forestry.api.genetics.IFilterRuleType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketFilterChangeRule extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final EnumFacing facing;
    private final IFilterRuleType rule;
    
    public PacketFilterChangeRule(final BlockPos pos, final EnumFacing facing, final IFilterRuleType rule) {
        this.pos = pos;
        this.facing = facing;
        this.rule = rule;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeShort(this.facing.func_176745_a());
        data.writeShort(AlleleManager.filterRegistry.getId(this.rule));
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.FILTER_CHANGE_RULE;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final BlockPos pos = data.func_179259_c();
            final EnumFacing facing = EnumFacing.func_82600_a((int)data.readShort());
            final IFilterRuleType rule = AlleleManager.filterRegistry.getRuleOrDefault(data.readShort());
            final IFilterLogic logic = TileUtil.getInterface(player.field_70170_p, pos, GeneticCapabilities.FILTER_LOGIC, null);
            if (logic != null && logic.setRule(facing, rule)) {
                logic.getNetworkHandler().sendToPlayers(logic, player.func_71121_q(), (EntityPlayer)player);
            }
        }
    }
}
