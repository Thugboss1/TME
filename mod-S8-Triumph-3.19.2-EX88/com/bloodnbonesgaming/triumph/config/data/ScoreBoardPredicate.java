// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.MinMaxBounds;

public class ScoreBoardPredicate
{
    public static final ScoreBoardPredicate ANY;
    private final String name;
    private final MinMaxBounds score;
    
    public ScoreBoardPredicate(@Nullable final String name, final MinMaxBounds score) {
        this.name = name;
        this.score = score;
    }
    
    public boolean test(final Entity entity) {
        if (this == ScoreBoardPredicate.ANY) {
            return true;
        }
        if (this.name != null) {
            final Scoreboard scoreboard = entity.field_70170_p.func_96441_U();
            final ScoreObjective objective = scoreboard.func_96518_b(this.name);
            if (objective != null) {
                final String entityName = (entity instanceof EntityPlayerMP) ? entity.func_70005_c_() : entity.func_189512_bd();
                if (scoreboard.func_178819_b(entityName, objective)) {
                    if (this.score == MinMaxBounds.field_192516_a) {
                        return true;
                    }
                    final Score score = scoreboard.func_96529_a(entityName, objective);
                    if (this.score.func_192514_a((float)score.func_96652_c())) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }
    
    static {
        ANY = new ScoreBoardPredicate(null, MinMaxBounds.field_192516_a);
    }
}
