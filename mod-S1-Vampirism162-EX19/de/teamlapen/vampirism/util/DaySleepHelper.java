// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import java.util.HashMap;
import java.util.Iterator;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Map;

public class DaySleepHelper
{
    private static final Map<Integer, Boolean> enoughPlayersAsleep;
    
    public static void updateAllPlayersSleeping(final World world) {
        updateAllPlayersSleeping(world, 0);
    }
    
    public static void updateAllPlayersSleeping(final World world, final int ignorePlayers) {
        if (!world.field_73010_i.isEmpty()) {
            int spectators = 0;
            int sleeping = 0;
            int all = 0;
            for (final EntityPlayer entityplayer : world.field_73010_i) {
                ++all;
                if (entityplayer.func_175149_v()) {
                    ++spectators;
                }
                else {
                    if (!VampirePlayer.get(entityplayer).isPlayerSleeping()) {
                        continue;
                    }
                    ++sleeping;
                }
            }
            final boolean enough = sleeping > 0 && sleeping / (all - (float)spectators - ignorePlayers) * 100.0f >= Configs.coffin_sleep_percentage;
            DaySleepHelper.enoughPlayersAsleep.put(world.field_73011_w.getDimension(), enough);
        }
    }
    
    public static void checkSleepWorld(final World world) {
        if (DaySleepHelper.enoughPlayersAsleep.get(world.field_73011_w.getDimension()) == Boolean.TRUE) {
            int sleeping = 0;
            int total = 0;
            for (final EntityPlayer entityplayer : world.field_73010_i) {
                if (!entityplayer.func_175149_v()) {
                    ++total;
                    if (!VampirePlayer.get(entityplayer).isPlayerFullyAsleep()) {
                        continue;
                    }
                    ++sleeping;
                }
            }
            if (sleeping / (float)total * 100.0f < Configs.coffin_sleep_percentage) {
                return;
            }
            if (world.func_82736_K().func_82766_b("doDaylightCycle")) {
                final long i = world.func_72912_H().func_76073_f() + 24000L;
                world.func_72912_H().func_76068_b(i - i % 24000L + 12700L);
            }
            wakeAllPlayers(world);
        }
    }
    
    public static void wakeAllPlayers(final World world) {
        DaySleepHelper.enoughPlayersAsleep.put(world.field_73011_w.getDimension(), Boolean.FALSE);
        for (final EntityPlayer entityplayer : world.field_73010_i) {
            final VampirePlayer vampirePlayer = VampirePlayer.get(entityplayer);
            if (vampirePlayer.isPlayerSleeping()) {
                vampirePlayer.wakeUpPlayer(false, false, true);
            }
        }
        if (!world.field_72995_K) {
            world.field_73011_w.resetRainAndThunder();
        }
    }
    
    static {
        enoughPlayersAsleep = new HashMap<Integer, Boolean>();
    }
}
