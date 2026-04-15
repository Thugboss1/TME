// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event.vanilla;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.end.DragonFightManager;
import net.minecraft.world.WorldServer;
import net.minecraft.init.Blocks;
import com.zeitheron.hammercore.utils.HolidayTrigger;
import net.minecraft.world.gen.feature.WorldGenEndPodium;
import net.minecraft.server.MinecraftServer;
import com.zeitheron.hammercore.api.IProcess;
import com.zeitheron.hammercore.cfg.HammerCoreConfigs;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import com.zeitheron.hammercore.HammerCore;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class SpawnEnderDragonEggHandler
{
    private static final HammerCore.HCAuthor[] authors;
    
    @SubscribeEvent
    public static void dragonDieEvent(final LivingDeathEvent evt) {
        final EntityDragon dragon = WorldUtil.cast(evt.getEntityLiving(), EntityDragon.class);
        if (dragon != null && !dragon.field_70170_p.field_72995_K) {
            if (HammerCoreConfigs.vanilla_alwaysSpawnDragonEggs) {
                final DragonFightManager mgr = dragon.func_184664_cU();
                boolean shouldSpawnEgg = false;
                shouldSpawnEgg = (mgr == null || mgr.func_186102_d());
                HammerCore.LOG.debug("We should" + (shouldSpawnEgg ? "" : "n't") + " spawn an egg.");
                final MinecraftServer server = dragon.field_70170_p.func_73046_m();
                final IProcess SetEgg = new IProcess() {
                    public int ticks = 0;
                    
                    @Override
                    public void update() {
                        if (this.ticks++ >= 601 && this.ticks < 1000) {
                            final WorldServer TheEnd = server.func_71218_a(1);
                            TheEnd.func_175726_f(WorldGenEndPodium.field_186139_a);
                            if (HolidayTrigger.isHalloween()) {
                                TheEnd.func_175656_a(TheEnd.func_175645_m(WorldGenEndPodium.field_186139_a), Blocks.field_150428_aP.func_176223_P());
                            }
                            TheEnd.func_175656_a(TheEnd.func_175645_m(WorldGenEndPodium.field_186139_a), (HolidayTrigger.isAprilFools() && TheEnd.field_73012_v.nextBoolean()) ? Blocks.field_150346_d.func_176223_P() : Blocks.field_150380_bt.func_176223_P());
                            this.ticks = 10000;
                        }
                    }
                    
                    @Override
                    public boolean isAlive() {
                        return this.ticks < 1000;
                    }
                };
                if (shouldSpawnEgg) {
                    HammerCore.updatables.add(SetEgg);
                }
            }
        }
    }
    
    @SubscribeEvent
    @Deprecated
    public static void onNameFormat(final PlayerEvent.NameFormat event) {
    }
    
    static {
        authors = HammerCore.getHCAuthors();
    }
}
