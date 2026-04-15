// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus;

import thecodex6824.thaumicaugmentation.api.entity.DamageSourceImpetus;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.util.text.TextFormatting;

public final class ImpetusAPI
{
    public static final String ENERGY_NONE = "thaumicaugmentation.text.energy_none";
    public static final String ENERGY_MINIMAL = "thaumicaugmentation.text.energy_minimal";
    public static final String ENERGY_VERY_WEAK = "thaumicaugmentation.text.energy_very_weak";
    public static final String ENERGY_WEAK = "thaumicaugmentation.text.energy_weak";
    public static final String ENERGY_MEDIUM = "thaumicaugmentation.text.energy_medium";
    public static final String ENERGY_STRONG = "thaumicaugmentation.text.energy_strong";
    public static final String ENERGY_MAX = "thaumicaugmentation.text.energy_max";
    
    private ImpetusAPI() {
    }
    
    public static String getEnergyAmountDescriptor(final IImpetusStorage storage) {
        if (storage.getEnergyStored() <= 0L) {
            return "thaumicaugmentation.text.energy_none";
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.1) {
            return "thaumicaugmentation.text.energy_minimal";
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.25) {
            return "thaumicaugmentation.text.energy_very_weak";
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.5) {
            return "thaumicaugmentation.text.energy_weak";
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.75) {
            return "thaumicaugmentation.text.energy_medium";
        }
        if (storage.getEnergyStored() < storage.getMaxEnergyStored()) {
            return "thaumicaugmentation.text.energy_strong";
        }
        return "thaumicaugmentation.text.energy_max";
    }
    
    public static TextFormatting getSuggestedChatColorForDescriptor(final IImpetusStorage storage) {
        if (storage.getEnergyStored() <= 0L) {
            return TextFormatting.DARK_RED;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.1) {
            return TextFormatting.RED;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.25) {
            return TextFormatting.GOLD;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.5) {
            return TextFormatting.YELLOW;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.75) {
            return TextFormatting.GREEN;
        }
        if (storage.getEnergyStored() < storage.getMaxEnergyStored()) {
            return TextFormatting.GREEN;
        }
        return TextFormatting.DARK_GREEN;
    }
    
    public static int getSuggestedColorForDescriptor(final IImpetusStorage storage) {
        if (storage.getEnergyStored() <= 0L) {
            return 11141120;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.1) {
            return 16733525;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.25) {
            return 16755200;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.5) {
            return 16777045;
        }
        if (storage.getEnergyStored() / (double)storage.getMaxEnergyStored() <= 0.75) {
            return 5635925;
        }
        if (storage.getEnergyStored() < storage.getMaxEnergyStored()) {
            return 5635925;
        }
        return 43520;
    }
    
    public static void createImpetusParticles(final World world, final Vec3d origin, final Vec3d dest) {
        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VOID_STREAKS, new double[] { origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, dest.field_72450_a, dest.field_72448_b, dest.field_72449_c, 0.03999999910593033 }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), dest.field_72450_a, dest.field_72448_b, dest.field_72449_c, 64.0));
    }
    
    public static boolean drainEnergyIntoStorage(final World world, final IImpetusStorage src, final IImpetusStorage dest) {
        return drainEnergyIntoStorage(world, src, dest, null, null);
    }
    
    public static boolean drainEnergyIntoStorage(final World world, final IImpetusStorage src, final IImpetusStorage dest, @Nullable final Vec3d effectOrigin, @Nullable final Vec3d effectDest) {
        final long maxToExtract = dest.getMaxEnergyStored() - dest.getEnergyStored();
        final long extracted = src.extractEnergy(maxToExtract, false);
        if (extracted > 0L) {
            dest.receiveEnergy(extracted, false);
            if (effectOrigin != null && effectDest != null) {
                TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VOID_STREAKS, new double[] { effectOrigin.field_72450_a, effectOrigin.field_72448_b, effectOrigin.field_72449_c, effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 0.03999999910593033 }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 64.0));
            }
            return true;
        }
        return false;
    }
    
    public static boolean drainNearbyEnergyIntoStorage(final World world, final IImpetusStorage dest, final AxisAlignedBB range) {
        return drainNearbyEnergyIntoStorage(world, dest, range, null);
    }
    
    public static boolean drainNearbyEnergyIntoStorage(final World world, final IImpetusStorage dest, final AxisAlignedBB range, @Nullable final Vec3d effectDest) {
        boolean receivedEnergy = false;
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(0, 0, 0);
        for (int x = (int)Math.floor(range.field_72340_a); x < Math.ceil(range.field_72336_d); ++x) {
            for (int z = (int)Math.floor(range.field_72339_c); z < Math.ceil(range.field_72334_f); ++z) {
                pos.func_181079_c(x, 0, z);
                for (int y = (int)Math.floor(range.field_72338_b); y < Math.ceil(range.field_72337_e); ++y) {
                    if (world.func_175667_e((BlockPos)pos) && world.func_175726_f((BlockPos)pos).func_177424_a((BlockPos)pos, Chunk.EnumCreateEntityType.CHECK) != null) {
                        final TileEntity tile = world.func_175625_s((BlockPos)pos);
                        if (tile != null) {
                            final IImpetusStorage storage = (IImpetusStorage)tile.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
                            if (storage != null) {
                                final long maxToExtract = dest.getMaxEnergyStored() - dest.getEnergyStored();
                                final long extracted = storage.extractEnergy(maxToExtract, false);
                                if (extracted > 0L) {
                                    dest.receiveEnergy(extracted, false);
                                    if (effectDest != null) {
                                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VOID_STREAKS, new double[] { x + 0.5, y + 0.5, z + 0.5, effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 0.03999999910593033 }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 64.0));
                                    }
                                    receivedEnergy = true;
                                }
                            }
                        }
                    }
                    if (dest.getEnergyStored() == dest.getMaxEnergyStored()) {
                        return receivedEnergy;
                    }
                }
            }
        }
        for (final Entity entity : world.func_72872_a((Class)Entity.class, range)) {
            final IImpetusStorage storage2 = (IImpetusStorage)entity.getCapability((Capability)CapabilityImpetusStorage.IMPETUS_STORAGE, (EnumFacing)null);
            if (storage2 != null) {
                final long maxToExtract2 = dest.getMaxEnergyStored() - dest.getEnergyStored();
                final long extracted2 = storage2.extractEnergy(maxToExtract2, false);
                if (extracted2 > 0L) {
                    dest.receiveEnergy(extracted2, false);
                    if (effectDest != null) {
                        TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.VOID_STREAKS, new double[] { entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 0.03999999910593033 }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), effectDest.field_72450_a, effectDest.field_72448_b, effectDest.field_72449_c, 64.0));
                    }
                    receivedEnergy = true;
                }
            }
            if (dest.getEnergyStored() == dest.getMaxEnergyStored()) {
                return receivedEnergy;
            }
        }
        return receivedEnergy;
    }
    
    public static boolean tryExtractFully(final IImpetusStorage storage, long amount) {
        if (!storage.canExtract()) {
            return false;
        }
        final long total = amount;
        long oldAmount = amount;
        do {
            oldAmount = amount;
            amount -= storage.extractEnergy(amount, true);
        } while (amount > 0L && oldAmount != amount);
        if (amount <= 0L) {
            oldAmount = total;
            amount = total;
            do {
                oldAmount = amount;
                amount -= storage.extractEnergy(amount, false);
            } while (amount > 0L && oldAmount != amount);
            return amount <= 0L;
        }
        return false;
    }
    
    public static boolean tryExtractFully(final IImpetusStorage storage, final long amount, final Entity user) {
        return (user instanceof EntityPlayer && ((EntityPlayer)user).func_184812_l_()) || tryExtractFully(storage, amount);
    }
    
    private static boolean doDamage(final DamageSource source1, final DamageSource source2, final Entity target, final float damage) {
        final boolean result = target.func_70097_a(source1, damage / 2.0f);
        if (result) {
            if (target instanceof EntityLivingBase) {
                final EntityLivingBase base = (EntityLivingBase)target;
                base.field_70172_ad = 0;
                base.field_110153_bc = 0.0f;
            }
            target.func_70097_a(source2, damage / 2.0f);
        }
        return result;
    }
    
    public static boolean causeImpetusDamage(final Entity target, final float totalDamage) {
        final DamageSource magic = new DamageSourceImpetus(null).func_76348_h().func_82726_p();
        final DamageSource normal = new DamageSourceImpetus(null);
        return doDamage(magic, normal, target, totalDamage);
    }
    
    public static boolean causeImpetusDamage(final Vec3d source, final Entity target, final float totalDamage) {
        final DamageSource magic = new DamageSourceImpetus(source).func_76348_h().func_82726_p();
        final DamageSource normal = new DamageSourceImpetus(source);
        return doDamage(magic, normal, target, totalDamage);
    }
    
    public static boolean causeImpetusDamage(final Entity source, final Entity target, final float totalDamage) {
        final DamageSource magic = new DamageSourceImpetus(source, source.func_174791_d()).func_76348_h().func_82726_p();
        final DamageSource normal = new DamageSourceImpetus(source, source.func_174791_d());
        return doDamage(magic, normal, target, totalDamage);
    }
}
