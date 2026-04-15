// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.commands;

import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.genetics.IAlleleSpecies;
import forestry.core.commands.SpeciesNotFoundException;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.AlleleManager;
import net.minecraft.command.CommandException;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBee;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.apiculture.IBeeGenome;
import forestry.core.commands.CommandHelpers;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.BeeManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import java.util.List;
import forestry.api.apiculture.EnumBeeType;
import java.util.ArrayList;
import forestry.core.commands.SubCommand;

public class CommandBeeGive extends SubCommand
{
    private final String beeTypeHelpString;
    private final String[] beeTypeArr;
    
    public CommandBeeGive() {
        super("give");
        this.setPermLevel(PermLevel.ADMIN);
        final List<String> beeTypeStrings = new ArrayList<String>();
        for (final EnumBeeType type : EnumBeeType.values()) {
            beeTypeStrings.add(type.getName());
        }
        this.beeTypeArr = beeTypeStrings.toArray(new String[beeTypeStrings.size()]);
        final StringBuilder beeTypeHelp = new StringBuilder();
        final String separator = ", ";
        final Iterator<String> iter = beeTypeStrings.iterator();
        while (iter.hasNext()) {
            beeTypeHelp.append(iter.next());
            if (iter.hasNext()) {
                beeTypeHelp.append(separator);
            }
        }
        this.beeTypeHelpString = beeTypeHelp.toString();
    }
    
    @Override
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            this.printHelp(sender);
            return;
        }
        final IBeeGenome beeGenome = getBeeGenome(args[0]);
        final EnumBeeType beeType = getBeeType(args[1]);
        if (beeType == null) {
            this.printHelp(sender);
            return;
        }
        EntityPlayer player;
        if (args.length == 3) {
            player = (EntityPlayer)CommandBase.func_184888_a(server, sender, args[2]);
        }
        else {
            player = (EntityPlayer)CommandBase.func_184888_a(server, sender, sender.func_70005_c_());
        }
        final IBee bee = BeeManager.beeRoot.getBee(beeGenome);
        if (beeType == EnumBeeType.QUEEN) {
            bee.mate(bee);
        }
        final ItemStack beeStack = BeeManager.beeRoot.getMemberStack(bee, beeType);
        player.func_146097_a(beeStack, false, true);
        CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.bee.give.given", player.func_70005_c_(), bee.getGenome().getPrimary().getAlleleName(), beeType.getName());
    }
    
    private static IBeeGenome getBeeGenome(final String speciesName) throws SpeciesNotFoundException {
        IAlleleBeeSpecies species = null;
        for (final String uid : AlleleManager.alleleRegistry.getRegisteredAlleles().keySet()) {
            if (!uid.equals(speciesName)) {
                continue;
            }
            final IAllele allele = AlleleManager.alleleRegistry.getAllele(uid);
            if (allele instanceof IAlleleBeeSpecies) {
                species = (IAlleleBeeSpecies)allele;
                break;
            }
        }
        if (species == null) {
            for (final IAllele allele2 : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
                if (allele2 instanceof IAlleleBeeSpecies && allele2.getAlleleName().equals(speciesName)) {
                    species = (IAlleleBeeSpecies)allele2;
                    break;
                }
            }
        }
        if (species == null) {
            throw new SpeciesNotFoundException(speciesName);
        }
        final IAllele[] template = BeeManager.beeRoot.getTemplate(species);
        return BeeManager.beeRoot.templateAsGenome(template);
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1) {
            final List<String> tabCompletion = CommandHelpers.getListOfStringsMatchingLastWord(args, getSpecies());
            tabCompletion.add("help");
            return tabCompletion;
        }
        if (args.length == 2) {
            return CommandHelpers.getListOfStringsMatchingLastWord(args, this.beeTypeArr);
        }
        if (args.length == 3) {
            return CommandHelpers.getListOfStringsMatchingLastWord(args, server.func_71213_z());
        }
        return Collections.emptyList();
    }
    
    private static String[] getSpecies() {
        final List<String> species = new ArrayList<String>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleBeeSpecies) {
                species.add(allele.getAlleleName());
            }
        }
        return species.toArray(new String[species.size()]);
    }
    
    @Nullable
    private static EnumBeeType getBeeType(final String beeTypeName) {
        for (final EnumBeeType beeType : EnumBeeType.values()) {
            if (beeType.getName().equalsIgnoreCase(beeTypeName)) {
                return beeType;
            }
        }
        return null;
    }
    
    @Override
    public void printHelp(final ICommandSender sender) {
        super.printHelp(sender);
        CommandHelpers.sendLocalizedChatMessage(sender, "for.chat.command.forestry.beekeeping.give.available", this.beeTypeHelpString);
    }
}
