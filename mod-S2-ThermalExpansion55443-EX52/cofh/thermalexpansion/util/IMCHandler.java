// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.thermalexpansion.util.managers.device.CoolantManager;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import cofh.thermalexpansion.util.managers.dynamo.EnervationManager;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.util.managers.dynamo.CompressionManager;
import cofh.thermalexpansion.util.managers.dynamo.MagmaticManager;
import cofh.thermalexpansion.util.managers.dynamo.SteamManager;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.machine.ChargerManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.CompactorManager;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import java.util.Locale;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.List;

public class IMCHandler
{
    public static final IMCHandler INSTANCE;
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
    
    public void handleIMC(final List<FMLInterModComms.IMCMessage> messages) {
        for (final FMLInterModComms.IMCMessage message : messages) {
            try {
                if (!message.isNBTMessage()) {
                    continue;
                }
                final NBTTagCompound nbt = message.getNBTValue();
                final String lowerCase;
                final String operation = lowerCase = message.key.toLowerCase(Locale.US);
                switch (lowerCase) {
                    case "addfurnacerecipe": {
                        FurnaceManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"));
                        continue;
                    }
                    case "addpulverizerrecipe": {
                        PulverizerManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), getItemStack(nbt, "output2"), nbt.func_74762_e("chance"));
                        continue;
                    }
                    case "addsawmillrecipe": {
                        SawmillManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), getItemStack(nbt, "output2"), nbt.func_74762_e("chance"));
                        continue;
                    }
                    case "addsmelterrecipe": {
                        SmelterManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "input2"), getItemStack(nbt, "output"), getItemStack(nbt, "output2"), nbt.func_74762_e("chance"));
                        continue;
                    }
                    case "addinsolatorrecipe": {
                        InsolatorManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "input2"), getItemStack(nbt, "output"), getItemStack(nbt, "output2"), nbt.func_74762_e("chance"));
                        continue;
                    }
                    case "addcompactorrecipe": {
                        CompactorManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), CompactorManager.Mode.ALL);
                        continue;
                    }
                    case "addcompactorplaterecipe": {
                        CompactorManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), CompactorManager.Mode.PLATE);
                        continue;
                    }
                    case "addcompactorcoinrecipe": {
                        CompactorManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), CompactorManager.Mode.COIN);
                        continue;
                    }
                    case "addcompactorgearrecipe": {
                        CompactorManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), CompactorManager.Mode.GEAR);
                        continue;
                    }
                    case "addcruciblerecipe": {
                        CrucibleManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("output")));
                        continue;
                    }
                    case "addrefineryrecipe": {
                        RefineryManager.addRecipe(nbt.func_74762_e("energy"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input")), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("output")), getItemStack(nbt, "output2"));
                        continue;
                    }
                    case "addtransposerfillrecipe": {
                        TransposerManager.addFillRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid")), nbt.func_74767_n("reversible"));
                        continue;
                    }
                    case "addtransposerextractrecipe": {
                        TransposerManager.addExtractRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid")), nbt.func_74762_e("chance"), nbt.func_74767_n("reversible"));
                        continue;
                    }
                    case "addchargerrecipe": {
                        ChargerManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "output"));
                        continue;
                    }
                    case "addcentrifugerecipe": {
                        final ArrayList<ItemStack> output = new ArrayList<ItemStack>();
                        final ArrayList<Integer> chance = new ArrayList<Integer>();
                        FluidStack fluid = null;
                        if (nbt.func_74764_b("output")) {
                            final NBTTagList list = nbt.func_150295_c("output", 10);
                            for (int i = 0; i < list.func_74745_c(); ++i) {
                                final NBTTagCompound tag = list.func_150305_b(i);
                                output.add(new ItemStack(tag));
                                if (tag.func_74764_b("chance")) {
                                    chance.add(tag.func_74762_e("chance"));
                                }
                                else {
                                    chance.add(100);
                                }
                            }
                        }
                        if (nbt.func_74764_b("fluid")) {
                            fluid = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid"));
                        }
                        CentrifugeManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), output, chance, fluid);
                        continue;
                    }
                    case "addbrewerrecipe": {
                        BrewerManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input2")), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("output")));
                        continue;
                    }
                    case "addenchanterrecipe": {
                        EnchanterManager.addRecipe(nbt.func_74762_e("energy"), getItemStack(nbt, "input"), getItemStack(nbt, "input2"), getItemStack(nbt, "output"), nbt.func_74762_e("experience"), EnchanterManager.Type.STANDARD);
                        continue;
                    }
                    case "removefurnacerecipe": {
                        FurnaceManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removepulverizerrecipe": {
                        PulverizerManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removesawmillrecipe": {
                        SawmillManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removesmelterrecipe": {
                        SmelterManager.removeRecipe(getItemStack(nbt, "input"), getItemStack(nbt, "input2"));
                        continue;
                    }
                    case "removeinsolatorrecipe": {
                        InsolatorManager.removeRecipe(getItemStack(nbt, "input"), getItemStack(nbt, "input2"));
                        continue;
                    }
                    case "removecompactorrecipe": {
                        CompactorManager.removeRecipe(getItemStack(nbt, "input"), CompactorManager.Mode.ALL);
                        continue;
                    }
                    case "removecompactorplaterecipe": {
                        CompactorManager.removeRecipe(getItemStack(nbt, "input"), CompactorManager.Mode.PLATE);
                        continue;
                    }
                    case "removecompactorcoinrecipe": {
                        CompactorManager.removeRecipe(getItemStack(nbt, "input"), CompactorManager.Mode.COIN);
                        continue;
                    }
                    case "removecompactorgearrecipe": {
                        CompactorManager.removeRecipe(getItemStack(nbt, "input"), CompactorManager.Mode.GEAR);
                        continue;
                    }
                    case "removecruciblerecipe": {
                        CrucibleManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removerefineryrecipe": {
                        RefineryManager.removeRecipe(FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input")));
                        continue;
                    }
                    case "removetransposerfillrecipe": {
                        TransposerManager.removeFillRecipe(getItemStack(nbt, "input"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid")));
                        continue;
                    }
                    case "removetransposerextractrecipe": {
                        TransposerManager.removeExtractRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removechargerrecipe": {
                        ChargerManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removecentrifugerecipe": {
                        CentrifugeManager.removeRecipe(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removebrewerrecipe": {
                        BrewerManager.removeRecipe(getItemStack(nbt, "input"), FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid")));
                        continue;
                    }
                    case "removeenchanterrecipe": {
                        EnchanterManager.removeRecipe(getItemStack(nbt, "input"), getItemStack(nbt, "input2"));
                        continue;
                    }
                    case "addsteamfuel": {
                        SteamManager.addFuel(getItemStack(nbt, "input"), nbt.func_74762_e("energy"));
                        continue;
                    }
                    case "addmagmaticfuel": {
                        MagmaticManager.addFuel(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH), nbt.func_74762_e("energy"));
                        continue;
                    }
                    case "addcompressionfuel": {
                        CompressionManager.addFuel(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH), nbt.func_74762_e("energy"));
                        continue;
                    }
                    case "addreactantfuel": {
                        ReactantManager.addReaction(getItemStack(nbt, "input"), FluidRegistry.getFluid(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH)), nbt.func_74762_e("energy"));
                    }
                    case "addenervationfuel": {
                        EnervationManager.addFuel(getItemStack(nbt, "input"), nbt.func_74762_e("energy"));
                        continue;
                    }
                    case "addnumismaticfuel": {
                        NumismaticManager.addFuel(getItemStack(nbt, "input"), nbt.func_74762_e("energy"));
                        continue;
                    }
                    case "removesteamfuel": {
                        SteamManager.removeFuel(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removemagmaticfuel": {
                        MagmaticManager.removeFuel(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH));
                        continue;
                    }
                    case "removecompressionfuel": {
                        CompressionManager.removeFuel(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH));
                        continue;
                    }
                    case "removereactantfuel": {
                        ReactantManager.removeReaction(getItemStack(nbt, "input"), FluidRegistry.getFluid(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH)));
                        continue;
                    }
                    case "removeenervationfuel": {
                        EnervationManager.removeFuel(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "removenumismaticfuel": {
                        NumismaticManager.removeFuel(getItemStack(nbt, "input"));
                        continue;
                    }
                    case "addcoolant": {
                        CoolantManager.addCoolant(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH), nbt.func_74762_e("energy"), nbt.func_74762_e("factor"));
                        continue;
                    }
                    case "removecoolant": {
                        CoolantManager.removeCoolant(nbt.func_74779_i("fluid").toLowerCase(Locale.ENGLISH));
                        continue;
                    }
                    default: {
                        ThermalExpansion.LOG.warn("Thermal Expansion received an invalid IMC from " + message.getSender() + "! Key was " + message.key);
                        continue;
                    }
                }
            }
            catch (final Exception e) {
                ThermalExpansion.LOG.warn("Thermal Expansion received a broken IMC from " + message.getSender() + "!", (Throwable)e);
            }
        }
    }
    
    public static ItemStack getItemStack(final NBTTagCompound nbt, final String key) {
        return nbt.func_74764_b(key) ? new ItemStack(nbt.func_74775_l(key)) : ItemStack.field_190927_a;
    }
    
    static {
        INSTANCE = new IMCHandler();
    }
}
