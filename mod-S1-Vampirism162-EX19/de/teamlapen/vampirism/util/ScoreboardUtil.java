// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraft.scoreboard.ScoreCriteriaReadOnly;
import net.minecraft.scoreboard.Score;
import java.util.Iterator;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.IScoreCriteria;

public class ScoreboardUtil
{
    public static final IScoreCriteria FACTION_CRITERIA;
    public static final IScoreCriteria VAMPIRE_LEVEL_CRITERIA;
    public static final IScoreCriteria HUNTER_LEVEL_CRITERIA;
    private static boolean init;
    
    public static void init() {
        if (!ScoreboardUtil.init) {
            IScoreCriteria.field_96643_a.put(ScoreboardUtil.FACTION_CRITERIA.func_96636_a(), ScoreboardUtil.FACTION_CRITERIA);
            IScoreCriteria.field_96643_a.put(ScoreboardUtil.VAMPIRE_LEVEL_CRITERIA.func_96636_a(), ScoreboardUtil.VAMPIRE_LEVEL_CRITERIA);
            IScoreCriteria.field_96643_a.put(ScoreboardUtil.HUNTER_LEVEL_CRITERIA.func_96636_a(), ScoreboardUtil.HUNTER_LEVEL_CRITERIA);
            ScoreboardUtil.init = true;
        }
    }
    
    public static void updateScoreboard(final EntityPlayer player, final IScoreCriteria crit, final int value) {
        if (!player.field_70170_p.field_72995_K) {
            for (final ScoreObjective scoreobjective : player.func_96123_co().func_96520_a(crit)) {
                final Score score = player.func_96123_co().func_96529_a(player.func_70005_c_(), scoreobjective);
                score.func_96647_c(value);
            }
        }
    }
    
    static {
        FACTION_CRITERIA = (IScoreCriteria)new ScoreCriteriaReadOnly("vampirism:faction");
        VAMPIRE_LEVEL_CRITERIA = (IScoreCriteria)new ScoreCriteriaReadOnly("vampirism:vampire");
        HUNTER_LEVEL_CRITERIA = (IScoreCriteria)new ScoreCriteriaReadOnly("vampirism:hunter");
        ScoreboardUtil.init = false;
    }
}
