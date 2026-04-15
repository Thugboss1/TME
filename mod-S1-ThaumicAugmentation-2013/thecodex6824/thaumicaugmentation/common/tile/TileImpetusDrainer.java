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
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.api.impetus.node.IImpetusNode;
import thecodex6824.thaumicaugmentation.api.impetus.node.NodeHelper;
import thecodex6824.thaumicaugmentation.common.util.AnimationHelper;
import net.minecraftforge.client.model.animation.Animation;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.impetus.CapabilityImpetusStorage;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.AxisAlignedBB;
import thaumcraft.common.entities.EntityFluxRift;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.concurrent.ThreadLocalRandom;
import thecodex6824.thaumicaugmentation.api.impetus.IImpetusStorage;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import thecodex6824.thaumicaugmentation.api.impetus.WeakImpetusStorage;
import net.minecraft.util.math.Vec3d;
import thecodex6824.thaumicaugmentation.api.impetus.node.prefab.BufferedImpetusProvider;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileImpetusDrainer extends TileEntity implements ITickable, IBreakCallback, IAnimatedTile
{
    protected BufferedImpetusProvider provider;
    protected Vec3d lastRiftPos;
    protected WeakImpetusStorage storage;
    protected IAnimationStateMachine asm;
    protected TimeValues.VariableValue actionTime;
    protected boolean lastState;
    protected int ticks;
    
    public TileImpetusDrainer() {
        this.lastState = false;
        this.storage = new WeakImpetusStorage() {
            @Override
            public long extractEnergy(final long maxToExtract, final boolean simulate) {
                final long result = super.extractEnergy(maxToExtract, simulate);
                if (result > 0L && !simulate) {
                    ImpetusAPI.createImpetusParticles(TileImpetusDrainer.this.field_145850_b, TileImpetusDrainer.this.lastRiftPos, new Vec3d(TileImpetusDrainer.this.field_174879_c.func_177958_n() + 0.5, TileImpetusDrainer.this.field_174879_c.func_177956_o() + 0.5, TileImpetusDrainer.this.field_174879_c.func_177952_p() + 0.5));
                }
                return result;
            }
            
            @Override
            public void onEnergyChanged() {
                TileImpetusDrainer.this.func_70296_d();
            }
        };
        this.provider = new BufferedImpetusProvider(0, 2, this.storage) {
            @Override
            public Vec3d getBeamEndpoint() {
                return new Vec3d(TileImpetusDrainer.this.field_174879_c.func_177958_n() + 0.5, TileImpetusDrainer.this.field_174879_c.func_177956_o() + 0.4375, TileImpetusDrainer.this.field_174879_c.func_177952_p() + 0.5);
            }
        };
        this.ticks = ThreadLocalRandom.current().nextInt(20);
        this.actionTime = new TimeValues.VariableValue(-1.0f);
        this.asm = ThaumicAugmentation.proxy.loadASM(new ResourceLocation("thaumicaugmentation", "asms/block/impetus_drainer.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"cycle_length", (Object)new TimeValues.VariableValue(1.0f), (Object)"act_time", (Object)this.actionTime, (Object)"delay", (Object)new TimeValues.VariableValue((float)this.ticks)));
    }
    
    protected void findRift() {
        final List<EntityFluxRift> rifts = this.field_145850_b.func_72872_a((Class)EntityFluxRift.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(8.0));
        rifts.sort((rift1, rift2) -> Double.compare(rift1.func_180425_c().func_177951_i((Vec3i)this.field_174879_c), rift2.func_180425_c().func_177951_i((Vec3i)this.field_174879_c)));
        for (final EntityFluxRift rift : rifts) {
            if (!rift.field_70128_L) {
                final IImpetusStorage riftStorage = (IImpetusStorage)rift.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                if (riftStorage == null) {
                    continue;
                }
                for (final Vec3d point : rift.points) {
                    final Vec3d translated = rift.func_174791_d().func_178787_e(point);
                    final double dX = Math.max(-1.0, Math.min(1.0, translated.field_72450_a - this.field_174879_c.func_177958_n()));
                    final double dY = Math.max(-1.0, Math.min(1.0, translated.field_72448_b - this.field_174879_c.func_177956_o()));
                    final double dZ = Math.max(-1.0, Math.min(1.0, translated.field_72449_c - this.field_174879_c.func_177952_p()));
                    final RayTraceResult result = this.field_145850_b.func_147447_a(new Vec3d(this.field_174879_c.func_177958_n() + dX, this.field_174879_c.func_177956_o() + dY, this.field_174879_c.func_177952_p() + dZ), rift.func_174791_d().func_178787_e(point), false, true, false);
                    if (result == null || result.func_178782_a() == null) {
                        this.storage.bind(riftStorage);
                        this.lastRiftPos = translated;
                    }
                }
            }
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 60 == 0 && (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IEnabledBlock.ENABLED)) {
            this.findRift();
        }
        else if (!this.field_145850_b.field_72995_K && !(boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IEnabledBlock.ENABLED) && this.storage.isValid()) {
            this.storage.bind(null);
        }
        else if (this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean enabled = state.func_177227_a().contains(IEnabledBlock.ENABLED) && (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED);
            if (enabled != this.lastState) {
                this.lastState = enabled;
                this.actionTime.setValue(Animation.getWorldTime(this.field_145850_b, Animation.getPartialTickTime()));
                AnimationHelper.transitionSafely(this.asm, this.lastState ? "starting" : "stopping");
            }
        }
        if (!this.field_145850_b.field_72995_K && this.ticks % 20 == 0) {
            NodeHelper.validateOutputs(this.field_145850_b, this.provider);
        }
    }
    
    public void func_174878_a(final BlockPos posIn) {
        super.func_174878_a(posIn);
        if (this.field_145850_b != null) {
            this.provider.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
        }
    }
    
    public void func_145834_a(final World worldIn) {
        super.func_145834_a(worldIn);
        this.provider.setLocation(new DimensionalBlockPos(this.field_174879_c.func_185334_h(), this.field_145850_b.field_73011_w.getDimension()));
    }
    
    public void onLoad() {
        this.provider.init(this.field_145850_b);
        ThaumicAugmentation.proxy.registerRenderableImpetusNode(this.provider);
    }
    
    public void onBlockBroken() {
        if (!this.field_145850_b.field_72995_K) {
            NodeHelper.syncDestroyedImpetusNode(this.provider);
        }
        this.provider.destroy();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.provider);
    }
    
    public void onChunkUnload() {
        this.provider.unload();
        ThaumicAugmentation.proxy.deregisterRenderableImpetusNode(this.provider);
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
        tag.func_74782_a("node", (NBTBase)this.provider.serializeNBT());
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.provider.init(this.field_145850_b);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        tag.func_74782_a("node", (NBTBase)this.provider.serializeNBT());
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.provider.deserializeNBT(nbt.func_74775_l("node"));
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityImpetusNode.IMPETUS_NODE || capability == CapabilityImpetusStorage.IMPETUS_STORAGE || capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityImpetusNode.IMPETUS_NODE) {
            return (T)CapabilityImpetusNode.IMPETUS_NODE.cast((Object)this.provider);
        }
        if (capability == CapabilityImpetusStorage.IMPETUS_STORAGE) {
            return (T)CapabilityImpetusStorage.IMPETUS_STORAGE.cast((Object)this.storage);
        }
        if (capability == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
