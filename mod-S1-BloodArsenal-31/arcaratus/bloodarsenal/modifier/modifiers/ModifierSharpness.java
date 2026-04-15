// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierSharpness extends Modifier
{
    public ModifierSharpness() {
        super("sharpness", Constants.Modifiers.SHARPNESS_COUNTER.length, EnumModifierType.HEAD);
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final int level) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(level);
        multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(Constants.Misc.ATTACK_DAMAGE_MODIFIER, "Weapon modifier", 6.0 + 2.0 * Math.pow(level + 1, 1.75), 0));
        return multimap;
    }
}
