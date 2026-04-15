// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.villages;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import java.util.List;
import net.minecraft.village.Village;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.vampirism.api.world.IVampirismVillage;

public class VampirismVillage implements IVampirismVillage
{
    @CapabilityInject(IVampirismVillage.class)
    @Nonnull
    public static final Capability<IVampirismVillage> CAP;
    @Nonnull
    private final Village village;
    private final List<VillageAggressor> villageAggressors;
    private IFaction controllingFaction;
    private boolean underAttack;
    @Nullable
    private BlockPos totemLocation;
    private int tickCounter;
    
    public static VampirismVillage get(final Village v) {
        return (VampirismVillage)v.getCapability((Capability)VampirismVillage.CAP, (EnumFacing)null);
    }
    
    public static void registerCapability() {
        CapabilityManager.INSTANCE.register((Class)IVampirismVillage.class, (Capability.IStorage)new Storage(), (Callable)VampirismVillageDefaultImpl::new);
    }
    
    public static ICapabilityProvider createNewCapability(@Nonnull final Village village) {
        return (ICapabilityProvider)new ICapabilitySerializable<NBTTagCompound>() {
            IVampirismVillage inst = new VampirismVillage(village);
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                VampirismVillage.CAP.getStorage().readNBT((Capability)VampirismVillage.CAP, (Object)this.inst, (EnumFacing)null, (NBTBase)nbt);
            }
            
            @Nullable
            public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
                return (T)(VampirismVillage.CAP.equals(capability) ? VampirismVillage.CAP.cast((Object)this.inst) : null);
            }
            
            public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
                return VampirismVillage.CAP.equals(capability);
            }
            
            public NBTTagCompound serializeNBT() {
                return (NBTTagCompound)VampirismVillage.CAP.getStorage().writeNBT((Capability)VampirismVillage.CAP, (Object)this.inst, (EnumFacing)null);
            }
        };
    }
    
    public VampirismVillage(@Nonnull final Village village) {
        this.villageAggressors = new ArrayList<VillageAggressor>();
        this.village = village;
    }
    
    @Nullable
    @Override
    public IFaction getControllingFaction() {
        return this.controllingFaction;
    }
    
    @Nonnull
    @Override
    public Village getVillage() {
        return this.village;
    }
    
    @Nullable
    public BlockPos getTotemLocation() {
        return this.totemLocation;
    }
    
    public void registerTotem(final BlockPos pos) {
        this.totemLocation = pos;
    }
    
    public void removeTotemAndReset(@Nonnull final BlockPos pos) {
        if (pos.equals((Object)this.totemLocation)) {
            this.totemLocation = null;
            this.controllingFaction = null;
            this.underAttack = false;
        }
    }
    
    public void setUnderAttack(final boolean attack) {
        this.underAttack = attack;
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
    }
    
    @Override
    public void addOrRenewAggressor(@Nullable final Entity entity) {
        IFactionEntity factionEntity = null;
        if (entity instanceof IFactionEntity) {
            factionEntity = (IFactionEntity)entity;
        }
        else if (entity instanceof EntityPlayer) {
            factionEntity = FactionPlayerHandler.get((EntityPlayer)entity).getCurrentFactionPlayer();
        }
        if (factionEntity == null || factionEntity.getFaction() == this.controllingFaction) {
            return;
        }
        for (final VillageAggressor aggressor : this.villageAggressors) {
            if (aggressor.factionEntity.equals(factionEntity)) {
                aggressor.aggressionTime = this.tickCounter;
                return;
            }
        }
        this.villageAggressors.add(new VillageAggressor(factionEntity, this.tickCounter));
    }
    
    @Nullable
    @Override
    public IFactionEntity findNearestVillageAggressor(@Nonnull final EntityLivingBase entity) {
        double d0 = Double.MAX_VALUE;
        VillageAggressor nearestAggressor = null;
        for (final VillageAggressor aggressor : this.villageAggressors) {
            final double d2 = aggressor.creature.func_70068_e((Entity)entity);
            if (d2 <= d0) {
                nearestAggressor = aggressor;
                d0 = d2;
            }
        }
        return (nearestAggressor != null) ? nearestAggressor.factionEntity : null;
    }
    
    public void setControllingFaction(final IFaction faction) {
        if (faction != null && faction != this.controllingFaction) {
            this.villageAggressors.clear();
        }
        this.controllingFaction = faction;
    }
    
    public void tick(final long worldTime) {
        this.tickCounter = (int)worldTime;
        if (this.totemLocation != null && this.village.field_75586_a.func_82737_E() % 1024L == 0L) {
            final IBlockState state = this.village.field_75586_a.func_180495_p(this.totemLocation);
            if (!state.func_177230_c().equals(ModBlocks.totem_top)) {
                this.removeTotemAndReset(this.totemLocation);
            }
        }
        if (worldTime % 20L == 14L) {
            this.removeDeadAndOldAggressors();
        }
    }
    
    private void removeDeadAndOldAggressors() {
        this.villageAggressors.removeIf(aggressorVampire -> !aggressorVampire.creature.func_70089_S() || Math.abs(this.tickCounter - aggressorVampire.aggressionTime) > 600);
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
    }
    
    static {
        CAP = UtilLib.getNull();
    }
    
    private static class Storage implements Capability.IStorage<IVampirismVillage>
    {
        public void readNBT(final Capability<IVampirismVillage> capability, final IVampirismVillage instance, final EnumFacing side, final NBTBase nbt) {
            ((VampirismVillage)instance).readFromNBT((NBTTagCompound)nbt);
        }
        
        public NBTBase writeNBT(final Capability<IVampirismVillage> capability, final IVampirismVillage instance, final EnumFacing side) {
            final NBTTagCompound nbt = new NBTTagCompound();
            ((VampirismVillage)instance).writeToNBT(nbt);
            return (NBTBase)nbt;
        }
    }
    
    private class VillageAggressor
    {
        public final EntityLivingBase creature;
        public final IFactionEntity factionEntity;
        public int aggressionTime;
        
        private VillageAggressor(final IFactionEntity factionEntity, final int initialAggressionTime) {
            this.factionEntity = factionEntity;
            this.creature = factionEntity.getRepresentingEntity();
            this.aggressionTime = initialAggressionTime;
        }
    }
}
