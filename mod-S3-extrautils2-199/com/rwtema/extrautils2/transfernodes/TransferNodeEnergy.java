// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.google.common.util.concurrent.Futures;
import com.google.common.base.Throwables;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.google.common.util.concurrent.FutureCallback;
import java.util.concurrent.Callable;
import net.minecraft.util.HttpUtil;
import com.rwtema.extrautils2.utils.blockaccess.ThreadSafeBlockAccess;
import net.minecraft.world.WorldServer;
import java.util.LinkedList;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.utils.PositionPool;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.CapGetter;
import net.minecraft.world.IBlockAccess;
import java.util.HashSet;
import net.minecraftforge.energy.IEnergyStorage;
import javax.annotation.Nullable;
import java.util.ArrayList;
import com.google.common.util.concurrent.ListenableFuture;

public class TransferNodeEnergy extends Grocket
{
    public static final int MAX_SEND = 10000;
    static boolean sending;
    public ListenableFuture<Runnable> submit;
    boolean needsRecheck;
    @Nullable
    ArrayList<TileIndexer.SidedPos> dests;
    int sentPerTick;
    public IEnergyStorage storage;
    
    public TransferNodeEnergy() {
        this.needsRecheck = true;
        this.sentPerTick = 0;
        this.storage = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(int energy, final boolean simulate) {
                if (TransferNodeEnergy.sending) {
                    return 0;
                }
                try {
                    TransferNodeEnergy.sending = true;
                    final ArrayList<TileIndexer.SidedPos> dests = TransferNodeEnergy.this.dests;
                    if (dests == null) {
                        return 0;
                    }
                    energy = Math.min(10000 - TransferNodeEnergy.this.sentPerTick, energy);
                    if (energy <= 0) {
                        return 0;
                    }
                    final HashSet<IEnergyStorage> storages = new HashSet<IEnergyStorage>();
                    final World world = TransferNodeEnergy.this.holder.world();
                    for (final TileIndexer.SidedPos pos : dests) {
                        final IPipe pipe = TransferHelper.getPipe((IBlockAccess)world, pos.pos);
                        if (pipe != null) {
                            final IEnergyStorage capability = pipe.getCapability((IBlockAccess)world, pos.pos, pos.side, CapGetter.energyReceiver);
                            if (capability == null) {
                                TransferNodeEnergy.this.needsRecheck = true;
                            }
                            else {
                                storages.add(capability);
                            }
                        }
                    }
                    if (storages.isEmpty()) {
                        return 0;
                    }
                    int sent = 0;
                    if (!simulate) {
                        for (int i = 0; i < 3; ++i) {
                            final int limit = energy / storages.size();
                            if (limit <= 0) {
                                break;
                            }
                            for (final IEnergyStorage storage : storages) {
                                sent += storage.receiveEnergy(Math.min(energy - sent, limit), false);
                                if (sent >= energy) {
                                    break;
                                }
                            }
                        }
                    }
                    if (sent < energy) {
                        for (final IEnergyStorage storage2 : storages) {
                            sent += storage2.receiveEnergy(energy - sent, simulate);
                            if (sent >= energy) {
                                break;
                            }
                        }
                    }
                    final TransferNodeEnergy this$0 = TransferNodeEnergy.this;
                    this$0.sentPerTick += sent;
                    return sent;
                }
                finally {
                    TransferNodeEnergy.sending = false;
                }
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int getEnergyStored() {
                return 0;
            }
            
            public int getMaxEnergyStored() {
                return 10000;
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public boolean canReceive() {
                return true;
            }
        };
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.storage);
        }
        return super.getCapability(capability);
    }
    
    @Override
    public boolean onActivated(final EntityPlayer playerIn, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.needsRecheck = true;
    }
    
    @Override
    public void func_73660_a() {
        this.sentPerTick = 0;
        if (this.holder.func_145831_w().field_72995_K) {
            return;
        }
        if (this.submit != null) {
            return;
        }
        if (!this.needsRecheck && this.holder.func_145831_w().func_82737_E() % 200L != 0L) {
            return;
        }
        final PositionPool pool = new PositionPool();
        final BlockPos intern = pool.intern(this.holder.func_174877_v());
        final HashSet<BlockPos> alreadyChecked = new HashSet<BlockPos>();
        final LinkedList<BlockPos> toCheck = new LinkedList<BlockPos>();
        toCheck.add(intern);
        final IBlockAccess world = (IBlockAccess)new ThreadSafeBlockAccess((WorldServer)this.holder.func_145831_w());
        Futures.addCallback((ListenableFuture)(this.submit = (ListenableFuture<Runnable>)HttpUtil.field_180193_a.submit((Callable)new Callable<Runnable>() {
            @Override
            public Runnable call() throws Exception {
                final ArrayList<TileIndexer.SidedPos> sides = new ArrayList<TileIndexer.SidedPos>();
                BlockPos pos1;
                while ((pos1 = toCheck.poll()) != null) {
                    if (TransferNodeEnergy.this.holder.func_145837_r()) {
                        return null;
                    }
                    final IPipe pipe = TransferHelper.getPipe(world, pos1);
                    if (pipe == null) {
                        continue;
                    }
                    for (final EnumFacing facing : EnumFacing.values()) {
                        if (pipe.hasCapability(world, pos1, facing, CapGetter.energyReceiver)) {
                            sides.add(new TileIndexer.SidedPos(pos1, facing));
                        }
                        final BlockPos offset = pool.offset(pos1, facing);
                        if (!alreadyChecked.contains(offset)) {
                            final IPipe otherPipe = TransferHelper.getPipe(world, offset);
                            if (otherPipe != null && ((pipe.canOutput(world, pos1, facing, null) && otherPipe.canInput(world, offset, facing.func_176734_d())) || (pipe.canInput(world, pos1, facing) && otherPipe.canOutput(world, offset, facing.func_176734_d(), null)))) {
                                alreadyChecked.add(offset);
                                toCheck.add(offset);
                            }
                        }
                    }
                }
                return () -> TransferNodeEnergy.this.process(sides);
            }
        })), (FutureCallback)new FutureCallback<Runnable>() {
            public void onSuccess(final Runnable result) {
                if (result != null) {
                    FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(result);
                }
                TransferNodeEnergy.this.submit = null;
            }
            
            public void onFailure(@Nonnull final Throwable t) {
                FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    throw Throwables.propagate(t);
                });
                TransferNodeEnergy.this.submit = null;
            }
        });
    }
    
    public void process(final ArrayList<TileIndexer.SidedPos> sides) {
        this.dests = sides;
    }
    
    @Override
    public GrocketType getType() {
        return GrocketType.TRANSFER_NODE_ENERGY;
    }
    
    @Override
    public float getPower() {
        return 0.0f;
    }
    
    static {
        TransferNodeEnergy.sending = false;
    }
}
