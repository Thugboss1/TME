// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import org.apache.commons.lang3.ArrayUtils;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import flaxbeard.immersivepetroleum.api.energy.FuelHandler;
import net.minecraftforge.fluids.Fluid;
import flaxbeard.immersivepetroleum.api.crafting.DistillationRecipe;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.Locale;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import net.minecraft.item.Item;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Tuple;
import java.util.List;
import net.minecraftforge.common.config.Configuration;

public class Config
{
    static Configuration config;
    
    public static void addDistillationRecipes(final String[] recipes, final String[] byproducts) {
        if (recipes.length != byproducts.length) {
            throw new RuntimeException("Mismatch in number of distillation tower config recipes and byproducts");
        }
        for (int i = 0; i < recipes.length; ++i) {
            final String byproductString = byproducts[i];
            final String recipeString = recipes[i];
            if (!recipeString.isEmpty()) {
                addDistillationRecipe(i + 1, recipeString, byproductString);
            }
        }
    }
    
    private static int attemptParseInteger(final String text, final boolean canBeZero, final boolean canBeNegative, final String termName) {
        try {
            final int value = Integer.parseInt(text);
            if (!canBeNegative && value < 0) {
                throw new RuntimeException("Negative value for " + termName);
            }
            if (!canBeZero && value == 0) {
                throw new RuntimeException("Zero value for " + termName);
            }
            return value;
        }
        catch (final NumberFormatException e) {
            throw new RuntimeException("Invalid value for " + termName);
        }
    }
    
    private static float attemptParseFloat(final String text, final boolean canBeZero, final boolean canBeNegative, final String termName) {
        try {
            final float value = Float.parseFloat(text);
            if (!canBeNegative && value < 0.0f) {
                throw new RuntimeException("Negative value for " + termName);
            }
            if (!canBeZero && value == 0.0f) {
                throw new RuntimeException("Zero value for " + termName);
            }
            return value;
        }
        catch (final NumberFormatException e) {
            throw new RuntimeException("Invalid value for " + termName);
        }
    }
    
    private static void parseDistillationOutput(final int recipeNum, final int termIndex, final String text, final List<String> outputs, final List<Integer> outputAmounts) {
        if (termIndex % 2 == 1) {
            outputs.add(text);
        }
        else {
            final int num = attemptParseInteger(text, false, false, "distillation tower output for recipe " + recipeNum);
            outputAmounts.add(num);
        }
    }
    
    private static Tuple<ItemStack, Float> parseDistillationByproduct(final int recipeNum, final String byproductString) {
        String itemName = null;
        int amount = 0;
        int meta = 0;
        float chance = 0.0f;
        String current = "";
        String remain = byproductString;
        int endPos;
        for (int termIndex = 0; remain.contains(","); remain = remain.substring(endPos + 1), ++termIndex) {
            endPos = remain.indexOf(",");
            current = remain.substring(0, endPos).trim();
            if (termIndex == 0) {
                itemName = current;
            }
            else if (termIndex == 1) {
                amount = attemptParseInteger(current, false, false, "distillation byproduct stacksize " + recipeNum);
            }
            else if (termIndex == 2) {
                meta = attemptParseInteger(current, true, false, "distillation byproduct meta " + recipeNum);
            }
        }
        current = remain.trim();
        chance = attemptParseFloat(current, true, false, "distillation byproduct chance " + recipeNum);
        Item item;
        try {
            item = CommandBase.func_147179_f((ICommandSender)null, itemName);
        }
        catch (final NumberInvalidException e) {
            throw new RuntimeException("Item " + itemName + " does not exist for distillation byproduct " + recipeNum);
        }
        final ItemStack stack = new ItemStack(item, amount, meta);
        return (Tuple<ItemStack, Float>)new Tuple((Object)stack, (Object)chance);
    }
    
    private static void addDistillationRecipe(final int recipeNum, final String recipeString, final String byproductString) {
        String input = null;
        int inputAmount = 0;
        int powerCost = 0;
        final List<String> outputs = new ArrayList<String>();
        final List<Integer> outputAmounts = new ArrayList<Integer>();
        String remainingText;
        int termIndex;
        int arrowIndex;
        int commaIndex;
        boolean arrow;
        int endPos;
        String current;
        for (remainingText = recipeString, termIndex = 0; remainingText.contains(","); remainingText = remainingText.substring(endPos + (arrow ? 2 : 1)), ++termIndex) {
            arrowIndex = remainingText.indexOf("->");
            commaIndex = remainingText.indexOf(",");
            arrow = (arrowIndex > 0 && arrowIndex < commaIndex);
            endPos = (arrow ? arrowIndex : commaIndex);
            current = remainingText.substring(0, endPos).trim();
            if (termIndex == 0) {
                powerCost = attemptParseInteger(current, true, false, "distillation tower power cost for recipe " + recipeNum);
            }
            else if (termIndex == 1) {
                input = current;
            }
            else if (termIndex == 2) {
                inputAmount = attemptParseInteger(current, false, false, "distillation tower input for recipe " + recipeNum);
            }
            else {
                parseDistillationOutput(recipeNum, termIndex, current, outputs, outputAmounts);
            }
        }
        final String current2 = remainingText.trim();
        parseDistillationOutput(recipeNum, termIndex, current2, outputs, outputAmounts);
        if (outputs.size() != outputAmounts.size()) {
            throw new RuntimeException("Mismatched outputs for distillation recipe " + recipeNum);
        }
        final FluidStack[] outputFluids = new FluidStack[outputs.size()];
        for (int n = 0; n < outputs.size(); ++n) {
            outputs.set(n, outputs.get(n).toLowerCase(Locale.ENGLISH));
            if (FluidRegistry.getFluid((String)outputs.get(n)) == null) {
                throw new RuntimeException("Invalid output fluid name #" + (n + 1) + " for distillation recipe " + recipeNum);
            }
            final Fluid f = FluidRegistry.getFluid((String)outputs.get(n));
            outputFluids[n] = new FluidStack(f, (int)outputAmounts.get(n));
        }
        input = input.toLowerCase(Locale.ENGLISH);
        if (FluidRegistry.getFluid(input) == null) {
            throw new RuntimeException("Invalid input fluid name for distillation recipe " + recipeNum);
        }
        final Fluid f2 = FluidRegistry.getFluid(input);
        final FluidStack inputFluid = new FluidStack(f2, inputAmount);
        final String[] byproducts = byproductString.split(";");
        final ItemStack[] itemOutputs = new ItemStack[byproducts.length];
        final float[] chances = new float[byproducts.length];
        for (int i = 0; i < byproducts.length; ++i) {
            final Tuple<ItemStack, Float> result = parseDistillationByproduct(recipeNum, byproducts[i]);
            itemOutputs[i] = (ItemStack)result.func_76341_a();
            chances[i] = (float)result.func_76340_b() / 100.0f;
        }
        System.out.println("Added distillation recipe using " + input);
        for (final ItemStack itemOutput : itemOutputs) {
            System.out.println(itemOutput.func_82833_r());
        }
        DistillationRecipe.addRecipe(outputFluids, itemOutputs, inputFluid, powerCost, 1, chances);
    }
    
    public static void addFuel(final String[] fuels) {
        for (int i = 0; i < fuels.length; ++i) {
            final String str = fuels[i];
            if (!str.isEmpty()) {
                String fluid = null;
                int amount = 0;
                int production = 0;
                String remain = str;
                int endPos;
                for (int index = 0; remain.indexOf(",") != -1; remain = remain.substring(endPos + 1), ++index) {
                    endPos = remain.indexOf(",");
                    final String current = remain.substring(0, endPos).trim();
                    if (index == 0) {
                        fluid = current;
                    }
                    else if (index == 1) {
                        try {
                            amount = Integer.parseInt(current);
                            if (amount <= 0) {
                                throw new RuntimeException("Negative value for fuel mB/tick for generator fuel " + (i + 1));
                            }
                        }
                        catch (final NumberFormatException e) {
                            throw new RuntimeException("Invalid value for fuel mB/tick for generator fuel " + (i + 1));
                        }
                    }
                }
                final String current2 = remain.trim();
                try {
                    production = Integer.parseInt(current2);
                    if (production < 0) {
                        throw new RuntimeException("Negative value for fuel RF/tick for generator fuel " + (i + 1));
                    }
                }
                catch (final NumberFormatException e2) {
                    throw new RuntimeException("Invalid value for fuel RF/tick for generator fuel " + (i + 1));
                }
                fluid = fluid.toLowerCase(Locale.ENGLISH);
                if (FluidRegistry.getFluid(fluid) == null) {
                    throw new RuntimeException("Invalid fluid name for generator fuel " + (i + 1));
                }
                FuelHandler.registerPortableGeneratorFuel(FluidRegistry.getFluid(fluid), production, amount);
            }
        }
    }
    
    public static void addBoatFuel(final String[] fuels) {
        for (int i = 0; i < fuels.length; ++i) {
            final String str = fuels[i];
            if (!str.isEmpty()) {
                String fluid = null;
                int amount = 0;
                String remain = str;
                int endPos;
                for (int index = 0; remain.indexOf(",") != -1; remain = remain.substring(endPos + 1), ++index) {
                    endPos = remain.indexOf(",");
                    final String current = remain.substring(0, endPos).trim();
                    if (index == 0) {
                        fluid = current;
                    }
                }
                final String current2 = remain.trim();
                try {
                    amount = Integer.parseInt(current2);
                    if (amount <= 0) {
                        throw new RuntimeException("Negative value for fuel mB/tick for boat fuel " + (i + 1));
                    }
                }
                catch (final NumberFormatException e) {
                    throw new RuntimeException("Invalid value for fuel mB/tick for boat fuel " + (i + 1));
                }
                fluid = fluid.toLowerCase(Locale.ENGLISH);
                if (FluidRegistry.getFluid(fluid) == null) {
                    throw new RuntimeException("Invalid fluid name for boat fuel " + (i + 1));
                }
                FuelHandler.registerMotorboatFuel(FluidRegistry.getFluid(fluid), amount);
            }
        }
    }
    
    public static void addConfigReservoirs(final String[] reservoirs) {
        for (int i = 0; i < reservoirs.length; ++i) {
            final String str = reservoirs[i];
            if (!str.isEmpty()) {
                final String[] data = str.split(",");
                String name = null;
                String fluid = null;
                int min = 0;
                int max = 0;
                int replenish = 0;
                int weight = 0;
                final List<Integer> dimBlacklist = new ArrayList<Integer>();
                final List<Integer> dimWhitelist = new ArrayList<Integer>();
                final List<String> biomeBlacklist = new ArrayList<String>();
                final List<String> biomeWhitelist = new ArrayList<String>();
                String remain = str;
                boolean inParens = false;
                int index = 0;
                while (remain.indexOf(",") != -1) {
                    final int endPos = remain.indexOf(",");
                    String current = remain.substring(0, endPos).trim();
                    Label_0874: {
                        if (index == 0) {
                            name = current;
                        }
                        else if (index == 1) {
                            fluid = current;
                        }
                        else {
                            if (index == 2) {
                                try {
                                    min = Integer.parseInt(current);
                                    if (min < 0) {
                                        throw new RuntimeException("Negative value for minimum mB fluid for reservoir " + (i + 1));
                                    }
                                    break Label_0874;
                                }
                                catch (final NumberFormatException e) {
                                    throw new RuntimeException("Invalid value for minimum mB fluid for reservoir " + (i + 1));
                                }
                            }
                            if (index == 3) {
                                try {
                                    max = Integer.parseInt(current);
                                    if (max < 0) {
                                        throw new RuntimeException("Negative value for maximum mB fluid for reservoir " + (i + 1));
                                    }
                                    break Label_0874;
                                }
                                catch (final NumberFormatException e) {
                                    throw new RuntimeException("Invalid value for maximum mB fluid for reservoir " + (i + 1));
                                }
                            }
                            if (index == 4) {
                                try {
                                    replenish = Integer.parseInt(current);
                                    if (replenish < 0) {
                                        throw new RuntimeException("Negative value for mB replenished per tick for reservoir " + (i + 1));
                                    }
                                    break Label_0874;
                                }
                                catch (final NumberFormatException e) {
                                    throw new RuntimeException("Invalid value for mB replenished per tick for reservoir " + (i + 1));
                                }
                            }
                            if (index == 5) {
                                try {
                                    weight = Integer.parseInt(current);
                                    if (weight < 0) {
                                        throw new RuntimeException("Negative value for weight for reservoir " + (i + 1));
                                    }
                                    break Label_0874;
                                }
                                catch (final NumberFormatException e) {
                                    throw new RuntimeException("Invalid value for weight for reservoir " + (i + 1));
                                }
                            }
                            if (index == 6) {
                                if (!inParens) {
                                    current = current.substring(1);
                                    inParens = true;
                                }
                                final int cI = current.indexOf(",");
                                final int bI = current.indexOf("]");
                                String value = current;
                                if (bI >= 0 && (cI == -1 || bI < cI)) {
                                    value = value.substring(0, bI);
                                    inParens = false;
                                }
                                if (value.length() > 0) {
                                    try {
                                        final int dim = Integer.parseInt(value);
                                        dimBlacklist.add(dim);
                                    }
                                    catch (final NumberFormatException e2) {
                                        throw new RuntimeException(value + "Invalid blacklist dimension for reservoir " + (i + 1));
                                    }
                                }
                            }
                            else if (index == 7) {
                                if (!inParens) {
                                    current = current.substring(1);
                                    inParens = true;
                                }
                                final int cI = current.indexOf(",");
                                final int bI = current.indexOf("]");
                                String value = current;
                                if (bI >= 0 && (cI == -1 || bI < cI)) {
                                    value = value.substring(0, bI);
                                    inParens = false;
                                }
                                if (value.length() > 0) {
                                    try {
                                        final int dim = Integer.parseInt(value);
                                        dimWhitelist.add(dim);
                                    }
                                    catch (final NumberFormatException e2) {
                                        throw new RuntimeException("Invalid whitelist dimension for reservoir " + (i + 1));
                                    }
                                }
                            }
                            else if (index == 8) {
                                if (!inParens) {
                                    current = current.substring(1);
                                    inParens = true;
                                }
                                final int cI = current.indexOf(",");
                                final int bI = current.indexOf("]");
                                String value = current;
                                if (bI >= 0 && (cI == -1 || bI < cI)) {
                                    value = value.substring(0, bI);
                                    inParens = false;
                                }
                                if (value.length() > 0) {
                                    biomeBlacklist.add(PumpjackHandler.convertConfigName(value.trim()));
                                }
                            }
                        }
                    }
                    remain = remain.substring(endPos + 1);
                    if (!inParens) {
                        ++index;
                    }
                }
                String current2 = remain.trim();
                if (!inParens) {
                    System.out.println(reservoirs[i]);
                    current2 = current2.substring(1);
                    inParens = true;
                }
                final int cI2 = current2.indexOf(",");
                final int bI2 = current2.indexOf("]");
                String value2 = current2;
                if (cI2 == -1 || bI2 < cI2) {
                    value2 = value2.substring(0, bI2);
                    inParens = false;
                }
                if (value2.length() > 0) {
                    biomeWhitelist.add(PumpjackHandler.convertConfigName(value2.trim()));
                }
                fluid = fluid.toLowerCase(Locale.ENGLISH);
                if (FluidRegistry.getFluid(fluid) == null) {
                    throw new RuntimeException("Invalid fluid name for reservoir " + (i + 1));
                }
                final PumpjackHandler.ReservoirType res = PumpjackHandler.addReservoir(name, fluid, min, max, replenish, weight);
                res.dimensionWhitelist = ArrayUtils.toPrimitive((Integer[])dimWhitelist.toArray(new Integer[0]));
                res.dimensionBlacklist = ArrayUtils.toPrimitive((Integer[])dimBlacklist.toArray(new Integer[0]));
                res.biomeWhitelist = biomeWhitelist.toArray(new String[0]);
                res.biomeBlacklist = biomeBlacklist.toArray(new String[0]);
                System.out.println("Added resevoir type " + name);
            }
        }
    }
    
    @net.minecraftforge.common.config.Config(modid = "immersivepetroleum")
    public static class IPConfig
    {
        @net.minecraftforge.common.config.Config.Comment({ "Display chunk border while holding Core Samples, default=true" })
        public static boolean sample_displayBorder;
        public static Extraction extraction;
        public static Refining refining;
        public static Generation generation;
        public static Miscellaneous misc;
        public static Tools tools;
        
        static {
            IPConfig.sample_displayBorder = true;
        }
        
        public static class Extraction
        {
            @net.minecraftforge.common.config.Config.Comment({ "List of reservoir types. Format: name, fluid_name, min_mb_fluid, max_mb_fluid, mb_per_tick_replenish, weight, [dim_blacklist], [dim_whitelist], [biome_dict_blacklist], [biome_dict_whitelist]" })
            public static String[] reservoirs;
            @net.minecraftforge.common.config.Config.Comment({ "The chance that a chunk contains a fluid reservoir, default=0.5" })
            public static float reservoir_chance;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux the Pumpjack requires each tick to pump, default=1024" })
            public static int pumpjack_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of mB of oil a Pumpjack extracts per tick, default=15" })
            public static int pumpjack_speed;
            @net.minecraftforge.common.config.Config.Comment({ "Require a pumpjack to have pipes built down to Bedrock, default=false" })
            public static boolean req_pipes;
            @net.minecraftforge.common.config.Config.Comment({ "Number of ticks between checking for pipes below pumpjack if required, default=100 (5 secs)" })
            public static int pipe_check_ticks;
            
            static {
                Extraction.reservoirs = new String[] { "aquifer, water, 5000000, 10000000, 6, 30, [], [0], [], []", "oil, oil, 2500000, 15000000, 6, 40, [1], [], [], []", "lava, lava, 250000, 1000000, 0, 30, [1], [], [], []" };
                Extraction.reservoir_chance = 0.5f;
                Extraction.pumpjack_consumption = 1024;
                Extraction.pumpjack_speed = 15;
                Extraction.req_pipes = false;
                Extraction.pipe_check_ticks = 100;
            }
        }
        
        public static class Refining
        {
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Distillation Tower recipe, default=1" })
            public static float distillationTower_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Distillation recipe. Can't be lower than 1, default=1" })
            public static float distillationTower_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "Distillation Tower recipes. Format: power_cost, input_name, input_mb -> output1_name, output1_mb, output2_name, output2_mb" })
            public static String[] towerRecipes;
            @net.minecraftforge.common.config.Config.Comment({ "Distillation Tower byproducts. Need one for each recipe. Multiple solid outputs for a single recipe can be separated by semicolons. Format: item_name, stack_size, metadata, percent_chance" })
            public static String[] towerByproduct;
            
            static {
                Refining.distillationTower_energyModifier = 1.0f;
                Refining.distillationTower_timeModifier = 1.0f;
                Refining.towerRecipes = new String[] { "2048, oil, 75 -> lubricant, 9, diesel, 27, gasoline, 39" };
                Refining.towerByproduct = new String[] { "immersivepetroleum:material, 1, 0, 7" };
            }
        }
        
        public static class Generation
        {
            @net.minecraftforge.common.config.Config.Comment({ "List of Portable Generator fuels. Format: fluid_name, mb_used_per_tick, flux_produced_per_tick" })
            public static String[] fuels;
            
            static {
                Generation.fuels = new String[] { "gasoline, 5, 256" };
            }
        }
        
        public static class Miscellaneous
        {
            @net.minecraftforge.common.config.Config.Comment({ "List of Motorboat fuels. Format: fluid_name, mb_used_per_tick" })
            public static String[] boat_fuels;
            @net.minecraftforge.common.config.Config.Comment({ "Automatically unlock IP recipes for new players, default=true" })
            public static boolean autounlock_recipes;
            
            static {
                Miscellaneous.boat_fuels = new String[] { "gasoline, 1" };
                Miscellaneous.autounlock_recipes = true;
            }
        }
        
        public static class Tools
        {
        }
    }
}
