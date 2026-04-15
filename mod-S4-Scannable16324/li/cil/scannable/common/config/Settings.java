// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common.config;

import java.util.HashSet;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import li.cil.scannable.client.scanning.ScanResultProviderBlock;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import java.util.Set;
import net.minecraftforge.common.config.Config;

@Config(modid = "scannable")
public final class Settings
{
    @Config.LangKey("config.scannable.useEnergy")
    @Config.Comment({ "Whether to consume energy when performing a scan.\nWill make the scanner a chargeable item." })
    @Config.RequiresWorldRestart
    public static boolean useEnergy;
    @Config.LangKey("config.scannable.energyCapacityScanner")
    @Config.Comment({ "Amount of energy that can be stored in a scanner." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCapacityScanner;
    @Config.LangKey("config.scannable.energyCostModuleRange")
    @Config.Comment({ "Amount of energy used by the range module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleRange;
    @Config.LangKey("config.scannable.energyCostModuleAnimal")
    @Config.Comment({ "Amount of energy used by the animal module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleAnimal;
    @Config.LangKey("config.scannable.energyCostModuleMonster")
    @Config.Comment({ "Amount of energy used by the monster module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleMonster;
    @Config.LangKey("config.scannable.energyCostModuleOreCommon")
    @Config.Comment({ "Amount of energy used by the common ore module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleOreCommon;
    @Config.LangKey("config.scannable.energyCostModuleOreRare")
    @Config.Comment({ "Amount of energy used by the rare ore module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleOreRare;
    @Config.LangKey("config.scannable.energyCostModuleBlock")
    @Config.Comment({ "Amount of energy used by the block module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleBlock;
    @Config.LangKey("config.scannable.energyCostModuleStructure")
    @Config.Comment({ "Amount of energy used by the structure module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleStructure;
    @Config.LangKey("config.scannable.energyCostModuleFluid")
    @Config.Comment({ "Amount of energy used by the fluid module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleFluid;
    @Config.LangKey("config.scannable.energyCostModuleEntity")
    @Config.Comment({ "Amount of energy used by the entity module per scan." })
    @Config.RangeInt(min = 0)
    @Config.RequiresWorldRestart
    public static int energyCostModuleEntity;
    @Config.LangKey("config.scannable.baseScanRadius")
    @Config.Comment({ "The basic scan radius without range modules.\nIMPORTANT: some modules such as the block and ore scanner modules will already use\na reduced radius based on this value. Specifically, the ore scanners multiply this\nvalue by 0.25, and the block scanner multiplies it by 0.5.\nRange modules will boost the range by half this value." })
    @Config.RangeInt(min = 16, max = 128)
    @Config.RequiresWorldRestart
    public static int baseScanRadius;
    @Config.LangKey("config.scannable.blockBlacklist")
    @Config.Comment({ "Ore dictionary entries that match the common ore pattern but should be ignored." })
    @Config.RequiresWorldRestart
    public static String[] oreBlacklist;
    @Config.LangKey("config.scannable.oreBlacklist")
    @Config.Comment({ "Registry names of blocks that will never be scanned." })
    @Config.RequiresWorldRestart
    public static String[] blockBlacklist;
    @Config.LangKey("config.scannable.oresCommon")
    @Config.Comment({ "Ore dictionary entries considered common ores, requiring the common ore scanner module.\nUse this to mark ores as common, as opposed to rare (see oresRare)." })
    @Config.RequiresWorldRestart
    public static String[] oresCommon;
    @Config.LangKey("config.scannable.oresRare")
    @Config.Comment({ "Ore dictionary names of ores considered 'rare', requiring the rare ore scanner module.\nAnything matching /ore[A-Z].*/ that isn't in the common ore list is\nautomatically considered a rare ore (as opposed to the other way around,\nto make missing entries less likely be a problem). Use this to add rare\nores that do follow this pattern." })
    @Config.RequiresWorldRestart
    public static String[] oresRare;
    @Config.LangKey("config.scannable.statesCommon")
    @Config.Comment({ "Block states considered common ores, requiring the common ore scanner module.\nUse this to mark arbitrary block states as common ores. Format is as follows:\n  mod_id:block_name\nor with block properties:\n  mod_id:block_name[property1=value1,property2=value2]\nYou can look up the properties (as well as name and mod id) in the F3 debug overlay\nin the bottom right." })
    @Config.RequiresWorldRestart
    public static String[] statesCommon;
    @Config.LangKey("config.scannable.statesRare")
    @Config.Comment({ "Block states considered rare ores, requiring the rare ore scanner module.\nUse this to mark arbitrary block states as rare ores. Format is as follows:\n  mod_id:block_name\nor with block properties:\n  mod_id:block_name[property1=value1,property2=value2]\nYou can look up the properties (as well as name and mod id) in the F3 debug overlay\nin the bottom right." })
    @Config.RequiresWorldRestart
    public static String[] statesRare;
    @Config.LangKey("config.scannable.oreColors")
    @Config.Comment({ "The colors for ores used when rendering their result bounding box.\nEach entry must be a key-value pair separated by a `=`, with the.\nkey being the ore dictionary name and the value being the hexadecimal\nRGB value of the color." })
    @Config.RequiresWorldRestart
    public static String[] oreColors;
    @Config.LangKey("config.scannable.structures")
    @Config.Comment({ "The list of structures the structure module scans for." })
    @Config.RequiresWorldRestart
    public static String[] structures;
    @Config.LangKey("config.scannable.fluidBlacklist")
    @Config.Comment({ "Fluid names of fluids that should be ignored." })
    @Config.RequiresWorldRestart
    public static String[] fluidBlacklist;
    @Config.LangKey("config.scannable.fluidColors")
    @Config.Comment({ "The colors for fluids used when rendering their result bounding box.\nSee `oreColors` for format entries have to be in." })
    @Config.RequiresWorldRestart
    public static String[] fluidColors;
    @Config.LangKey("config.scannable.injectDepthTexture")
    @Config.Comment({ "Whether to try to inject a depth texture into Minecraft's FBO when rendering the\nscan wave effect. This is much faster as it will not have to re-render the world\ngeometry to retrieve the depth information required for the effect. However, it\nappears that on some systems this doesn't work. The mod tries to detect that and\nwill fall back to re-rendering automatically, but you can force re-rendering by\nsetting this to false, e.g. for debugging or just to avoid the one logged warning." })
    public static boolean injectDepthTexture;
    @Config.LangKey("config.scannable.logBlockDropLookupFailures")
    @Config.Comment({ "Whether to log out failure to determine the item stack dropped by a block.\nScannable needs to find the item stack representation of a block to get the\nore dictionary name(s) of blocks, as well as to show a more accurate tooltip\nof the currently bound block in the block module. Scannable attempts to find\nthe item stack representation by calling Block.getPickBlock (which is allowed\nto fail, as some blocks require a valid world state) and alternatively by using\n Item.getItemFromBlock+Block.damageDropped, the latter being verified using the\nroundtrip through Block.damageDropped/Item.getMetadata/Block.getStateFromMeta.\nSadly this fails for a lot of modded blocks because people rarely implement\nBlock.damageDropped. As a workaround you can add blocks for which this fails to\nthe `statesCommon` and `statesRare` lists." })
    public static boolean logBlockDropLookupFailures;
    private static ServerSettings serverSettings;
    private static final Set<Block> blockBlacklistSet;
    
    public static void setServerSettings(@Nullable final ServerSettings serverSettings) {
        Settings.serverSettings = serverSettings;
        ScanResultProviderBlock.INSTANCE.rebuildOreCache();
        Settings.blockBlacklistSet.clear();
        for (final String blockName : getBlockBlacklist()) {
            final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(blockName));
            if (block != null && block != Blocks.field_150350_a) {
                Settings.blockBlacklistSet.add(block);
            }
        }
    }
    
    public static Set<Block> getBlockBlacklistSet() {
        return Settings.blockBlacklistSet;
    }
    
    public static boolean useEnergy() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.useEnergy : Settings.useEnergy;
    }
    
    public static int getEnergyCapacityScanner() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCapacityScanner : Settings.energyCapacityScanner;
    }
    
    public static int getEnergyCostModuleRange() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleRange : Settings.energyCostModuleRange;
    }
    
    public static int getEnergyCostModuleAnimal() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleAnimal : Settings.energyCostModuleAnimal;
    }
    
    public static int getEnergyCostModuleMonster() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleMonster : Settings.energyCostModuleMonster;
    }
    
    public static int getEnergyCostModuleOreCommon() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleOreCommon : Settings.energyCostModuleOreCommon;
    }
    
    public static int getEnergyCostModuleOreRare() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleOreRare : Settings.energyCostModuleOreRare;
    }
    
    public static int getEnergyCostModuleBlock() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleBlock : Settings.energyCostModuleBlock;
    }
    
    public static int getEnergyCostModuleStructure() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleStructure : Settings.energyCostModuleStructure;
    }
    
    public static int getEnergyCostModuleFluid() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleFluid : Settings.energyCostModuleFluid;
    }
    
    public static int getEnergyCostModuleEntity() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.energyCostModuleEntity : Settings.energyCostModuleEntity;
    }
    
    public static int getBaseScanRadius() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.baseScanRadius : Settings.baseScanRadius;
    }
    
    public static String[] getBlockBlacklist() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.blockBlacklist : Settings.blockBlacklist;
    }
    
    public static String[] getOreBlacklist() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.oresBlacklist : Settings.oreBlacklist;
    }
    
    public static String[] getCommonOres() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.oresCommon : Settings.oresCommon;
    }
    
    public static String[] getRareOres() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.oresRare : Settings.oresRare;
    }
    
    public static String[] getCommonStates() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.statesCommon : Settings.statesCommon;
    }
    
    public static String[] getRareStates() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.statesRare : Settings.statesRare;
    }
    
    public static String[] getStructures() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.structures : Settings.structures;
    }
    
    public static String[] getFluidBlacklist() {
        return (Settings.serverSettings != null) ? Settings.serverSettings.fluidBlacklist : Settings.fluidBlacklist;
    }
    
    private Settings() {
    }
    
    static {
        Settings.useEnergy = true;
        Settings.energyCapacityScanner = 5000;
        Settings.energyCostModuleRange = 100;
        Settings.energyCostModuleAnimal = 25;
        Settings.energyCostModuleMonster = 50;
        Settings.energyCostModuleOreCommon = 75;
        Settings.energyCostModuleOreRare = 100;
        Settings.energyCostModuleBlock = 100;
        Settings.energyCostModuleStructure = 150;
        Settings.energyCostModuleFluid = 50;
        Settings.energyCostModuleEntity = 75;
        Settings.baseScanRadius = 64;
        Settings.oreBlacklist = new String[0];
        Settings.blockBlacklist = new String[] { "minecraft:command_block" };
        Settings.oresCommon = new String[] { "oreCoal", "oreIron", "oreRedstone", "glowstone", "oreCopper", "oreTin", "oreLead", "oreAluminum", "oreAluminium", "oreCinnabar" };
        Settings.oresRare = new String[0];
        Settings.statesCommon = new String[0];
        Settings.statesRare = new String[0];
        Settings.oreColors = new String[] { "oreCoal=0x433E3B", "oreIron=0xA17951", "oreGold=0xF4F71F", "oreLapis=0x4863F0", "oreDiamond=0x48E2F0", "oreRedstone=0xE61E1E", "oreEmerald=0x12BA16", "oreQuartz=0xB3D9D2", "glowstone=0xE9E68E", "oreCopper=0xE4A020", "oreLead=0x8187C3", "oreMithril=0x97D5FE", "oreNickel=0xD0D3AC", "orePlatinum=0x7AC0FD", "oreSilver=0xE8F2FB", "oreTin=0xCCE4FE", "oreAluminum=0xCBE4E2", "oreAluminium=0xCBE4E2", "orePlutonium=0x9DE054", "oreUranium=0x9DE054", "oreYellorium=0xD8E054", "oreArdite=0xB77E11", "oreCobalt=0x413BB8", "oreCinnabar=0xF5DA25", "oreInfusedAir=0xF7E677", "oreInfusedFire=0xDC7248", "oreInfusedWater=0x9595D5", "oreInfusedEarth=0x49B45A", "oreInfusedOrder=0x9FF2DE", "oreInfusedEntropy=0x545476" };
        Settings.structures = new String[] { "EndCity", "Fortress", "Mansion", "Mineshaft", "Monument", "Stronghold", "Temple", "Village" };
        Settings.fluidBlacklist = new String[0];
        Settings.fluidColors = new String[] { "water=0x4275DC", "lava=0xE26723" };
        Settings.injectDepthTexture = true;
        Settings.logBlockDropLookupFailures = false;
        blockBlacklistSet = new HashSet<Block>();
    }
}
