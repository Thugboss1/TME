// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib;

import com.google.common.collect.Sets;
import gnu.trove.map.hash.THashMap;
import gnu.trove.set.hash.TLinkedHashSet;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import c4.conarm.ConstructsArmory;
import slimeknights.tconstruct.library.events.TinkerRegisterEvent;
import slimeknights.tconstruct.library.TinkerAPIException;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.EnumMap;
import slimeknights.tconstruct.library.modifiers.IModifier;
import java.util.Map;
import c4.conarm.lib.armor.ArmorPart;
import c4.conarm.lib.armor.ArmorCore;
import java.util.Set;

public class ArmoryRegistry
{
    public static final Set<ArmorCore> armor;
    public static final Set<ArmorPart> armorParts;
    private static final Map<String, IModifier> armorModifiers;
    public static final Set<ArmorCore> armorCrafting;
    private static final EnumMap<EntityEquipmentSlot, Map<String, ArmorCore>> armorAppearances;
    
    private ArmoryRegistry() {
    }
    
    public static void registerAllArmorForging() {
        for (final ArmorCore armor : ArmoryRegistry.armor) {
            registerArmorForging(armor);
        }
    }
    
    public static Set<ArmorCore> getArmor() {
        return (Set<ArmorCore>)ImmutableSet.copyOf((Collection)ArmoryRegistry.armor);
    }
    
    public static void registerArmorForging(final ArmorCore armor) {
        ArmoryRegistry.armorCrafting.add(armor);
    }
    
    public static Set<ArmorCore> getArmorCrafting() {
        return (Set<ArmorCore>)ImmutableSet.copyOf((Collection)ArmoryRegistry.armorCrafting);
    }
    
    public static void registerModifier(final IModifier modifier) {
        registerModifierAlias(modifier, modifier.getIdentifier());
    }
    
    public static void registerModifier(final String identifier, final IModifier modifier) {
        registerModifierAlias(modifier, identifier);
    }
    
    public static void registerModifierAlias(final IModifier modifier, final String alias) {
        if (ArmoryRegistry.armorModifiers.containsKey(alias)) {
            throw new TinkerAPIException("Trying to register a modifier with the name " + alias + " but it already is registered");
        }
        if (new TinkerRegisterEvent.ModifierRegisterEvent(modifier).fire()) {
            ArmoryRegistry.armorModifiers.put(alias, modifier);
        }
        else {
            ConstructsArmory.logger.debug("Registration of modifier " + alias + " has been cancelled by event");
        }
    }
    
    public static void addArmor(final ArmorCore item, final EntityEquipmentSlot slotIn) {
        ArmoryRegistry.armor.add(item);
        final Map<String, ArmorCore> appearances = ArmoryRegistry.armorAppearances.computeIfAbsent(slotIn, s -> Maps.newHashMap());
        final String identifier = item.getAppearanceName();
        if (appearances.containsKey(identifier)) {
            throw new ConArmAPIException("Trying to register an armor appearance with the name " + identifier + " in slot " + slotIn.func_188450_d() + " but it is already registered");
        }
        appearances.put(identifier, item);
    }
    
    public static IModifier getArmorModifier(final String identifier) {
        return ArmoryRegistry.armorModifiers.get(identifier);
    }
    
    public static Collection<IModifier> getAllArmorModifiers() {
        return (Collection<IModifier>)ImmutableList.copyOf((Collection)ArmoryRegistry.armorModifiers.values());
    }
    
    public static List<String> getAppearancesForSlot(final EntityEquipmentSlot slotIn) {
        return (List<String>)ImmutableList.copyOf((Collection)ArmoryRegistry.armorAppearances.get(slotIn).keySet());
    }
    
    static {
        armor = (Set)new TLinkedHashSet();
        armorParts = (Set)new TLinkedHashSet();
        armorModifiers = (Map)new THashMap();
        armorCrafting = Sets.newLinkedHashSet();
        armorAppearances = Maps.newEnumMap((Class)EntityEquipmentSlot.class);
    }
}
