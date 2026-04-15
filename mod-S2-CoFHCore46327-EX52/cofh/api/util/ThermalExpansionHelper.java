// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.util;

import net.minecraft.nbt.NBTTagList;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ThermalExpansionHelper
{
    static final String MOD_ID = "thermalexpansion";
    static final String ENERGY = "energy";
    static final String EXPERIENCE = "experience";
    static final String FLUID = "fluid";
    static final String REVERSIBLE = "reversible";
    static final String CHANCE = "chance";
    static final String FACTOR = "factor";
    static final String INPUT = "input";
    static final String OUTPUT = "output";
    static final String INPUT_2 = "input2";
    static final String OUTPUT_2 = "output2";
    public static final String ADD_FURNACE_RECIPE = "addfurnacerecipe";
    public static final String ADD_PULVERIZER_RECIPE = "addpulverizerrecipe";
    public static final String ADD_SAWMILL_RECIPE = "addsawmillrecipe";
    public static final String ADD_SMELTER_RECIPE = "addsmelterrecipe";
    public static final String ADD_INSOLATOR_RECIPE = "addinsolatorrecipe";
    public static final String ADD_COMPACTOR_RECIPE = "addcompactorrecipe";
    public static final String ADD_COMPACTOR_PLATE_RECIPE = "addcompactorplaterecipe";
    public static final String ADD_COMPACTOR_COIN_RECIPE = "addcompactorcoinrecipe";
    public static final String ADD_COMPACTOR_GEAR_RECIPE = "addcompactorgearrecipe";
    public static final String ADD_CRUCIBLE_RECIPE = "addcruciblerecipe";
    public static final String ADD_REFINERY_RECIPE = "addrefineryrecipe";
    public static final String ADD_TRANSPOSER_FILL_RECIPE = "addtransposerfillrecipe";
    public static final String ADD_TRANSPOSER_EXTRACT_RECIPE = "addtransposerextractrecipe";
    public static final String ADD_CHARGER_RECIPE = "addchargerrecipe";
    public static final String ADD_CENTRIFUGE_RECIPE = "addcentrifugerecipe";
    public static final String ADD_BREWER_RECIPE = "addbrewerrecipe";
    public static final String ADD_ENCHANTER_RECIPE = "addenchanterrecipe";
    public static final String REMOVE_FURNACE_RECIPE = "removefurnacerecipe";
    public static final String REMOVE_PULVERIZER_RECIPE = "removepulverizerrecipe";
    public static final String REMOVE_SAWMILL_RECIPE = "removesawmillrecipe";
    public static final String REMOVE_SMELTER_RECIPE = "removesmelterrecipe";
    public static final String REMOVE_INSOLATOR_RECIPE = "removeinsolatorrecipe";
    public static final String REMOVE_COMPACTOR_RECIPE = "removecompactorrecipe";
    public static final String REMOVE_COMPACTOR_PLATE_RECIPE = "removecompactorplaterecipe";
    public static final String REMOVE_COMPACTOR_COIN_RECIPE = "removecompactorcoinrecipe";
    public static final String REMOVE_COMPACTOR_GEAR_RECIPE = "removecompactorgearrecipe";
    public static final String REMOVE_CRUCIBLE_RECIPE = "removecruciblerecipe";
    public static final String REMOVE_REFINERY_RECIPE = "removerefineryrecipe";
    public static final String REMOVE_TRANSPOSER_FILL_RECIPE = "removetransposerfillrecipe";
    public static final String REMOVE_TRANSPOSER_EXTRACT_RECIPE = "removetransposerextractrecipe";
    public static final String REMOVE_CHARGER_RECIPE = "removechargerrecipe";
    public static final String REMOVE_CENTRIFUGE_RECIPE = "removecentrifugerecipe";
    public static final String REMOVE_BREWER_RECIPE = "removebrewerrecipe";
    public static final String REMOVE_ENCHANTER_RECIPE = "removeenchanterrecipe";
    public static final String ADD_STEAM_FUEL = "addsteamfuel";
    public static final String ADD_MAGMATIC_FUEL = "addmagmaticfuel";
    public static final String ADD_COMPRESSION_FUEL = "addcompressionfuel";
    public static final String ADD_REACTANT_FUEL = "addreactantfuel";
    public static final String ADD_ENERVATION_FUEL = "addenervationfuel";
    public static final String ADD_NUMISMATIC_FUEL = "addnumismaticfuel";
    public static final String REMOVE_STEAM_FUEL = "removesteamfuel";
    public static final String REMOVE_MAGMATIC_FUEL = "removemagmaticfuel";
    public static final String REMOVE_COMPRESSION_FUEL = "removecompressionfuel";
    public static final String REMOVE_REACTANT_FUEL = "removereactantfuel";
    public static final String REMOVE_ENERVATION_FUEL = "removeenervationfuel";
    public static final String REMOVE_NUMISMATIC_FUEL = "removenumismaticfuel";
    public static final String ADD_COOLANT = "addcoolant";
    public static final String REMOVE_COOLANT = "removecoolant";
    
    private ThermalExpansionHelper() {
    }
    
    public static void addFurnaceRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addfurnacerecipe", toSend);
    }
    
    public static void removeFurnaceRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removefurnacerecipe", toSend);
    }
    
    public static void addPulverizerRecipe(final int energy, final ItemStack input, final ItemStack output) {
        addPulverizerRecipe(energy, input, output, ItemStack.field_190927_a, 0);
    }
    
    public static void addPulverizerRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack output2) {
        addPulverizerRecipe(energy, input, output, output2, 100);
    }
    
    public static void addPulverizerRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack output2, final int chance) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        if (!output2.func_190926_b()) {
            toSend.func_74782_a("output2", (NBTBase)new NBTTagCompound());
            output2.func_77955_b(toSend.func_74775_l("output2"));
            toSend.func_74768_a("chance", chance);
        }
        FMLInterModComms.sendMessage("thermalexpansion", "addpulverizerrecipe", toSend);
    }
    
    public static void removePulverizerRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removepulverizerrecipe", toSend);
    }
    
    public static void addSawmillRecipe(final int energy, final ItemStack input, final ItemStack output) {
        addSawmillRecipe(energy, input, output, ItemStack.field_190927_a, 0);
    }
    
    public static void addSawmillRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack output2) {
        addSawmillRecipe(energy, input, output, output2, 100);
    }
    
    public static void addSawmillRecipe(final int energy, final ItemStack input, final ItemStack output, final ItemStack output2, final int chance) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        if (!output2.func_190926_b()) {
            toSend.func_74782_a("output2", (NBTBase)new NBTTagCompound());
            output2.func_77955_b(toSend.func_74775_l("output2"));
            toSend.func_74768_a("chance", chance);
        }
        FMLInterModComms.sendMessage("thermalexpansion", "addsawmillrecipe", toSend);
    }
    
    public static void removeSawmillRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removesawmillrecipe", toSend);
    }
    
    public static void addSmelterRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output) {
        addSmelterRecipe(energy, input, input2, output, ItemStack.field_190927_a, 0);
    }
    
    public static void addSmelterRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output, final ItemStack output2) {
        addSmelterRecipe(energy, input, input2, output, output2, 100);
    }
    
    public static void addSmelterRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output, final ItemStack output2, final int chance) {
        if (input.func_190926_b() || input2.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        output.func_77955_b(toSend.func_74775_l("output"));
        if (!output2.func_190926_b()) {
            toSend.func_74782_a("output2", (NBTBase)new NBTTagCompound());
            output2.func_77955_b(toSend.func_74775_l("output2"));
            toSend.func_74768_a("chance", chance);
        }
        FMLInterModComms.sendMessage("thermalexpansion", "addsmelterrecipe", toSend);
    }
    
    public static void removeSmelterRecipe(final ItemStack input, final ItemStack input2) {
        if (input.func_190926_b() || input2.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        FMLInterModComms.sendMessage("thermalexpansion", "removesmelterrecipe", toSend);
    }
    
    public static void addInsolatorRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output) {
        addInsolatorRecipe(energy, input, input2, output, ItemStack.field_190927_a, 0);
    }
    
    public static void addInsolatorRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output, final ItemStack output2) {
        addInsolatorRecipe(energy, input, input2, output, output2, 100);
    }
    
    public static void addInsolatorRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output, final ItemStack output2, final int chance) {
        if (input.func_190926_b() || input2.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        output.func_77955_b(toSend.func_74775_l("output"));
        if (!output2.func_190926_b()) {
            toSend.func_74782_a("output2", (NBTBase)new NBTTagCompound());
            output2.func_77955_b(toSend.func_74775_l("output2"));
            toSend.func_74768_a("chance", chance);
        }
        FMLInterModComms.sendMessage("thermalexpansion", "addinsolatorrecipe", toSend);
    }
    
    public static void removeInsolatorRecipe(final ItemStack input, final ItemStack input2) {
        if (input.func_190926_b() || input2.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        FMLInterModComms.sendMessage("thermalexpansion", "removeinsolatorrecipe", toSend);
    }
    
    public static void addCompactorRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addcompactorrecipe", toSend);
    }
    
    public static void addCompactorPlateRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addcompactorplaterecipe", toSend);
    }
    
    public static void addCompactorCoinRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addcompactorcoinrecipe", toSend);
    }
    
    public static void addCompactorGearRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addcompactorgearrecipe", toSend);
    }
    
    public static void removeCompactorRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecompactorrecipe", toSend);
    }
    
    public static void removeCompactorPlateRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecompactorplaterecipe", toSend);
    }
    
    public static void removeCompactorCoinRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecompactorcoinrecipe", toSend);
    }
    
    public static void removeCompactorGearRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecompactorgearrecipe", toSend);
    }
    
    @Deprecated
    public static void addCompactorPressRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (ItemHelper.isPlate(input)) {
            addCompactorPlateRecipe(energy, input, output);
        }
        else {
            addCompactorRecipe(energy, input, output);
        }
    }
    
    @Deprecated
    public static void addCompactorStorageRecipe(final int energy, final ItemStack input, final ItemStack output) {
    }
    
    @Deprecated
    public static void addCompactorMintRecipe(final int energy, final ItemStack input, final ItemStack output) {
        addCompactorCoinRecipe(energy, input, output);
    }
    
    @Deprecated
    public static void removeCompactorPressRecipe(final ItemStack input) {
    }
    
    @Deprecated
    public static void removeCompactorStorageRecipe(final ItemStack input) {
    }
    
    @Deprecated
    public static void removeCompactorMintRecipe(final ItemStack input) {
        removeCompactorCoinRecipe(input);
    }
    
    public static void addCrucibleRecipe(final int energy, final ItemStack input, final FluidStack output) {
        if (input.func_190926_b() || output == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.writeToNBT(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addcruciblerecipe", toSend);
    }
    
    public static void removeCrucibleRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecruciblerecipe", toSend);
    }
    
    public static void addRefineryRecipe(final int energy, final FluidStack input, final FluidStack output, final ItemStack outputItem) {
        if (input == null || output == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        if (!outputItem.func_190926_b()) {
            toSend.func_74782_a("output2", (NBTBase)new NBTTagCompound());
            outputItem.func_77955_b(toSend.func_74775_l("output2"));
        }
        input.writeToNBT(toSend.func_74775_l("input"));
        output.writeToNBT(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addrefineryrecipe", toSend);
    }
    
    public static void removeRefineryRecipe(final FluidStack input) {
        if (input == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.writeToNBT(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removerefineryrecipe", toSend);
    }
    
    public static void addTransposerFill(final int energy, final ItemStack input, final ItemStack output, final FluidStack fluid, final boolean reversible) {
        if (input.func_190926_b() || output.func_190926_b() || fluid == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("fluid", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        toSend.func_74757_a("reversible", reversible);
        fluid.writeToNBT(toSend.func_74775_l("fluid"));
        FMLInterModComms.sendMessage("thermalexpansion", "addtransposerfillrecipe", toSend);
    }
    
    public static void addTransposerExtract(final int energy, final ItemStack input, final ItemStack output, final FluidStack fluid, final int chance, final boolean reversible) {
        if (input.func_190926_b() || output.func_190926_b() || fluid == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("fluid", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        toSend.func_74757_a("reversible", reversible);
        toSend.func_74768_a("chance", chance);
        fluid.writeToNBT(toSend.func_74775_l("fluid"));
        FMLInterModComms.sendMessage("thermalexpansion", "addtransposerextractrecipe", toSend);
    }
    
    public static void removeTransposerFill(final ItemStack input, final FluidStack fluid) {
        if (input.func_190926_b() || fluid == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("fluid", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        fluid.writeToNBT(toSend.func_74775_l("fluid"));
        FMLInterModComms.sendMessage("thermalexpansion", "removetransposerfillrecipe", toSend);
    }
    
    public static void removeTransposerExtract(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removetransposerextractrecipe", toSend);
    }
    
    public static void addChargerRecipe(final int energy, final ItemStack input, final ItemStack output) {
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addchargerrecipe", toSend);
    }
    
    public static void removeChargerRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removechargerrecipe", toSend);
    }
    
    public static void addCentrifugeRecipe(final int energy, final ItemStack input, final List<ItemStack> output) {
        addCentrifugeRecipe(energy, input, output, new ArrayList<Integer>(), null);
    }
    
    public static void addCentrifugeRecipe(final int energy, final ItemStack input, final List<ItemStack> output, final List<Integer> chance) {
        addCentrifugeRecipe(energy, input, output, chance, null);
    }
    
    public static void addCentrifugeRecipe(final int energy, final ItemStack input, final FluidStack fluid) {
        addCentrifugeRecipe(energy, input, new ArrayList<ItemStack>(), new ArrayList<Integer>(), fluid);
    }
    
    public static void addCentrifugeRecipe(final int energy, final ItemStack input, final List<ItemStack> output, final List<Integer> chance, final FluidStack fluid) {
        if (input.func_190926_b() || output.size() > 4 || chance.size() > 4 || (!chance.isEmpty() && chance.size() != output.size()) || (output.isEmpty() && fluid == null)) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        if (!output.isEmpty()) {
            final NBTTagList list = new NBTTagList();
            for (int i = 0; i < output.size(); ++i) {
                final NBTTagCompound tag = new NBTTagCompound();
                output.get(i).func_77955_b(tag);
                if (!chance.isEmpty()) {
                    tag.func_74768_a("chance", (int)chance.get(i));
                }
                list.func_74742_a((NBTBase)tag);
            }
            toSend.func_74782_a("output", (NBTBase)list);
        }
        if (fluid != null) {
            toSend.func_74782_a("fluid", (NBTBase)new NBTTagCompound());
            fluid.writeToNBT(toSend.func_74775_l("fluid"));
        }
        FMLInterModComms.sendMessage("thermalexpansion", "addcentrifugerecipe", toSend);
    }
    
    public static void removeCentrifugeRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removecentrifugerecipe", toSend);
    }
    
    public static void addBrewerRecipe(final int energy, final ItemStack input, final FluidStack inputFluid, final FluidStack outputFluid) {
        if (input.func_190926_b() || inputFluid == null || outputFluid == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        inputFluid.writeToNBT(toSend.func_74775_l("input2"));
        outputFluid.writeToNBT(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addbrewerrecipe", toSend);
    }
    
    public static void removeBrewerRecipe(final ItemStack input, final FluidStack fluid) {
        if (input.func_190926_b() || fluid == null) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("fluid", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        fluid.writeToNBT(toSend.func_74775_l("fluid"));
        FMLInterModComms.sendMessage("thermalexpansion", "removebrewerrecipe", toSend);
    }
    
    public static void addEnchanterRecipe(final int energy, final ItemStack input, final ItemStack input2, final ItemStack output, final int fluidExp) {
        if (input.func_190926_b() || input2.func_190926_b() || output.func_190926_b() || fluidExp < 0) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74768_a("energy", energy);
        toSend.func_74768_a("experience", fluidExp);
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("output", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        output.func_77955_b(toSend.func_74775_l("output"));
        FMLInterModComms.sendMessage("thermalexpansion", "addenchanterrecipe", toSend);
    }
    
    public static void removeEnchanterRecipe(final ItemStack input, final ItemStack input2) {
        if (input.func_190926_b() || input2.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74782_a("input2", (NBTBase)new NBTTagCompound());
        input.func_77955_b(toSend.func_74775_l("input"));
        input2.func_77955_b(toSend.func_74775_l("input2"));
        FMLInterModComms.sendMessage("thermalexpansion", "removeenchanterrecipe", toSend);
    }
    
    public static void addSteamFuel(final ItemStack fuel, final int energy) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74768_a("energy", energy);
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "addsteamfuel", toSend);
    }
    
    public static void removeSteamFuel(final ItemStack fuel) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removesteamfuel", toSend);
    }
    
    public static void addMagmaticFuel(final String fluidName, final int energy) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        toSend.func_74768_a("energy", energy);
        FMLInterModComms.sendMessage("thermalexpansion", "addmagmaticfuel", toSend);
    }
    
    public static void removeMagmaticFuel(final String fluidName) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        FMLInterModComms.sendMessage("thermalexpansion", "removemagmaticfuel", toSend);
    }
    
    public static void addCompressionFuel(final String fluidName, final int energy) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        toSend.func_74768_a("energy", energy);
        FMLInterModComms.sendMessage("thermalexpansion", "addcompressionfuel", toSend);
    }
    
    public static void removeCompressionFuel(final String fluidName) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        FMLInterModComms.sendMessage("thermalexpansion", "removecompressionfuel", toSend);
    }
    
    public static void addReactantFuel(final ItemStack reactant, final String fluidName, final int energy) {
        if (reactant.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74778_a("fluid", fluidName);
        toSend.func_74768_a("energy", energy);
        reactant.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "addreactantfuel", toSend);
    }
    
    public static void removeReactantFuel(final ItemStack reactant, final String fluidName) {
        if (reactant.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74778_a("fluid", fluidName);
        reactant.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removereactantfuel", toSend);
    }
    
    public static void addEnervationFuel(final ItemStack fuel, final int energy) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74768_a("energy", energy);
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "addenervationfuel", toSend);
    }
    
    public static void removeEnervationFuel(final ItemStack fuel) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removeenervationfuel", toSend);
    }
    
    public static void addNumismaticFuel(final ItemStack fuel, final int energy) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        toSend.func_74768_a("energy", energy);
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "addnumismaticfuel", toSend);
    }
    
    public static void removeNumismaticFuel(final ItemStack fuel) {
        if (fuel.func_190926_b()) {
            return;
        }
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74782_a("input", (NBTBase)new NBTTagCompound());
        fuel.func_77955_b(toSend.func_74775_l("input"));
        FMLInterModComms.sendMessage("thermalexpansion", "removenumismaticfuel", toSend);
    }
    
    public static void addCoolant(final String fluidName, final int energy, final int factor) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        toSend.func_74768_a("energy", energy);
        toSend.func_74768_a("factor", factor);
        FMLInterModComms.sendMessage("thermalexpansion", "addcoolant", toSend);
    }
    
    public static void removeCoolant(final String fluidName) {
        final NBTTagCompound toSend = new NBTTagCompound();
        toSend.func_74778_a("fluid", fluidName);
        FMLInterModComms.sendMessage("thermalexpansion", "removecoolant", toSend);
    }
}
