// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraft.util.ResourceLocation;

public class REFERENCE
{
    public static final String MODID = "vampirism";
    public static final String NAME = "Vampirism";
    public static final String VERSION = "1.6.2";
    public static final String MINECRAFT_VERSION = "1.12.2";
    public static final String FORGE_VERSION_MIN = "14.23.1.2554";
    public static final int HIGHEST_VAMPIRE_LEVEL = 15;
    public static final int HIGHEST_HUNTER_LEVEL = 15;
    public static final String FORGE_VERSION = "14.23.5.2768";
    public static final String VERSION_UPDATE_FILE_FORGE = "hhttps://maxanier.de/projects/vampirism/versions.json";
    public static final String VERSION_UPDATE_FILE = "hhttps://maxanier.de/projects/vampirism/versions.php";
    public static final String SUPPORTER_FILE = "hhttp://maxanier.de/projects/vampirism/supporters.json";
    public static final String CURSEFORGE_LINK = "https://minecraft.curseforge.com/projects/vampirism-become-a-vampire";
    public static final String PATREON_LINK = "https://www.patreon.com/maxanier";
    public static final String INTEGRATIONS_MODID = "vampirism_integrations";
    public static final String INTEGRATIONS_LINK = "https://minecraft.curseforge.com/projects/vampirism-integrations";
    public static final int EYE_TYPE_COUNT = 16;
    public static final int FANG_TYPE_COUNT = 7;
    public static final int REFRESH_GARLIC_TICKS = 40;
    public static final int REFRESH_SUNDAMAGE_TICKS = 8;
    public static final ResourceLocation FACTION_PLAYER_HANDLER_KEY;
    public static final ResourceLocation VAMPIRE_PLAYER_KEY;
    public static final ResourceLocation HUNTER_PLAYER_KEY;
    public static final ResourceLocation EXTENDED_CREATURE_KEY;
    public static final ResourceLocation VAMPIRISM_VILLAGE_KEY;
    public static final ResourceLocation VAMPIRISM_VILLAGE_KEY_NEW;
    
    static {
        FACTION_PLAYER_HANDLER_KEY = new ResourceLocation("vampirism", "ifactionplayerhandler");
        VAMPIRE_PLAYER_KEY = new ResourceLocation("vampirism", "ivampireplayer");
        HUNTER_PLAYER_KEY = new ResourceLocation("vampirism", "ihunterplayer");
        EXTENDED_CREATURE_KEY = new ResourceLocation("vampirism", "iextendedcreature");
        VAMPIRISM_VILLAGE_KEY = new ResourceLocation("vampirism", "ivampirismvillage");
        VAMPIRISM_VILLAGE_KEY_NEW = new ResourceLocation("vampirism", "ivv");
    }
}
