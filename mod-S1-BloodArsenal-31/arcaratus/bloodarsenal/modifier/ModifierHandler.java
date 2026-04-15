// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashSet;
import java.util.Set;
import org.apache.commons.lang3.tuple.Pair;
import java.util.HashMap;

public class ModifierHandler
{
    public static HashMap<String, Pair<Modifier, ModifierTracker>> modifierMap;
    public static Set<Pair<EnumModifierType, Set<Modifier>>> incompatibleModifiersMap;
    public static HashMap<String, Integer> modifierMaxLevelMap;
    
    public static Modifier registerModifier(final Modifier modifier, final ModifierTracker tracker) {
        ModifierHandler.modifierMap.put(modifier.getUniqueIdentifier(), (Pair<Modifier, ModifierTracker>)Pair.of((Object)modifier, (Object)tracker));
        ModifierHandler.modifierMaxLevelMap.put(modifier.getUniqueIdentifier(), modifier.getMaxLevel());
        return modifier;
    }
    
    public static void registerIncompatibleModifiers(final EnumModifierType type, final Modifier... modifiers) {
        final Set<Modifier> modList = new HashSet<Modifier>();
        for (final Modifier modifier : modifiers) {
            modList.add(modifier);
        }
        ModifierHandler.incompatibleModifiersMap.add((Pair<EnumModifierType, Set<Modifier>>)Pair.of((Object)type, (Object)modList));
    }
    
    public static Modifier getModifierFromKey(final String key) {
        return getModifierFromKey(key, null);
    }
    
    public static Modifier getModifierFromKey(final String key, final NBTTagCompound tag) {
        final Modifier modifier = (Modifier)ModifierHandler.modifierMap.get(key).getLeft();
        if (tag != null) {
            modifier.readFromNBT(tag);
        }
        return modifier;
    }
    
    public static ModifierTracker getTrackerFromKey(final String key, final int level) {
        return ((ModifierTracker)ModifierHandler.modifierMap.get(key).getRight()).copy(level);
    }
    
    public static boolean isModifierCompatible(final Collection<String> existingModifiers, final Modifier modifier) {
        for (final Pair<EnumModifierType, Set<Modifier>> pair : ModifierHandler.incompatibleModifiersMap) {
            if (pair.getKey() == modifier.getType() && !((Set)pair.getValue()).isEmpty() && ((Set)pair.getValue()).contains(modifier)) {
                for (final Modifier incompatMod : (Set)pair.getValue()) {
                    if (!modifier.getUniqueIdentifier().equals(incompatMod.getUniqueIdentifier()) && existingModifiers.contains(incompatMod.getUniqueIdentifier())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    static {
        ModifierHandler.modifierMap = new HashMap<String, Pair<Modifier, ModifierTracker>>();
        ModifierHandler.incompatibleModifiersMap = new HashSet<Pair<EnumModifierType, Set<Modifier>>>();
        ModifierHandler.modifierMaxLevelMap = new HashMap<String, Integer>();
    }
}
