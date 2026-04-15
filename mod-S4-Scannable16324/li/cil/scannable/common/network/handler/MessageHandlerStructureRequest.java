// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.network.handler;

import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import li.cil.scannable.common.network.message.MessageStructureResponse;
import li.cil.scannable.common.network.Network;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import li.cil.scannable.common.config.Settings;
import li.cil.scannable.client.scanning.ScanResultProviderStructure;
import java.util.ArrayList;
import net.minecraftforge.common.DimensionManager;
import javax.annotation.Nullable;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import li.cil.scannable.common.network.message.MessageStructureRequest;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public final class MessageHandlerStructureRequest implements IMessageHandler<MessageStructureRequest, IMessage>
{
    @Nullable
    public IMessage onMessage(final MessageStructureRequest message, final MessageContext context) {
        final IThreadListener thread = FMLCommonHandler.instance().getWorldThread(context.netHandler);
        if (thread.func_152345_ab()) {
            this.onMessageSynchronized(message, context);
        }
        else {
            thread.func_152344_a(() -> this.onMessageSynchronized(message, context));
        }
        return null;
    }
    
    private void onMessageSynchronized(final MessageStructureRequest message, final MessageContext context) {
        final int dimension = message.getDimension();
        final WorldServer world = DimensionManager.getWorld(dimension);
        if (world == null) {
            return;
        }
        final BlockPos center = message.getCenter();
        final float radius = message.getRadius();
        final boolean hideExplored = message.hideExplored();
        final List<ScanResultProviderStructure.StructureLocation> structures = new ArrayList<ScanResultProviderStructure.StructureLocation>();
        final float sqRadius = radius * radius;
        for (final String name : Settings.getStructures()) {
            final BlockPos pos = world.func_72863_F().func_180513_a((World)world, name, center, hideExplored);
            if (pos != null && center.func_177951_i((Vec3i)pos) <= sqRadius) {
                structures.add(new ScanResultProviderStructure.StructureLocation(name, pos));
            }
        }
        if (structures.isEmpty()) {
            return;
        }
        Network.INSTANCE.getWrapper().sendTo((IMessage)new MessageStructureResponse(structures.toArray(new ScanResultProviderStructure.StructureLocation[structures.size()])), context.getServerHandler().field_147369_b);
    }
}
