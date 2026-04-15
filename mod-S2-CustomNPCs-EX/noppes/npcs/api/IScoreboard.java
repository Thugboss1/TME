// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

public interface IScoreboard
{
    IScoreboardObjective[] getObjectives();
    
    IScoreboardObjective getObjective(final String p0);
    
    boolean hasObjective(final String p0);
    
    void removeObjective(final String p0);
    
    IScoreboardObjective addObjective(final String p0, final String p1);
    
    void setPlayerScore(final String p0, final String p1, final int p2, final String p3);
    
    int getPlayerScore(final String p0, final String p1, final String p2);
    
    boolean hasPlayerObjective(final String p0, final String p1, final String p2);
    
    void deletePlayerScore(final String p0, final String p1, final String p2);
    
    IScoreboardTeam[] getTeams();
    
    boolean hasTeam(final String p0);
    
    IScoreboardTeam addTeam(final String p0);
    
    IScoreboardTeam getTeam(final String p0);
    
    void removeTeam(final String p0);
    
    IScoreboardTeam getPlayerTeam(final String p0);
    
    void removePlayerTeam(final String p0);
    
    String[] getPlayerList();
}
