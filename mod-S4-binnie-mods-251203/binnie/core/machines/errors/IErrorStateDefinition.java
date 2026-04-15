// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.errors;

import java.util.Iterator;
import java.util.List;
import binnie.core.util.I18N;
import binnie.core.ModId;
import java.util.ArrayList;
import binnie.core.machines.inventory.Validator;
import java.util.Collection;

public interface IErrorStateDefinition
{
    String getDescription();
    
    default String getDescription(final Collection<Validator<?>> validators) {
        final List<String> validatorStrings = new ArrayList<String>();
        for (final Validator<?> validator : validators) {
            final String validatorString = validator.getTooltip();
            if (!validatorStrings.contains(validatorString)) {
                validatorStrings.add(validatorString);
            }
        }
        if (validatorStrings.size() == 0) {
            return this.getDescription();
        }
        String validationString;
        if (validatorStrings.size() == 1) {
            validationString = validatorStrings.get(0);
        }
        else {
            validationString = validatorStrings.toString();
        }
        return I18N.localise(ModId.CORE, "errors.missing.validated.slot.desc", validationString);
    }
    
    String getName();
    
    String getUID();
    
    EnumErrorType getType();
}
