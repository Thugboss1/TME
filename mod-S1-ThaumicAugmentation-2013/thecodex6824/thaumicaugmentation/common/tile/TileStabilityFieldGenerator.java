// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraftforge.energy.EnergyStorage;
import net.minecraftforge.common.animation.Event;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.model.animation.CapabilityAnimation;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.common.util.AnimationHelper;
import net.minecraftforge.client.model.animation.Animation;
import thaumcraft.client.fx.FXDispatcher;
import thecodex6824.thaumicaugmentation.api.util.RiftHelper;
import thaumcraft.client.fx.beams.FXBeamBore;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.google.common.math.DoubleMath;
import thecodex6824.thaumicaugmentation.api.block.property.IDirectionalBlock;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import thaumcraft.common.entities.EntityFluxRift;
import java.lang.ref.WeakReference;
import java.util.UUID;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import thecodex6824.thaumicaugmentation.common.tile.trait.IBreakCallback;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileStabilityFieldGenerator extends TileEntity implements ITickable, IBreakCallback, IAnimatedTile
{
    protected static final float MAX_STABILITY = 4.0f;
    protected UUID serverLoadedID;
    protected WeakReference<EntityFluxRift> targetedRift;
    protected CustomEnergyStorage energy;
    protected float maxStabilityPerOperation;
    protected int ticks;
    protected int clientLoadedID;
    protected boolean lastEnabledState;
    protected Object beam;
    protected IAnimationStateMachine asm;
    protected TimeValues.VariableValue cycleLength;
    protected TimeValues.VariableValue actionTime;
    
    public TileStabilityFieldGenerator() {
        this.targetedRift = new WeakReference<EntityFluxRift>(null);
        this.energy = new CustomEnergyStorage(1000, 1000, 1000, 0);
        this.cycleLength = new TimeValues.VariableValue(1.0f);
        this.actionTime = new TimeValues.VariableValue(-1.0f);
        this.asm = ThaumicAugmentation.proxy.loadASM(new ResourceLocation("thaumicaugmentation", "asms/block/stability_field_generator.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"cycle_length", (Object)this.cycleLength, (Object)"act_time", (Object)this.actionTime));
        this.maxStabilityPerOperation = 4.0f;
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    protected double getDistForFace(final EnumFacing face, final Entity entity) {
        return this.getDistForFace(face, entity.func_174791_d());
    }
    
    protected double getDistForFace(final EnumFacing face, final Vec3d vec) {
        if (face.func_176740_k() == EnumFacing.Axis.X) {
            return Math.abs(this.field_174879_c.func_177958_n() - vec.field_72450_a);
        }
        if (face.func_176740_k() == EnumFacing.Axis.Y) {
            return Math.abs(this.field_174879_c.func_177956_o() - vec.field_72448_b);
        }
        return Math.abs(this.field_174879_c.func_177952_p() - vec.field_72449_c);
    }
    
    @Nullable
    protected EntityFluxRift findClosestRift(final EnumFacing face) {
        final BlockPos pos1 = this.field_174879_c.func_177972_a(face).func_177963_a(1.0 - face.func_82601_c(), 1.0 - face.func_96559_d(), 1.0 - face.func_82599_e());
        final BlockPos pos2 = this.field_174879_c.func_177967_a(face, 8).func_177963_a(1.0 + face.func_82601_c(), 1.0 + face.func_96559_d(), 1.0 + face.func_82599_e());
        final List<EntityFluxRift> rifts = this.field_145850_b.func_175647_a((Class)EntityFluxRift.class, new AxisAlignedBB((double)(pos1.func_177958_n() - 1), (double)(pos1.func_177956_o() - 1), (double)(pos1.func_177952_p() - 1), (double)(pos2.func_177958_n() + 2), (double)(pos2.func_177956_o() + 2), (double)(pos2.func_177952_p() + 2)), rift -> rift != null && !rift.getCollapse());
        if (!rifts.isEmpty()) {
            rifts.sort((rift1, rift2) -> Double.compare(this.getDistForFace(face, (Entity)rift1), this.getDistForFace(face, (Entity)rift2)));
            final RayTraceResult trace = this.field_145850_b.func_72933_a(new Vec3d((Vec3i)this.field_174879_c.func_177972_a(face)), new Vec3d((Vec3i)this.field_174879_c.func_177967_a(face, 8)));
            final EntityFluxRift chosenOne = rifts.get(0);
            if (trace == null || trace.field_72307_f == null || this.getDistForFace(face, (Entity)chosenOne) < this.getDistForFace(face, trace.field_72307_f)) {
                return chosenOne;
            }
        }
        return null;
    }
    
    public void onLoad() {
        if (this.field_145850_b.field_72995_K) {
            this.lastEnabledState = (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IEnabledBlock.ENABLED);
        }
    }
    
    protected void loadTargetFromID() {
        if (!this.field_145850_b.field_72995_K) {
            final List<EntityFluxRift> test = this.field_145850_b.func_175644_a((Class)EntityFluxRift.class, e -> e != null && e.func_110124_au().equals(this.serverLoadedID));
            if (!test.isEmpty()) {
                this.targetedRift = new WeakReference<EntityFluxRift>(test.get(0));
                this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 1);
            }
        }
        else {
            final List<EntityFluxRift> test = this.field_145850_b.func_175644_a((Class)EntityFluxRift.class, e -> e != null && e.func_145782_y() == this.clientLoadedID);
            if (!test.isEmpty()) {
                this.targetedRift = new WeakReference<EntityFluxRift>(test.get(0));
                this.updateBeam();
                this.clientLoadedID = -1;
            }
        }
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177229_b((IProperty)IEnabledBlock.ENABLED)) {
                final int result = this.energy.extractEnergy(5, true);
                if (result == 5) {
                    this.energy.extractEnergy(5, false);
                    EntityFluxRift rift = this.targetedRift.get();
                    if (rift == null || rift.field_70128_L) {
                        if (this.serverLoadedID != null) {
                            this.loadTargetFromID();
                        }
                        rift = this.targetedRift.get();
                        if (rift == null || rift.field_70128_L) {
                            final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
                            rift = this.findClosestRift(face);
                            if (rift != null) {
                                this.targetedRift = new WeakReference<EntityFluxRift>(rift);
                                this.serverLoadedID = rift.getPersistentID();
                            }
                            else {
                                this.targetedRift.clear();
                                this.serverLoadedID = null;
                            }
                            this.func_70296_d();
                            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                        }
                        else {
                            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                        }
                    }
                    if (rift != null && !rift.field_70128_L) {
                        boolean update = false;
                        if (rift.getCollapse()) {
                            final BlockPos boom = this.field_174879_c.func_177972_a((EnumFacing)state.func_177229_b((IProperty)IDirectionalBlock.DIRECTION));
                            this.field_145850_b.func_72876_a((Entity)null, (double)boom.func_177958_n(), (double)boom.func_177956_o(), (double)boom.func_177952_p(), 2.0f, true);
                            this.targetedRift.clear();
                            this.serverLoadedID = null;
                            this.func_70296_d();
                            update = true;
                        }
                        else if (rift.getRiftStability() < 100.0f && this.energy.extractEnergy(20, true) == 20) {
                            this.energy.extractEnergy(20, false);
                            rift.setRiftStability(rift.getRiftStability() + this.maxStabilityPerOperation);
                            this.func_70296_d();
                            update = true;
                        }
                        final float old = this.maxStabilityPerOperation;
                        this.maxStabilityPerOperation = Math.max(this.maxStabilityPerOperation * 0.95f, 0.05f);
                        if (!DoubleMath.fuzzyEquals((double)old, (double)this.maxStabilityPerOperation, 9.999999747378752E-6)) {
                            this.func_70296_d();
                            update = true;
                        }
                        if (update) {
                            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                        }
                    }
                }
                else if (this.targetedRift.get() != null) {
                    this.targetedRift.clear();
                    this.serverLoadedID = null;
                    this.func_70296_d();
                    this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                }
            }
            else {
                final float old2 = this.maxStabilityPerOperation;
                this.maxStabilityPerOperation = Math.min(Math.max(0.05f, this.maxStabilityPerOperation * 1.025f), 4.0f);
                if (!DoubleMath.fuzzyEquals((double)old2, (double)this.maxStabilityPerOperation, 9.999999747378752E-6)) {
                    this.func_70296_d();
                    this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
                }
            }
        }
        else if (this.field_145850_b.field_72995_K && this.ticks++ % 5 == 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean on = state.func_177227_a().contains(IEnabledBlock.ENABLED) && (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED);
            if (!on) {
                this.targetedRift.clear();
            }
            if (on != this.lastEnabledState) {
                this.lastEnabledState = on;
                this.updateBeam();
            }
            if (this.field_145850_b.field_73012_v.nextFloat() > this.maxStabilityPerOperation / 4.0f) {
                ThaumicAugmentation.proxy.getRenderHelper().renderSpark(this.field_145850_b, this.field_174879_c.func_177958_n() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c.func_177956_o() + this.field_145850_b.field_73012_v.nextFloat(), this.field_174879_c.func_177952_p() + this.field_145850_b.field_73012_v.nextFloat(), 5.0f, 11141120, false);
            }
            final EntityFluxRift rift = this.targetedRift.get();
            if (on && (rift == null || rift.field_70128_L) && this.clientLoadedID != -1) {
                this.loadTargetFromID();
            }
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    protected void updateBeam() {
        final EntityFluxRift rift = this.targetedRift.get();
        if (rift != null && !rift.field_70128_L && this.lastEnabledState && (this.beam == null || !((FXBeamBore)this.beam).func_187113_k())) {
            final Vec3d dest = RiftHelper.getRiftCenter(rift).func_72441_c(rift.field_70165_t, rift.field_70163_u, rift.field_70161_v);
            final EnumFacing face = (EnumFacing)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION);
            double offsetX = 0.0;
            double offsetY = 0.0;
            double offsetZ = 0.0;
            switch (face.func_176740_k()) {
                case X: {
                    offsetX = ((face.func_82601_c() > 0) ? 0.8125 : 0.1875);
                    offsetY = 0.5;
                    offsetZ = 0.5;
                    break;
                }
                case Y: {
                    offsetX = 0.5;
                    offsetY = ((face.func_96559_d() > 0) ? 0.8125 : 0.1875);
                    offsetZ = 0.5;
                    break;
                }
                case Z: {
                    offsetX = 0.5;
                    offsetY = 0.5;
                    offsetZ = ((face.func_82599_e() > 0) ? 0.8125 : 0.1875);
                    break;
                }
            }
            final float mod = this.maxStabilityPerOperation / 10000.0f;
            final int color = (int)(255.0f * (mod / 4.0f)) << 16 | (int)(191.0f * (mod / 4.0f)) << 8;
            this.beam = FXDispatcher.INSTANCE.beamBore(this.field_174879_c.func_177958_n() + offsetX, this.field_174879_c.func_177956_o() + offsetY, this.field_174879_c.func_177952_p() + offsetZ, dest.field_72450_a, dest.field_72448_b, dest.field_72449_c, 1, color, false, 0.05f, this.beam, 0);
            ((FXBeamBore)this.beam).func_187114_a(Integer.MAX_VALUE);
            this.updateBeamColor();
            this.actionTime.setValue(Animation.getWorldTime(this.field_145850_b, Animation.getPartialTickTime()));
            AnimationHelper.transitionSafely(this.asm, "opening");
        }
        else if ((rift == null || rift.field_70128_L || !this.lastEnabledState) && this.beam != null) {
            if (((FXBeamBore)this.beam).func_187113_k()) {
                this.actionTime.setValue(Animation.getWorldTime(this.field_145850_b, Animation.getPartialTickTime()));
                AnimationHelper.transitionSafely(this.asm, "closing");
            }
            ((FXBeamBore)this.beam).func_187112_i();
        }
    }
    
    protected void updateBeamColor() {
        if (this.beam != null && ((FXBeamBore)this.beam).func_187113_k()) {
            ((FXBeamBore)this.beam).func_70538_b(Math.max(this.maxStabilityPerOperation / 4.0f, 0.01f), Math.max(0.75f * (this.maxStabilityPerOperation / 4.0f), 0.0075f), 0.0f);
        }
    }
    
    public void onBlockBroken() {
        this.targetedRift.clear();
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityEnergy.ENERGY && facing != this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) || capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && facing != this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IDirectionalBlock.DIRECTION)) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.energy);
        }
        if (capability == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        final Entity e = this.targetedRift.get();
        tag.func_74768_a("riftID", (e != null) ? e.func_145782_y() : -1);
        tag.func_74768_a("energy", this.energy.getEnergyStored());
        tag.func_74776_a("stabRegen", this.maxStabilityPerOperation);
        return tag;
    }
    
    public void handleUpdateTag(final NBTTagCompound tag) {
        super.handleUpdateTag(tag);
        this.clientLoadedID = tag.func_74762_e("riftID");
        if (this.clientLoadedID != -1) {
            this.loadTargetFromID();
        }
        else {
            this.targetedRift.clear();
            this.updateBeam();
        }
    }
    
    public void func_145843_s() {
        this.targetedRift.clear();
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        if (this.field_145850_b.field_72995_K) {
            this.updateBeam();
        }
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        final Entity e = this.targetedRift.get();
        compound.func_74768_a("riftID", (e != null) ? e.func_145782_y() : -1);
        compound.func_74768_a("energy", this.energy.getEnergyStored());
        compound.func_74776_a("stabRegen", this.maxStabilityPerOperation);
        return new SPacketUpdateTileEntity(this.field_174879_c, 1, compound);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.clientLoadedID = pkt.func_148857_g().func_74762_e("riftID");
        if (this.clientLoadedID != -1) {
            this.loadTargetFromID();
        }
        else {
            this.targetedRift.clear();
            this.updateBeam();
        }
        this.energy.setEnergy(pkt.func_148857_g().func_74762_e("energy"));
        this.maxStabilityPerOperation = pkt.func_148857_g().func_74760_g("stabRegen");
        this.updateBeamColor();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        if (this.serverLoadedID != null) {
            tag.func_186854_a("rift", this.serverLoadedID);
        }
        tag.func_74768_a("energy", this.energy.getEnergyStored());
        tag.func_74776_a("stabRegen", this.maxStabilityPerOperation);
        return super.func_189515_b(tag);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.serverLoadedID = nbt.func_186857_a("rift");
        this.energy.setEnergy(nbt.func_74762_e("energy"));
        this.maxStabilityPerOperation = nbt.func_74760_g("stabRegen");
    }
    
    public void handleEvents(final float time, final Iterable<Event> pastEvents) {
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
    
    protected static class CustomEnergyStorage extends EnergyStorage
    {
        public CustomEnergyStorage(final int capacity, final int in, final int out, final int initial) {
            super(capacity, in, out, initial);
        }
        
        public void setEnergy(final int newEnergy) {
            this.energy = newEnergy;
        }
    }
}
