// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.game;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.scoreboard.Team;
import crafttweaker.api.game.ITeam;

public class MCTeam implements ITeam
{
    private final Team team;
    
    public MCTeam(final Team team) {
        this.team = team;
    }
    
    @Override
    public String getName() {
        return this.team.func_96661_b();
    }
    
    @Override
    public String formatString(final String input) {
        return this.team.func_142053_d(input);
    }
    
    @Override
    public boolean getAllowFriendlyFire() {
        return this.team.func_96665_g();
    }
    
    @Override
    public String getColorPrefix() {
        return this.team.func_178775_l().toString();
    }
    
    @Override
    public List<String> getMembershipCollection() {
        return new LinkedList<String>(this.team.func_96670_d());
    }
    
    @Override
    public String getDeathMessageVisibility() {
        return this.team.func_178771_j().field_178830_e;
    }
    
    @Override
    public String getCollisionRule() {
        return this.team.func_186681_k().field_186693_e;
    }
    
    @Override
    public Team getInternal() {
        return this.team;
    }
}
