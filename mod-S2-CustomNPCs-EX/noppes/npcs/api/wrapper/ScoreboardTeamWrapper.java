// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import noppes.npcs.api.CustomNPCsException;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScorePlayerTeam;
import noppes.npcs.api.IScoreboardTeam;

public class ScoreboardTeamWrapper implements IScoreboardTeam
{
    private ScorePlayerTeam team;
    private Scoreboard board;
    
    protected ScoreboardTeamWrapper(final ScorePlayerTeam team, final Scoreboard board) {
        this.team = team;
        this.board = board;
    }
    
    @Override
    public String getName() {
        return this.team.func_96661_b();
    }
    
    @Override
    public String getDisplayName() {
        return this.team.func_96669_c();
    }
    
    @Override
    public void setDisplayName(final String name) {
        if (name.length() <= 0 || name.length() > 32) {
            throw new CustomNPCsException("Score team display name must be between 1-32 characters: %s", new Object[] { name });
        }
        this.team.func_96664_a(name);
    }
    
    @Override
    public void addPlayer(final String player) {
        this.board.func_151392_a(player, this.getName());
    }
    
    @Override
    public void removePlayer(final String player) {
        this.board.func_96512_b(player, this.team);
    }
    
    @Override
    public String[] getPlayers() {
        final List<String> list = new ArrayList<String>(this.team.func_96670_d());
        return list.toArray(new String[list.size()]);
    }
    
    @Override
    public void clearPlayers() {
        final List<String> list = new ArrayList<String>(this.team.func_96670_d());
        for (final String player : list) {
            this.board.func_96512_b(player, this.team);
        }
    }
    
    @Override
    public boolean getFriendlyFire() {
        return this.team.func_96665_g();
    }
    
    @Override
    public void setFriendlyFire(final boolean bo) {
        this.team.func_96660_a(bo);
    }
    
    @Override
    public void setColor(final String color) {
        final TextFormatting enumchatformatting = TextFormatting.func_96300_b(color);
        if (enumchatformatting == null || enumchatformatting.func_96301_b()) {
            throw new CustomNPCsException("Not a proper color name: %s", new Object[] { color });
        }
        this.team.func_96666_b(enumchatformatting.toString());
        this.team.func_96662_c(TextFormatting.RESET.toString());
    }
    
    @Override
    public String getColor() {
        final String prefix = this.team.func_96668_e();
        if (prefix == null || prefix.isEmpty()) {
            return null;
        }
        for (final TextFormatting format : TextFormatting.values()) {
            if (prefix.equals(format.toString()) && format != TextFormatting.RESET) {
                return format.func_96297_d();
            }
        }
        return null;
    }
    
    @Override
    public void setSeeInvisibleTeamPlayers(final boolean bo) {
        this.team.func_98300_b(bo);
    }
    
    @Override
    public boolean getSeeInvisibleTeamPlayers() {
        return this.team.func_98297_h();
    }
    
    @Override
    public boolean hasPlayer(final String player) {
        return this.board.func_96509_i(player) != null;
    }
}
