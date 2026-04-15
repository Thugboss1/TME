// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import forestry.api.genetics.AlleleManager;
import net.minecraft.command.CommandException;
import java.util.Iterator;
import forestry.api.genetics.IBreedingTracker;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import java.io.IOException;
import forestry.core.utils.Log;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.io.FileOutputStream;
import java.io.File;
import forestry.core.proxy.Proxies;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.utils.StringUtil;
import forestry.core.utils.Translator;
import java.util.Date;
import java.text.DateFormat;
import java.util.ArrayList;
import net.minecraft.command.CommandBase;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public final class CommandSaveStats extends SubCommand
{
    private static final String discoveredSymbol;
    private static final String blacklistedSymbol;
    private static final String notCountedSymbol;
    private final IStatsSaveHelper saveHelper;
    private final ICommandModeHelper modeHelper;
    
    public CommandSaveStats(final IStatsSaveHelper saveHelper, final ICommandModeHelper modeHelper) {
        super("save");
        this.saveHelper = saveHelper;
        this.modeHelper = modeHelper;
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return CommandHelpers.getListOfStringsMatchingLastWord(args, server.func_71213_z());
    }
    
    @Override
    public void executeSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length > 1) {
            this.printHelp(sender);
            return;
        }
        final String newLine = System.getProperty("line.separator");
        final World world = sender.func_130014_f_();
        EntityPlayerMP player;
        if (args.length > 0) {
            player = CommandBase.func_184888_a(server, sender, args[0]);
        }
        else {
            player = CommandBase.func_184888_a(server, sender, sender.func_70005_c_());
        }
        final Collection<String> statistics = new ArrayList<String>();
        final String date = DateFormat.getInstance().format(new Date());
        statistics.add(Translator.translateToLocalFormatted(this.saveHelper.getUnlocalizedSaveStatsString(), player.func_145748_c_(), date));
        statistics.add("");
        statistics.add(Translator.translateToLocalFormatted("for.chat.command.forestry.stats.save.mode", this.modeHelper.getModeName(world)));
        statistics.add("");
        final IBreedingTracker tracker = this.saveHelper.getBreedingTracker(world, player.func_146103_bH());
        this.saveHelper.addExtraInfo(statistics, tracker);
        final Collection<IAlleleSpecies> species = this.saveHelper.getSpecies();
        final String speciesCount = Translator.translateToLocal("for.gui.speciescount");
        final String speciesCountLine = String.format("%s (%s):", speciesCount, species.size());
        statistics.add(speciesCountLine);
        statistics.add(StringUtil.line(speciesCountLine.length()));
        statistics.add(CommandSaveStats.discoveredSymbol + ": " + Translator.translateToLocal("for.chat.command.forestry.stats.save.key.discovered"));
        statistics.add(CommandSaveStats.blacklistedSymbol + ": " + Translator.translateToLocal("for.chat.command.forestry.stats.save.key.blacklisted"));
        statistics.add(CommandSaveStats.notCountedSymbol + ": " + Translator.translateToLocal("for.chat.command.forestry.stats.save.key.notCounted"));
        statistics.add("");
        final String header = generateSpeciesListHeader();
        statistics.add(header);
        statistics.add(StringUtil.line(header.length()));
        statistics.add("");
        for (final IAlleleSpecies allele : species) {
            statistics.add(generateSpeciesListEntry(allele, tracker));
        }
        final File file = new File(Proxies.common.getForestryRoot(), "config/forestry/stats/" + player.getDisplayNameString() + '-' + this.saveHelper.getFileSuffix() + ".log");
        try {
            final File folder = file.getParentFile();
            if (folder != null && !folder.exists()) {
                final boolean success = file.getParentFile().mkdirs();
                if (!success) {
                    CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.stats.save.error1", new Object[0]);
                    return;
                }
            }
            if (!file.exists() && !file.createNewFile()) {
                CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.stats.save.error1", new Object[0]);
                return;
            }
            if (!file.canWrite()) {
                CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.stats.save.error2", new Object[0]);
                return;
            }
            final FileOutputStream fileout = new FileOutputStream(file);
            final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fileout, StandardCharsets.UTF_8));
            writer.write("# forestry" + newLine + "# " + "5.8.2.387" + newLine);
            for (final String line : statistics) {
                writer.write(line + newLine);
            }
            writer.close();
        }
        catch (final IOException ex) {
            CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.stats.save.error3", new Object[0]);
            Log.error(Translator.translateToLocal("for.for.chat.command.forestry.stats.save.error3"), ex);
            return;
        }
        CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.stats.save.saved", player.func_145748_c_());
    }
    
    private static String generateSpeciesListHeader() {
        final String authority = Translator.translateToLocal("for.gui.alyzer.authority");
        final String species = Translator.translateToLocal("for.gui.species");
        return speciesListEntry(CommandSaveStats.discoveredSymbol, CommandSaveStats.blacklistedSymbol, CommandSaveStats.notCountedSymbol, "UID", species, authority);
    }
    
    private static String generateSpeciesListEntry(final IAlleleSpecies species, final IBreedingTracker tracker) {
        String discovered = "";
        if (tracker.isDiscovered(species)) {
            discovered = CommandSaveStats.discoveredSymbol;
        }
        String blacklisted = "";
        if (AlleleManager.alleleRegistry.isBlacklisted(species.getUID())) {
            blacklisted = CommandSaveStats.blacklistedSymbol;
        }
        String notCounted = "";
        if (!species.isCounted()) {
            notCounted = CommandSaveStats.notCountedSymbol;
        }
        return speciesListEntry(discovered, blacklisted, notCounted, species.getUID(), species.getAlleleName(), species.getAuthority());
    }
    
    private static String speciesListEntry(final String discovered, final String blacklisted, final String notCounted, final String UID, final String speciesName, final String authority) {
        return String.format("[ %-2s ] [ %-2s ] [ %-2s ]\t%-40s %-20s %-20s", discovered, blacklisted, notCounted, UID, speciesName, authority);
    }
    
    static {
        discoveredSymbol = Translator.translateToLocal("for.chat.command.forestry.stats.save.key.discovered.symbol");
        blacklistedSymbol = Translator.translateToLocal("for.chat.command.forestry.stats.save.key.blacklisted.symbol");
        notCountedSymbol = Translator.translateToLocal("for.chat.command.forestry.stats.save.key.notCounted.symbol");
    }
}
