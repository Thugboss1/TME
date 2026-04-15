// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import forestry.core.commands.TemplateNotFoundException;
import forestry.core.commands.SpeciesNotFoundException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;

public interface ITreeSpawner
{
    boolean spawn(final ICommandSender p0, final String p1, final EntityPlayer p2) throws SpeciesNotFoundException, TemplateNotFoundException;
}
