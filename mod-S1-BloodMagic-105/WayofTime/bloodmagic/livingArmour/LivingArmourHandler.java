// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.livingArmour;

import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.util.BMLog;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;

public class LivingArmourHandler
{
    public static List<Class<? extends StatTracker>> trackers;
    public static HashMap<String, Class<? extends LivingArmourUpgrade>> upgradeMap;
    public static HashMap<String, Constructor<? extends LivingArmourUpgrade>> upgradeConstructorMap;
    public static HashMap<String, Integer> upgradeMaxLevelMap;
    
    public static void registerStatTracker(final Class<? extends StatTracker> tracker) {
        LivingArmourHandler.trackers.add(tracker);
    }
    
    public static void registerArmourUpgrade(final LivingArmourUpgrade upgrade) {
        final Class<? extends LivingArmourUpgrade> clazz = upgrade.getClass();
        LivingArmourHandler.upgradeMap.put(upgrade.getUniqueIdentifier(), clazz);
        LivingArmourHandler.upgradeMaxLevelMap.put(upgrade.getUniqueIdentifier(), upgrade.getMaxTier());
        try {
            final Constructor<? extends LivingArmourUpgrade> ctor = clazz.getConstructor(Integer.TYPE);
            if (ctor == null) {
                BMLog.DEFAULT.error("Error adding living armour upgrade {} as it doesn't have a valid constructor.", upgrade.getUniqueIdentifier());
            }
            else {
                LivingArmourHandler.upgradeConstructorMap.put(upgrade.getUniqueIdentifier(), ctor);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public static LivingArmourUpgrade generateUpgradeFromKey(final String key, final int level) {
        return generateUpgradeFromKey(key, level, null);
    }
    
    public static LivingArmourUpgrade generateUpgradeFromKey(final String key, final int level, final NBTTagCompound tag) {
        final Constructor<? extends LivingArmourUpgrade> ctor = LivingArmourHandler.upgradeConstructorMap.get(key);
        if (ctor != null) {
            try {
                final LivingArmourUpgrade upgrade = (LivingArmourUpgrade)ctor.newInstance(level);
                if (upgrade != null && tag != null) {
                    upgrade.readFromNBT(tag);
                }
                return upgrade;
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    static {
        LivingArmourHandler.trackers = new ArrayList<Class<? extends StatTracker>>();
        LivingArmourHandler.upgradeMap = new HashMap<String, Class<? extends LivingArmourUpgrade>>();
        LivingArmourHandler.upgradeConstructorMap = new HashMap<String, Constructor<? extends LivingArmourUpgrade>>();
        LivingArmourHandler.upgradeMaxLevelMap = new HashMap<String, Integer>();
    }
}
