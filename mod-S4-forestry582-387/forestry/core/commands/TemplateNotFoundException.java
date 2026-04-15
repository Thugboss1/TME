// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.command.CommandException;

public class TemplateNotFoundException extends CommandException
{
    private static final long serialVersionUID = 1L;
    
    public TemplateNotFoundException(final IAlleleSpecies species) {
        super("Could not find template for species %s with UID %s", new Object[] { species.getAlleleName(), species.getUID() });
    }
}
