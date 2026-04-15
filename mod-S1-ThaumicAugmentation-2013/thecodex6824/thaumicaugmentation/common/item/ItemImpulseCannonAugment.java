// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;
import thecodex6824.thaumicaugmentation.common.capability.provider.SimpleCapabilityProviderNoSave;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugment;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import thecodex6824.thaumicaugmentation.common.event.ScheduledTaskHandler;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseBurst;
import java.util.Random;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.api.TAItems;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketRecoil;
import thecodex6824.thaumicaugmentation.common.network.PacketImpulseRailgunProjectile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thecodex6824.thaumicaugmentation.api.TASounds;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.entity.IStopRailgunBeam;
import thecodex6824.thaumicaugmentation.api.impetus.ImpetusAPI;
import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.RaytraceHelper;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.augment.builder.IImpulseCannonAugment;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.common.item.prefab.ItemTABase;

public class ItemImpulseCannonAugment extends ItemTABase
{
    public ItemImpulseCannonAugment() {
        super(new String[] { "railgun", "burst" });
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    protected IImpulseCannonAugment createAugmentForStack(final ItemStack stack) {
        if (stack.func_77960_j() == 0) {
            return new ImpulseCannonAugmentBase() {
                @Override
                public IImpulseCannonAugment.LensModelType getLensModel() {
                    return IImpulseCannonAugment.LensModelType.RAILGUN;
                }
                
                @Override
                public int getMaxUsageDuration() {
                    return 1;
                }
                
                @Override
                public boolean isTickable(final EntityLivingBase user) {
                    return false;
                }
                
                @Override
                public long getImpetusCostPerUsage(final EntityLivingBase user) {
                    return TAConfig.cannonRailgunCost.getValue();
                }
                
                @Override
                public void onCannonUsage(final EntityLivingBase user) {
                    final Vec3d target = RaytraceHelper.raytracePosition(user, TAConfig.cannonRailgunRange.getValue());
                    final List<Entity> ents = RaytraceHelper.raytraceEntities(user, TAConfig.cannonRailgunRange.getValue());
                    for (final Entity e : ents) {
                        ImpetusAPI.causeImpetusDamage((Entity)user, e, TAConfig.cannonRailgunDamage.getValue());
                        if (e instanceof IStopRailgunBeam && ((IStopRailgunBeam)e).shouldStopRailgunBeam(user)) {
                            break;
                        }
                    }
                    final Random rand = user.func_70681_au();
                    user.func_130014_f_().func_184133_a((EntityPlayer)null, new BlockPos(user.func_174824_e(1.0f)), TASounds.IMPULSE_CANNON_RAILGUN, SoundCategory.PLAYERS, 1.0f, (rand.nextFloat() - rand.nextFloat()) / 2.0f + 1.0f);
                    final PacketImpulseRailgunProjectile packet = new PacketImpulseRailgunProjectile(user.func_145782_y(), target);
                    final PacketRecoil recoil = new PacketRecoil(user.func_145782_y(), PacketRecoil.RecoilType.IMPULSE_RAILGUN);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)user);
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)recoil, (Entity)user);
                    if (user instanceof EntityPlayer) {
                        ((EntityPlayer)user).func_184811_cZ().func_185145_a(TAItems.IMPULSE_CANNON, (int)TAConfig.cannonRailgunCooldown.getValue());
                        if (user instanceof EntityPlayerMP) {
                            TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)user);
                            TANetwork.INSTANCE.sendTo((IMessage)recoil, (EntityPlayerMP)user);
                        }
                    }
                }
            };
        }
        return new ImpulseCannonAugmentBase() {
            @Override
            public IImpulseCannonAugment.LensModelType getLensModel() {
                return IImpulseCannonAugment.LensModelType.BURST;
            }
            
            @Override
            public int getMaxUsageDuration() {
                return 5;
            }
            
            @Override
            public boolean isTickable(final EntityLivingBase user) {
                return false;
            }
            
            @Override
            public long getImpetusCostPerUsage(final EntityLivingBase user) {
                return TAConfig.cannonBurstCost.getValue();
            }
            
            private void tick(final EntityLivingBase user, final int num) {
                final Entity e = RaytraceHelper.raytraceEntity(user, TAConfig.cannonBurstRange.getValue());
                if (e != null && ImpetusAPI.causeImpetusDamage((Entity)user, e, TAConfig.cannonBurstDamage.getValue()) && num < 2 && e instanceof EntityLivingBase) {
                    final EntityLivingBase base = (EntityLivingBase)e;
                    base.field_70172_ad = Math.min(base.field_70172_ad, 1);
                    base.field_110153_bc = 0.0f;
                }
                final Random rand = user.func_70681_au();
                user.func_130014_f_().func_184133_a((EntityPlayer)null, new BlockPos(user.func_174824_e(1.0f)), TASounds.IMPULSE_CANNON_BURST, SoundCategory.PLAYERS, 1.0f, (rand.nextFloat() - rand.nextFloat()) / 2.0f + 1.0f);
                final Vec3d target = RaytraceHelper.raytracePosition(user, TAConfig.cannonBurstRange.getValue());
                final PacketImpulseBurst packet = new PacketImpulseBurst(user.func_145782_y(), target, num);
                TANetwork.INSTANCE.sendToAllTracking((IMessage)packet, (Entity)user);
                if (user instanceof EntityPlayerMP) {
                    TANetwork.INSTANCE.sendTo((IMessage)packet, (EntityPlayerMP)user);
                }
                if (num < 2) {
                    ScheduledTaskHandler.registerTask(() -> this.tick(user, num + 1), 1);
                }
            }
            
            @Override
            public void onCannonUsage(final EntityLivingBase user) {
                ScheduledTaskHandler.registerTask(() -> this.tick(user, 0), 0);
                final PacketRecoil recoil = new PacketRecoil(user.func_145782_y(), PacketRecoil.RecoilType.IMPULSE_BURST);
                TANetwork.INSTANCE.sendToAllTracking((IMessage)recoil, (Entity)user);
                if (user instanceof EntityPlayer) {
                    ((EntityPlayer)user).func_184811_cZ().func_185145_a(TAItems.IMPULSE_CANNON, (int)TAConfig.cannonBurstCooldown.getValue());
                    if (user instanceof EntityPlayerMP) {
                        TANetwork.INSTANCE.sendTo((IMessage)recoil, (EntityPlayerMP)user);
                    }
                }
            }
        };
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        final SimpleCapabilityProviderNoSave<IAugment> provider = new SimpleCapabilityProviderNoSave<IAugment>(this.createAugmentForStack(stack), CapabilityAugment.AUGMENT);
        if (nbt != null && nbt.func_150297_b("Parent", 10)) {
            provider.deserializeNBT(nbt.func_74775_l("Parent"));
        }
        return (ICapabilityProvider)provider;
    }
    
    protected abstract static class ImpulseCannonAugmentBase implements IImpulseCannonAugment
    {
        @Override
        public boolean canBeAppliedToItem(final ItemStack augmentable) {
            return augmentable.func_77973_b() == TAItems.IMPULSE_CANNON;
        }
        
        @Override
        public boolean isCompatible(final ItemStack otherAugment) {
            return !(otherAugment.getCapability((Capability)CapabilityAugment.AUGMENT, (EnumFacing)null) instanceof ImpulseCannonAugmentBase);
        }
    }
}
