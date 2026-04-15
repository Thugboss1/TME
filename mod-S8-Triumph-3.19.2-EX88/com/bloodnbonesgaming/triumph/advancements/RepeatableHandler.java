// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements;

import java.util.HashMap;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Iterator;
import net.minecraft.advancements.CriterionProgress;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Date;
import java.util.Map;

public class RepeatableHandler
{
    private static final Map<String, Long> repeatableAdvancements;
    
    public static void addAdvancement(final String id, final long repeatTimer) {
        RepeatableHandler.repeatableAdvancements.put(id, repeatTimer * 1000L);
    }
    
    public static void tick() {
        final long current = new Date().getTime();
        for (final EntityPlayerMP player : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
            final PlayerAdvancements advancements = player.func_192039_O();
            for (final Map.Entry<Advancement, AdvancementProgress> entry : advancements.field_192758_f.entrySet()) {
                final Long timer = RepeatableHandler.repeatableAdvancements.get(entry.getKey().func_192067_g().toString());
                if (timer != null) {
                    final AdvancementProgress advancementProgress = entry.getValue();
                    if (!advancementProgress.func_192105_a()) {
                        continue;
                    }
                    for (final CriterionProgress criterion : advancementProgress.field_192110_a.values()) {
                        if (criterion.func_192151_a() && current - criterion.func_193140_d().getTime() >= timer) {
                            for (final String s : advancementProgress.func_192102_e()) {
                                advancements.func_192744_b((Advancement)entry.getKey(), s);
                            }
                            break;
                        }
                    }
                }
            }
        }
    }
    
    public static void advancementCompleted(final EntityPlayerMP player, final Advancement advancement) {
        final Long timer = RepeatableHandler.repeatableAdvancements.get(advancement.func_192067_g().toString());
        if (timer != null && timer == 0L) {
            final PlayerAdvancements advancements = player.func_192039_O();
            final AdvancementProgress advancementProgress = advancements.func_192747_a(advancement);
            if (advancementProgress.func_192105_a()) {
                for (final String s : advancementProgress.func_192102_e()) {
                    advancements.func_192744_b(advancement, s);
                }
            }
        }
    }
    
    public static void cleanUp() {
        RepeatableHandler.repeatableAdvancements.clear();
    }
    
    static {
        repeatableAdvancements = new HashMap<String, Long>();
    }
}
