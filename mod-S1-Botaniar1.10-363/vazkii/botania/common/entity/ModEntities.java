// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import vazkii.botania.common.block.tile.TileLightRelay;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import vazkii.botania.common.Botania;
import vazkii.botania.common.lib.LibEntityNames;

public final class ModEntities
{
    public static void init() {
        int id = 0;
        EntityRegistry.registerModEntity(LibEntityNames.MANA_BURST_REGISTRY, (Class)EntityManaBurst.class, "botania:manaBurst", id++, (Object)Botania.instance, 64, 10, true);
        EntityRegistry.registerModEntity(LibEntityNames.SIGNAL_FLARE_REGISTRY, (Class)EntitySignalFlare.class, "botania:signalFlare", id++, (Object)Botania.instance, 2048, 10, false);
        EntityRegistry.registerModEntity(LibEntityNames.PIXIE_REGISTRY, (Class)EntityPixie.class, "botania:pixie", id++, (Object)Botania.instance, 16, 3, true);
        EntityRegistry.registerModEntity(LibEntityNames.FLAME_RING_REGISTRY, (Class)EntityFlameRing.class, "botania:flameRing", id++, (Object)Botania.instance, 32, 40, false);
        EntityRegistry.registerModEntity(LibEntityNames.VINE_BALL_REGISTRY, (Class)EntityVineBall.class, "botania:vineBall", id++, (Object)Botania.instance, 64, 10, true);
        EntityRegistry.registerModEntity(LibEntityNames.DOPPLEGANGER_REGISTRY, (Class)EntityDoppleganger.class, "botania:doppleganger", id++, (Object)Botania.instance, 128, 3, true);
        EntityRegistry.registerModEntity(LibEntityNames.MAGIC_LANDMINE_REGISTRY, (Class)EntityMagicLandmine.class, "botania:magicLandmine", id++, (Object)Botania.instance, 128, 40, false);
        EntityRegistry.registerModEntity(LibEntityNames.SPARK_REGISTRY, (Class)EntitySpark.class, "botania:spark", id++, (Object)Botania.instance, 64, 10, false);
        EntityRegistry.registerModEntity(LibEntityNames.THROWN_ITEM_REGISTRY, (Class)EntityThrownItem.class, "botania:thrownItem", id++, (Object)Botania.instance, 64, 20, true);
        EntityRegistry.registerModEntity(LibEntityNames.MAGIC_MISSILE_REGISTRY, (Class)EntityMagicMissile.class, "botania:magicMissile", id++, (Object)Botania.instance, 64, 2, true);
        EntityRegistry.registerModEntity(LibEntityNames.THORN_CHAKRAM_REGISTRY, (Class)EntityThornChakram.class, "botania:thornChakram", id++, (Object)Botania.instance, 64, 10, true);
        EntityRegistry.registerModEntity(LibEntityNames.CORPOREA_SPARK_REGISTRY, (Class)EntityCorporeaSpark.class, "botania:corporeaSpark", id++, (Object)Botania.instance, 64, 10, false);
        EntityRegistry.registerModEntity(LibEntityNames.ENDER_AIR_BOTTLE_REGISTRY, (Class)EntityEnderAirBottle.class, "botania:enderAirBottle", id++, (Object)Botania.instance, 64, 10, true);
        EntityRegistry.registerModEntity(LibEntityNames.POOL_MINECART_REGISTRY, (Class)EntityPoolMinecart.class, "botania:poolMinecart", id++, (Object)Botania.instance, 80, 3, true);
        EntityRegistry.registerModEntity(LibEntityNames.PINK_WITHER_REGISTRY, (Class)EntityPinkWither.class, "botania:pinkWither", id++, (Object)Botania.instance, 80, 3, false);
        EntityRegistry.registerModEntity(LibEntityNames.PLAYER_MOVER_REGISTRY, (Class)TileLightRelay.EntityPlayerMover.class, "botania:playerMover", id++, (Object)Botania.instance, 40, 3, true);
        EntityRegistry.registerModEntity(LibEntityNames.MANA_STORM_REGISTRY, (Class)EntityManaStorm.class, "botania:manaStorm", id++, (Object)Botania.instance, 64, 10, false);
        EntityRegistry.registerModEntity(LibEntityNames.BABYLON_WEAPON_REGISTRY, (Class)EntityBabylonWeapon.class, "botania:babylonWeapon", id++, (Object)Botania.instance, 64, 10, true);
        EntityRegistry.registerModEntity(LibEntityNames.FALLING_STAR_REGISTRY, (Class)EntityFallingStar.class, "botania:fallingStar", id++, (Object)Botania.instance, 64, 10, true);
    }
}
