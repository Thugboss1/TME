// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraftforge.common.model.animation.CapabilityAnimation;
import thecodex6824.thaumicaugmentation.api.impetus.node.CapabilityImpetusNode;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.animation.Event;
import net.minecraft.world.World;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.impetus.node.ConsumeResult;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.common.util.AnimationHelper;
import net.minecraftforge.client.model.animation.Animation;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.common.tiles.crafting.TileVoidSiphon;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import java.util.function.Function;
import thecodex6824.thaumicaugmentation.api.augment.AugmentAPI;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import java.util.Map;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import java.util.Deque;
import java.util.Collection;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.SimpleImpetusConsumer;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusDiffuser extends TileEntity implements ITickable, IBreakCallback, IAnimatedTile
{
    protected SimpleImpetusConsumer consumer;
    protected IAnimationStateMachine asm;
    protected TimeValues.VariableValue actionTime;
    protected boolean lastState;
    protected int ticks;
    
    public TileImpetusDiffuser() {
        this.lastState = false;
        this.consumer = new SimpleImpetusConsumer(2, 0) {
            @Override
            public Vec3d getBeamEndpoint() {
                return new Vec3d(TileImpetusDiffuser.this.field_174879_c.func_177958_n() + 0.5, TileImpetusDiffuser.this.field_174879_c.func_177956_o() + 0.21875, TileImpetusDiffuser.this.field_174879_c.func_177952_p() + 0.5);
            }
        };
        this.ticks = ThreadLocalRandom.current().nextInt(20);
        this.actionTime = new TimeValues.VariableValue(-1.0f);
        this.asm = ThaumicAugmentation.proxy.loadASM(new ResourceLocation("thaumicaugmentation", "asms/block/impetus_diffuser.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"cycle_length", (Object)new TimeValues.VariableValue(2.0f), (Object)"act_time", (Object)this.actionTime, (Object)"delay", (Object)new TimeValues.VariableValue((float)this.ticks)));
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 20 == 0 && (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IEnabledBlock.ENABLED)) {
            for (final EntityLivingBase entity : this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(7.0))) {
                if (entity instanceof EntityPlayer) {
                    final EntityPlayer player = (EntityPlayer)entity;
                    for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                        final IImpetusStorage storage = (IImpetusStorage)stack.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                        if (storage != null && storage.canReceive()) {
                            final long canReceive = Math.min(storage.receiveEnergy(Long.MAX_VALUE, true), 25L);
                            final ConsumeResult result = this.consumer.consume(canReceive, false);
                            if (storage.receiveEnergy(result.energyConsumed, false) > 0L) {
                                ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), player.func_174791_d().func_72441_c(0.0, (double)(player.field_70131_O / 2.0f), 0.0));
                                NodeHelper.syncAllImpetusTransactions(result.paths.keySet());
                                for (final Map.Entry<Deque<IImpetusNode>, Long> entry : result.paths.entrySet()) {
                                    NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        final IAugmentableItem augmentable = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (augmentable != null) {
                            for (final ItemStack s : augmentable.getAllAugments()) {
                                final IImpetusStorage augStorage = (IImpetusStorage)s.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                                if (augStorage != null && augStorage.canReceive()) {
                                    final long canReceive2 = Math.min(augStorage.receiveEnergy(Long.MAX_VALUE, true), 25L);
                                    final ConsumeResult result2 = this.consumer.consume(canReceive2, false);
                                    if (augStorage.receiveEnergy(result2.energyConsumed, false) > 0L) {
                                        ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), player.func_174791_d().func_72441_c(0.0, (double)(player.field_70131_O / 2.0f), 0.0));
                                        NodeHelper.syncAllImpetusTransactions(result2.paths.keySet());
                                        for (final Map.Entry<Deque<IImpetusNode>, Long> entry2 : result2.paths.entrySet()) {
                                            NodeHelper.damageEntitiesFromTransaction(entry2.getKey(), entry2.getValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
                    for (final ItemStack stack2 : func.apply((Entity)entity)) {
                        final IImpetusStorage storage2 = (IImpetusStorage)stack2.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                        if (storage2 != null && storage2.canReceive()) {
                            final long canReceive3 = Math.min(storage2.receiveEnergy(Long.MAX_VALUE, true), 25L);
                            final ConsumeResult result3 = this.consumer.consume(canReceive3, false);
                            if (storage2.receiveEnergy(result3.energyConsumed, false) > 0L) {
                                ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), entity.func_174791_d());
                                NodeHelper.syncAllImpetusTransactions(result3.paths.keySet());
                                for (final Map.Entry<Deque<IImpetusNode>, Long> entry3 : result3.paths.entrySet()) {
                                    NodeHelper.damageEntitiesFromTransaction(entry3.getKey(), entry3.getValue());
                                }
                            }
                        }
                        final IAugmentableItem augmentable2 = (IAugmentableItem)stack2.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (augmentable2 != null) {
                            for (final ItemStack s2 : augmentable2.getAllAugments()) {
                                final IImpetusStorage augStorage2 = (IImpetusStorage)s2.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                                if (augStorage2 != null && augStorage2.canReceive()) {
                                    final long canReceive4 = Math.min(augStorage2.receiveEnergy(Long.MAX_VALUE, true), 25L);
                                    final ConsumeResult result4 = this.consumer.consume(canReceive4, false);
                                    if (augStorage2.receiveEnergy(result4.energyConsumed, false) > 0L) {
                                        ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), entity.func_174791_d());
                                        NodeHelper.syncAllImpetusTransactions(result4.paths.keySet());
                                        for (final Map.Entry<Deque<IImpetusNode>, Long> entry4 : result4.paths.entrySet()) {
                                            NodeHelper.damageEntitiesFromTransaction(entry4.getKey(), entry4.getValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                final IImpetusStorage entityStorage = (IImpetusStorage)entity.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                if (entityStorage != null && entityStorage.canReceive()) {
                    final long canReceive5 = Math.min(entityStorage.receiveEnergy(Long.MAX_VALUE, true), 25L);
                    final ConsumeResult result5 = this.consumer.consume(canReceive5, false);
                    if (entityStorage.receiveEnergy(result5.energyConsumed, false) <= 0L) {
                        continue;
                    }
                    ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.5, 0.5), entity.func_174791_d());
                    NodeHelper.syncAllImpetusTransactions(result5.paths.keySet());
                    for (final Map.Entry<Deque<IImpetusNode>, Long> entry5 : result5.paths.entrySet()) {
                        NodeHelper.damageEntitiesFromTransaction(entry5.getKey(), entry5.getValue());
                    }
                }
            }
            final BlockPos.MutableBlockPos check = new BlockPos.MutableBlockPos();
            for (int y = -4; y < 5; ++y) {
                for (int x = -4; x < 5; ++x) {
                    for (int z = -4; z < 5; ++z) {
                        check.func_181079_c(x + this.field_174879_c.func_177958_n(), y + this.field_174879_c.func_177956_o(), z + this.field_174879_c.func_177952_p());
                        final IBlockState state = this.field_145850_b.func_180495_p((BlockPos)check);
                        if (state.func_177230_c() == BlocksTC.voidSiphon) {
                            final TileEntity tile = this.field_145850_b.func_175625_s((BlockPos)check);
                            if (tile instanceof TileVoidSiphon) {
                                final TileVoidSiphon siphon = (TileVoidSiphon)tile;
                                if (BlockStateUtils.isEnabled(state)) {
                                    final ItemStack initial = siphon.func_70301_a(0);
                                    if (initial.func_190926_b() || (initial.func_77973_b() == ItemsTC.voidSeed && initial.func_190916_E() < initial.func_77976_d())) {
                                        final ConsumeResult result = this.consumer.consume(75L, false);
                                        if (result.energyConsumed > 0L) {
                                            NodeHelper.syncAllImpetusTransactions(result.paths.keySet());
                                            for (final Map.Entry<Deque<IImpetusNode>, Long> entry : result.paths.entrySet()) {
                                                NodeHelper.damageEntitiesFromTransaction(entry.getKey(), entry.getValue());
                                            }
                                            final TileVoidSiphon tileVoidSiphon = siphon;
                                            tileVoidSiphon.progress += (int)(result.energyConsumed / 1.5f);
                                            if ((this.ticks - 1) % 40 == 0) {
                                                ImpetusAPI.createImpetusParticles(this.field_145850_b, new Vec3d((Vec3i)this.field_174879_c).func_72441_c(0.5, 0.65, 0.5), new Vec3d((Vec3i)check).func_72441_c(0.5, 0.85, 0.5));
                                            }
                                            boolean sync = false;
                                            while (siphon.progress >= 2000) {
                                                final ItemStack contained = siphon.func_70301_a(0);
                                                if (!contained.func_190926_b() && (contained.func_77973_b() != ItemsTC.voidSeed || contained.func_190916_E() >= contained.func_77976_d())) {
                                                    break;
                                                }
                                                final TileVoidSiphon tileVoidSiphon2 = siphon;
                                                tileVoidSiphon2.progress -= 2000;
                                                if (contained.func_190926_b()) {
                                                    siphon.func_70299_a(0, new ItemStack(ItemsTC.voidSeed));
                                                }
                                                else {
                                                    siphon.func_70299_a(0, new ItemStack(contained.func_77973_b(), contained.func_190916_E() + 1));
                                                }
                                                sync = true;
                                            }
                                            if (sync) {
                                                siphon.syncTile(false);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else if (this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0) {
            final IBlockState state2 = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean enabled = state2.func_177227_a().contains(IEnabledBlock.ENABLED) && (boolean)state2.func_177229_b((IProperty)IEnabledBlock.ENABLED);
            if (enabled != this.lastState) {
                this.lastState = enabled;
                this.actionTime.setValue(Animation.getWorldTime(this.field_145850_b, Animation.getPartialTickTime()));
                AnimationHelper.transitionSafely(this.asm, this.lastState ? "starting" : "stopping");
            }
        }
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
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    public void handleEvents(final float time, final Iterable<Event> pastEvents) {
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        tag.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.consumer.init(this.field_145850_b);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.consumer.serializeNBT());
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.consumer.deserializeNBT(nbt.func_74775_l("node"));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityImpetusNode.IMPETUS_NODE || capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.consumer);
        }
        if (capability == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
