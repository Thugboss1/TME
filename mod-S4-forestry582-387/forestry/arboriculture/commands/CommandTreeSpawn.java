// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.commands;

import java.util.Iterator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.Collections;
import forestry.core.commands.CommandHelpers;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.core.commands.TemplateNotFoundException;
import forestry.core.commands.SpeciesNotFoundException;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import forestry.core.commands.SubCommand;

public final class CommandTreeSpawn extends SubCommand
{
    private final ITreeSpawner treeSpawner;
    
    public CommandTreeSpawn(final String name, final ITreeSpawner treeSpawner) {
        super(name);
        this.setPermLevel(PermLevel.ADMIN);
        this.treeSpawner = treeSpawner;
    }
    
    @Override
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws SpeciesNotFoundException, TemplateNotFoundException {
        if (args.length < 1 || args.length > 2) {
            this.printHelp(sender);
            return;
        }
        if (sender instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sender;
            final String treeName = StringUtils.join((Object[])args, " ");
            final boolean success = this.treeSpawner.spawn(sender, treeName, player);
            if (!success) {
                this.printHelp(sender);
            }
        }
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1) {
            final List<String> tabCompletion = CommandHelpers.getListOfStringsMatchingLastWord(args, getSpecies());
            tabCompletion.add("help");
            return tabCompletion;
        }
        return Collections.emptyList();
    }
    
    private static String[] getSpecies() {
        final List<String> species = new ArrayList<String>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleTreeSpecies) {
                species.add(allele.getAlleleName().replaceAll("\\s", ""));
            }
        }
        return species.toArray(new String[species.size()]);
    }
}
