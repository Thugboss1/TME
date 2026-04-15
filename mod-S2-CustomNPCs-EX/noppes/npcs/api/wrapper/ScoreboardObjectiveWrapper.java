// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import java.util.Iterator;
import java.util.Collection;
import net.minecraft.scoreboard.Score;
import noppes.npcs.api.IScoreboardScore;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreObjective;
import noppes.npcs.api.IScoreboardObjective;

public class ScoreboardObjectiveWrapper implements IScoreboardObjective
{
    private ScoreObjective objective;
    private Scoreboard board;
    
    protected ScoreboardObjectiveWrapper(final Scoreboard board, final ScoreObjective objective) {
        this.objective = objective;
        this.board = board;
    }
    
    @Override
    public String getName() {
        return this.objective.func_96679_b();
    }
    
    @Override
    public String getDisplayName() {
        return this.objective.func_96678_d();
    }
    
    @Override
    public void setDisplayName(final String name) {
        if (name.length() <= 0 || name.length() > 32) {
            throw new CustomNPCsException("Score objective display name must be between 1-32 characters: %s", new Object[] { name });
        }
        this.objective.func_96681_a(name);
    }
    
    @Override
    public String getCriteria() {
        return this.objective.func_96680_c().func_96636_a();
    }
    
    @Override
    public boolean isReadyOnly() {
        return this.objective.func_96680_c().func_96637_b();
    }
    
    @Override
    public IScoreboardScore[] getScores() {
        final Collection<Score> list = this.board.func_96534_i(this.objective);
        final IScoreboardScore[] scores = new IScoreboardScore[list.size()];
        int i = 0;
        for (final Score score : list) {
            scores[i] = new ScoreboardScoreWrapper(score);
            ++i;
        }
        return scores;
    }
    
    @Override
    public IScoreboardScore getScore(final String player) {
        if (!this.hasScore(player)) {
            return null;
        }
        return new ScoreboardScoreWrapper(this.board.func_96529_a(player, this.objective));
    }
    
    @Override
    public IScoreboardScore createScore(final String player) {
        return new ScoreboardScoreWrapper(this.board.func_96529_a(player, this.objective));
    }
    
    @Override
    public void removeScore(final String player) {
        this.board.func_178822_d(player, this.objective);
    }
    
    @Override
    public boolean hasScore(final String player) {
        return this.board.func_178819_b(player, this.objective);
    }
}
