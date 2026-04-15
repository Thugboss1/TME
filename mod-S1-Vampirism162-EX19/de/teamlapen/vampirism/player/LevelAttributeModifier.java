// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player;

import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.HashMap;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.IAttribute;
import java.util.Map;

public class LevelAttributeModifier
{
    private static final String TAG = "LevelAttributeModifier";
    private static final Map<IAttribute, UUID> modifiers;
    
    public static void registerModdedAttributeModifier(final IAttribute attribute, final UUID uuid) {
        LevelAttributeModifier.modifiers.put(attribute, uuid);
    }
    
    public static void applyModifier(final EntityPlayer player, final IAttribute attribute, final String name, final int level, final int lcap, final double max, final double type, final int operation, final boolean evenIntOnly) {
        final UUID mod = LevelAttributeModifier.modifiers.get(attribute);
        if (mod == null) {
            VampirismMod.log.w("LevelAttributeModifier", "Cannot modify %s, no modifier is registered", attribute);
            return;
        }
        double m = calculateModifierValue(level, lcap, max, type);
        final IAttributeInstance instance = player.func_110148_a(attribute);
        rmMod(instance, mod);
        if (evenIntOnly) {
            m = (double)(Math.round(m / 2.0) * 2L);
        }
        instance.func_111121_a(new AttributeModifier(mod, attribute.func_111108_a() + " " + name + " Boost", m, operation));
    }
    
    public static double calculateModifierValue(final int level, final int lcap, final double maxMod, final double type) {
        return Math.pow((level > lcap) ? lcap : level, type) / Math.pow(lcap, type) * maxMod;
    }
    
    private static void rmMod(final IAttributeInstance att, final UUID uuid) {
        final AttributeModifier m = att.func_111127_a(uuid);
        if (m != null) {
            att.func_111124_b(m);
        }
    }
    
    public static UUID getUUID(final IAttribute attribute) {
        return LevelAttributeModifier.modifiers.get(attribute);
    }
    
    static {
        (modifiers = new HashMap<IAttribute, UUID>()).put(SharedMonsterAttributes.field_111264_e, UUID.fromString("7600D8C4-3517-40BE-8CB1-359D46705A0F"));
        LevelAttributeModifier.modifiers.put(SharedMonsterAttributes.field_111263_d, UUID.fromString("0FCBF922-DBEC-492A-82F5-99F73AFF5065"));
        LevelAttributeModifier.modifiers.put(SharedMonsterAttributes.field_111267_a, UUID.fromString("56C17EFE-E3EC-4E27-A12F-99D2FE927B70"));
        LevelAttributeModifier.modifiers.put(VReference.bloodExhaustion, UUID.fromString("4504ccfa-dfdc-11e5-b86d-9a79f06e9478"));
        LevelAttributeModifier.modifiers.put(SharedMonsterAttributes.field_188790_f, UUID.fromString("37a4f596-2ff8-45e5-b074-c91df218f26b"));
    }
}
