// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IWorldEventListener;
import java.util.Arrays;
import java.util.Objects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.Config;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.lang3.tuple.ImmutablePair;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;
import org.apache.commons.lang3.tuple.Pair;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.TargetingInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.HashSet;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.function.BiConsumer;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Predicate;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.math.Vec3d;
import org.apache.commons.lang3.tuple.Triple;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.IESaveData;
import java.util.Collections;
import net.minecraft.world.World;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraft.util.IntHashMap;
import blusunrize.immersiveengineering.api.DimensionBlockPos;
import java.util.HashMap;
import gnu.trove.map.TIntObjectMap;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class ImmersiveNetHandler
{
    public static final ImmersiveNetHandler INSTANCE;
    public final BlockPlaceListener LISTENER;
    public Map<Integer, ConcurrentHashMap<BlockPos, Set<Connection>>> directConnections;
    public TIntObjectMap<Map<BlockPos, Set<AbstractConnection>>> indirectConnections;
    public TIntObjectMap<Map<BlockPos, Set<AbstractConnection>>> indirectConnectionsIgnoreOut;
    public Map<Integer, HashMap<Connection, Integer>> transferPerTick;
    public Map<DimensionBlockPos, IICProxy> proxies;
    public IntHashMap<Map<BlockPos, BlockWireInfo>> blockWireMap;
    
    public ImmersiveNetHandler() {
        this.LISTENER = new BlockPlaceListener();
        this.directConnections = new ConcurrentHashMap<Integer, ConcurrentHashMap<BlockPos, Set<Connection>>>();
        this.indirectConnections = (TIntObjectMap<Map<BlockPos, Set<AbstractConnection>>>)new TIntObjectHashMap();
        this.indirectConnectionsIgnoreOut = (TIntObjectMap<Map<BlockPos, Set<AbstractConnection>>>)new TIntObjectHashMap();
        this.transferPerTick = new HashMap<Integer, HashMap<Connection, Integer>>();
        this.proxies = new ConcurrentHashMap<DimensionBlockPos, IICProxy>();
        this.blockWireMap = (IntHashMap<Map<BlockPos, BlockWireInfo>>)new IntHashMap();
    }
    
    private ConcurrentHashMap<BlockPos, Set<Connection>> getMultimap(final int dimension) {
        if (this.directConnections.get(dimension) == null) {
            final ConcurrentHashMap<BlockPos, Set<Connection>> mm = new ConcurrentHashMap<BlockPos, Set<Connection>>();
            this.directConnections.put(dimension, mm);
        }
        return this.directConnections.get(dimension);
    }
    
    public HashMap<Connection, Integer> getTransferedRates(final int dimension) {
        if (!this.transferPerTick.containsKey(dimension)) {
            this.transferPerTick.put(dimension, new HashMap<Connection, Integer>());
        }
        return this.transferPerTick.get(dimension);
    }
    
    public void addConnection(final World world, final BlockPos node, final BlockPos connection, final int distance, final WireType cableType) {
        this.addAndGetConnection(world, node, connection, distance, cableType);
    }
    
    public Connection addAndGetConnection(final World world, final BlockPos node, final BlockPos connection, final int distance, final WireType cableType) {
        final Connection conn = new Connection(node, connection, cableType, distance);
        this.addConnection(world, node, conn);
        this.addConnection(world, connection, new Connection(connection, node, cableType, distance));
        if (world.func_175667_e(node)) {
            world.func_175641_c(node, world.func_180495_p(node).func_177230_c(), -1, 0);
        }
        if (world.func_175667_e(connection)) {
            world.func_175641_c(connection, world.func_180495_p(connection).func_177230_c(), -1, 0);
        }
        return conn;
    }
    
    public void addConnection(final World world, final BlockPos node, final Connection con) {
        this.addConnection(world.field_73011_w.getDimension(), node, con);
        this.resetCachedIndirectConnections(world, node);
    }
    
    public void addConnection(final int world, final BlockPos node, final Connection con) {
        if (!this.getMultimap(world).containsKey(node)) {
            this.getMultimap(world).put(node, Collections.newSetFromMap(new ConcurrentHashMap<Connection, Boolean>()));
        }
        this.getMultimap(world).get(node).add(con);
        IESaveData.setDirty(world);
    }
    
    public <T extends TileEntity & IImmersiveConnectable> void onTEValidated(final T te) {
        final Set<Connection> conns = this.getConnections(te.func_145831_w(), te.func_174877_v());
        if (conns != null) {
            for (final Connection con : conns) {
                this.addBlockData(te.func_145831_w(), con);
            }
        }
        this.resetCachedIndirectConnections(te.func_145831_w(), te.func_174877_v());
        this.setProxy(new DimensionBlockPos(te), null);
    }
    
    public void addBlockData(final World world, final Connection con) {
        final int dimId = world.field_73011_w.getDimension();
        if (!this.blockWireMap.func_76037_b(dimId)) {
            this.blockWireMap.func_76038_a(dimId, (Object)new ConcurrentHashMap());
        }
        final Map<BlockPos, BlockWireInfo> mapForDim = (Map<BlockPos, BlockWireInfo>)this.blockWireMap.func_76041_a(dimId);
        if (mapForDim == null || !world.func_175667_e(con.end)) {
            return;
        }
        ApiUtils.raytraceAlongCatenary(con, world, p -> {
            if (!mapForDim.containsKey(p.getLeft())) {
                mapForDim.put(p.getLeft(), new BlockWireInfo());
            }
            if (mapForDim.get(p.getLeft()).in.stream().noneMatch(c -> ((Connection)c.getLeft()).hasSameConnectors(con))) {
                mapForDim.get(p.getLeft()).in.add((Triple<Connection, Vec3d, Vec3d>)new ImmutableTriple((Object)con, p.getMiddle(), p.getRight()));
            }
            return false;
        }, p -> {
            if (!mapForDim.containsKey(p.getLeft())) {
                mapForDim.put(p.getLeft(), new BlockWireInfo());
            }
            if (mapForDim.get(p.getLeft()).near.stream().noneMatch(c -> ((Connection)c.getLeft()).hasSameConnectors(con))) {
                mapForDim.get(p.getLeft()).near.add((Triple<Connection, Vec3d, Vec3d>)new ImmutableTriple((Object)con, p.getMiddle(), p.getRight()));
            }
        });
    }
    
    public void removeConnection(final World world, final Connection con) {
        this.removeConnection(world, con, ApiUtils.getVecForIICAt(world, con.start, con), ApiUtils.getVecForIICAt(world, con.end, con));
    }
    
    public void removeConnection(final World world, final Connection con, final Vec3d vecStart, final Vec3d vecEnd) {
        if (con == null || world == null) {
            return;
        }
        final int dim = world.field_73011_w.getDimension();
        this.resetCachedIndirectConnections(world, con.start);
        final Map<BlockPos, Set<Connection>> connsInDim = this.getMultimap(world.field_73011_w.getDimension());
        final Set<Connection> reverseConns = connsInDim.get(con.end);
        final Set<Connection> forwardConns = connsInDim.get(con.start);
        final Optional<Connection> back = reverseConns.stream().filter(con::hasSameConnectors).findAny();
        reverseConns.removeIf(con::hasSameConnectors);
        forwardConns.removeIf(con::hasSameConnectors);
        final Map<BlockPos, BlockWireInfo> mapForDim = (Map<BlockPos, BlockWireInfo>)this.blockWireMap.func_76041_a(world.field_73011_w.getDimension());
        final BiConsumer<BlockPos, Map<BlockPos, BlockWireInfo>> handle = (p, map) -> {
            if (mapForDim != null) {
                final BlockWireInfo info = map.get(p);
                if (info != null) {
                    for (int i = 0; i < 2; ++i) {
                        final Set<Triple<Connection, Vec3d, Vec3d>> s = (i == 0) ? info.in : info.near;
                        s.removeIf(t -> ((Connection)t.getLeft()).hasSameConnectors(con));
                        if (s.isEmpty()) {
                            map.remove(p);
                        }
                    }
                    if (info.near.isEmpty() && info.in.isEmpty()) {
                        map.remove(p);
                    }
                }
            }
            return;
        };
        ApiUtils.raytraceAlongCatenaryRelative(con, p -> {
            handle.accept(p.getLeft(), mapForDim);
            return false;
        }, p -> handle.accept(p.getLeft(), mapForDim), vecStart, vecEnd);
        IImmersiveConnectable iic = ApiUtils.toIIC(con.end, world);
        if (iic != null) {
            iic.removeCable(con);
            back.ifPresent(iic::removeCable);
        }
        iic = ApiUtils.toIIC(con.start, world);
        if (iic != null) {
            iic.removeCable(con);
            back.ifPresent(iic::removeCable);
        }
        if (world.func_175667_e(con.start)) {
            world.func_175641_c(con.start, world.func_180495_p(con.start).func_177230_c(), -1, 0);
        }
        if (world.func_175667_e(con.end)) {
            world.func_175641_c(con.end, world.func_180495_p(con.end).func_177230_c(), -1, 0);
        }
        IESaveData.setDirty(dim);
    }
    
    public Set<Integer> getRelevantDimensions() {
        return this.directConnections.keySet();
    }
    
    public Collection<Connection> getAllConnections(final int dimensionId) {
        final Set<Connection> ret = Collections.newSetFromMap(new ConcurrentHashMap<Connection, Boolean>());
        for (final Set<Connection> conlist : this.getMultimap(dimensionId).values()) {
            ret.addAll(conlist);
        }
        return ret;
    }
    
    public Collection<Connection> getAllConnections(final World world) {
        return this.getAllConnections(world.field_73011_w.getDimension());
    }
    
    @Nullable
    public synchronized Set<Connection> getConnections(final World world, final BlockPos node) {
        if (world != null && world.field_73011_w != null) {
            return this.getConnections(world.field_73011_w.getDimension(), node);
        }
        return null;
    }
    
    @Nullable
    public synchronized Set<Connection> getConnections(final int world, final BlockPos node) {
        final ConcurrentHashMap<BlockPos, Set<Connection>> map = this.getMultimap(world);
        return map.get(node);
    }
    
    public void clearAllConnections(final World world) {
        this.clearAllConnections(world.field_73011_w.getDimension());
    }
    
    public void clearAllConnections(final int world) {
        this.getMultimap(world).clear();
        this.blockWireMap.func_76049_d(world);
        this.proxies.clear();
    }
    
    public void clearConnectionsOriginatingFrom(final BlockPos node, final World world) {
        this.resetCachedIndirectConnections(world, node);
        if (this.getMultimap(world.field_73011_w.getDimension()).containsKey(node)) {
            this.getMultimap(world.field_73011_w.getDimension()).get(node).clear();
        }
    }
    
    @Deprecated
    public void resetCachedIndirectConnections() {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            this.indirectConnections.clear();
            this.indirectConnectionsIgnoreOut.clear();
        }
        else {
            ImmersiveEngineering.proxy.clearConnectionModelCache();
        }
    }
    
    public void resetCachedIndirectConnections(final World w, @Nullable final BlockPos start) {
        if (FMLCommonHandler.instance().getEffectiveSide() != Side.SERVER) {
            ImmersiveEngineering.proxy.clearConnectionModelCache();
            return;
        }
        final int dimension = w.field_73011_w.getDimension();
        if (!this.directConnections.containsKey(dimension)) {
            return;
        }
        if (start == null) {
            for (final BlockPos pos : this.directConnections.get(dimension).keySet()) {
                final IImmersiveConnectable iic = ApiUtils.toIIC(pos, w);
                if (iic != null) {
                    iic.onConnectivityUpdate(pos, dimension);
                }
            }
            return;
        }
        final Map<BlockPos, Set<Connection>> connsForDim = this.directConnections.get(dimension);
        final Set<BlockPos> open = new HashSet<BlockPos>();
        open.add(start);
        final Set<BlockPos> closed = new HashSet<BlockPos>();
        while (!open.isEmpty()) {
            final Iterator<BlockPos> it = open.iterator();
            final BlockPos next = it.next();
            it.remove();
            closed.add(next);
            final IImmersiveConnectable iic2 = ApiUtils.toIIC(next, w);
            if (iic2 != null) {
                iic2.onConnectivityUpdate(next, dimension);
            }
            final Set<Connection> connsAtBlock = connsForDim.get(next);
            if (connsAtBlock != null) {
                for (final Connection c : connsAtBlock) {
                    if (!closed.contains(c.end)) {
                        open.add(c.end);
                    }
                }
            }
        }
    }
    
    public void removeConnectionAndDrop(final Connection conn, final World world, @Nullable final BlockPos dropPos) {
        this.removeConnection(world, conn);
        if (dropPos != null) {
            final double dx = dropPos.func_177958_n() + 0.5;
            final double dy = dropPos.func_177956_o() + 0.5;
            final double dz = dropPos.func_177952_p() + 0.5;
            if (world.func_82736_K().func_82766_b("doTileDrops")) {
                world.func_72838_d((Entity)new EntityItem(world, dx, dy, dz, conn.cableType.getWireCoil(conn)));
            }
        }
    }
    
    public void clearAllConnectionsFor(final BlockPos node, final World world, final boolean doDrops) {
        this.clearAllConnectionsFor(node, world, null, doDrops);
    }
    
    public void clearAllConnectionsFor(final BlockPos node, final World world, @Nullable IImmersiveConnectable iic, final boolean doDrops) {
        if (iic == null) {
            iic = ApiUtils.toIIC(node, world);
        }
        if (iic != null) {
            iic.removeCable(null);
        }
        if (this.getMultimap(world.field_73011_w.getDimension()).containsKey(node)) {
            for (final Connection con : this.getMultimap(world.field_73011_w.getDimension()).get(node)) {
                this.removeConnection(world, con, (iic != null) ? iic.getConnectionOffset(con) : Vec3d.field_186680_a, ApiUtils.getVecForIICAt(world, con.end, con));
                final double dx = node.func_177958_n() + 0.5 + Math.signum((float)(con.end.func_177958_n() - con.start.func_177958_n()));
                final double dy = node.func_177956_o() + 0.5 + Math.signum((float)(con.end.func_177956_o() - con.start.func_177956_o()));
                final double dz = node.func_177952_p() + 0.5 + Math.signum((float)(con.end.func_177952_p() - con.start.func_177952_p()));
                if (doDrops && world.func_82736_K().func_82766_b("doTileDrops")) {
                    world.func_72838_d((Entity)new EntityItem(world, dx, dy, dz, con.cableType.getWireCoil(con)));
                }
            }
        }
        IESaveData.setDirty(world.field_73011_w.getDimension());
    }
    
    public void setProxy(final DimensionBlockPos pos, final IICProxy p) {
        if (p == null) {
            this.proxies.remove(pos);
        }
        else {
            this.proxies.put(pos, p);
        }
    }
    
    public void addProxy(final IICProxy p) {
        if (p == null) {
            return;
        }
        this.setProxy(new DimensionBlockPos(p.getPos(), p.getDimension()), p);
    }
    
    public boolean clearAllConnectionsFor(final BlockPos node, final World world, @Nonnull final TargetingInfo target) {
        final IImmersiveConnectable iic = ApiUtils.toIIC(node, world);
        final WireType type = iic.getCableLimiter(target);
        if (type == null) {
            return false;
        }
        final int dim = world.field_73011_w.getDimension();
        this.resetCachedIndirectConnections(world, node);
        boolean ret = false;
        for (final Connection con : this.getMultimap(world.field_73011_w.getDimension()).get(node)) {
            if (con.cableType == type) {
                this.removeConnection(world, con);
                final double dx = node.func_177958_n() + 0.5 + Math.signum((float)(con.end.func_177958_n() - con.start.func_177958_n()));
                final double dy = node.func_177956_o() + 0.5 + Math.signum((float)(con.end.func_177956_o() - con.start.func_177956_o()));
                final double dz = node.func_177952_p() + 0.5 + Math.signum((float)(con.end.func_177952_p() - con.start.func_177952_p()));
                if (world.func_82736_K().func_82766_b("doTileDrops")) {
                    world.func_72838_d((Entity)new EntityItem(world, dx, dy, dz, con.cableType.getWireCoil(con)));
                }
                ret = true;
            }
        }
        if (world.func_175667_e(node)) {
            world.func_175641_c(node, world.func_180495_p(node).func_177230_c(), -1, 0);
        }
        IESaveData.setDirty(dim);
        return ret;
    }
    
    public Set<AbstractConnection> getIndirectEnergyConnections(final BlockPos node, final World world) {
        return this.getIndirectEnergyConnections(node, world, false);
    }
    
    public Set<AbstractConnection> getIndirectEnergyConnections(final BlockPos node, final World world, final boolean ignoreIsEnergyOutput) {
        final int dimension = world.field_73011_w.getDimension();
        if (!ignoreIsEnergyOutput && this.indirectConnections.containsKey(dimension) && ((Map)this.indirectConnections.get(dimension)).containsKey(node)) {
            return ((Map)this.indirectConnections.get(dimension)).get(node);
        }
        if (ignoreIsEnergyOutput && this.indirectConnectionsIgnoreOut.containsKey(dimension) && ((Map)this.indirectConnectionsIgnoreOut.get(dimension)).containsKey(node)) {
            return ((Map)this.indirectConnectionsIgnoreOut.get(dimension)).get(node);
        }
        final PriorityQueue<Pair<IImmersiveConnectable, Float>> queue = new PriorityQueue<Pair<IImmersiveConnectable, Float>>(Comparator.comparingDouble(Pair::getRight));
        final Set<AbstractConnection> closedList = Collections.newSetFromMap(new ConcurrentHashMap<AbstractConnection, Boolean>());
        final List<BlockPos> checked = new ArrayList<BlockPos>();
        final HashMap<BlockPos, BlockPos> backtracker = new HashMap<BlockPos, BlockPos>();
        checked.add(node);
        final Set<Connection> conL = this.getConnections(world, node);
        IImmersiveConnectable end = null;
        if (conL != null) {
            for (final Connection con : conL) {
                end = ApiUtils.toIIC(con.end, world);
                if (end != null) {
                    queue.add((Pair<IImmersiveConnectable, Float>)new ImmutablePair((Object)end, (Object)con.getBaseLoss()));
                    backtracker.put(con.end, node);
                }
            }
        }
        final int closedListMax = 1200;
        while (closedList.size() < 1200 && !queue.isEmpty()) {
            final Pair<IImmersiveConnectable, Float> pair = queue.poll();
            final IImmersiveConnectable next = (IImmersiveConnectable)pair.getLeft();
            final float loss = (float)pair.getRight();
            final BlockPos nextPos = ApiUtils.toBlockPos(next);
            if (!checked.contains(nextPos) && queue.stream().noneMatch(p -> p.getLeft().equals(nextPos))) {
                final boolean isOutput = next.isEnergyOutput();
                if (ignoreIsEnergyOutput || isOutput) {
                    BlockPos last = ApiUtils.toBlockPos(next);
                    WireType minimumType = null;
                    int distance = 0;
                    final List<Connection> connectionParts = new ArrayList<Connection>();
                    while (last != null) {
                        final BlockPos prev = last;
                        last = backtracker.get(last);
                        if (last != null) {
                            final Set<Connection> conLB = this.getConnections(world, last);
                            if (conLB == null) {
                                continue;
                            }
                            for (final Connection conB : conLB) {
                                if (conB.end.equals((Object)prev)) {
                                    connectionParts.add(0, conB);
                                    distance += conB.length;
                                    if (minimumType == null || conB.cableType.getTransferRate() < minimumType.getTransferRate()) {
                                        minimumType = conB.cableType;
                                        break;
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    closedList.add(new AbstractConnection(ApiUtils.toBlockPos(node), ApiUtils.toBlockPos(next), minimumType, distance, isOutput, (Connection[])connectionParts.toArray(new Connection[connectionParts.size()])));
                }
                final Set<Connection> conLN = this.getConnections(world, ApiUtils.toBlockPos(next));
                if (conLN != null) {
                    for (final Connection con2 : conLN) {
                        if (next.allowEnergyToPass(con2)) {
                            final IImmersiveConnectable end2 = ApiUtils.toIIC(con2.end, world);
                            final Optional<Pair<IImmersiveConnectable, Float>> existing = queue.stream().filter(p -> p.getLeft() == end).findAny();
                            final float newLoss = con2.getBaseLoss() + loss;
                            if (end2 == null || checked.contains(con2.end) || existing.map((Function<? super Pair<IImmersiveConnectable, Float>, ? extends Float>)Pair::getRight).orElse(Float.MAX_VALUE) <= newLoss) {
                                continue;
                            }
                            existing.ifPresent(p1 -> queue.removeIf(p2 -> p1.getLeft() == p2.getLeft()));
                            queue.add((Pair<IImmersiveConnectable, Float>)new ImmutablePair((Object)end2, (Object)newLoss));
                            backtracker.put(con2.end, ApiUtils.toBlockPos(next));
                        }
                    }
                }
                checked.add(ApiUtils.toBlockPos(next));
            }
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            if (ignoreIsEnergyOutput) {
                if (!this.indirectConnectionsIgnoreOut.containsKey(dimension)) {
                    this.indirectConnectionsIgnoreOut.put(dimension, (Object)new ConcurrentHashMap());
                }
                final Map<BlockPos, Set<AbstractConnection>> conns = (Map<BlockPos, Set<AbstractConnection>>)this.indirectConnectionsIgnoreOut.get(dimension);
                if (!conns.containsKey(node)) {
                    conns.put(node, Collections.newSetFromMap(new ConcurrentHashMap<AbstractConnection, Boolean>()));
                }
                conns.get(node).addAll(closedList);
            }
            else {
                if (!this.indirectConnections.containsKey(dimension)) {
                    this.indirectConnections.put(dimension, (Object)new ConcurrentHashMap());
                }
                final Map<BlockPos, Set<AbstractConnection>> conns = (Map<BlockPos, Set<AbstractConnection>>)this.indirectConnections.get(dimension);
                if (!conns.containsKey(node)) {
                    conns.put(node, Collections.newSetFromMap(new ConcurrentHashMap<AbstractConnection, Boolean>()));
                }
                conns.get(node).addAll(closedList);
            }
        }
        return closedList;
    }
    
    public static void handleEntityCollision(final BlockPos p, final Entity e) {
        if (!e.field_70170_p.field_72995_K && Config.IEConfig.enableWireDamage && e instanceof EntityLivingBase && !e.func_180431_b(IEDamageSources.wireShock) && (!(e instanceof EntityPlayer) || !((EntityPlayer)e).field_71075_bZ.field_75102_a)) {
            final Map<BlockPos, BlockWireInfo> mapForDim = (Map<BlockPos, BlockWireInfo>)ImmersiveNetHandler.INSTANCE.blockWireMap.func_76041_a(e.field_71093_bK);
            if (mapForDim != null) {
                final BlockWireInfo info = mapForDim.get(p);
                if (info != null) {
                    handleMapForDamage(info.in, (EntityLivingBase)e, p);
                    handleMapForDamage(info.near, (EntityLivingBase)e, p);
                }
            }
        }
    }
    
    private static void handleMapForDamage(final Set<Triple<Connection, Vec3d, Vec3d>> in, final EntityLivingBase e, final BlockPos here) {
        final double KNOCKBACK_PER_DAMAGE = 10.0;
        if (!in.isEmpty()) {
            final AxisAlignedBB eAabb = e.func_174813_aQ();
            for (final Triple<Connection, Vec3d, Vec3d> conn : in) {
                if (((Connection)conn.getLeft()).cableType.canCauseDamage()) {
                    final double extra = ((Connection)conn.getLeft()).cableType.getDamageRadius();
                    final AxisAlignedBB includingExtra = eAabb.func_186662_g(extra).func_72317_d((double)(-here.func_177958_n()), (double)(-here.func_177956_o()), (double)(-here.func_177952_p()));
                    final boolean endpointsInEntity = includingExtra.func_72318_a((Vec3d)conn.getMiddle()) || includingExtra.func_72318_a((Vec3d)conn.getRight());
                    final RayTraceResult rayRes = endpointsInEntity ? null : includingExtra.func_72327_a((Vec3d)conn.getMiddle(), (Vec3d)conn.getRight());
                    if (!endpointsInEntity && (rayRes == null || rayRes.field_72313_a != RayTraceResult.Type.BLOCK)) {
                        continue;
                    }
                    IImmersiveConnectable iic = ApiUtils.toIIC(((Connection)conn.getLeft()).start, e.field_70170_p);
                    float damage = 0.0f;
                    if (iic != null) {
                        damage = iic.getDamageAmount((Entity)e, (Connection)conn.getLeft());
                    }
                    if (damage == 0.0f) {
                        iic = ApiUtils.toIIC(((Connection)conn.getLeft()).end, e.field_70170_p);
                        if (iic != null) {
                            damage = iic.getDamageAmount((Entity)e, (Connection)conn.getLeft());
                        }
                    }
                    if (damage == 0.0f) {
                        continue;
                    }
                    final IEDamageSources.ElectricDamageSource dmg = IEDamageSources.causeWireDamage(damage, ((Connection)conn.getLeft()).cableType.getElectricSource());
                    if (!dmg.apply((Entity)e)) {
                        continue;
                    }
                    damage = dmg.dmg;
                    final Vec3d v = e.func_70040_Z();
                    ApiUtils.knockbackNoSource(e, damage / 10.0, v.field_72450_a, v.field_72449_c);
                    iic.processDamage((Entity)e, damage, (Connection)conn.getLeft());
                }
            }
        }
    }
    
    public Connection getReverseConnection(final int world, final Connection ret) {
        return this.getConnections(world, ret.end).stream().filter(ret::hasSameConnectors).findAny().orElse(null);
    }
    
    static {
        INSTANCE = new ImmersiveNetHandler();
    }
    
    public static class Connection implements Comparable<Connection>
    {
        public BlockPos start;
        public BlockPos end;
        public WireType cableType;
        public int length;
        public Vec3d[] catenaryVertices;
        public static final int vertices = 17;
        public boolean vertical;
        public double catOffsetX;
        public double catOffsetY;
        public double catA;
        public double horizontalLength;
        public Vec3d across;
        
        public Connection(final BlockPos start, final BlockPos end, final WireType cableType, final int length) {
            this.vertical = false;
            this.across = null;
            this.start = start;
            this.end = end;
            this.cableType = cableType;
            this.length = length;
        }
        
        public boolean hasSameConnectors(final Connection con) {
            final boolean n0 = this.start.equals((Object)con.start) && this.end.equals((Object)con.end);
            final boolean n2 = this.start.equals((Object)con.end) && this.end.equals((Object)con.start);
            return n0 || n2;
        }
        
        public Vec3d[] getSubVertices(final Vec3d start, final Vec3d end) {
            if (this.catenaryVertices == null) {
                this.catenaryVertices = ApiUtils.getConnectionCatenary(this, start, end);
                this.vertical = (start.field_72450_a == end.field_72450_a && start.field_72449_c == end.field_72449_c);
            }
            return this.catenaryVertices;
        }
        
        public Vec3d[] getSubVertices(final World world) {
            return this.getSubVertices(ApiUtils.getVecForIICAt(world, this.start, this), ApiUtils.getVecForIICAt(world, this.end, this));
        }
        
        @Deprecated
        public Vec3d getVecAt(final double pos, final Vec3d vStart, final Vec3d across, final double lengthHor) {
            this.getSubVertices(vStart, vStart.func_178787_e(across));
            return this.getVecAt(pos);
        }
        
        public Vec3d getVecAt(double pos) {
            pos = MathHelper.func_151237_a(pos, 0.0, 1.0);
            if (this.vertical) {
                return this.catenaryVertices[0].func_178787_e(this.across.func_186678_a(pos));
            }
            return this.catenaryVertices[0].func_72441_c(pos * this.across.field_72450_a, this.catA * Math.cosh((pos * this.horizontalLength - this.catOffsetX) / this.catA) + this.catOffsetY, pos * this.across.field_72449_c);
        }
        
        public double getSlopeAt(double pos) {
            pos = MathHelper.func_151237_a(pos, 0.0, 1.0);
            if (this.vertical) {
                return Double.POSITIVE_INFINITY;
            }
            return Math.sinh((pos * this.horizontalLength - this.catOffsetX) / this.catA);
        }
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            if (this.start != null) {
                tag.func_74783_a("start", new int[] { this.start.func_177958_n(), this.start.func_177956_o(), this.start.func_177952_p() });
            }
            if (this.end != null) {
                tag.func_74783_a("end", new int[] { this.end.func_177958_n(), this.end.func_177956_o(), this.end.func_177952_p() });
            }
            tag.func_74778_a("cableType", this.cableType.getUniqueName());
            tag.func_74768_a("length", this.length);
            return tag;
        }
        
        public static Connection readFromNBT(final NBTTagCompound tag) {
            if (tag == null) {
                return null;
            }
            final int[] iStart = tag.func_74759_k("start");
            final BlockPos start = new BlockPos(iStart[0], iStart[1], iStart[2]);
            final int[] iEnd = tag.func_74759_k("end");
            final BlockPos end = new BlockPos(iEnd[0], iEnd[1], iEnd[2]);
            final WireType type = ApiUtils.getWireTypeFromNBT(tag, "cableType");
            if (start != null && end != null && type != null) {
                return new Connection(start, end, type, tag.func_74762_e("length"));
            }
            return null;
        }
        
        @Override
        public int compareTo(@Nonnull final Connection o) {
            if (this == o) {
                return 0;
            }
            final int distComp = Integer.compare(this.length, o.length);
            final int cableComp = -1 * Integer.compare(this.cableType.getTransferRate(), o.cableType.getTransferRate());
            if (cableComp != 0) {
                return cableComp;
            }
            if (distComp != 0) {
                return distComp;
            }
            if (this.start.func_177958_n() != o.start.func_177958_n()) {
                return (this.start.func_177958_n() > o.start.func_177958_n()) ? 1 : -1;
            }
            if (this.start.func_177956_o() != o.start.func_177956_o()) {
                return (this.start.func_177956_o() > o.start.func_177956_o()) ? 1 : -1;
            }
            if (this.start.func_177952_p() != o.start.func_177952_p()) {
                return (this.start.func_177952_p() > o.start.func_177952_p()) ? 1 : -1;
            }
            if (this.end.func_177958_n() != o.end.func_177958_n()) {
                return (this.end.func_177958_n() > o.end.func_177958_n()) ? 1 : -1;
            }
            if (this.end.func_177956_o() != o.end.func_177956_o()) {
                return (this.end.func_177956_o() > o.end.func_177956_o()) ? 1 : -1;
            }
            if (this.end.func_177952_p() != o.end.func_177952_p()) {
                return (this.end.func_177952_p() > o.end.func_177952_p()) ? 1 : -1;
            }
            return 0;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof Connection && this.compareTo((Connection)obj) == 0;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.start, this.end, this.cableType);
        }
        
        public float getBaseLoss() {
            return this.getBaseLoss(0.0f);
        }
        
        public float getBaseLoss(final float mod) {
            final float lengthRelative = this.length / (float)this.cableType.getMaxLength();
            return (float)(lengthRelative * this.cableType.getLossRatio() * (1.0f + mod));
        }
    }
    
    public static class AbstractConnection extends Connection
    {
        public Connection[] subConnections;
        public boolean isEnergyOutput;
        private float avgLoss;
        
        public AbstractConnection(final BlockPos start, final BlockPos end, final WireType cableType, final int length, final Connection... subConnections) {
            this(start, end, cableType, length, true, subConnections);
        }
        
        public AbstractConnection(final BlockPos start, final BlockPos end, final WireType cableType, final int length, final boolean output, final Connection... subConnections) {
            super(start, end, cableType, length);
            this.avgLoss = -1.0f;
            this.isEnergyOutput = output;
            this.subConnections = subConnections;
        }
        
        public float getPreciseLossRate(final int energyInput, final int connectorMaxInput) {
            float f = 0.0f;
            for (final Connection c : this.subConnections) {
                final float mod = (connectorMaxInput - energyInput) / (float)connectorMaxInput / 0.25f * 0.1f;
                f += c.getBaseLoss(mod);
            }
            return Math.min(f, 1.0f);
        }
        
        public float getAverageLossRate() {
            if (this.avgLoss < 0.0f) {
                float f = 0.0f;
                for (final Connection c : this.subConnections) {
                    f += c.getBaseLoss();
                }
                this.avgLoss = Math.min(f, 1.0f);
            }
            return this.avgLoss;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            if (!super.equals(o)) {
                return false;
            }
            final AbstractConnection that = (AbstractConnection)o;
            return Arrays.equals(this.subConnections, that.subConnections);
        }
        
        @Override
        public int hashCode() {
            int result = super.hashCode();
            result = 31 * result + Arrays.hashCode(this.subConnections);
            return result;
        }
        
        @Override
        public int compareTo(@Nonnull final Connection other) {
            if (!(other instanceof AbstractConnection)) {
                return -other.compareTo((Connection)this);
            }
            final AbstractConnection otherAbstract = (AbstractConnection)other;
            if (this.getAverageLossRate() != otherAbstract.getAverageLossRate()) {
                return Double.compare(this.getAverageLossRate(), otherAbstract.getAverageLossRate());
            }
            return super.compareTo(other);
        }
    }
    
    public class BlockWireInfo
    {
        @Nonnull
        public final Set<Triple<Connection, Vec3d, Vec3d>> in;
        @Nonnull
        public final Set<Triple<Connection, Vec3d, Vec3d>> near;
        
        public BlockWireInfo() {
            this.in = Collections.newSetFromMap(new ConcurrentHashMap<Triple<Connection, Vec3d, Vec3d>, Boolean>());
            this.near = Collections.newSetFromMap(new ConcurrentHashMap<Triple<Connection, Vec3d, Vec3d>, Boolean>());
        }
    }
    
    public class BlockPlaceListener implements IWorldEventListener
    {
        public void func_184376_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState, final int flags) {
            final Map<BlockPos, BlockWireInfo> worldMap = (Map<BlockPos, BlockWireInfo>)ImmersiveNetHandler.this.blockWireMap.func_76041_a(worldIn.field_73011_w.getDimension());
            if (worldMap != null && !worldIn.field_72995_K && (flags & 0x1) != 0x0 && newState.func_177230_c().func_176209_a(newState, false)) {
                final BlockWireInfo info = worldMap.get(pos);
                if (info != null) {
                    final Set<Triple<Connection, Vec3d, Vec3d>> conns = info.in;
                    final Set<Pair<Connection, BlockPos>> toBreak = new HashSet<Pair<Connection, BlockPos>>();
                    for (final Triple<Connection, Vec3d, Vec3d> conn : conns) {
                        final Vec3d[] verts = ((Connection)conn.getLeft()).getSubVertices(worldIn);
                        if (!Utils.isVecInBlock(verts[0], pos, ((Connection)conn.getLeft()).start) && !Utils.isVecInBlock(verts[verts.length - 1], pos, ((Connection)conn.getLeft()).start)) {
                            BlockPos dropPos = pos;
                            if (!ApiUtils.preventsConnection(worldIn, pos, newState, (Vec3d)conn.getMiddle(), (Vec3d)conn.getRight())) {
                                continue;
                            }
                            for (final EnumFacing f : EnumFacing.field_82609_l) {
                                if (worldIn.func_175623_d(pos.func_177972_a(f))) {
                                    dropPos = dropPos.func_177972_a(f);
                                    break;
                                }
                            }
                            toBreak.add((Pair<Connection, BlockPos>)new ImmutablePair(conn.getLeft(), (Object)dropPos));
                        }
                    }
                    for (final Pair<Connection, BlockPos> b : toBreak) {
                        ImmersiveNetHandler.this.removeConnectionAndDrop((Connection)b.getLeft(), worldIn, (BlockPos)b.getRight());
                    }
                }
            }
        }
        
        public void func_174959_b(@Nonnull final BlockPos pos) {
        }
        
        public void func_147585_a(final int x1, final int y1, final int z1, final int x2, final int y2, final int z2) {
        }
        
        public void func_184375_a(final EntityPlayer player, @Nonnull final SoundEvent soundIn, @Nonnull final SoundCategory category, final double x, final double y, final double z, final float volume, final float pitch) {
        }
        
        public void func_184377_a(@Nonnull final SoundEvent soundIn, @Nonnull final BlockPos pos) {
        }
        
        public void func_180442_a(final int particleID, final boolean ignoreRange, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, @Nonnull final int... parameters) {
        }
        
        public void func_190570_a(final int id, final boolean ignoreRange, final boolean p_190570_3_, final double x, final double y, final double z, final double xSpeed, final double ySpeed, final double zSpeed, @Nonnull final int... parameters) {
        }
        
        public void func_72703_a(@Nonnull final Entity entityIn) {
        }
        
        public void func_72709_b(@Nonnull final Entity entityIn) {
        }
        
        public void func_180440_a(final int soundID, @Nonnull final BlockPos pos, final int data) {
        }
        
        public void func_180439_a(final EntityPlayer player, final int type, @Nonnull final BlockPos blockPosIn, final int data) {
        }
        
        public void func_180441_b(final int breakerId, @Nonnull final BlockPos pos, final int progress) {
        }
    }
}
