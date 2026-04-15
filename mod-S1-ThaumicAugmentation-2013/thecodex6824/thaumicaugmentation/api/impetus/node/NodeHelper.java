// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node;

import thecodex6824.thaumicaugmentation.api.graph.IGraph;
import thecodex6824.thaumicaugmentation.api.graph.INode;
import thecodex6824.thaumicaugmentation.api.internal.TAInternals;
import thecodex6824.thaumicaugmentation.api.util.RaytraceHelper;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.entity.Entity;
import java.util.function.BiConsumer;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Deque;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.chunk.Chunk;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityImpetusLinker;
import thecodex6824.thaumicaugmentation.api.item.IImpetusLinker;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public final class NodeHelper
{
    private NodeHelper() {
    }
    
    public static boolean handleLinkInteract(final TileEntity provider, final World world, final ItemStack stack, final EntityPlayer player, final BlockPos pos, final EnumFacing face, final EnumHand hand) {
        final IImpetusLinker linker = (IImpetusLinker)stack.getCapability((Capability)CapabilityImpetusLinker.IMPETUS_LINKER, (EnumFacing)null);
        if (!world.field_72995_K && linker != null) {
            final DimensionalBlockPos origin = linker.getOrigin();
            if (player.func_70093_af()) {
                if (!origin.isInvalid() && origin.getPos().func_177958_n() == pos.func_177958_n() && origin.getPos().func_177956_o() == pos.func_177956_o() && origin.getPos().func_177952_p() == pos.func_177952_p() && origin.getDimension() == world.field_73011_w.getDimension()) {
                    linker.setOrigin(DimensionalBlockPos.INVALID);
                    return true;
                }
                linker.setOrigin(new DimensionalBlockPos(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), world.field_73011_w.getDimension()));
                return true;
            }
            else if (!origin.isInvalid()) {
                final IImpetusNode node = (IImpetusNode)provider.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                if (!origin.equals(node.getLocation()) && world.func_175667_e(origin.getPos())) {
                    final TileEntity te = world.func_175726_f(origin.getPos()).func_177424_a(origin.getPos(), Chunk.EnumCreateEntityType.CHECK);
                    if (te != null) {
                        final IImpetusNode otherNode = (IImpetusNode)te.getCapability((Capability)CapabilityImpetusNode.IMPETUS_NODE, (EnumFacing)null);
                        if (otherNode != null) {
                            if (node.getInputLocations().contains(origin)) {
                                if (node.canRemoveNodeAsInput(otherNode) && otherNode.canRemoveNodeAsOutput(node)) {
                                    ((INode<Graph, IImpetusNode>)node).removeInput(otherNode);
                                    provider.func_70296_d();
                                    te.func_70296_d();
                                    syncRemovedImpetusNodeInput(node, origin);
                                }
                            }
                            else if (otherNode.getNumOutputs() >= otherNode.getMaxOutputs()) {
                                player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.impetus_link_limit_out", new Object[0]), true);
                            }
                            else if (node.getNumInputs() >= node.getMaxInputs()) {
                                player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.impetus_link_limit_in", new Object[0]), true);
                            }
                            else if (node.canConnectNodeAsInput(otherNode) && otherNode.canConnectNodeAsOutput(node)) {
                                final double dist = node.getLocation().getPos().func_177951_i((Vec3i)otherNode.getLocation().getPos());
                                final double nodeMax = node.getMaxConnectDistance(otherNode);
                                final double otherNodeMax = otherNode.getMaxConnectDistance(node);
                                if (dist > Math.min(nodeMax * nodeMax, otherNodeMax * otherNodeMax)) {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.impetus_link_too_far", new Object[0]), true);
                                }
                                else if (!nodesPassDefaultCollisionCheck(world, node, otherNode)) {
                                    player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.impetus_link_blocked", new Object[0]), true);
                                }
                                else {
                                    ((INode<Graph, IImpetusNode>)node).addInput(otherNode);
                                    provider.func_70296_d();
                                    te.func_70296_d();
                                    syncAddedImpetusNodeInput(node, origin);
                                }
                            }
                        }
                    }
                }
                else {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("thaumicaugmentation.text.impetus_link_same_pos", new Object[0]), true);
                }
                return true;
            }
        }
        else if (world.field_72995_K) {
            return true;
        }
        return false;
    }
    
    public static ConsumeResult consumeImpetusFromConnectedProviders(final long amount, final IImpetusConsumer dest, final boolean simulate) {
        if (amount <= 0L) {
            return new ConsumeResult(0L, Collections.emptyMap());
        }
        final ArrayList<IImpetusProvider> providers = new ArrayList<IImpetusProvider>(((INode<IImpetusGraph, Self>)dest).getGraph().findDirectProviders(dest));
        if (!providers.isEmpty()) {
            IImpetusProvider p2 = null;
            providers.sort((p1, p2) -> Long.compare(p2.provide(Long.MAX_VALUE, true), p1.provide(Long.MAX_VALUE, true)));
            if (amount < providers.size()) {
                for (int remove = providers.size() - (int)amount, i = 0; i < remove; ++i) {
                    providers.remove(providers.size() - 1 - i);
                }
            }
            final ArrayList<Deque<IImpetusNode>> paths = new ArrayList<Deque<IImpetusNode>>(providers.size());
            final HashSet<IImpetusProvider> removedProviders = new HashSet<IImpetusProvider>();
            for (final IImpetusProvider p : providers) {
                final Deque<IImpetusNode> path = ((IGraph<IImpetusNode, Self>)((INode<IImpetusGraph, Self>)dest).getGraph()).findPath(p, dest);
                if (path != null) {
                    paths.add(path);
                }
                else {
                    validateFullGraph(((INode<IImpetusGraph, Self>)p).getGraph());
                    removedProviders.add(p);
                }
            }
            providers.removeAll(removedProviders);
            if (providers.size() > 0) {
                long drawn = 0L;
                long step = amount / providers.size();
                long remain = amount % providers.size();
                final HashMap<Deque<IImpetusNode>, Long> usedPaths = new HashMap<Deque<IImpetusNode>, Long>();
                for (int j = 0; j < providers.size(); ++j) {
                    p2 = providers.get(j);
                    long actuallyDrawn = p2.provide(Math.min(step + (long)((remain > 0L) ? 1 : 0), amount - drawn), true);
                    if (actuallyDrawn > 0L) {
                        final Deque<IImpetusNode> nodes = paths.get(j);
                        for (final IImpetusNode n : nodes) {
                            actuallyDrawn = n.onTransaction(nodes, actuallyDrawn, simulate);
                            if (actuallyDrawn <= 0L) {
                                break;
                            }
                        }
                        if (actuallyDrawn > 0L) {
                            actuallyDrawn = p2.provide(actuallyDrawn, simulate);
                            usedPaths.put(nodes, actuallyDrawn);
                            drawn += actuallyDrawn;
                            if (actuallyDrawn < step && j < providers.size() - 1) {
                                step = (amount - drawn) / (providers.size() - (j + 1));
                                remain = (amount - drawn) % (providers.size() - (j + 1));
                            }
                            else {
                                --remain;
                            }
                        }
                        else if (j < providers.size() - 1) {
                            step = (amount - drawn) / (providers.size() - (j + 1));
                            remain = (amount - drawn) % (providers.size() - (j + 1));
                        }
                    }
                    else if (j < providers.size() - 1) {
                        step = (amount - drawn) / (providers.size() - (j + 1));
                        remain = (amount - drawn) % (providers.size() - (j + 1));
                    }
                }
                return new ConsumeResult(drawn, usedPaths);
            }
        }
        return new ConsumeResult(0L, Collections.emptyMap());
    }
    
    public static boolean nodesPassDefaultCollisionCheck(final World sharedWorld, final IImpetusNode node1, final IImpetusNode node2) {
        Vec3d start = node1.getBeamEndpoint();
        final Vec3d target = node2.getBeamEndpoint();
        boolean clear = true;
        while (!start.equals((Object)target)) {
            final RayTraceResult r = sharedWorld.func_147447_a(start, target, false, true, false);
            if (r == null) {
                break;
            }
            if (node2.getLocation().getPos().equals((Object)r.func_178782_a())) {
                break;
            }
            if (r.func_178782_a() == null || r.field_72307_f == null) {
                continue;
            }
            final IBlockState state = sharedWorld.func_180495_p(r.func_178782_a());
            if (state.func_185914_p() || state.getLightOpacity((IBlockAccess)sharedWorld, r.func_178782_a()) > 0) {
                clear = false;
                break;
            }
            final double dX = Math.max(-1.0, Math.min(1.0, target.field_72450_a - r.field_72307_f.field_72450_a));
            final double dY = Math.max(-1.0, Math.min(1.0, target.field_72448_b - r.field_72307_f.field_72448_b));
            final double dZ = Math.max(-1.0, Math.min(1.0, target.field_72449_c - r.field_72307_f.field_72449_c));
            start = start.func_72441_c(dX, dY, dZ);
        }
        return clear;
    }
    
    public static void validateFullGraph(final IImpetusGraph graph) {
        final HashSet<IImpetusNode> toRemove = new HashSet<IImpetusNode>();
        for (final IImpetusNode node : ((IGraph<IImpetusNode, Self>)graph).getNodes()) {
            for (final IImpetusNode input : ((INode<Graph, IImpetusNode>)node).getInputs()) {
                if (!((INode<Graph, IImpetusNode>)input).hasOutput(node)) {
                    toRemove.add(input);
                }
            }
            for (final IImpetusNode n : toRemove) {
                ((INode<Graph, IImpetusNode>)node).removeInput(n);
            }
            toRemove.clear();
            for (final IImpetusNode output : ((INode<Graph, IImpetusNode>)node).getOutputs()) {
                if (!((INode<Graph, IImpetusNode>)output).hasInput(node)) {
                    toRemove.add(output);
                }
            }
            for (final IImpetusNode n : toRemove) {
                ((INode<Graph, IImpetusNode>)node).removeOutput(n);
            }
            toRemove.clear();
        }
    }
    
    public static void validateOutputs(final World sharedWorld, final IImpetusNode node) {
        final HashSet<IImpetusNode> changed = new HashSet<IImpetusNode>();
        for (final IImpetusNode output : ((INode<Graph, IImpetusNode>)node).getOutputs()) {
            if (sharedWorld.field_73011_w.getDimension() == node.getLocation().getDimension() && sharedWorld.field_73011_w.getDimension() == output.getLocation().getDimension()) {
                final boolean enforce1 = node.shouldEnforceBeamLimitsWith(output);
                final boolean enforce2 = output.shouldEnforceBeamLimitsWith(node);
                if (!enforce1 && !enforce2) {
                    continue;
                }
                final double dist = node.getLocation().getPos().func_177951_i((Vec3i)output.getLocation().getPos());
                if ((enforce1 || dist <= node.getMaxConnectDistance(output) * node.getMaxConnectDistance(output)) && (enforce2 || dist <= output.getMaxConnectDistance(node) * output.getMaxConnectDistance(node)) && nodesPassDefaultCollisionCheck(sharedWorld, node, output)) {
                    continue;
                }
                ((INode<Graph, IImpetusNode>)node).removeOutput(output);
                changed.add(node);
                changed.add(output);
                syncRemovedImpetusNodeOutput(node, output.getLocation());
                syncRemovedImpetusNodeInput(output, node.getLocation());
            }
        }
        for (final IImpetusNode n : changed) {
            if (n.getLocation().getDimension() == sharedWorld.field_73011_w.getDimension()) {
                final TileEntity tile = sharedWorld.func_175625_s(n.getLocation().getPos());
                if (tile == null) {
                    continue;
                }
                tile.func_70296_d();
            }
        }
    }
    
    public static void damageEntitiesFromTransaction(final Deque<IImpetusNode> path, final long energy) {
        damageEntitiesFromTransaction(path, (node, entity) -> {
            Vec3d source = null;
            if (node.getLocation().getDimension() == entity.field_71093_bK) {
                new(net.minecraft.util.math.Vec3d.class)();
                new Vec3d((Vec3i)node.getLocation().getPos());
            }
            else {
                source = null;
            }
            ImpetusAPI.causeImpetusDamage(source, entity, Math.max(energy / 10.0f, 1.0f));
        });
    }
    
    public static void damageEntitiesFromTransaction(final Deque<IImpetusNode> path, final BiConsumer<IImpetusNode, Entity> damageFunc) {
        if (path.size() >= 2) {
            final Iterator<IImpetusNode> iterator = path.iterator();
            IImpetusNode first = iterator.next();
            while (iterator.hasNext()) {
                final IImpetusNode second = iterator.next();
                if (first.getLocation().getDimension() == second.getLocation().getDimension() && first.shouldPhysicalBeamLinkTo(second) && second.shouldPhysicalBeamLinkTo(first)) {
                    final World world = (World)DimensionManager.getWorld(first.getLocation().getDimension());
                    if (world != null) {
                        for (final Entity e : RaytraceHelper.raytraceEntities(world, first.getBeamEndpoint(), second.getBeamEndpoint())) {
                            damageFunc.accept(first, e);
                        }
                    }
                }
                first = second;
            }
        }
    }
    
    public static void syncImpetusTransaction(final Deque<IImpetusNode> path) {
        TAInternals.syncImpetusTransaction(path);
    }
    
    public static void syncAllImpetusTransactions(final Collection<Deque<IImpetusNode>> paths) {
        for (final Deque<IImpetusNode> path : paths) {
            TAInternals.syncImpetusTransaction(path);
        }
    }
    
    public static void syncImpetusNodeFully(final IImpetusNode node) {
        TAInternals.fullySyncImpetusNode(node);
    }
    
    public static void syncAddedImpetusNodeInput(final IImpetusNode node, final DimensionalBlockPos input) {
        TAInternals.updateImpetusNode(node, input, false, false);
    }
    
    public static void syncAddedImpetusNodeOutput(final IImpetusNode node, final DimensionalBlockPos output) {
        TAInternals.updateImpetusNode(node, output, true, false);
    }
    
    public static void syncRemovedImpetusNodeInput(final IImpetusNode node, final DimensionalBlockPos input) {
        TAInternals.updateImpetusNode(node, input, false, true);
    }
    
    public static void syncRemovedImpetusNodeOutput(final IImpetusNode node, final DimensionalBlockPos output) {
        TAInternals.updateImpetusNode(node, output, true, true);
    }
    
    public static void syncDestroyedImpetusNode(final IImpetusNode node) {
        for (final IImpetusNode n : ((INode<Graph, IImpetusNode>)node).getInputs()) {
            syncRemovedImpetusNodeOutput(n, node.getLocation());
        }
        for (final IImpetusNode n : ((INode<Graph, IImpetusNode>)node).getOutputs()) {
            syncRemovedImpetusNodeInput(n, node.getLocation());
        }
    }
}
