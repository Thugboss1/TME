// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.commands;

import mekanism.common.recipe.machines.MachineRecipe;
import java.util.Collections;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.common.recipe.machines.SolarNeutronRecipe;
import mekanism.common.recipe.machines.PurificationRecipe;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.inputs.PressurizedInput;
import mekanism.common.recipe.machines.PressurizedRecipe;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.machines.SawmillRecipe;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import mekanism.common.recipe.machines.EnrichmentRecipe;
import mekanism.common.recipe.machines.SmeltingRecipe;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.machines.SeparatorRecipe;
import mekanism.common.recipe.machines.CrusherRecipe;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.common.recipe.machines.CombinerRecipe;
import mekanism.common.recipe.machines.WasherRecipe;
import mekanism.common.recipe.machines.OxidationRecipe;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.machines.InjectionRecipe;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ItemStackInput;
import mekanism.common.recipe.machines.DissolutionRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.integration.crafttweaker.helpers.RecipeInfoHelper;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.common.recipe.machines.CrystallizerRecipe;
import mekanism.common.recipe.RecipeHandler;
import crafttweaker.CraftTweakerAPI;
import java.util.Arrays;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import crafttweaker.mc1120.commands.SpecialMessagesChat;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.List;
import crafttweaker.mc1120.commands.CraftTweakerCommand;

public class MekRecipesCommand extends CraftTweakerCommand
{
    private final List<String> subCommands;
    
    public MekRecipesCommand() {
        super("mekrecipes");
        this.subCommands = Stream.of(new String[] { "crystallizer", "dissolution", "chemicalInfuser", "injection", "oxidizer", "washer", "combiner", "crusher", "separator", "smelter", "enrichment", "metallurgicInfuser", "compressor", "sawmill", "prc", "purification", "solarneutronactivator", "thermalevaporation" }).collect((Collector<? super String, ?, List<String>>)Collectors.toList());
    }
    
    protected void init() {
        this.setDescription(new ITextComponent[] { SpecialMessagesChat.getClickableCommandText(TextFormatting.DARK_GREEN + "/ct " + this.subCommandName + "<type>", "/ct " + this.subCommandName, true), SpecialMessagesChat.getNormalMessage(TextFormatting.DARK_AQUA + "Outputs a list of all registered Mekanism Machine recipes to the crafttweaker.log for the given machine type.") });
    }
    
    public void executeCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0 || !this.subCommands.contains(args[0])) {
            sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Recipe Type required, pick one of the following: " + Arrays.toString(this.subCommands.toArray())));
            return;
        }
        final String subCommand = args[0];
        CraftTweakerAPI.logCommand(subCommand + ":");
        final String s = subCommand;
        RecipeHandler.Recipe type = null;
        switch (s) {
            case "crystallizer": {
                type = RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER;
                for (final CrystallizerRecipe recipe : RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.crystallizer.addRecipe(%s, %s)", RecipeInfoHelper.getGasName(((MachineRecipe<GasInput, OUTPUT, RECIPE>)recipe).getInput().ingredient), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe).getOutput().output)));
                }
                break;
            }
            case "dissolution": {
                type = RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER;
                for (final DissolutionRecipe recipe2 : RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.dissolution.addRecipe(%s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe2).getInput().ingredient), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, GasOutput, RECIPE>)recipe2).getOutput().output)));
                }
                break;
            }
            case "chemicalInfuser": {
                type = RecipeHandler.Recipe.CHEMICAL_INFUSER;
                for (final ChemicalInfuserRecipe recipe3 : RecipeHandler.Recipe.CHEMICAL_INFUSER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.infuser.addRecipe(%s, %s, %s)", RecipeInfoHelper.getGasName(((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)recipe3).getInput().leftGas), RecipeInfoHelper.getGasName(((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)recipe3).getInput().rightGas), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, GasOutput, RECIPE>)recipe3).getOutput().output)));
                }
                break;
            }
            case "injection": {
                type = RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER;
                for (final InjectionRecipe recipe4 : RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.injection.addRecipe(%s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe4).getInput().itemStack), RecipeInfoHelper.getGasName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe4).getInput().gasType), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe4).getOutput().output)));
                }
                break;
            }
            case "oxidizer": {
                type = RecipeHandler.Recipe.CHEMICAL_OXIDIZER;
                for (final OxidationRecipe recipe5 : RecipeHandler.Recipe.CHEMICAL_OXIDIZER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.oxidizer.addRecipe(%s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe5).getInput().ingredient), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, GasOutput, RECIPE>)recipe5).getOutput().output)));
                }
                break;
            }
            case "washer": {
                type = RecipeHandler.Recipe.CHEMICAL_WASHER;
                for (final WasherRecipe recipe6 : RecipeHandler.Recipe.CHEMICAL_WASHER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.chemical.washer.addRecipe(%s, %s)", RecipeInfoHelper.getGasName(((MachineRecipe<GasInput, OUTPUT, RECIPE>)recipe6).getInput().ingredient), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, GasOutput, RECIPE>)recipe6).getOutput().output)));
                }
                break;
            }
            case "combiner": {
                type = RecipeHandler.Recipe.COMBINER;
                for (final CombinerRecipe recipe7 : RecipeHandler.Recipe.COMBINER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.combiner.addRecipe(%s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<DoubleMachineInput, OUTPUT, RECIPE>)recipe7).getInput().itemStack), RecipeInfoHelper.getItemName(((MachineRecipe<DoubleMachineInput, OUTPUT, RECIPE>)recipe7).getInput().extraStack), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe7).getOutput().output)));
                }
                break;
            }
            case "crusher": {
                type = RecipeHandler.Recipe.CRUSHER;
                for (final CrusherRecipe recipe8 : RecipeHandler.Recipe.CRUSHER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.crusher.addRecipe(%s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe8).getInput().ingredient), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe8).getOutput().output)));
                }
                break;
            }
            case "separator": {
                type = RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR;
                for (final SeparatorRecipe recipe9 : RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.separator.addRecipe(%s, %s, %s, %s)", RecipeInfoHelper.getFluidName(((MachineRecipe<FluidInput, OUTPUT, RECIPE>)recipe9).getInput().ingredient), recipe9.energyUsage, RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, ChemicalPairOutput, RECIPE>)recipe9).getOutput().leftGas), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, ChemicalPairOutput, RECIPE>)recipe9).getOutput().rightGas)));
                }
                break;
            }
            case "smelter": {
                type = RecipeHandler.Recipe.ENERGIZED_SMELTER;
                for (final SmeltingRecipe recipe10 : RecipeHandler.Recipe.ENERGIZED_SMELTER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.smelter.addRecipe(%s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe10).getInput().ingredient), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe10).getOutput().output)));
                }
                break;
            }
            case "enrichment": {
                type = RecipeHandler.Recipe.ENRICHMENT_CHAMBER;
                for (final EnrichmentRecipe recipe11 : RecipeHandler.Recipe.ENRICHMENT_CHAMBER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.enrichment.addRecipe(%s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe11).getInput().ingredient), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe11).getOutput().output)));
                }
                break;
            }
            case "metallurgicInfuser": {
                type = RecipeHandler.Recipe.METALLURGIC_INFUSER;
                for (final MetallurgicInfuserRecipe recipe12 : RecipeHandler.Recipe.METALLURGIC_INFUSER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.infuser.addRecipe(%s, %s, %s, %s)", ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)recipe12).getInput().infuse.getType(), ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)recipe12).getInput().infuse.getAmount(), RecipeInfoHelper.getItemName(((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)recipe12).getInput().inputStack), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe12).getOutput().output)));
                }
                break;
            }
            case "compressor": {
                type = RecipeHandler.Recipe.OSMIUM_COMPRESSOR;
                for (final OsmiumCompressorRecipe recipe13 : RecipeHandler.Recipe.OSMIUM_COMPRESSOR.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.compressor.addRecipe(%s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe13).getInput().itemStack), RecipeInfoHelper.getGasName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe13).getInput().gasType), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe13).getOutput().output)));
                }
                break;
            }
            case "sawmill": {
                type = RecipeHandler.Recipe.PRECISION_SAWMILL;
                for (final SawmillRecipe recipe14 : RecipeHandler.Recipe.PRECISION_SAWMILL.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.sawmill.addRecipe(%s, %s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe14).getInput().ingredient), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ChanceOutput, RECIPE>)recipe14).getOutput().primaryOutput), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ChanceOutput, RECIPE>)recipe14).getOutput().secondaryOutput), ((MachineRecipe<INPUT, ChanceOutput, RECIPE>)recipe14).getOutput().secondaryChance));
                }
                break;
            }
            case "prc": {
                type = RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER;
                for (final PressurizedRecipe recipe15 : RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.reaction.addRecipe(%s, %s, %s, %s, %s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)recipe15).getInput().getSolid()), RecipeInfoHelper.getFluidName(((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)recipe15).getInput().getFluid()), RecipeInfoHelper.getGasName(((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)recipe15).getInput().getGas()), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, PressurizedOutput, RECIPE>)recipe15).getOutput().getItemOutput()), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, PressurizedOutput, RECIPE>)recipe15).getOutput().getGasOutput()), recipe15.extraEnergy, recipe15.ticks));
                }
                break;
            }
            case "purification": {
                type = RecipeHandler.Recipe.PURIFICATION_CHAMBER;
                for (final PurificationRecipe recipe16 : RecipeHandler.Recipe.PURIFICATION_CHAMBER.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.purification.addRecipe(%s, %s, %s)", RecipeInfoHelper.getItemName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe16).getInput().itemStack), RecipeInfoHelper.getGasName(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)recipe16).getInput().gasType), RecipeInfoHelper.getItemName(((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)recipe16).getOutput().output)));
                }
                break;
            }
            case "solarneutronactivator": {
                type = RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR;
                for (final SolarNeutronRecipe recipe17 : RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.solarneutronactivator.addRecipe(%s, %s)", RecipeInfoHelper.getGasName(((MachineRecipe<GasInput, OUTPUT, RECIPE>)recipe17).getInput().ingredient), RecipeInfoHelper.getGasName(((MachineRecipe<INPUT, GasOutput, RECIPE>)recipe17).getOutput().output)));
                }
                break;
            }
            case "thermalevaporation": {
                type = RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT;
                for (final ThermalEvaporationRecipe recipe18 : RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT.get().values()) {
                    CraftTweakerAPI.logCommand(String.format("mods.mekanism.thermalevaporation.addRecipe(%s, %s)", RecipeInfoHelper.getFluidName(((MachineRecipe<FluidInput, OUTPUT, RECIPE>)recipe18).getInput().ingredient), RecipeInfoHelper.getFluidName(((MachineRecipe<INPUT, FluidOutput, RECIPE>)recipe18).getOutput().output)));
                }
                break;
            }
            default: {
                sender.func_145747_a(SpecialMessagesChat.getNormalMessage("Recipe Type required, pick one of the following: " + Arrays.toString(this.subCommands.toArray())));
                return;
            }
        }
        sender.func_145747_a(SpecialMessagesChat.getLinkToCraftTweakerLog("List of " + type.get().size() + " " + subCommand + " recipes generated;", sender));
    }
    
    public List<String> getSubSubCommand(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length > 1) {
            return Collections.emptyList();
        }
        final String start = args[0].toLowerCase();
        return this.subCommands.stream().filter(command -> command.toLowerCase().startsWith(start)).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
