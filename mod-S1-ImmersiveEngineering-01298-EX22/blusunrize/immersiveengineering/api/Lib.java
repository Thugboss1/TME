// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;

public class Lib
{
    public static final String MODID = "immersiveengineering";
    public static final String[] METALS_IE;
    public static final String[] METALS_ALL;
    public static final String TOOL_HAMMER = "IE_HAMMER";
    public static final String TOOL_WIRECUTTER = "IE_WIRECUTTER";
    public static final String CHAT = "chat.immersiveengineering.";
    public static final String CHAT_WARN = "chat.immersiveengineering.warning.";
    public static final String CHAT_INFO = "chat.immersiveengineering.info.";
    public static final String CHAT_COMMAND = "chat.immersiveengineering.command.";
    public static final String DESC = "desc.immersiveengineering.";
    public static final String DESC_INFO = "desc.immersiveengineering.info.";
    public static final String DESC_FLAVOUR = "desc.immersiveengineering.flavour.";
    public static final String GUI = "gui.immersiveengineering.";
    public static final String GUI_CONFIG = "gui.immersiveengineering.config.";
    public static final int COLOUR_I_ImmersiveOrange = -557004;
    public static final float[] COLOUR_F_ImmersiveOrange;
    public static final int COLOUR_I_ImmersiveOrangeShadow = -12705779;
    public static final String MAGNET_PREVENT_NBT = "PreventRemoteMovement";
    public static final int GUIID_Base_Tile = 0;
    public static final int GUIID_CokeOven = 0;
    public static final int GUIID_AlloySmelter = 1;
    public static final int GUIID_BlastFurnace = 2;
    public static final int GUIID_WoodenCrate = 3;
    public static final int GUIID_Workbench = 4;
    public static final int GUIID_Assembler = 5;
    public static final int GUIID_Sorter = 6;
    public static final int GUIID_Squeezer = 7;
    public static final int GUIID_Fermenter = 8;
    public static final int GUIID_Refinery = 9;
    public static final int GUIID_ArcFurnace = 10;
    public static final int GUIID_AutoWorkbench = 11;
    public static final int GUIID_Mixer = 12;
    public static final int GUIID_Turret = 13;
    public static final int GUIID_FluidSorter = 14;
    public static final int GUIID_Belljar = 15;
    public static final int GUIID_ToolboxBlock = 16;
    public static final int GUIID_Base_Item = 64;
    public static final int GUIID_Manual = 64;
    public static final int GUIID_Revolver = 65;
    public static final int GUIID_Toolbox = 66;
    public static final int GUIID_MaintenanceKit = 67;
    public static final String NBT_Earmuffs = "IE:Earmuffs";
    public static final String NBT_EarmuffColour = "IE:EarmuffColour";
    public static final String NBT_Powerpack = "IE:Powerpack";
    public static final String NBT_DAMAGE = "Damage";
    public static final int colour_nixieTubeText = 16750848;
    public static String DMG_RevolverCasull;
    public static String DMG_RevolverAP;
    public static String DMG_RevolverBuck;
    public static String DMG_RevolverDragon;
    public static String DMG_RevolverHoming;
    public static String DMG_RevolverWolfpack;
    public static String DMG_RevolverSilver;
    public static String DMG_RevolverPotion;
    public static String DMG_Crusher;
    public static String DMG_Tesla;
    public static String DMG_Acid;
    public static String DMG_Railgun;
    public static String DMG_Tesla_prim;
    public static String DMG_RazorWire;
    public static String DMG_RazorShock;
    public static String DMG_WireShock;
    public static final Item.ToolMaterial MATERIAL_Steel;
    public static final EnumRarity RARITY_Masterwork;
    public static boolean BAUBLES;
    public static boolean IC2;
    public static boolean GREG;
    
    static {
        METALS_IE = new String[] { "Copper", "Aluminum", "Lead", "Silver", "Nickel", "Uranium", "Constantan", "Electrum", "Steel" };
        METALS_ALL = new String[] { "Copper", "Aluminum", "Lead", "Silver", "Nickel", "Uranium", "Constantan", "Electrum", "Steel", "Iron", "Gold" };
        COLOUR_F_ImmersiveOrange = new float[] { 0.96862745f, 0.5019608f, 0.20392157f };
        Lib.DMG_RevolverCasull = "ieRevolver_casull";
        Lib.DMG_RevolverAP = "ieRevolver_armorPiercing";
        Lib.DMG_RevolverBuck = "ieRevolver_buckshot";
        Lib.DMG_RevolverDragon = "ieRevolver_dragonsbreath";
        Lib.DMG_RevolverHoming = "ieRevolver_homing";
        Lib.DMG_RevolverWolfpack = "ieRevolver_wolfpack";
        Lib.DMG_RevolverSilver = "ieRevolver_silver";
        Lib.DMG_RevolverPotion = "ieRevolver_potion";
        Lib.DMG_Crusher = "ieCrushed";
        Lib.DMG_Tesla = "ieTesla";
        Lib.DMG_Acid = "ieAcid";
        Lib.DMG_Railgun = "ieRailgun";
        Lib.DMG_Tesla_prim = "ieTeslaPrimary";
        Lib.DMG_RazorWire = "ieRazorWire";
        Lib.DMG_RazorShock = "ieRazorShock";
        Lib.DMG_WireShock = "ieWireShock";
        MATERIAL_Steel = EnumHelper.addToolMaterial("IE:STEEL", 2, 641, 7.0f, 2.5f, 10);
        RARITY_Masterwork = EnumHelper.addRarity("IE:MASTERWORK", TextFormatting.GOLD, "Masterwork");
        Lib.BAUBLES = false;
        Lib.IC2 = false;
        Lib.GREG = false;
    }
}
