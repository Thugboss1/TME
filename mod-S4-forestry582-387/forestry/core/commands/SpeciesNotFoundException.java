// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import net.minecraft.command.CommandException;

public class SpeciesNotFoundException extends CommandException
{
    private static final long serialVersionUID = 1L;
    
    public SpeciesNotFoundException(final String title) {
        super("Could not find species with Name or UID %s", new Object[] { title });
    }
}
