// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thaumcraft.api.aspects.Aspect;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Deque;
import java.util.Map;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.SimpleImpetusConsumer;
import net.minecraftforge.items.ItemStackHandler;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileVoidRechargePedestal extends TileEntity implements ITickable, IBreakCallback
{
    protected ItemStackHandler inventory;
    protected SimpleImpetusConsumer consumer;
    protected int ticks;
    
    public TileVoidRechargePedestal() {
        this.inventory = new ItemStackHandler(1) {
            public boolean isItemValid(final int slot, @Nonnull final ItemStack stack) {
                if (stack.hasCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null)) {
                    return true;
                }
                final IAugmentableItem item = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                if (item != null) {
                    for (final ItemStack s : item.getAllAugments()) {
                        if (s.hasCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null)) {
                            return true;
                        }
                    }
                }
                return false;
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
            
            protected void onContentsChanged(final int slot) {
                TileVoidRechargePedestal.this.func_70296_d();
                TileVoidRechargePedestal.this.field_145850_b.func_184138_a(TileVoidRechargePedestal.this.field_174879_c, TileVoidRechargePedestal.this.field_145850_b.func_180495_p(TileVoidRechargePedestal.this.field_174879_c), TileVoidRechargePedestal.this.field_145850_b.func_180495_p(TileVoidRechargePedestal.this.field_174879_c), 6);
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (this.isItemValid(slot, stack)) {
                    return super.insertItem(slot, stack, simulate);
                }
                return stack;
            }
        };
        this.consumer = new SimpleImpetusConsumer(1, 0);
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 10 == 0 && !this.inventory.getStackInSlot(0).func_190926_b()) {
            boolean sync = false;
            final ArrayList<Map<Deque<IImpetusNode>, Long>> transactions = new ArrayList<Map<Deque<IImpetusNode>, Long>>();
            final ItemStack stack = this.inventory.getStackInSlot(0);
            IImpetusStorage storage = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
            if (storage != null) {
                final long receivable = storage.receiveEnergy(Long.MAX_VALUE, true);
                final ConsumeResult consume = this.consumer.consume(receivable, false);
                if (storage.receiveEnergy(consume.energyConsumed, false) > 0L) {
                    sync = true;
                    transactions.add(consume.paths);
                }
            }
            final IAugmentableItem aug = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
            if (aug != null) {
                for (final ItemStack augment : aug.getAllAugments()) {
                    storage = (IImpetusStorage)augment.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                    if (storage != null) {
                        final long receivable2 = storage.receiveEnergy(Long.MAX_VALUE, true);
                        final ConsumeResult consume2 = this.consumer.consume(receivable2, false);
                        if (storage.receiveEnergy(consume2.energyConsumed, false) > 0L) {
                            sync = true;
                            transactions.add(consume2.paths);
                        }
                    }
                }
            }
            if (sync) {
                this.func_70296_d();
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 6);
                for (final Map<Deque<IImpetusNode>, Long> map : transactions) {
                    NodeHelper.syncAllImpetusTransactions(map.keySet());
                    for (final Map.Entry<Deque<IImpetusNode>, Long> entry : map.entrySet()) {
                        NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                    }
                }
                TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.SPARK, new double[] { this.field_174879_c.func_177958_n() + 0.5 + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.25, this.field_174879_c.func_177956_o() + 0.9 + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.25, this.field_174879_c.func_177952_p() + 0.5 + (this.field_145850_b.field_73012_v.nextFloat() - this.field_145850_b.field_73012_v.nextFloat()) * 0.25, 1.5, Aspect.ELDRITCH.getColor() }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), 64.0));
            }
        }
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, this.inventory.serializeNBT());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.inventory.deserializeNBT(pkt.func_148857_g());
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        if (this.field_145850_b != null) {
            this.consumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
        }
    }
    
    public void func_145834_a(final World worldIn) {
        super.func_145834_a(worldIn);
        this.consumer.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
    }
    
    public void onLoad() {
        this.consumer.init(this.field_145850_b);
        ThaumicAugmentation.proxy.registerRenderableImpetusNode(this.consumer);
    }
    
    public void onBlockBroken() {
        if (!this.field_145850_b.field_72995_K) {
            NodeHelper.syncDestroyedImpetusNode(this.consumer);
        }
        this.consumer.destroy();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.consumer);
    }
    
    public void onChunkUnload() {
        this.consumer.unload();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.consumer);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        tag.func_74782_a("inv", (NBTBase)this.inventory.serializeNBT());
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.consumer.deserializeNBT(nbt.func_74775_l("node"));
        this.inventory.deserializeNBT(nbt.func_74775_l("inv"));
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        tag.func_74782_a("inv", (NBTBase)this.inventory.serializeNBT());
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.consumer.init(this.field_145850_b);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || capability == CapabilityImpetusNode.IMPETUS_NODE || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.inventory);
        }
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.consumer);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
