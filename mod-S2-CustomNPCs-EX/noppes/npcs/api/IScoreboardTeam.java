// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

public interface IScoreboardTeam
{
    String getName();
    
    String getDisplayName();
    
    void setDisplayName(final String p0);
    
    void addPlayer(final String p0);
    
    boolean hasPlayer(final String p0);
    
    void removePlayer(final String p0);
    
    String[] getPlayers();
    
    void clearPlayers();
    
    boolean getFriendlyFire();
    
    void setFriendlyFire(final boolean p0);
    
    void setColor(final String p0);
    
    String getColor();
    
    void setSeeInvisibleTeamPlayers(final boolean p0);
    
    boolean getSeeInvisibleTeamPlayers();
}
