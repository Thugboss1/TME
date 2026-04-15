// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.internal;

import thecodex6824.thaumicaugmentation.common.network.PacketImpetusNodeUpdate;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketFullImpetusNodeSync;
import net.minecraft.world.WorldServer;
import java.util.Iterator;
import com.google.common.collect.Multimap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import com.google.common.base.Predicates;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.common.DimensionManager;
import thecodex6824.thaumicaugmentation.common.network.PacketImpetusTransaction;
import net.minecraft.util.math.ChunkPos;
import com.google.common.collect.MultimapBuilder;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterEffectProvider;
import thecodex6824.thaumicaugmentation.common.item.ItemCustomCasterStrengthProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.common.TAConfigHolder;
import thecodex6824.thaumicaugmentation.api.internal.IInternalMethodProvider;

public class InternalMethodProvider implements IInternalMethodProvider
{
    @Override
    public void addConfigListener(final Runnable listener) {
        TAConfigHolder.addListener(listener);
    }
    
    @Override
    public boolean removeConfigListener(final Runnable listener) {
        return TAConfigHolder.removeListener(listener);
    }
    
    @Override
    public ItemStack createCasterStrengthProviderStack(final ResourceLocation id) {
        return ItemCustomCasterStrengthProvider.create(id);
    }
    
    @Override
    public String getCasterStrengthProviderID(final ItemStack stack) {
        return ItemCustomCasterStrengthProvider.getProviderIDString(stack);
    }
    
    @Override
    public ItemStack createCasterEffectProviderStack(final ResourceLocation id) {
        return ItemCustomCasterEffectProvider.create(id);
    }
    
    @Override
    public String getCasterEffectProviderID(final ItemStack stack) {
        return ItemCustomCasterEffectProvider.getProviderIDString(stack);
    }
    
    @Override
    public void syncImpetusTransaction(final Collection<IImpetusNode> path) {
        final DimensionalBlockPos[] positions = new DimensionalBlockPos[path.size()];
        final Multimap<Integer, ChunkPos> chunks = (Multimap<Integer, ChunkPos>)MultimapBuilder.hashKeys().hashSetValues().build();
        int i = 0;
        for (final IImpetusNode node : path) {
            final DimensionalBlockPos newPos = new DimensionalBlockPos(node.getLocation().getPos().func_185334_h(), node.getLocation().getDimension());
            positions[i] = newPos;
            ++i;
            chunks.put((Object)newPos.getDimension(), (Object)new ChunkPos(newPos.getPos()));
        }
        final PacketImpetusTransaction packet = new PacketImpetusTransaction(positions);
        for (final int dim : chunks.keySet()) {
            final WorldServer world = DimensionManager.getWorld(dim);
            if (world != null) {
                for (final EntityPlayerMP player : world.func_175661_b((Class)EntityPlayerMP.class, Predicates.alwaysTrue())) {
                    for (final ChunkPos pos : chunks.get((Object)dim)) {
                        if (world.func_184164_w().func_72694_a(player, pos.field_77276_a, pos.field_77275_b)) {
                            TANetwork.INSTANCE.sendTo((IMessage)packet, player);
                            break;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void fullySyncImpetusNode(final IImpetusNode node) {
        final DimensionalBlockPos pos = node.getLocation();
        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketFullImpetusNodeSync(pos.getPos(), node.getSyncNBT()), new NetworkRegistry.TargetPoint(pos.getDimension(), pos.getPos().func_177958_n() + 0.5, pos.getPos().func_177956_o() + 0.5, pos.getPos().func_177952_p() + 0.5, 64.0));
    }
    
    @Override
    public void updateImpetusNode(final IImpetusNode node, final DimensionalBlockPos connection, final boolean output, final boolean remove) {
        final DimensionalBlockPos pos = node.getLocation();
        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketImpetusNodeUpdate(pos.getPos(), connection, output, remove), new NetworkRegistry.TargetPoint(pos.getDimension(), pos.getPos().func_177958_n() + 0.5, pos.getPos().func_177956_o() + 0.5, pos.getPos().func_177952_p() + 0.5, 64.0));
    }
}
