// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import net.minecraft.command.CommandException;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IIndividual;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.lepidopterology.genetics.ButterflyGenome;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.arboriculture.genetics.TreeGenome;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.apiculture.genetics.BeeGenome;
import forestry.api.genetics.AlleleManager;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandListAlleles extends SubCommand
{
    public CommandListAlleles() {
        super("listAlleles");
        this.setPermLevel(PermLevel.ADMIN);
    }
    
    @Override
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayer player = (EntityPlayer)CommandBase.func_184888_a(server, sender, sender.func_70005_c_());
        final ItemStack stack = player.func_184614_ca();
        final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(stack);
        if (individual == null) {
            return;
        }
        IChromosomeType[] types = null;
        final IGenome genome = individual.getGenome();
        if (genome instanceof BeeGenome) {
            types = EnumBeeChromosome.values();
        }
        else if (genome instanceof TreeGenome) {
            types = EnumTreeChromosome.values();
        }
        else if (genome instanceof ButterflyGenome) {
            types = EnumButterflyChromosome.values();
        }
        if (types == null) {
            return;
        }
        for (final IChromosomeType type : types) {
            CommandHelpers.sendChatMessage(sender, type.getName() + ": " + genome.getActiveAllele(type).getAlleleName() + " " + genome.getInactiveAllele(type).getAlleleName());
        }
    }
}
