// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire.actions;

import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class VampireActions
{
    public static final FreezeVampireAction freeze;
    public static final InvisibilityVampireAction vampire_invisibility;
    public static final RegenVampireAction regen;
    public static final TeleportVampireAction teleport;
    public static final RageVampireAction vampire_rage;
    public static final BatVampireAction bat;
    public static final SummonBatVampireAction summon_bat;
    public static final DisguiseVampireAction disguise_vampire;
    public static final SunscreenVampireAction sunscreen;
    public static final DarkBloodProjectileAction dark_blood_projectile;
    public static final HalfInvulnerableAction half_invulnerable;
    
    public static void registerDefaultActions(final IForgeRegistry<IAction> registry) {
        registry.register(new FreezeVampireAction().setRegistryName("vampirism", "freeze"));
        registry.register(new InvisibilityVampireAction().setRegistryName("vampirism", "vampire_invisibility"));
        registry.register(new RegenVampireAction().setRegistryName("vampirism", "regen"));
        registry.register(new TeleportVampireAction().setRegistryName("vampirism", "teleport"));
        registry.register(new RageVampireAction().setRegistryName("vampirism", "vampire_rage"));
        registry.register(new BatVampireAction().setRegistryName("vampirism", "bat"));
        registry.register(new DisguiseVampireAction().setRegistryName("vampirism", "disguise_vampire"));
        registry.register(new SummonBatVampireAction().setRegistryName("vampirism", "summon_bat"));
        registry.register(new SunscreenVampireAction().setRegistryName("vampirism", "sunscreen"));
        registry.register(new DarkBloodProjectileAction().setRegistryName("vampirism", "dark_blood_projectile"));
        registry.register(new HalfInvulnerableAction().setRegistryName("vampirism", "half_invulnerable"));
    }
    
    static {
        freeze = UtilLib.getNull();
        vampire_invisibility = UtilLib.getNull();
        regen = UtilLib.getNull();
        teleport = UtilLib.getNull();
        vampire_rage = UtilLib.getNull();
        bat = UtilLib.getNull();
        summon_bat = UtilLib.getNull();
        disguise_vampire = UtilLib.getNull();
        sunscreen = UtilLib.getNull();
        dark_blood_projectile = UtilLib.getNull();
        half_invulnerable = UtilLib.getNull();
    }
}
