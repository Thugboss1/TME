// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import java.util.HashSet;
import java.util.function.BinaryOperator;
import java.util.Comparator;
import net.minecraft.util.math.Vec3i;
import java.util.function.Function;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Map;
import vazkii.botania.api.mana.ManaNetworkEvent;
import vazkii.botania.api.mana.TileSignature;
import java.util.Set;
import net.minecraft.world.World;
import java.util.WeakHashMap;
import vazkii.botania.api.internal.IManaNetwork;

public final class ManaNetworkHandler implements IManaNetwork
{
    public static final ManaNetworkHandler instance;
    private final WeakHashMap<World, Set<TileSignature>> manaPools;
    private final WeakHashMap<World, Set<TileSignature>> manaCollectors;
    
    public ManaNetworkHandler() {
        this.manaPools = new WeakHashMap<World, Set<TileSignature>>();
        this.manaCollectors = new WeakHashMap<World, Set<TileSignature>>();
    }
    
    @SubscribeEvent
    public void onNetworkEvent(final ManaNetworkEvent event) {
        final Map<World, Set<TileSignature>> map = (event.type == ManaNetworkEvent.ManaBlockType.COLLECTOR) ? this.manaCollectors : this.manaPools;
        if (event.action == ManaNetworkEvent.Action.ADD) {
            this.add(map, event.tile);
        }
        else {
            this.remove(map, event.tile);
        }
    }
    
    @Override
    public void clear() {
        this.manaPools.clear();
        this.manaCollectors.clear();
    }
    
    @Override
    public TileEntity getClosestPool(final BlockPos pos, final World world, final int limit) {
        if (this.manaPools.containsKey(world)) {
            return this.getClosest(this.manaPools.get(world), pos, world.field_72995_K, limit);
        }
        return null;
    }
    
    @Override
    public TileEntity getClosestCollector(final BlockPos pos, final World world, final int limit) {
        if (this.manaCollectors.containsKey(world)) {
            return this.getClosest(this.manaCollectors.get(world), pos, world.field_72995_K, limit);
        }
        return null;
    }
    
    public boolean isCollectorIn(final TileEntity tile) {
        return this.isIn(tile, this.manaCollectors);
    }
    
    public boolean isPoolIn(final TileEntity tile) {
        return this.isIn(tile, this.manaPools);
    }
    
    private boolean isIn(final TileEntity tile, final Map<World, Set<TileSignature>> map) {
        final Set<TileSignature> set = map.get(tile.func_145831_w());
        return set != null && set.contains(new TileSignature(tile, tile.func_145831_w().field_72995_K));
    }
    
    private TileEntity getClosest(final Set<TileSignature> tiles, final BlockPos pos, final boolean remoteCheck, final int limit) {
        return tiles.stream().filter(ts -> ts.isRemote() == remoteCheck).map((Function<? super Object, ? extends TileEntity>)TileSignature::getTile).filter(t -> !t.func_145837_r()).filter(t -> t.func_174877_v().func_177951_i((Vec3i)pos) <= limit * limit).reduce(BinaryOperator.minBy(Comparator.comparing(t -> t.func_174877_v().func_177951_i((Vec3i)pos), (Comparator<? super Object>)Double::compare))).orElse(null);
    }
    
    private void remove(final Map<World, Set<TileSignature>> map, final TileEntity tile) {
        final World world = tile.func_145831_w();
        if (!map.containsKey(world)) {
            return;
        }
        map.get(world).remove(new TileSignature(tile, tile.func_145831_w().field_72995_K));
    }
    
    private void add(final Map<World, Set<TileSignature>> map, final TileEntity tile) {
        final World world = tile.func_145831_w();
        map.putIfAbsent(world, new HashSet<TileSignature>());
        map.get(world).add(new TileSignature(tile, tile.func_145831_w().field_72995_K));
    }
    
    @Override
    public Set<TileSignature> getAllCollectorsInWorld(final World world) {
        return this.getAllInWorld(this.manaCollectors, world);
    }
    
    @Override
    public Set<TileSignature> getAllPoolsInWorld(final World world) {
        return this.getAllInWorld(this.manaPools, world);
    }
    
    private Set<TileSignature> getAllInWorld(final Map<World, Set<TileSignature>> map, final World world) {
        return map.getOrDefault(world, new HashSet<TileSignature>());
    }
    
    static {
        instance = new ManaNetworkHandler();
    }
}
