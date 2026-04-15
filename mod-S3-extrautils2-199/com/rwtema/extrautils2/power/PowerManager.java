// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import gnu.trove.iterator.TObjectFloatIterator;
import gnu.trove.iterator.TIntIterator;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.UnmodifiableIterator;
import gnu.trove.iterator.TIntObjectIterator;
import java.util.function.Consumer;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashSet;
import java.util.HashMap;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.ChunkEvent;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import java.util.Collection;
import gnu.trove.TIntCollection;
import gnu.trove.list.linked.TIntLinkedList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import gnu.trove.procedure.TIntObjectProcedure;
import com.rwtema.extrautils2.utils.helpers.DescribeHelper;
import java.util.List;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import gnu.trove.map.hash.TObjectFloatHashMap;
import net.minecraft.world.World;
import java.util.Map;
import com.rwtema.extrautils2.power.player.PlayerPowerManager;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import gnu.trove.map.hash.TIntIntHashMap;
import java.lang.ref.ReferenceQueue;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.WeakHashMap;
import com.mojang.authlib.GameProfile;
import gnu.trove.map.hash.TIntObjectHashMap;
import gnu.trove.set.hash.TIntHashSet;

public class PowerManager
{
    public static final PowerManager instance;
    public static final Object MUTEX;
    private static final int REFRESH_TIME = 600;
    public final TIntHashSet lockedFrequencies;
    public final TIntObjectHashMap<GameProfile> frequncies;
    public final WeakHashMap<EntityPlayerMP, PowerFreq> assignedValuesPlayer;
    public final TIntObjectHashMap<TIntHashSet> alliances;
    public final ReferenceQueue<Object> weakPowersToRemove;
    public final TIntObjectHashMap<PowerFreq> frequencyHolders;
    private final TIntIntHashMap links;
    private final WeakLinkedSet<IPower> powersToAdd;
    private final WeakLinkedSet<IPower> powersToRemove;
    public WeakHashMap<IPower, PowerFreq> assignedValues;
    int p;
    public boolean dirty;
    UnloadedChunkPower unloadedChunkManager;
    private boolean playersDirty;
    
    public PowerManager() {
        this.lockedFrequencies = new TIntHashSet();
        this.frequncies = (TIntObjectHashMap<GameProfile>)new TIntObjectHashMap();
        this.assignedValuesPlayer = new WeakHashMap<EntityPlayerMP, PowerFreq>();
        this.alliances = (TIntObjectHashMap<TIntHashSet>)new TIntObjectHashMap();
        this.weakPowersToRemove = new ReferenceQueue<Object>();
        this.frequencyHolders = (TIntObjectHashMap<PowerFreq>)new TIntObjectHashMap();
        this.links = new TIntIntHashMap();
        this.powersToAdd = new WeakLinkedSet<IPower>();
        this.powersToRemove = new WeakLinkedSet<IPower>();
        this.assignedValues = new WeakHashMap<IPower, PowerFreq>();
        this.p = 0;
        this.dirty = true;
        this.unloadedChunkManager = new UnloadedChunkPower();
        this.playersDirty = true;
    }
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)PowerManager.instance);
        MinecraftForge.EVENT_BUS.register((Object)new PlayerPowerManager());
    }
    
    public static float getEfficiency(final IPower power) {
        final IWorldPowerMultiplier multiplier = power.getMultiplier();
        if (!multiplier.hasInefficiencies()) {
            return 1.0f;
        }
        final PowerFreq freq = PowerManager.instance.getPowerFreq(power.frequency());
        final float v = power.getPower();
        float total = 0.0f;
        final WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> providers = (v < 0.0f) ? freq.worldPowerCreators : freq.worldPowerDrainers;
        for (final Map.Entry<World, TObjectFloatHashMap<IWorldPowerMultiplier>> entry : providers.entrySet()) {
            if (entry.getValue().containsKey((Object)multiplier)) {
                final float am = entry.getValue().get((Object)multiplier);
                if (Float.isNaN(am)) {
                    continue;
                }
                total += am * multiplier.multiplier(entry.getKey());
            }
        }
        final float v2 = multiplier.alterTotal(total);
        return v2 / total;
    }
    
    public static float getCurrentPower(final IPower power) {
        final float v = power.getPower();
        if (v == 0.0f) {
            return 0.0f;
        }
        final IWorldPowerMultiplier multiplier = power.getMultiplier();
        return v * multiplier.multiplier(power.world());
    }
    
    public static boolean areFreqOnSameGrid(final int freq, final int frequency) {
        return freq == frequency || PowerManager.instance.getPowerFreq(freq) == PowerManager.instance.getPowerFreq(frequency);
    }
    
    public static boolean canUse(final EntityPlayer player, final IPower power) {
        if (!(player instanceof EntityPlayerMP)) {
            return false;
        }
        if (!PowerManager.instance.lockedFrequencies.contains(power.frequency())) {
            return true;
        }
        final int basePlayerFreq = Freq.getBasePlayerFreq((EntityPlayerMP)player);
        return basePlayerFreq != 0 && areFreqOnSameGrid(power.frequency(), basePlayerFreq);
    }
    
    public static void addPulse(final int frequency, final float pulseTime) {
        if (pulseTime == 0.0f) {
            return;
        }
        final long t = (long)Math.ceil(pulseTime / 0.05f);
        addPulseTime(frequency, t);
    }
    
    public static void addPulseTime(final int frequency, final long t) {
        if (t == 0L) {
            return;
        }
        final long totalWorldTime = DimensionManager.getWorld(0).func_82737_E();
        long offset;
        if (FrequencyPulses.pulsesMap.containsKey(frequency)) {
            final long prevPulseTimer = FrequencyPulses.pulsesMap.get(frequency);
            offset = prevPulseTimer - totalWorldTime;
            if (offset < 0L) {
                offset = 0L;
            }
        }
        else {
            offset = 0L;
        }
        FrequencyPulses.pulsesMap.put(frequency, totalWorldTime + t + offset);
        FrequencyPulses.INSTANCE.markDirty();
    }
    
    public boolean sameTeam(int a, int b) {
        if (a == b) {
            return true;
        }
        if (this.links.containsKey(a)) {
            a = this.links.get(a);
        }
        if (this.links.containsKey(b)) {
            b = this.links.get(b);
        }
        return a == b;
    }
    
    public void clear() {
        synchronized (PowerManager.MUTEX) {
            this.frequncies.clear();
            this.p = 0;
            while (this.weakPowersToRemove.poll() != null) {}
            this.links.clear();
            this.frequencyHolders.clear();
            this.powersToAdd.clear();
            this.powersToRemove.clear();
            this.assignedValuesPlayer.clear();
            this.playersDirty = true;
            this.assignedValues.clear();
            this.alliances.clear();
            this.unloadedChunkManager.freqs.clear();
        }
    }
    
    public void getDebug(final List<String> info) {
        final TIntObjectProcedure<Object> procedure = (TIntObjectProcedure<Object>)((a, b) -> {
            info.add(a + "=" + b.toString());
            return true;
        });
        DescribeHelper.addDescription(info, "Frequencies");
        this.frequncies.forEachEntry((TIntObjectProcedure)procedure);
        DescribeHelper.addDescription(info, "Alliances");
        this.alliances.forEachEntry((TIntObjectProcedure)procedure);
        DescribeHelper.addDescription(info, "AssignedValues");
        DescribeHelper.addDescription(info, this.assignedValues);
        DescribeHelper.addDescription(info, "Frequencie Holders");
        this.frequencyHolders.forEachEntry((TIntObjectProcedure)new TIntObjectProcedure<PowerFreq>() {
            public boolean execute(final int a, final PowerFreq b) {
                DescribeHelper.addDescription(info, "Init");
                this.describe(a, b);
                DescribeHelper.addDescription(info, "QRefresh");
                b.quickRefresh();
                this.describe(a, b);
                DescribeHelper.addDescription(info, "FRefresh");
                b.refresh();
                this.describe(a, b);
                return true;
            }
            
            public void describe(final int a, final PowerFreq b) {
                DescribeHelper.addDescription(info, (Object)("Freq = " + a), 2);
                DescribeHelper.addDescription(info, (Object)"Power", 2);
                DescribeHelper.addDescription(info, (Object)(b.powerDrained + " " + b.powerCreated), 3);
                DescribeHelper.addDescription(info, (Object)"Players", 2);
                DescribeHelper.addDescription(info, b.players, 3);
                DescribeHelper.addDescription(info, (Object)"Creators", 2);
                DescribeHelper.addDescription(info, b.worldPowerCreators, 3);
                DescribeHelper.addDescription(info, (Object)"Drainers", 2);
                DescribeHelper.addDescription(info, b.worldPowerDrainers, 3);
                DescribeHelper.addDescription(info, (Object)"IPowers", 2);
                DescribeHelper.addDescription(info, b.powerHandlers, 3);
            }
        });
    }
    
    public void reassignValues() {
        this.dirty = true;
        this.playersDirty = true;
    }
    
    public void remake() {
        synchronized (PowerManager.MUTEX) {
            this.dirty = false;
            this.playersDirty = true;
            this.unloadedChunkManager.dirty = true;
            PowerSettings.instance.markDirty();
            this.links.clear();
            for (final EntityPlayerMP entityPlayerMP : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                this.frequncies.put(Freq.getBasePlayerFreq(entityPlayerMP), (Object)entityPlayerMP.func_146103_bH());
            }
            final int[] keys = this.frequncies.keys();
            final TIntObjectHashMap<TIntHashSet> mutualAlliances = (TIntObjectHashMap<TIntHashSet>)new TIntObjectHashMap();
            for (final int a : keys) {
                final TIntHashSet set = new TIntHashSet();
                for (final int b : keys) {
                    if (this.areAAndBMutualAllies(a, b)) {
                        set.add(b);
                    }
                }
                mutualAlliances.put(a, (Object)set);
            }
            for (final int a : keys) {
                if (!this.links.containsKey(a)) {
                    final TIntLinkedList toProcess = new TIntLinkedList();
                    toProcess.add(a);
                    while (!toProcess.isEmpty()) {
                        final int b2 = toProcess.removeAt(0);
                        if (this.links.containsKey(b2)) {
                            continue;
                        }
                        this.links.put(b2, a);
                        final TIntHashSet allies = (TIntHashSet)mutualAlliances.get(b2);
                        if (allies == null) {
                            continue;
                        }
                        toProcess.addAll((TIntCollection)allies);
                    }
                }
            }
            for (final int key : keys) {
                if (this.links.get(key) == key) {
                    this.links.remove(key);
                }
            }
            for (final PowerFreq powerFreq : this.frequencyHolders.valueCollection()) {
                this.powersToAdd.addAll((Collection<?>)powerFreq.powerHandlers);
            }
            this.frequencyHolders.clear();
        }
    }
    
    public void addPowerHandler(final IPower needer) {
        synchronized (PowerManager.MUTEX) {
            this.powersToAdd.add(needer);
        }
    }
    
    public boolean isPowered(final EntityPlayerMP player) {
        PowerFreq powerFreq = this.assignedValuesPlayer.get(player);
        if (powerFreq == null) {
            if (!PlayerHelper.isPlayerReal((EntityPlayer)player)) {
                return false;
            }
            powerFreq = this.getPowerFreq(Freq.getBasePlayerFreq(player));
        }
        return powerFreq != null && powerFreq.isPowered();
    }
    
    @Nullable
    public PowerFreq getPowerFreqRaw(final int frequency) {
        final int i = this.links.containsKey(frequency) ? this.links.get(frequency) : frequency;
        return (PowerFreq)this.frequencyHolders.get(i);
    }
    
    public PowerFreq getPowerFreq(final int frequency) {
        final int i = this.links.containsKey(frequency) ? this.links.get(frequency) : frequency;
        PowerFreq powerFreq = (PowerFreq)this.frequencyHolders.get(i);
        if (powerFreq == null) {
            synchronized (PowerManager.MUTEX) {
                powerFreq = new PowerFreq(i);
                powerFreq.dirty = true;
                this.frequencyHolders.put(i, (Object)powerFreq);
            }
        }
        return powerFreq;
    }
    
    public boolean areAAndBMutualAllies(final int a, final int b) {
        return this.doesAWishToAllyWithB(a, b) && this.doesAWishToAllyWithB(b, a);
    }
    
    public boolean doesAWishToAllyWithB(final int a, final int b) {
        final TIntHashSet tIntHashSet = (TIntHashSet)this.alliances.get(a);
        return tIntHashSet != null && tIntHashSet.contains(b);
    }
    
    public void removePowerHandler(final IPower needer) {
        synchronized (PowerManager.MUTEX) {
            this.powersToRemove.add(needer);
        }
    }
    
    public void markDirty(final IPower power) {
        PowerFreq powerFreq = this.assignedValues.get(power);
        if (powerFreq == null) {
            powerFreq = this.getPowerFreq(power.frequency());
        }
        powerFreq.dirty = true;
    }
    
    @SubscribeEvent
    public void onChunkUnload(final ChunkEvent.Load event) {
        if (!event.getWorld().field_72995_K) {
            this.unloadedChunkManager.dirty = true;
        }
    }
    
    @SubscribeEvent
    public void onChunkUnload(final ChunkEvent.Unload event) {
        this.unloadedChunkManager.dirty = true;
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerChangedDimensionEvent event) {
        this.playersDirty = true;
    }
    
    @SubscribeEvent
    public void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        this.playersDirty = true;
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerRespawnEvent event) {
        this.playersDirty = true;
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent event) {
        this.playersDirty = true;
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerLoggedOutEvent event) {
        this.playersDirty = true;
    }
    
    @SubscribeEvent
    public void tick(final TickEvent.ServerTickEvent event) {
        ++this.p;
        if (this.p > 600) {
            this.p = 0;
        }
        synchronized (PowerManager.MUTEX) {
            if (this.dirty) {
                this.remake();
            }
            Object x;
            while ((x = this.weakPowersToRemove.poll()) != null) {
                this.powersToRemove.add((IPower)x);
                this.unloadedChunkManager.dirty = true;
            }
            if (!this.powersToRemove.isEmpty()) {
                for (final IPower iPower : this.powersToRemove) {
                    PowerFreq powerFreq = this.assignedValues.get(iPower);
                    if (powerFreq == null) {
                        powerFreq = this.getPowerFreq(iPower.frequency());
                    }
                    powerFreq.powerHandlers.remove(iPower);
                    powerFreq.subTypes = null;
                    powerFreq.dirty = true;
                }
                this.powersToRemove.clear();
                this.unloadedChunkManager.dirty = true;
            }
            if (!this.powersToAdd.isEmpty()) {
                for (final IPower iPower : this.powersToAdd) {
                    if (!iPower.isLoaded()) {
                        continue;
                    }
                    final PowerFreq powerFreq = this.getPowerFreq(iPower.frequency());
                    powerFreq.powerHandlers.add(iPower);
                    powerFreq.subTypes = null;
                    if (this.assignedValues.containsKey(iPower)) {
                        final PowerFreq oldFreq = this.assignedValues.get(iPower);
                        oldFreq.powerHandlers.remove(iPower);
                        oldFreq.subTypes = null;
                        oldFreq.dirty = true;
                    }
                    this.assignedValues.put(iPower, powerFreq);
                    powerFreq.dirty = true;
                }
                this.powersToAdd.clear();
                this.unloadedChunkManager.dirty = true;
            }
            if (this.playersDirty) {
                this.assignedValuesPlayer.clear();
                final TIntObjectIterator<PowerFreq> iterator = (TIntObjectIterator<PowerFreq>)this.frequencyHolders.iterator();
                while (iterator.hasNext()) {
                    iterator.advance();
                    final PowerFreq value = (PowerFreq)iterator.value();
                    value.playerFreqs.clear();
                    value.players.clear();
                }
                final LinkedHashSet<PowerFreq> freqs = new LinkedHashSet<PowerFreq>();
                for (final EntityPlayerMP entityPlayerMP : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                    final int basePlayerFreq = Freq.getBasePlayerFreq(entityPlayerMP);
                    final PowerFreq freq = this.getPowerFreq(basePlayerFreq);
                    this.assignedValuesPlayer.put(entityPlayerMP, freq);
                    freq.players.add(entityPlayerMP);
                    freq.playerFreqs.add(basePlayerFreq);
                    freqs.add(freq);
                }
                for (final PowerFreq freq2 : freqs) {
                    freq2.dirty = true;
                }
                this.unloadedChunkManager.dirty = true;
                this.playersDirty = false;
            }
            if (this.unloadedChunkManager.dirty) {
                this.unloadedChunkManager.dirty = false;
                this.unloadedChunkManager.rebuild();
            }
            final ImmutableList<PowerFreq> powerFreqs = (ImmutableList<PowerFreq>)ImmutableList.copyOf(this.frequencyHolders.valueCollection());
            final List<Integer> toRemove = new ArrayList<Integer>();
            for (final PowerFreq powerFreq2 : powerFreqs) {
                if (powerFreq2.dirty || powerFreq2.refresh_delta == this.p) {
                    if (powerFreq2.refresh()) {
                        powerFreq2.dirty = false;
                    }
                    else {
                        toRemove.add(powerFreq2.frequency);
                    }
                }
                else {
                    powerFreq2.quickRefresh();
                }
            }
            toRemove.forEach(this.frequencyHolders::remove);
        }
    }
    
    static {
        instance = new PowerManager();
        MUTEX = new Object();
    }
    
    public static class PowerFreq implements IPowerReport
    {
        final int frequency;
        public WeakLinkedSet<IPower> powerHandlers;
        float powerDrained;
        float powerCreated;
        TIntHashSet playerFreqs;
        WeakLinkedSet<EntityPlayerMP> players;
        int refresh_delta;
        public boolean dirty;
        private WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> worldPowerCreators;
        private WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> worldPowerDrainers;
        private HashMap<ResourceLocation, Collection<IPowerSubType>> subTypes;
        
        public PowerFreq(final int frequency) {
            this.powerHandlers = new WeakLinkedSet<IPower>();
            this.playerFreqs = new TIntHashSet();
            this.players = new WeakLinkedSet<EntityPlayerMP>();
            this.refresh_delta = XURandom.rand.nextInt(600);
            this.dirty = true;
            this.worldPowerCreators = new WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>>();
            this.worldPowerDrainers = new WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>>();
            this.frequency = frequency;
        }
        
        @Nullable
        public <T extends IPower> Collection<T> getSubTypes(final ResourceLocation location) {
            HashMap<ResourceLocation, Collection<IPowerSubType>> map = this.subTypes;
            if (map == null) {
                synchronized (PowerManager.MUTEX) {
                    map = this.subTypes;
                    if (map == null) {
                        map = (this.subTypes = new HashMap<ResourceLocation, Collection<IPowerSubType>>());
                        for (final IPower power : this.powerHandlers) {
                            if (power instanceof IPowerSubType) {
                                for (final ResourceLocation resourceLocation : ((IPowerSubType)power).getTypes()) {
                                    map.computeIfAbsent(resourceLocation, f -> new WeakLinkedSet()).add((Object)power);
                                }
                            }
                        }
                    }
                }
            }
            return (Collection)map.get(location);
        }
        
        public boolean refresh() {
            this.worldPowerDrainers.clear();
            this.worldPowerCreators.clear();
            for (final IPower powerHandler : this.powerHandlers) {
                if (!powerHandler.isLoaded()) {
                    continue;
                }
                float i = powerHandler.getPower();
                if (Float.isNaN(i)) {
                    continue;
                }
                final IWorldPowerMultiplier multiplier = powerHandler.getMultiplier();
                WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> type;
                if (i > 0.0f) {
                    type = this.worldPowerDrainers;
                }
                else {
                    type = this.worldPowerCreators;
                    i = -i;
                }
                final World world = powerHandler.world();
                final TObjectFloatHashMap<IWorldPowerMultiplier> typeMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)type.computeIfAbsent(world, k -> new TObjectFloatHashMap());
                typeMap.adjustOrPutValue((Object)multiplier, i, i);
            }
            this.quickRefresh();
            return !this.powerHandlers.isEmpty() || !this.players.isEmpty();
        }
        
        public void quickRefresh() {
            final boolean oldPowered = this.powerDrained <= this.powerCreated;
            final float prevCreated = this.powerCreated;
            final float prevDrained = this.powerDrained;
            this.powerCreated = this.calcPower(this.worldPowerCreators);
            this.powerDrained = this.calcPower(this.worldPowerDrainers);
            final TIntIterator iterator = this.playerFreqs.iterator();
            long t = -1L;
            while (iterator.hasNext()) {
                final int freq = iterator.next();
                if (FrequencyPulses.pulsesMap.containsKey(freq)) {
                    final long l = FrequencyPulses.pulsesMap.get(freq);
                    if (t == -1L) {
                        t = DimensionManager.getWorld(0).func_82737_E();
                    }
                    final long offset = l - t;
                    if (offset < 0L) {
                        FrequencyPulses.pulsesMap.remove(freq);
                        FrequencyPulses.INSTANCE.markDirty();
                    }
                    else {
                        this.powerDrained += offset * 0.05f;
                    }
                }
            }
            final boolean newPower = this.powerDrained <= this.powerCreated;
            if (this.dirty || newPower != oldPowered) {
                this.changeStatus(newPower);
            }
            if (this.dirty || prevCreated != this.powerCreated || prevDrained != this.powerDrained) {
                this.sendNetworkUpdates();
            }
        }
        
        public void getRawTypes(final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeCreators, final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeDrainers) {
            this.calcPower(this.worldPowerCreators, rawTypeCreators);
            this.calcPower(this.worldPowerDrainers, rawTypeDrainers);
            final TIntIterator iterator = this.playerFreqs.iterator();
            while (iterator.hasNext()) {
                final UnloadedChunkPower.FreqData freqData = (UnloadedChunkPower.FreqData)PowerManager.instance.unloadedChunkManager.freqs.get(iterator.next());
                if (freqData != null) {
                    freqData.getPowerCreated(rawTypeCreators);
                    freqData.getPowerDrained(rawTypeDrainers);
                }
            }
        }
        
        private float calcPower(final WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> multiplierCache) {
            final TObjectFloatHashMap<IWorldPowerMultiplier> sums = (TObjectFloatHashMap<IWorldPowerMultiplier>)new TObjectFloatHashMap(10, 0.5f, 0.0f);
            for (final Map.Entry<World, TObjectFloatHashMap<IWorldPowerMultiplier>> entry : multiplierCache.entrySet()) {
                final TObjectFloatIterator<IWorldPowerMultiplier> iterator = (TObjectFloatIterator<IWorldPowerMultiplier>)entry.getValue().iterator();
                while (iterator.hasNext()) {
                    iterator.advance();
                    final IWorldPowerMultiplier powerMultiplier = (IWorldPowerMultiplier)iterator.key();
                    final float multiplier = powerMultiplier.multiplier(entry.getKey());
                    if (Float.isNaN(multiplier)) {
                        continue;
                    }
                    final float value = iterator.value();
                    final float v = multiplier * value;
                    sums.adjustOrPutValue((Object)powerMultiplier, v, v);
                }
            }
            float p = 0.0f;
            final TObjectFloatIterator<IWorldPowerMultiplier> iterator2 = (TObjectFloatIterator<IWorldPowerMultiplier>)sums.iterator();
            while (iterator2.hasNext()) {
                iterator2.advance();
                p += ((IWorldPowerMultiplier)iterator2.key()).alterTotal(iterator2.value());
            }
            return p;
        }
        
        private void calcPower(final WeakHashMap<World, TObjectFloatHashMap<IWorldPowerMultiplier>> multiplierCache, final TIntObjectHashMap<TObjectFloatHashMap<IWorldPowerMultiplier>> rawTypeMap) {
            for (final Map.Entry<World, TObjectFloatHashMap<IWorldPowerMultiplier>> entry : multiplierCache.entrySet()) {
                final TObjectFloatIterator<IWorldPowerMultiplier> iterator = (TObjectFloatIterator<IWorldPowerMultiplier>)entry.getValue().iterator();
                while (iterator.hasNext()) {
                    iterator.advance();
                    final float v = iterator.value();
                    if (!Float.isNaN(v)) {
                        final World key = entry.getKey();
                        final int dimension = key.field_73011_w.getDimension();
                        TObjectFloatHashMap<IWorldPowerMultiplier> floatMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)rawTypeMap.get(dimension);
                        if (floatMap == null) {
                            rawTypeMap.put(dimension, (Object)(floatMap = (TObjectFloatHashMap<IWorldPowerMultiplier>)new TObjectFloatHashMap()));
                        }
                        floatMap.adjustOrPutValue(iterator.key(), v, v);
                    }
                }
            }
        }
        
        public void sendNetworkUpdates() {
            for (final EntityPlayerMP player : this.players) {
                NetworkHandler.sendPacketToPlayer(new PacketPower(this.powerCreated, this.powerDrained), (EntityPlayer)player);
            }
        }
        
        public void changeStatus(final boolean powered) {
            for (final IPower powerNeeder : this.powerHandlers) {
                powerNeeder.powerChanged(powered);
            }
        }
        
        @Override
        public boolean isPowered() {
            return this.powerDrained <= this.powerCreated;
        }
        
        @Override
        public float getPowerDrain() {
            return this.powerDrained;
        }
        
        @Override
        public float getPowerCreated() {
            return this.powerCreated;
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketPower extends XUPacketServerToClient
    {
        float powerCreated;
        float powerUsed;
        
        public PacketPower() {
        }
        
        public PacketPower(final float powerCreated, final float powerUsed) {
            this.powerCreated = powerCreated;
            this.powerUsed = powerUsed;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeFloat(this.powerCreated);
            this.writeFloat(this.powerUsed);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.powerCreated = this.readFloat();
            this.powerUsed = this.readFloat();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            ClientPower.powerCreated = this.powerCreated;
            ClientPower.powerDrained = this.powerUsed;
            return null;
        }
    }
    
    public interface IPowerReport
    {
        boolean isPowered();
        
        float getPowerDrain();
        
        float getPowerCreated();
    }
}
