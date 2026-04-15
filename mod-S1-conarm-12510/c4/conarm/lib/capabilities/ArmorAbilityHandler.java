// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.capabilities;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class ArmorAbilityHandler
{
    @CapabilityInject(IArmorAbilities.class)
    public static final Capability<IArmorAbilities> ARMOR_AB_CAP;
    
    @SubscribeEvent
    public void attachCapabilities(final AttachCapabilitiesEvent<Entity> evt) {
        if (evt.getObject() instanceof EntityPlayer) {
            evt.addCapability(new ResourceLocation("conarm", "armor_abilities"), (ICapabilityProvider)new Provider());
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final PlayerEvent.Clone evt) {
        final IArmorAbilities old = getArmorAbilitiesData(evt.getOriginal());
        final IArmorAbilities clone = getArmorAbilitiesData(evt.getEntityPlayer());
        if (old != null && clone != null) {
            clone.setAbilityMap(old.getAbilityMap());
        }
    }
    
    public static IArmorAbilities getArmorAbilitiesData(final EntityPlayer player) {
        return (player != null && player.hasCapability((Capability)ArmorAbilityHandler.ARMOR_AB_CAP, (EnumFacing)null)) ? ((IArmorAbilities)player.getCapability((Capability)ArmorAbilityHandler.ARMOR_AB_CAP, (EnumFacing)null)) : null;
    }
    
    static {
        ARMOR_AB_CAP = null;
    }
    
    public static class ArmorAbilities implements IArmorAbilities
    {
        private Map<String, Integer> abilityMap;
        
        public ArmorAbilities() {
            this.abilityMap = Maps.newHashMap();
        }
        
        @Override
        public void clearAllAbilities() {
            this.abilityMap.clear();
        }
        
        @Override
        public Map<String, Integer> getAbilityMap() {
            return this.abilityMap;
        }
        
        @Override
        public void setAbilityMap(final Map<String, Integer> abilityMap) {
            this.abilityMap = abilityMap;
        }
        
        @Override
        public void addAbility(final String identifier, final int amount) {
            this.abilityMap.merge(identifier, amount, (a, b) -> a + b);
        }
        
        @Override
        public void removeAbility(final String identifier, final int amount) {
            if (this.abilityMap.get(identifier) != null) {
                final int level = this.abilityMap.get(identifier) - amount;
                if (level <= 0) {
                    this.abilityMap.remove(identifier);
                }
                else {
                    this.abilityMap.replace(identifier, level);
                }
            }
        }
        
        @Override
        public int getAbilityLevel(final String identifier) {
            if (this.abilityMap.get(identifier) != null) {
                return this.abilityMap.get(identifier);
            }
            return 0;
        }
    }
    
    public static class Provider implements ICapabilitySerializable<NBTBase>
    {
        private IArmorAbilities instance;
        
        public Provider() {
            this.instance = (IArmorAbilities)ArmorAbilityHandler.ARMOR_AB_CAP.getDefaultInstance();
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
            return capability == ArmorAbilityHandler.ARMOR_AB_CAP;
        }
        
        public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
            return (T)((capability == ArmorAbilityHandler.ARMOR_AB_CAP) ? ArmorAbilityHandler.ARMOR_AB_CAP.cast((Object)this.instance) : null);
        }
        
        public NBTBase serializeNBT() {
            return ArmorAbilityHandler.ARMOR_AB_CAP.getStorage().writeNBT((Capability)ArmorAbilityHandler.ARMOR_AB_CAP, (Object)this.instance, (EnumFacing)null);
        }
        
        public void deserializeNBT(final NBTBase nbt) {
            ArmorAbilityHandler.ARMOR_AB_CAP.getStorage().readNBT((Capability)ArmorAbilityHandler.ARMOR_AB_CAP, (Object)this.instance, (EnumFacing)null, nbt);
        }
    }
    
    public static class Storage implements Capability.IStorage<IArmorAbilities>
    {
        public NBTBase writeNBT(final Capability<IArmorAbilities> capability, final IArmorAbilities instance, final EnumFacing side) {
            final NBTTagCompound compound = new NBTTagCompound();
            final NBTTagCompound tagcompound = new NBTTagCompound();
            final Map<String, Integer> abilityMap = instance.getAbilityMap();
            for (final String identifier : abilityMap.keySet()) {
                tagcompound.func_74768_a(identifier, (int)abilityMap.get(identifier));
            }
            compound.func_74782_a("ArmorAbilities", (NBTBase)tagcompound);
            return (NBTBase)compound;
        }
        
        public void readNBT(final Capability<IArmorAbilities> capability, final IArmorAbilities instance, final EnumFacing side, final NBTBase nbt) {
            final NBTTagCompound compound = (NBTTagCompound)nbt;
            final NBTTagCompound tagcompound = compound.func_74775_l("ArmorAbilities");
            final Map<String, Integer> abilityMap = Maps.newHashMap();
            for (final String identifier : tagcompound.func_150296_c()) {
                abilityMap.putIfAbsent(identifier, tagcompound.func_74762_e(identifier));
            }
            instance.setAbilityMap(abilityMap);
        }
    }
    
    public interface IArmorAbilities
    {
        Map<String, Integer> getAbilityMap();
        
        void clearAllAbilities();
        
        void setAbilityMap(final Map<String, Integer> p0);
        
        void addAbility(final String p0, final int p1);
        
        void removeAbility(final String p0, final int p1);
        
        int getAbilityLevel(final String p0);
    }
}
