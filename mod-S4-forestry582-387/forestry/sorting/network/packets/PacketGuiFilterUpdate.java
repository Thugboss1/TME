// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.network.packets;

import java.io.IOException;
import net.minecraft.util.EnumFacing;
import forestry.core.tiles.TileUtil;
import forestry.api.genetics.GeneticCapabilities;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import forestry.sorting.tiles.IFilterContainer;
import forestry.api.genetics.IFilterLogic;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGuiFilterUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final IFilterLogic logic;
    
    public PacketGuiFilterUpdate(final IFilterContainer container) {
        this.pos = container.getCoordinates();
        this.logic = container.getLogic();
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.logic.writeGuiData(data);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GUI_UPDATE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final IFilterLogic logic = TileUtil.getInterface(player.field_70170_p, pos, GeneticCapabilities.FILTER_LOGIC, null);
            if (logic != null) {
                logic.readGuiData(data);
            }
        }
    }
}
