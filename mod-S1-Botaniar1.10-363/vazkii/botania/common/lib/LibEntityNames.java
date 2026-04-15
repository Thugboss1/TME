// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lib;

import net.minecraft.util.ResourceLocation;

public final class LibEntityNames
{
    public static final String MANA_BURST = "botania:manaBurst";
    public static final String SIGNAL_FLARE = "botania:signalFlare";
    public static final String PIXIE = "botania:pixie";
    public static final String FLAME_RING = "botania:flameRing";
    public static final String VINE_BALL = "botania:vineBall";
    public static final String DOPPLEGANGER = "botania:doppleganger";
    public static final String MAGIC_LANDMINE = "botania:magicLandmine";
    public static final String SPARK = "botania:spark";
    public static final String THROWN_ITEM = "botania:thrownItem";
    public static final String MAGIC_MISSILE = "botania:magicMissile";
    public static final String THORN_CHAKRAM = "botania:thornChakram";
    public static final String CORPOREA_SPARK = "botania:corporeaSpark";
    public static final String ENDER_AIR_BOTTLE = "botania:enderAirBottle";
    public static final String POOL_MINECART = "botania:poolMinecart";
    public static final String PINK_WITHER = "botania:pinkWither";
    public static final String PLAYER_MOVER = "botania:playerMover";
    public static final String MANA_STORM = "botania:manaStorm";
    public static final String BABYLON_WEAPON = "botania:babylonWeapon";
    public static final String FALLING_STAR = "botania:fallingStar";
    public static final ResourceLocation MANA_BURST_REGISTRY;
    public static final ResourceLocation SIGNAL_FLARE_REGISTRY;
    public static final ResourceLocation PIXIE_REGISTRY;
    public static final ResourceLocation FLAME_RING_REGISTRY;
    public static final ResourceLocation VINE_BALL_REGISTRY;
    public static final ResourceLocation DOPPLEGANGER_REGISTRY;
    public static final ResourceLocation MAGIC_LANDMINE_REGISTRY;
    public static final ResourceLocation SPARK_REGISTRY;
    public static final ResourceLocation THROWN_ITEM_REGISTRY;
    public static final ResourceLocation MAGIC_MISSILE_REGISTRY;
    public static final ResourceLocation THORN_CHAKRAM_REGISTRY;
    public static final ResourceLocation CORPOREA_SPARK_REGISTRY;
    public static final ResourceLocation ENDER_AIR_BOTTLE_REGISTRY;
    public static final ResourceLocation POOL_MINECART_REGISTRY;
    public static final ResourceLocation PINK_WITHER_REGISTRY;
    public static final ResourceLocation PLAYER_MOVER_REGISTRY;
    public static final ResourceLocation MANA_STORM_REGISTRY;
    public static final ResourceLocation BABYLON_WEAPON_REGISTRY;
    public static final ResourceLocation FALLING_STAR_REGISTRY;
    
    private static ResourceLocation makeName(final String s) {
        return new ResourceLocation("botania", s);
    }
    
    static {
        MANA_BURST_REGISTRY = makeName("mana_burst");
        SIGNAL_FLARE_REGISTRY = makeName("signal_flare");
        PIXIE_REGISTRY = makeName("pixie");
        FLAME_RING_REGISTRY = makeName("flame_ring");
        VINE_BALL_REGISTRY = makeName("vine_ball");
        DOPPLEGANGER_REGISTRY = makeName("doppleganger");
        MAGIC_LANDMINE_REGISTRY = makeName("magic_landmine");
        SPARK_REGISTRY = makeName("spark");
        THROWN_ITEM_REGISTRY = makeName("thrown_item");
        MAGIC_MISSILE_REGISTRY = makeName("magic_missile");
        THORN_CHAKRAM_REGISTRY = makeName("thorn_chakram");
        CORPOREA_SPARK_REGISTRY = makeName("corporea_spark");
        ENDER_AIR_BOTTLE_REGISTRY = makeName("ender_air_bottle");
        POOL_MINECART_REGISTRY = makeName("pool_minecart");
        PINK_WITHER_REGISTRY = makeName("pink_wither");
        PLAYER_MOVER_REGISTRY = makeName("player_mover");
        MANA_STORM_REGISTRY = makeName("mana_storm");
        BABYLON_WEAPON_REGISTRY = makeName("babylon_weapon");
        FALLING_STAR_REGISTRY = makeName("falling_star");
    }
}
