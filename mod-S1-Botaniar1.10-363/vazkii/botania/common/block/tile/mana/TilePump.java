// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.common.model.animation.CapabilityAnimation;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import com.google.common.collect.ImmutableMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;
import net.minecraftforge.common.animation.TimeValues;
import net.minecraft.util.ITickable;
import vazkii.botania.common.block.tile.TileMod;

public class TilePump extends TileMod implements ITickable
{
    private static final String TAG_ACTIVE = "active";
    public float innerRingPos;
    public boolean active;
    public boolean hasCart;
    public boolean hasCartOnTop;
    public float moving;
    public int comparator;
    public boolean hasRedstone;
    private int lastComparator;
    private final TimeValues.VariableValue move;
    private final IAnimationStateMachine asm;
    
    public TilePump() {
        this.active = false;
        this.hasCart = false;
        this.hasCartOnTop = false;
        this.moving = 0.0f;
        this.hasRedstone = false;
        this.lastComparator = 0;
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            this.move = new TimeValues.VariableValue(0.0f);
            this.asm = ModelLoaderRegistry.loadASM(new ResourceLocation("botania", "asms/block/pump.json"), ImmutableMap.of((Object)"move", (Object)this.move));
        }
        else {
            this.move = null;
            this.asm = null;
        }
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> cap, final EnumFacing side) {
        return cap == CapabilityAnimation.ANIMATION_CAPABILITY || super.hasCapability((Capability)cap, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> cap, final EnumFacing side) {
        if (cap == CapabilityAnimation.ANIMATION_CAPABILITY) {
            return (T)CapabilityAnimation.ANIMATION_CAPABILITY.cast((Object)this.asm);
        }
        return (T)super.getCapability((Capability)cap, side);
    }
    
    public void func_73660_a() {
        this.hasRedstone = false;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final int redstoneSide = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(dir), dir);
            if (redstoneSide > 0) {
                this.hasRedstone = true;
                break;
            }
        }
        final float max = 8.0f;
        final float min = 0.0f;
        final float incr = max / 10.0f;
        if (this.innerRingPos < max && this.active && this.moving >= 0.0f) {
            this.innerRingPos += incr;
            this.moving = incr;
            if (this.innerRingPos >= max) {
                this.innerRingPos = Math.min(max, this.innerRingPos);
                this.moving = 0.0f;
                for (int x = 0; x < 2; ++x) {
                    this.field_145850_b.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, this.func_174877_v().func_177958_n() + Math.random(), this.func_174877_v().func_177956_o() + Math.random(), this.func_174877_v().func_177952_p() + Math.random(), 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
        else if (this.innerRingPos > min) {
            this.innerRingPos -= incr * 2.0f;
            this.moving = -incr * 2.0f;
            if (this.innerRingPos <= min) {
                this.innerRingPos = Math.max(min, this.innerRingPos);
                this.moving = 0.0f;
            }
        }
        if (this.field_145850_b.field_72995_K) {
            this.move.setValue(this.innerRingPos / 8.0f * 0.5f);
        }
        if (!this.hasCartOnTop) {
            this.comparator = 0;
        }
        if (!this.hasCart && this.active) {
            this.setActive(false);
        }
        if (this.active && this.hasRedstone) {
            this.setActive(false);
        }
        this.hasCart = false;
        this.hasCartOnTop = false;
        if (this.comparator != this.lastComparator) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
        this.lastComparator = this.comparator;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74757_a("active", this.active);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        final boolean prevActive = this.active;
        this.active = cmp.func_74767_n("active");
        if (this.field_145850_b != null && this.field_145850_b.field_72995_K && prevActive != this.active) {
            this.asm.transition(this.active ? "moving" : "default");
        }
    }
    
    public void setActive(final boolean active) {
        if (!this.field_145850_b.field_72995_K) {
            final boolean diff = this.active != active;
            this.active = active;
            if (diff) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
            }
        }
    }
}
