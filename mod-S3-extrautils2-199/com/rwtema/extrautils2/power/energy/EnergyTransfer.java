// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.energy;

import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import java.util.List;
import java.util.Iterator;
import gnu.trove.iterator.TIntObjectIterator;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.energy.IEnergyStorage;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import com.google.common.collect.HashMultimap;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;

public class EnergyTransfer
{
    public static final ResourceLocation ENERGY_SYSTEM_STORAGE_KEY;
    public static final Collection<ResourceLocation> ENERGY_SYSTEM_STORAGE;
    public static final ResourceLocation ENERGY_SYSTEM_TRANSMITTER_KEY;
    public static final Collection<ResourceLocation> ENERGY_SYSTEM_TRANSMITTERS;
    public static final int MAX_TRANSFER = 80;
    public static final int REBUILD_TIME = 100;
    static final EnumFacing[] sidesPlusNull;
    public static int tick;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)EnergyTransfer.class);
    }
    
    @SubscribeEvent
    public static void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        ++EnergyTransfer.tick;
        if (EnergyTransfer.tick >= 100) {
            EnergyTransfer.tick = 0;
        }
        final TIntObjectIterator<PowerManager.PowerFreq> iterator = (TIntObjectIterator<PowerManager.PowerFreq>)PowerManager.instance.frequencyHolders.iterator();
        while (iterator.hasNext()) {
            iterator.advance();
            final PowerManager.PowerFreq freq = (PowerManager.PowerFreq)iterator.value();
            if (!freq.isPowered()) {
                continue;
            }
            final Collection<TilePowerBattery> storages = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
            if (storages == null) {
                continue;
            }
            if (storages.isEmpty()) {
                continue;
            }
            final Collection<TilePowerTransmitter> transmitters = freq.getSubTypes(EnergyTransfer.ENERGY_SYSTEM_TRANSMITTER_KEY);
            if (transmitters == null) {
                continue;
            }
            if (transmitters.isEmpty()) {
                continue;
            }
            int totalEnergyAvailable = 0;
            for (final TilePowerBattery storage : storages) {
                if (!storage.func_145837_r()) {
                    totalEnergyAvailable += storage.energy.getEnergyStored();
                }
            }
            if (totalEnergyAvailable == 0) {
                continue;
            }
            final HashMultimap<World, BlockPos> targets = (HashMultimap<World, BlockPos>)HashMultimap.create();
            for (final TilePowerTransmitter transmitter : transmitters) {
                if (transmitter.func_145837_r()) {
                    continue;
                }
                final World world = transmitter.func_145831_w();
                if (world == null) {
                    continue;
                }
                final List<BlockPos> targetList = transmitter.getTargets(EnergyTransfer.tick == 0);
                if (targetList == null) {
                    continue;
                }
                targets.putAll((Object)world, (Iterable)targetList);
            }
            if (targets.isEmpty()) {
                continue;
            }
            final WeakLinkedSet<IEnergyStorage> receivers = new WeakLinkedSet<IEnergyStorage>();
            final Iterator iterator4 = targets.keySet().iterator();
            while (iterator4.hasNext()) {
                final World world = (World)iterator4.next();
                final Set<BlockPos> blockPoses = targets.get((Object)world);
                for (final BlockPos pos : blockPoses) {
                    if (world.func_175667_e(pos)) {
                        final TileEntity tile = world.func_175625_s(pos);
                        if (!isValidOutput(tile)) {
                            continue;
                        }
                        for (final EnumFacing facing : EnergyTransfer.sidesPlusNull) {
                            final IEnergyStorage storage2 = CapGetter.energyReceiver.getInterface((ICapabilityProvider)tile, facing);
                            if (storage2 != null) {
                                receivers.add(storage2);
                                if (facing == null) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            if (receivers.isEmpty()) {
                return;
            }
            final EnumFacing[] facings = EnumFacing.values();
            final int transfer = Math.min(80, totalEnergyAvailable) / receivers.size();
            int toExtract = sendPower(totalEnergyAvailable, receivers, facings, transfer);
            if (receivers.size() > 1) {
                toExtract += sendPower(totalEnergyAvailable - toExtract, receivers, facings, 80 - transfer);
            }
            for (final TilePowerBattery storage3 : storages) {
                if (!storage3.func_145837_r()) {
                    toExtract -= storage3.energy.extractEnergy(toExtract, false);
                    if (toExtract == 0) {
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    private static int sendPower(int totalEnergyAvailable, final Collection<IEnergyStorage> receivers, final EnumFacing[] facings, final int maxTransfer) {
        int sentPower = 0;
        for (final IEnergyStorage receiver : receivers) {
            if (totalEnergyAvailable <= 0) {
                break;
            }
            final int sendAvailable = Math.min(maxTransfer, totalEnergyAvailable);
            if (sendAvailable <= 0 || !receiver.canReceive()) {
                continue;
            }
            final int i = receiver.receiveEnergy(sendAvailable, false);
            totalEnergyAvailable -= i;
            sentPower += i;
        }
        return sentPower;
    }
    
    public static boolean isValidOutput(final TileEntity tile) {
        return !(tile instanceof TilePowerBattery) && CapGetter.energyReceiver.hasInterface((ICapabilityProvider)tile, null);
    }
    
    static {
        ENERGY_SYSTEM_STORAGE_KEY = new ResourceLocation("extrautils2", "EnergySystemStorage");
        ENERGY_SYSTEM_STORAGE = (Collection)ImmutableList.of((Object)EnergyTransfer.ENERGY_SYSTEM_STORAGE_KEY);
        ENERGY_SYSTEM_TRANSMITTER_KEY = new ResourceLocation("extrautils2", "EnergySystemTransmitters");
        ENERGY_SYSTEM_TRANSMITTERS = (Collection)ImmutableList.of((Object)EnergyTransfer.ENERGY_SYSTEM_TRANSMITTER_KEY);
        sidesPlusNull = new EnumFacing[] { null, EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST };
        EnergyTransfer.tick = 0;
    }
}
