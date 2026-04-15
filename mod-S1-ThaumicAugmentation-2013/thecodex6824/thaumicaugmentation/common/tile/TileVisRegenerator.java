// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.tile;

import net.minecraftforge.common.animation.Event;
import net.minecraftforge.common.model.animation.CapabilityAnimation;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import thecodex6824.thaumicaugmentation.common.util.AnimationHelper;
import net.minecraftforge.client.model.animation.Animation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IEnabledBlock;
import thaumcraft.api.aura.AuraHelper;
import net.minecraftforge.common.animation.ITimeValue;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import thecodex6824.thaumicaugmentation.common.tile.trait.IAnimatedTile;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileVisRegenerator extends TileEntity implements ITickable, IAnimatedTile
{
    private static final int DELAY = 100;
    protected IAnimationStateMachine asm;
    protected TimeValues.VariableValue cycleLength;
    protected TimeValues.VariableValue actionTime;
    protected int delay;
    protected boolean lastState;
    protected int ticks;
    
    public TileVisRegenerator() {
        this.delay = ThreadLocalRandom.current().nextInt(-5, 6);
        this.lastState = false;
        this.cycleLength = new TimeValues.VariableValue(1.0f);
        this.actionTime = new TimeValues.VariableValue(-1.0f);
        this.asm = ThaumicAugmentation.proxy.loadASM(new ResourceLocation("thaumicaugmentation", "asms/block/vis_regenerator.json"), (ImmutableMap<String, ITimeValue>)ImmutableMap.of((Object)"cycle_length", (Object)this.cycleLength, (Object)"act_time", (Object)this.actionTime, (Object)"delay", (Object)new TimeValues.VariableValue((float)this.delay)));
        this.ticks = ThreadLocalRandom.current().nextInt(20);
    }
    
    private float getAuraOffset() {
        return Math.max(Math.min((float)Math.pow(2.0, -0.010416667f * AuraHelper.getAuraBase(this.field_145850_b, this.field_174879_c)), AuraHelper.getAuraBase(this.field_145850_b, this.field_174879_c) - AuraHelper.getVis(this.field_145850_b, this.field_174879_c)) - AuraHelper.getFlux(this.field_145850_b, this.field_174879_c), 0.0f);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K && this.ticks++ % 100 == 0 && (boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)IEnabledBlock.ENABLED) && AuraHelper.getVis(this.field_145850_b, this.field_174879_c) + AuraHelper.getFlux(this.field_145850_b, this.field_174879_c) < AuraHelper.getAuraBase(this.field_145850_b, this.field_174879_c)) {
            if (AuraHelper.getFlux(this.field_145850_b, this.field_174879_c) > AuraHelper.getVis(this.field_145850_b, this.field_174879_c)) {
                AuraHelper.polluteAura(this.field_145850_b, this.field_174879_c, this.getAuraOffset(), true);
            }
            else {
                AuraHelper.addVis(this.field_145850_b, this.field_174879_c, this.getAuraOffset());
                TANetwork.INSTANCE.sendToAllAround((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VIS_REGENERATOR, new double[] { this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1, this.field_174879_c.func_177952_p() + 0.5 }), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), this.field_174879_c.func_177958_n() + 0.5, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5, 48.0));
            }
        }
        else if (this.field_145850_b.field_72995_K && (this.ticks++ + this.delay) % 5 == 0) {
            final float aura = this.getAuraOffset();
            this.cycleLength.setValue(Math.min(1.0f / Math.max(aura, Float.MIN_VALUE), 15.0f));
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            final boolean enabled = state.func_177227_a().contains(IEnabledBlock.ENABLED) && (boolean)state.func_177229_b((IProperty)IEnabledBlock.ENABLED);
            if (enabled != this.lastState) {
                this.lastState = enabled;
                this.actionTime.setValue(Animation.getWorldTime(this.field_145850_b, Animation.getPartialTickTime()));
                AnimationHelper.transitionSafely(this.asm, this.lastState ? "starting" : "stopping");
            }
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        return super.func_189515_b(compound);
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityAnimation.ANIMATION_CAPABILITY) ? CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm) : super.getCapability((Capability)capability, facing));
    }
    
    public void handleEvents(final float time, final Iterable<Event> pastEvents) {
    }
    
    public boolean hasFastRenderer() {
        return true;
    }
}
