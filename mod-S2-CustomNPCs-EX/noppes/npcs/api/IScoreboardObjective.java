// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

public interface IScoreboardObjective
{
    String getName();
    
    String getDisplayName();
    
    void setDisplayName(final String p0);
    
    String getCriteria();
    
    boolean isReadyOnly();
    
    IScoreboardScore[] getScores();
    
    IScoreboardScore getScore(final String p0);
    
    boolean hasScore(final String p0);
    
    IScoreboardScore createScore(final String p0);
    
    void removeScore(final String p0);
}
