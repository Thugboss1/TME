// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import blusunrize.immersiveengineering.common.world.IEWorldGen;
import com.google.common.collect.Maps;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.lang.reflect.Field;
import java.util.Map;
import java.lang.reflect.Modifier;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import java.util.Calendar;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorLV;
import blusunrize.immersiveengineering.common.util.IELogger;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.common.config.Configuration;
import java.util.HashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class Config
{
    public static HashMap<String, Boolean> manual_bool;
    public static HashMap<String, Integer> manual_int;
    public static HashMap<String, int[]> manual_intA;
    public static HashMap<String, Double> manual_double;
    public static HashMap<String, double[]> manual_doubleA;
    public static boolean seaonal_festive;
    static Configuration config;
    
    public static void preInit(final FMLPreInitializationEvent event) {
        onConfigUpdate();
    }
    
    private static void onConfigUpdate() {
        if (IEConfig.validateConnections) {
            IELogger.warn((Object)"Connection validation enabled");
        }
        TileEntityConnectorLV.connectorInputValues = IEConfig.Machines.wireConnectorInput;
        final Calendar calendar = Calendar.getInstance();
        Config.seaonal_festive = (calendar.get(2) + 1 == 12);
        MetalPressRecipe.energyModifier = IEConfig.Machines.metalPress_energyModifier;
        MetalPressRecipe.timeModifier = IEConfig.Machines.metalPress_timeModifier;
        CrusherRecipe.energyModifier = IEConfig.Machines.crusher_energyModifier;
        CrusherRecipe.timeModifier = IEConfig.Machines.crusher_timeModifier;
        SqueezerRecipe.energyModifier = IEConfig.Machines.squeezer_energyModifier;
        SqueezerRecipe.timeModifier = IEConfig.Machines.squeezer_timeModifier;
        FermenterRecipe.energyModifier = IEConfig.Machines.fermenter_energyModifier;
        FermenterRecipe.timeModifier = IEConfig.Machines.fermenter_timeModifier;
        RefineryRecipe.energyModifier = IEConfig.Machines.refinery_energyModifier;
        RefineryRecipe.timeModifier = Math.max(1.0f, IEConfig.Machines.refinery_timeModifier);
        ArcFurnaceRecipe.energyModifier = IEConfig.Machines.arcFurnace_energyModifier;
        ArcFurnaceRecipe.timeModifier = IEConfig.Machines.arcFurnace_timeModifier;
        BlueprintCraftingRecipe.energyModifier = IEConfig.Machines.autoWorkbench_energyModifier;
        BlueprintCraftingRecipe.timeModifier = IEConfig.Machines.autoWorkbench_timeModifier;
        MixerRecipe.energyModifier = IEConfig.Machines.mixer_energyModifier;
        MixerRecipe.timeModifier = IEConfig.Machines.mixer_timeModifier;
        BelljarHandler.solidFertilizerModifier = IEConfig.Machines.belljar_solid_fertilizer_mod;
        BelljarHandler.fluidFertilizerModifier = IEConfig.Machines.belljar_fluid_fertilizer_mod;
        Config.manual_int.put("excavator_depletion_days", IEConfig.Machines.excavator_depletion * 45 / 24000);
        Config.manual_bool.put("literalRailGun", false);
        validateAndMapValues(IEConfig.class);
        WireType.wireLossRatio = IEConfig.wireLossRatio;
        WireType.wireTransferRate = IEConfig.wireTransferRate;
        WireType.wireColouration = ((IEConfig.wireColouration.length != IEConfig.wireColourationDefault.length) ? IEConfig.wireColourationDefault : IEConfig.wireColouration);
        WireType.wireLength = IEConfig.wireLength;
    }
    
    public static void validateAndMapValues(final Class confClass) {
        for (final Field f : confClass.getDeclaredFields()) {
            if (Modifier.isStatic(f.getModifiers())) {
                final Mapped mapped = f.getAnnotation(Mapped.class);
                if (mapped != null) {
                    try {
                        final Class c = mapped.mapClass();
                        if (c != null) {
                            final Field mapField = c.getDeclaredField(mapped.mapName());
                            if (mapField != null) {
                                final Map map = (Map)mapField.get(null);
                                if (map != null) {
                                    map.put(f.getName(), f.get(null));
                                }
                            }
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                else if (f.getAnnotation(SubConfig.class) != null) {
                    validateAndMapValues(f.getType());
                }
                else if (f.getAnnotation(net.minecraftforge.common.config.Config.RangeDouble.class) != null) {
                    try {
                        final net.minecraftforge.common.config.Config.RangeDouble range = f.getAnnotation(net.minecraftforge.common.config.Config.RangeDouble.class);
                        final Object valObj = f.get(null);
                        double val;
                        if (valObj instanceof Double) {
                            val = (double)valObj;
                        }
                        else {
                            val = (float)valObj;
                        }
                        if (val < range.min()) {
                            f.set(null, range.min());
                        }
                        else if (val > range.max()) {
                            f.set(null, range.max());
                        }
                    }
                    catch (final IllegalAccessException e2) {
                        e2.printStackTrace();
                    }
                }
                else if (f.getAnnotation(net.minecraftforge.common.config.Config.RangeInt.class) != null) {
                    try {
                        final net.minecraftforge.common.config.Config.RangeInt range2 = f.getAnnotation(net.minecraftforge.common.config.Config.RangeInt.class);
                        final int val2 = (int)f.get(null);
                        if (val2 < range2.min()) {
                            f.set(null, range2.min());
                        }
                        else if (val2 > range2.max()) {
                            f.set(null, range2.max());
                        }
                    }
                    catch (final IllegalAccessException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent ev) {
        if (ev.getModID().equals("immersiveengineering")) {
            ConfigManager.sync("immersiveengineering", net.minecraftforge.common.config.Config.Type.INSTANCE);
            onConfigUpdate();
        }
    }
    
    static {
        Config.manual_bool = new HashMap<String, Boolean>();
        Config.manual_int = new HashMap<String, Integer>();
        Config.manual_intA = new HashMap<String, int[]>();
        Config.manual_double = new HashMap<String, Double>();
        Config.manual_doubleA = new HashMap<String, double[]>();
        Config.seaonal_festive = false;
    }
    
    @net.minecraftforge.common.config.Config(modid = "immersiveengineering")
    public static class IEConfig
    {
        @net.minecraftforge.common.config.Config.Comment({ "Drop connections with non-existing endpoints when loading the world. Use with care and backups and only when suspecting corrupted data.", "This option will check and load all connection endpoints and may slow down the world loading process." })
        @net.minecraftforge.common.config.Config.RequiresWorldRestart
        public static boolean validateConnections;
        @net.minecraftforge.common.config.Config.Comment({ "The transfer rates in Flux/t for the wire tiers (copper, electrum, HV, Structural Rope, Cable & Redstone(no transfer) )" })
        @Mapped(mapClass = Config.class, mapName = "manual_intA")
        public static int[] wireTransferRate;
        @net.minecraftforge.common.config.Config.Comment({ "The percentage of power lost every 16 blocks of distance for the wire tiers (copper, electrum, HV, Structural Rope, Cable & Redstone(no transfer) )" })
        public static double[] wireLossRatio;
        public static int[] wireColourationDefault;
        @net.minecraftforge.common.config.Config.Comment({ "The RGB colourate of the wires." })
        public static int[] wireColouration;
        @net.minecraftforge.common.config.Config.Comment({ "The maximum length wire can have. Copper and Electrum should be similar, Steel is meant for long range transport, Structural Rope & Cables are purely decorational" })
        public static int[] wireLength;
        @net.minecraftforge.common.config.Config.Comment({ "If this is enabled, wires connected to power sources will cause damage to entities touching them", "This shouldn't cause significant lag but possibly will. If it does, please report it at https://github.com/BluSunrize/ImmersiveEngineering/issues unless there is a report of it already." })
        public static boolean enableWireDamage;
        @net.minecraftforge.common.config.Config.Comment({ "If this is enabled, placing a block in a wire will break it (drop the wire coil)" })
        @net.minecraftforge.common.config.Config.RequiresWorldRestart
        public static boolean blocksBreakWires;
        @net.minecraftforge.common.config.Config.Comment({ "By default all devices that accept cables have increased renderbounds to show cables even if the block itself is not in view.", "Disabling this reduces them to their minimum sizes, which might improve FPS on low-power PCs" })
        public static boolean increasedRenderboxes;
        @net.minecraftforge.common.config.Config.Comment({ "Disables most lighting code for certain models that are rendered dynamically (TESR). May improve FPS.", "Affects turrets and garden cloches" })
        public static boolean disableFancyTESR;
        @net.minecraftforge.common.config.Config.Comment({ "Disables the fancy rendering of blueprints on the Workbench and Autoworkbench.", "Set this to true if your game keeps freezing or crashing when looking at such a block." })
        public static boolean disableFancyBlueprints;
        @net.minecraftforge.common.config.Config.Comment({ "Support for colourblind people, gives a text-based output on capacitor sides" })
        public static boolean colourblindSupport;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the super awesome looking nixie tube front for the voltmeter and other things" })
        public static boolean nixietubeFont;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the manual's forced change of GUI scale" })
        public static boolean adjustManualScale;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to true if you suffer from bad eyesight. The Engineer's manual will be switched to a bold and darker text to improve readability.", "Note that this may lead to a break of formatting and have text go off the page in some instances. This is unavoidable." })
        public static boolean badEyesight;
        @net.minecraftforge.common.config.Config.Comment({ "Controls if item tooltips should contain the OreDictionary names of items. These tooltips are only visible in advanced tooltip mod (F3+H)" })
        public static boolean oreTooltips;
        @net.minecraftforge.common.config.Config.Comment({ "Increase the distance at which certain TileEntities (specifically windmills) are still visible. This is a modifier, so set it to 1 for default render distance, to 2 for doubled distance and so on." })
        public static double increasedTileRenderdistance;
        @net.minecraftforge.common.config.Config.Comment({ "A list of preferred Mod IDs that results of IE processes should stem from, aka which mod you want the copper to come from.", "This affects the ores dug by the excavator, as well as those crushing recipes that don't have associated IE items. This list is in oreder of priority." })
        public static String[] preferredOres;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to false to hide the update news in the manual" })
        public static boolean showUpdateNews;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to false to stop the IE villager house from spawning" })
        @net.minecraftforge.common.config.Config.RequiresMcRestart
        public static boolean villagerHouse;
        @net.minecraftforge.common.config.Config.Comment({ "Set this to false to remove IE villagers from the game" })
        public static boolean enableVillagers;
        @net.minecraftforge.common.config.Config.Comment({ "The weight that hempseeds have when breaking tall grass. 5 by default, set to 0 to disable drops" })
        public static int hempSeedWeight;
        @net.minecraftforge.common.config.Config.Comment({ "Allows revolvers and other IE items to look properly held in 3rd person. This uses a coremod. Can be disabled in case of conflicts with other animation mods." })
        public static boolean fancyItemHolding;
        @net.minecraftforge.common.config.Config.Comment({ "Set to false to disable the stencil buffer. This may be necessary on older GPUs." })
        @net.minecraftforge.common.config.Config.RequiresMcRestart
        public static boolean stencilBufferEnabled;
        @net.minecraftforge.common.config.Config.Comment({ "Set to false to have Coresamples not show the coordinates of the chunk." })
        public static boolean coreSampleCoords;
        @net.minecraftforge.common.config.Config.Comment({ "A list of all mods that IE has integrated compatability for", "Setting any of these to false disables the respective compat" })
        public static Map<String, Boolean> compat;
        @net.minecraftforge.common.config.Config.Comment({ "A config setting to enable debug features. These features may vary between releases, may cause crashes, and are unsupported. Do not enable unless asked to by a developer of IE." })
        public static boolean enableDebug;
        @SubConfig
        public static Machines machines;
        @SubConfig
        public static Ores ores;
        @SubConfig
        public static Tools tools;
        
        static {
            IEConfig.validateConnections = false;
            IEConfig.wireTransferRate = new int[] { 2048, 8192, 32768, 0, 0, 0 };
            IEConfig.wireLossRatio = new double[] { 0.05, 0.025, 0.025, 1.0, 1.0, 1.0 };
            IEConfig.wireColourationDefault = new int[] { 11758655, 15573061, 7303023, 9862765, 7303023, 16723759, 16445918, 10323322 };
            IEConfig.wireColouration = IEConfig.wireColourationDefault;
            IEConfig.wireLength = new int[] { 16, 16, 32, 32, 32, 32 };
            IEConfig.enableWireDamage = true;
            IEConfig.blocksBreakWires = true;
            IEConfig.increasedRenderboxes = true;
            IEConfig.disableFancyTESR = false;
            IEConfig.disableFancyBlueprints = true;
            IEConfig.colourblindSupport = false;
            IEConfig.nixietubeFont = true;
            IEConfig.adjustManualScale = false;
            IEConfig.badEyesight = false;
            IEConfig.oreTooltips = true;
            IEConfig.increasedTileRenderdistance = 1.5;
            IEConfig.preferredOres = new String[] { "immersiveengineering" };
            IEConfig.showUpdateNews = true;
            IEConfig.villagerHouse = true;
            IEConfig.enableVillagers = true;
            IEConfig.hempSeedWeight = 5;
            IEConfig.fancyItemHolding = true;
            IEConfig.stencilBufferEnabled = true;
            IEConfig.coreSampleCoords = true;
            IEConfig.compat = Maps.newHashMap((Map)Maps.toMap((Iterable)IECompatModule.moduleClasses.keySet(), s -> Boolean.TRUE));
            IEConfig.enableDebug = false;
        }
        
        public static class Machines
        {
            @net.minecraftforge.common.config.Config.Comment({ "In- and output rates of LV,MV and HV Wire Conenctors. This is independant of the transferrate of the wires." })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] wireConnectorInput;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be stored in a low-voltage capacitor" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorLV_storage;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be input into a low-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorLV_input;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be output from a low-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorLV_output;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be stored in a medium-voltage capacitor" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorMV_storage;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be input into a medium-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorMV_input;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be output from a medium-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorMV_output;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be stored in a high-voltage capacitor" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorHV_storage;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be input into a high-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorHV_input;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of Flux that can be output from a high-voltage capacitor (by IE net or other means)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int capacitorHV_output;
            @net.minecraftforge.common.config.Config.Comment({ "The base Flux that is output by the dynamo. This will be modified by the rotation modifier of the attached water- or windmill" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static double dynamo_output;
            @net.minecraftforge.common.config.Config.Comment({ "Output modifier for the energy created by the Thermoelectric Generator" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static double thermoelectric_output;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux that will be output by the lightning rod when it is struck" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 0)
            public static int lightning_output;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick that the Diesel Generator will output. The burn time of the fuel determines the total output" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 0)
            public static int dieselGen_output;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick consumed to add one heat to a furnace. Creates up to 4 heat in the startup time and then 1 heat per tick to keep it running" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int heater_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick consumed to double the speed of the furnace. Only happens if furnace is at maximum heat." })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int heater_speedupConsumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the Blast Furnace Preheater will consume to speed up the Blast Furnace" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int preheater_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The length in ticks it takes for the Core Sample Drill to figure out which mineral is found in a chunk" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int coredrill_time;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick consumed by the Core Sample Drill" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int coredrill_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux the Fluid Pump will consume to pick up a fluid block in the world" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int pump_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux the Fluid Pump will consume pressurize+accelerate fluids, increasing the transferrate" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int pump_consumption_accelerate;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the fluid pump being able to draw infinite water from sources" })
            @Mapped(mapClass = Config.class, mapName = "manual_bool")
            public static boolean pump_infiniteWater;
            @net.minecraftforge.common.config.Config.Comment({ "If this is set to true (default) the pump will replace fluids it picks up with cobblestone in order to reduce lag caused by flowing fluids." })
            @Mapped(mapClass = Config.class, mapName = "manual_bool")
            public static boolean pump_placeCobble;
            @net.minecraftforge.common.config.Config.Comment({ "The basic transferrate of a fluid pipe, in mB/t" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int pipe_transferrate;
            @net.minecraftforge.common.config.Config.Comment({ "The transferrate of a fluid pipe when accelerated by a pump, in mB/t" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int pipe_transferrate_pressurized;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the Charging Station can insert into an item" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int charger_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the Tesla Coil will consume, simply by being active" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int teslacoil_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of Flux the Tesla Coil will consume when shocking an entity" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int teslacoil_consumption_active;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of damage the Tesla Coil will do when shocking an entity" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float teslacoil_damage;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick any turret consumes to monitor the area" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int turret_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the chemthrower turret consumes to shoot" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int turret_chem_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the gun turret consumes to shoot" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int turret_gun_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the belljar consumes to grow plants" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int belljar_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of ticks one dose of fertilizer lasts in the belljar" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int belljar_fertilizer;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of fluid the belljar uses per dose of fertilizer" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int belljar_fluid;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the belljars total growing speed" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float belljar_growth_mod;
            @net.minecraftforge.common.config.Config.Comment({ "A base-modifier for all solid fertilizers in the belljar" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float belljar_solid_fertilizer_mod;
            @net.minecraftforge.common.config.Config.Comment({ "A base-modifier for all fluid fertilizers in the belljar" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float belljar_fluid_fertilizer_mod;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the mob-spawn prevention of the Powered Lantern" })
            public static boolean lantern_spawnPrevent;
            @net.minecraftforge.common.config.Config.Comment({ "How much Flux the powered lantern draws per tick" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int lantern_energyDraw;
            @net.minecraftforge.common.config.Config.Comment({ "How much Flux the powered lantern can hold (should be greater than the power draw)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int lantern_maximumStorage;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the mob-spawn prevention of the Floodlight" })
            @net.minecraftforge.common.config.Config.RequiresWorldRestart
            public static boolean floodlight_spawnPrevent;
            @net.minecraftforge.common.config.Config.Comment({ "How much Flux the floodlight draws per tick" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int floodlight_energyDraw;
            @net.minecraftforge.common.config.Config.Comment({ "How much Flux the floodlight can hold (must be at least 10x the power draw)" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int floodlight_maximumStorage;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every MetalPress recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float metalPress_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every MetalPress recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float metalPress_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Crusher recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float crusher_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Crusher recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float crusher_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Squeezer recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float squeezer_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Squeezer recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float squeezer_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Fermenter recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float fermenter_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Fermenter recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float fermenter_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Refinery recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float refinery_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Refinery recipe. Can't be lower than 1" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float refinery_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Arc Furnace recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float arcFurnace_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Arc Furnace recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001, max = 1000.0)
            public static float arcFurnace_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of damage Graphite Electrodes can take. While the furnace is working, electrodes sustain 1 damage per tick, so this is effectively the lifetime in ticks. The default value of 96000 makes them last for 8 consecutive ingame days" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int arcfurnace_electrodeDamage;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to make the blueprint for graphite electrodes craftable in addition to villager/dungeon loot" })
            @Mapped(mapClass = Config.class, mapName = "manual_bool")
            @net.minecraftforge.common.config.Config.RequiresMcRestart
            public static boolean arcfurnace_electrodeCrafting;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the Arc Furnace's recycling of armors and tools" })
            @net.minecraftforge.common.config.Config.RequiresMcRestart
            public static boolean arcfurnace_recycle;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Automatic Workbench recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float autoWorkbench_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Automatic Workbench recipe" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float autoWorkbench_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Bottling Machine's process" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float bottlingMachine_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Bottling Machine's process" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float bottlingMachine_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the energy costs of every Mixer's process" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float mixer_energyModifier;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier to apply to the time of every Mixer's process" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float mixer_timeModifier;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux the Assembler will consume to craft an item from a recipe" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int assembler_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The Flux per tick the Excavator will consume to dig" })
            @Mapped(mapClass = Config.class, mapName = "manual_int")
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int excavator_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "The speed of the Excavator. Basically translates to how many degrees per tick it will turn." })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static double excavator_speed;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the ridiculous amounts of particles the Excavator spawns" })
            public static boolean excavator_particles;
            @net.minecraftforge.common.config.Config.Comment({ "The chance that a given chunk will contain a mineral vein." })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static double excavator_chance;
            @net.minecraftforge.common.config.Config.Comment({ "The chance that the Excavator will not dig up an ore with the currently downward-facing bucket." })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static double excavator_fail_chance;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum amount of yield one can get out of a chunk with the excavator. Set a number smaller than zero to make it infinite" })
            public static int excavator_depletion;
            @net.minecraftforge.common.config.Config.Comment({ "List of dimensions that can't contain minerals. Default: The End." })
            public static int[] excavator_dimBlacklist;
            
            static {
                Machines.wireConnectorInput = new int[] { 256, 1024, 4096 };
                Machines.capacitorLV_storage = 100000;
                Machines.capacitorLV_input = 256;
                Machines.capacitorLV_output = 256;
                Machines.capacitorMV_storage = 1000000;
                Machines.capacitorMV_input = 1024;
                Machines.capacitorMV_output = 1024;
                Machines.capacitorHV_storage = 4000000;
                Machines.capacitorHV_input = 4096;
                Machines.capacitorHV_output = 4096;
                Machines.dynamo_output = 3.0;
                Machines.thermoelectric_output = 1.0;
                Machines.lightning_output = 16000000;
                Machines.dieselGen_output = 4096;
                Machines.heater_consumption = 8;
                Machines.heater_speedupConsumption = 24;
                Machines.preheater_consumption = 32;
                Machines.coredrill_time = 200;
                Machines.coredrill_consumption = 40;
                Machines.pump_consumption = 250;
                Machines.pump_consumption_accelerate = 5;
                Machines.pump_infiniteWater = true;
                Machines.pump_placeCobble = true;
                Machines.pipe_transferrate = 50;
                Machines.pipe_transferrate_pressurized = 1000;
                Machines.charger_consumption = 256;
                Machines.teslacoil_consumption = 256;
                Machines.teslacoil_consumption_active = 512;
                Machines.teslacoil_damage = 6.0f;
                Machines.turret_consumption = 64;
                Machines.turret_chem_consumption = 32;
                Machines.turret_gun_consumption = 32;
                Machines.belljar_consumption = 8;
                Machines.belljar_fertilizer = 6000;
                Machines.belljar_fluid = 250;
                Machines.belljar_growth_mod = 1.0f;
                Machines.belljar_solid_fertilizer_mod = 1.0f;
                Machines.belljar_fluid_fertilizer_mod = 1.0f;
                Machines.lantern_spawnPrevent = true;
                Machines.lantern_energyDraw = 1;
                Machines.lantern_maximumStorage = 10;
                Machines.floodlight_spawnPrevent = true;
                Machines.floodlight_energyDraw = 5;
                Machines.floodlight_maximumStorage = 80;
                Machines.metalPress_energyModifier = 1.0f;
                Machines.metalPress_timeModifier = 1.0f;
                Machines.crusher_energyModifier = 1.0f;
                Machines.crusher_timeModifier = 1.0f;
                Machines.squeezer_energyModifier = 1.0f;
                Machines.squeezer_timeModifier = 1.0f;
                Machines.fermenter_energyModifier = 1.0f;
                Machines.fermenter_timeModifier = 1.0f;
                Machines.refinery_energyModifier = 1.0f;
                Machines.refinery_timeModifier = 1.0f;
                Machines.arcFurnace_energyModifier = 1.0f;
                Machines.arcFurnace_timeModifier = 1.0f;
                Machines.arcfurnace_electrodeDamage = 96000;
                Machines.arcfurnace_electrodeCrafting = false;
                Machines.arcfurnace_recycle = true;
                Machines.autoWorkbench_energyModifier = 1.0f;
                Machines.autoWorkbench_timeModifier = 1.0f;
                Machines.bottlingMachine_energyModifier = 1.0f;
                Machines.bottlingMachine_timeModifier = 1.0f;
                Machines.mixer_energyModifier = 1.0f;
                Machines.mixer_timeModifier = 1.0f;
                Machines.assembler_consumption = 80;
                Machines.excavator_consumption = 4096;
                Machines.excavator_speed = 1.0;
                Machines.excavator_particles = true;
                Machines.excavator_chance = 0.2;
                Machines.excavator_fail_chance = 0.05;
                Machines.excavator_depletion = 38400;
                Machines.excavator_dimBlacklist = new int[] { 1 };
            }
        }
        
        public static class Ores
        {
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Copper Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_copper;
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Bauxite Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_bauxite;
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Lead Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_lead;
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Silver Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_silver;
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Nickel Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_nickel;
            @net.minecraftforge.common.config.Config.Comment({ "Generation config for Uranium Ore.", "Parameters: Vein size, lowest possible Y, highest possible Y, veins per chunk, chance for vein to spawn (out of 100). Set vein size to 0 to disable the generation" })
            @Mapped(mapClass = Config.class, mapName = "manual_intA")
            public static int[] ore_uranium;
            @net.minecraftforge.common.config.Config.Comment({ "A blacklist of dimensions in which IE ores won't spawn. By default this is Nether (-1) and End (1)" })
            public static int[] oreDimBlacklist;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the logging of the chunks that were flagged for retrogen." })
            public static boolean retrogen_log_flagChunk;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the logging of the chunks that are still left to retrogen." })
            public static boolean retrogen_log_remaining;
            @net.minecraftforge.common.config.Config.Comment({ "The retrogeneration key. Basically IE checks if this key is saved in the chunks data. If it isn't, it will perform retrogen on all ores marked for retrogen.", "Change this in combination with the retrogen booleans to regen only some of the ores." })
            public static String retrogen_key;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Copper Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_copper;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Bauxite Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_bauxite;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Lead Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_lead;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Silver Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_silver;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Nickel Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_nickel;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to allow retro-generation of Uranium Ore." })
            @Mapped(mapClass = IEWorldGen.class, mapName = "retrogenMap")
            public static boolean retrogen_uranium;
            
            static {
                Ores.ore_copper = new int[] { 8, 40, 72, 8, 100 };
                Ores.ore_bauxite = new int[] { 4, 40, 85, 8, 100 };
                Ores.ore_lead = new int[] { 6, 8, 36, 4, 100 };
                Ores.ore_silver = new int[] { 8, 8, 40, 4, 80 };
                Ores.ore_nickel = new int[] { 6, 8, 24, 2, 100 };
                Ores.ore_uranium = new int[] { 4, 8, 24, 2, 60 };
                Ores.oreDimBlacklist = new int[] { -1, 1 };
                Ores.retrogen_log_flagChunk = true;
                Ores.retrogen_log_remaining = true;
                Ores.retrogen_key = "DEFAULT";
                Ores.retrogen_copper = false;
                Ores.retrogen_bauxite = false;
                Ores.retrogen_lead = false;
                Ores.retrogen_silver = false;
                Ores.retrogen_nickel = false;
                Ores.retrogen_uranium = false;
            }
        }
        
        public static class Tools
        {
            @net.minecraftforge.common.config.Config.Comment({ "Set this to true to completely disable the ore-crushing recipes with the Engineers Hammer" })
            @net.minecraftforge.common.config.Config.RequiresMcRestart
            public static boolean disableHammerCrushing;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum durability of the Engineer's Hammer. Used up when hammering ingots into plates." })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int hammerDurabiliy;
            @net.minecraftforge.common.config.Config.Comment({ "The maximum durability of the Wirecutter. Used up when cutting plates into wire." })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int cutterDurabiliy;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a Casull Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Casull;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage an ArmorPiercing Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_AP;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a single part of Buckshot inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Buck;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a DragonsBreath Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Dragon;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a Homing Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Homing;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a Wolfpack Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Wolfpack;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of damage the sub-projectiles of the Wolfpack Cartridge inflict" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_WolfpackPart;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of damage a silver bullet inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Silver;
            @net.minecraftforge.common.config.Config.Comment({ "The amount of base damage a Phial Cartridge inflicts" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.0)
            public static float bulletDamage_Potion;
            @net.minecraftforge.common.config.Config.Comment({ "A list of sounds that should not be muffled by the Ear Defenders. Adding to this list requires knowledge of the correct sound resource names." })
            public static String[] earDefenders_SoundBlacklist;
            @net.minecraftforge.common.config.Config.Comment({ "The mb of fluid the Chemical Thrower will consume per tick of usage" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int chemthrower_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "Set this to false to disable the use of Sneak+Scroll to switch Chemthrower tanks." })
            @Mapped(mapClass = Config.class, mapName = "manual_bool")
            public static boolean chemthrower_scroll;
            @net.minecraftforge.common.config.Config.Comment({ "The base amount of Flux consumed per shot by the Railgun" })
            @net.minecraftforge.common.config.Config.RangeInt(min = 1)
            public static int railgun_consumption;
            @net.minecraftforge.common.config.Config.Comment({ "A modifier for the damage of all projectiles fired by the Railgun" })
            @net.minecraftforge.common.config.Config.RangeDouble(min = 0.001)
            public static float railgun_damage;
            @net.minecraftforge.common.config.Config.Comment({ "A whitelist of armor pieces to allow attaching the capacitor backpack, formatting: [mod id]:[item name]" })
            public static String[] powerpack_whitelist;
            @net.minecraftforge.common.config.Config.Comment({ "A blacklist of armor pieces to allow attaching the capacitor backpack, formatting: [mod id]:[item name]. Whitelist has priority over this" })
            public static String[] powerpack_blacklist;
            @net.minecraftforge.common.config.Config.Comment({ "A whitelist of tools allowed in the toolbox, formatting: [mod id]:[item name]" })
            public static String[] toolbox_tools;
            @net.minecraftforge.common.config.Config.Comment({ "A whitelist of foods allowed in the toolbox, formatting: [mod id]:[item name]" })
            public static String[] toolbox_foods;
            @net.minecraftforge.common.config.Config.Comment({ "A whitelist of wire-related items allowed in the toolbox, formatting: [mod id]:[item name]" })
            public static String[] toolbox_wiring;
            
            static {
                Tools.disableHammerCrushing = false;
                Tools.hammerDurabiliy = 100;
                Tools.cutterDurabiliy = 250;
                Tools.bulletDamage_Casull = 10.0f;
                Tools.bulletDamage_AP = 10.0f;
                Tools.bulletDamage_Buck = 2.0f;
                Tools.bulletDamage_Dragon = 3.0f;
                Tools.bulletDamage_Homing = 10.0f;
                Tools.bulletDamage_Wolfpack = 6.0f;
                Tools.bulletDamage_WolfpackPart = 4.0f;
                Tools.bulletDamage_Silver = 10.0f;
                Tools.bulletDamage_Potion = 1.0f;
                Tools.earDefenders_SoundBlacklist = new String[0];
                Tools.chemthrower_consumption = 10;
                Tools.chemthrower_scroll = true;
                Tools.railgun_consumption = 800;
                Tools.railgun_damage = 1.0f;
                Tools.powerpack_whitelist = new String[0];
                Tools.powerpack_blacklist = new String[] { "embers:ashen_cloak_chest", "ic2:batpack", "ic2:cf_pack", "ic2:energy_pack", "ic2:jetpack", "ic2:jetpack_electric", "ic2:lappack" };
                Tools.toolbox_tools = new String[0];
                Tools.toolbox_foods = new String[0];
                Tools.toolbox_wiring = new String[0];
            }
        }
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface SubConfig {
    }
    
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.FIELD })
    public @interface Mapped {
        Class mapClass();
        
        String mapName();
    }
}
