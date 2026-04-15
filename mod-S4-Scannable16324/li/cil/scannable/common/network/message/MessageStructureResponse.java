// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.network.message;

import net.minecraft.util.math.BlockPos;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import li.cil.scannable.client.scanning.ScanResultProviderStructure;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public final class MessageStructureResponse implements IMessage
{
    private ScanResultProviderStructure.StructureLocation[] structures;
    
    public MessageStructureResponse(final ScanResultProviderStructure.StructureLocation[] structures) {
        this.structures = structures;
    }
    
    public MessageStructureResponse() {
    }
    
    public ScanResultProviderStructure.StructureLocation[] getStructures() {
        return this.structures;
    }
    
    public void fromBytes(final ByteBuf buf) {
        final PacketBuffer packet = new PacketBuffer(buf);
        final int length = packet.readInt();
        this.structures = new ScanResultProviderStructure.StructureLocation[length];
        for (int i = 0; i < length; ++i) {
            final String name = packet.func_150789_c(128);
            final BlockPos pos = packet.func_179259_c();
            this.structures[i] = new ScanResultProviderStructure.StructureLocation(name, pos);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        final PacketBuffer packet = new PacketBuffer(buf);
        packet.writeInt(this.structures.length);
        for (final ScanResultProviderStructure.StructureLocation structure : this.structures) {
            packet.func_180714_a(structure.name);
            packet.func_179255_a(structure.pos);
        }
    }
}
