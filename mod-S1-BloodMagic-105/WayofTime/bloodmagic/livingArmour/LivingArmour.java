// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour;

import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.nbt.NBTBase;
import java.lang.reflect.Constructor;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.util.Collection;
import WayofTime.bloodmagic.iface.IUpgradeTrainer;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import WayofTime.bloodmagic.util.helper.TextHelper;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;

public class LivingArmour implements ILivingArmour
{
    public static String chatBase;
    public HashMap<String, StatTracker> trackerMap;
    public HashMap<String, LivingArmourUpgrade> upgradeMap;
    public int maxUpgradePoints;
    public int totalUpgradePoints;
    
    public LivingArmour() {
        this.trackerMap = new HashMap<String, StatTracker>();
        this.upgradeMap = new HashMap<String, LivingArmourUpgrade>();
        this.maxUpgradePoints = 100;
        this.totalUpgradePoints = 0;
    }
    
    public StatTracker getTracker(final String key) {
        return this.trackerMap.get(key);
    }
    
    public double getAdditionalDamageOnHit(final double damage, final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        double total = 0.0;
        for (final Map.Entry<String, LivingArmourUpgrade> entry : this.upgradeMap.entrySet()) {
            total += entry.getValue().getAdditionalDamageOnHit(damage, wearer, hitEntity, weapon);
        }
        return total;
    }
    
    public double getKnockbackOnHit(final EntityPlayer wearer, final EntityLivingBase hitEntity, final ItemStack weapon) {
        double total = 0.0;
        for (final Map.Entry<String, LivingArmourUpgrade> entry : this.upgradeMap.entrySet()) {
            total += entry.getValue().getKnockbackOnHit(wearer, hitEntity, weapon);
        }
        return total;
    }
    
    public void recalculateUpgradePoints() {
        this.totalUpgradePoints = 0;
        for (final LivingArmourUpgrade upgrade : this.upgradeMap.values()) {
            this.totalUpgradePoints += upgrade.getCostOfUpgrade();
        }
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers() {
        final HashMultimap<String, AttributeModifier> modifierMap = (HashMultimap<String, AttributeModifier>)HashMultimap.create();
        for (final Map.Entry<String, LivingArmourUpgrade> entry : this.upgradeMap.entrySet()) {
            final LivingArmourUpgrade upgrade = entry.getValue();
            if (upgrade == null) {
                continue;
            }
            modifierMap.putAll((Multimap)upgrade.getAttributeModifiers());
        }
        return (Multimap<String, AttributeModifier>)modifierMap;
    }
    
    @Override
    public boolean upgradeArmour(final EntityPlayer user, final LivingArmourUpgrade upgrade) {
        final String key = upgrade.getUniqueIdentifier();
        if (this.upgradeMap.containsKey(key)) {
            final int nextLevel = upgrade.getUpgradeLevel();
            final int currentLevel = this.upgradeMap.get(key).getUpgradeLevel();
            if (nextLevel > currentLevel) {
                final int upgradePointDifference = upgrade.getCostOfUpgrade() - this.upgradeMap.get(key).getCostOfUpgrade();
                if (this.totalUpgradePoints + upgradePointDifference <= this.maxUpgradePoints) {
                    this.upgradeMap.put(key, upgrade);
                    this.totalUpgradePoints += upgradePointDifference;
                    this.notifyPlayerOfUpgrade(user, upgrade);
                    for (final StatTracker tracker : this.trackerMap.values()) {
                        tracker.onArmourUpgradeAdded(upgrade);
                    }
                    return true;
                }
            }
        }
        else {
            final int upgradePoints = upgrade.getCostOfUpgrade();
            if (this.totalUpgradePoints + upgradePoints <= this.maxUpgradePoints) {
                this.upgradeMap.put(key, upgrade);
                this.totalUpgradePoints += upgradePoints;
                this.notifyPlayerOfUpgrade(user, upgrade);
                for (final StatTracker tracker2 : this.trackerMap.values()) {
                    tracker2.onArmourUpgradeAdded(upgrade);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean canApplyUpgrade(final EntityPlayer user, final LivingArmourUpgrade upgrade) {
        final String key = upgrade.getUniqueIdentifier();
        if (this.upgradeMap.containsKey(key)) {
            final int nextLevel = upgrade.getUpgradeLevel();
            final int currentLevel = this.upgradeMap.get(key).getUpgradeLevel();
            if (nextLevel > currentLevel) {
                final int upgradePointDifference = upgrade.getCostOfUpgrade() - this.upgradeMap.get(key).getCostOfUpgrade();
                if (this.totalUpgradePoints + upgradePointDifference <= this.maxUpgradePoints) {
                    return true;
                }
            }
        }
        else {
            final int upgradePoints = upgrade.getCostOfUpgrade();
            if (this.totalUpgradePoints + upgradePoints <= this.maxUpgradePoints) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void notifyPlayerOfUpgrade(final EntityPlayer user, final LivingArmourUpgrade upgrade) {
        user.func_146105_b((ITextComponent)new TextComponentString(TextHelper.localizeEffect(LivingArmour.chatBase + "newUpgrade", new Object[0])), true);
    }
    
    @Override
    public void onTick(final World world, final EntityPlayer player) {
        for (final Map.Entry<String, LivingArmourUpgrade> entry : this.upgradeMap.entrySet()) {
            final LivingArmourUpgrade upgrade = entry.getValue();
            if (upgrade == null) {
                continue;
            }
            if (world.field_72995_K && !upgrade.runOnClient()) {
                continue;
            }
            upgrade.onTick(world, player, this);
        }
        if (world.field_72995_K) {
            return;
        }
        final List<String> allowedUpgradesList = new ArrayList<String>();
        for (final ItemStack stack : player.field_71071_by.field_70462_a) {
            if (stack != null && stack.func_77973_b() instanceof IUpgradeTrainer) {
                final List<String> keyList = ((IUpgradeTrainer)stack.func_77973_b()).getTrainedUpgrades(stack);
                if (keyList.isEmpty()) {
                    continue;
                }
                allowedUpgradesList.addAll(keyList);
            }
        }
        for (final Map.Entry<String, StatTracker> entry2 : this.trackerMap.entrySet()) {
            final StatTracker tracker = entry2.getValue();
            if (tracker == null) {
                continue;
            }
            if (!allowedUpgradesList.isEmpty()) {
                boolean allowed = false;
                for (final String key : allowedUpgradesList) {
                    if (tracker.providesUpgrade(key)) {
                        allowed = true;
                        break;
                    }
                }
                if (!allowed) {
                    tracker.onDeactivatedTick(world, player, this);
                    continue;
                }
            }
            if (!tracker.onTick(world, player, this)) {
                continue;
            }
            final List<LivingArmourUpgrade> upgradeList = tracker.getUpgrades();
            for (final LivingArmourUpgrade upgrade2 : upgradeList) {
                this.upgradeArmour(player, upgrade2);
            }
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.maxUpgradePoints = Math.max(100, tag.func_74762_e("maxUpgradePoints"));
        final NBTTagList upgradeTags = tag.func_150295_c("upgrades", 10);
        if (upgradeTags != null) {
            for (int i = 0; i < upgradeTags.func_74745_c(); ++i) {
                final NBTTagCompound upgradeTag = upgradeTags.func_150305_b(i);
                final String key = upgradeTag.func_74779_i("key");
                final int level = upgradeTag.func_74762_e("level");
                final NBTTagCompound nbtTag = upgradeTag.func_74775_l("upgrade");
                final LivingArmourUpgrade upgrade = LivingArmourHandler.generateUpgradeFromKey(key, level, nbtTag);
                if (upgrade != null) {
                    this.upgradeMap.put(key, upgrade);
                    this.totalUpgradePoints += upgrade.getCostOfUpgrade();
                }
            }
        }
        for (final Class<? extends StatTracker> clazz : LivingArmourHandler.trackers) {
            try {
                final Constructor<?> ctor = clazz.getConstructor((Class<?>[])new Class[0]);
                final Object obj = ctor.newInstance(new Object[0]);
                if (!(obj instanceof StatTracker)) {}
                final StatTracker tracker = (StatTracker)obj;
                final String key2 = tracker.getUniqueIdentifier();
                final NBTTagCompound trackerTag = tag.func_74775_l(key2);
                if (!trackerTag.func_82582_d()) {
                    tracker.readFromNBT(trackerTag);
                }
                this.trackerMap.put(key2, tracker);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag, final boolean forceWrite) {
        tag.func_74768_a("maxUpgradePoints", this.maxUpgradePoints);
        final NBTTagList tags = new NBTTagList();
        for (final Map.Entry<String, LivingArmourUpgrade> entry : this.upgradeMap.entrySet()) {
            final NBTTagCompound upgradeTag = new NBTTagCompound();
            final LivingArmourUpgrade upgrade = entry.getValue();
            final NBTTagCompound nbtTag = new NBTTagCompound();
            upgrade.writeToNBT(nbtTag);
            upgradeTag.func_74778_a("key", upgrade.getUniqueIdentifier());
            upgradeTag.func_74768_a("level", upgrade.getUpgradeLevel());
            upgradeTag.func_74782_a("upgrade", (NBTBase)nbtTag);
            tags.func_74742_a((NBTBase)upgradeTag);
        }
        tag.func_74782_a("upgrades", (NBTBase)tags);
        for (final Map.Entry<String, StatTracker> entry2 : this.trackerMap.entrySet()) {
            final StatTracker tracker = entry2.getValue();
            if (tracker == null) {
                continue;
            }
            final String key = tracker.getUniqueIdentifier();
            if (!forceWrite && !tracker.isDirty()) {
                continue;
            }
            final NBTTagCompound trackerTag = new NBTTagCompound();
            tracker.writeToNBT(trackerTag);
            tag.func_74782_a(key, (NBTBase)trackerTag);
            tracker.resetDirty();
        }
    }
    
    @Override
    public void writeDirtyToNBT(final NBTTagCompound tag) {
        this.writeToNBT(tag, false);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        this.writeToNBT(tag, true);
    }
    
    @Override
    public boolean removeUpgrade(final EntityPlayer user, final LivingArmourUpgrade upgrade) {
        final String key = upgrade.getUniqueIdentifier();
        if (this.upgradeMap.containsKey(key)) {
            this.upgradeMap.remove(key);
            return true;
        }
        return false;
    }
    
    public static boolean hasFullSet(final EntityPlayer player) {
        for (final EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            if (slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
                final ItemStack slotStack = player.func_184582_a(slot);
                if (slotStack.func_190926_b() || !(slotStack.func_77973_b() instanceof ItemLivingArmour)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        LivingArmour.chatBase = "chat.bloodmagic.livingArmour.";
    }
}
