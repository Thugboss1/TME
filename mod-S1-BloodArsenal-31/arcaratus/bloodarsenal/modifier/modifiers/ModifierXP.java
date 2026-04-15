// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierXP extends Modifier
{
    public ModifierXP() {
        super("xperienced", Constants.Modifiers.XPERIENCED_COUNTER.length, EnumModifierType.CORE);
    }
}
