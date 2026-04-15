// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.difficulty;

public interface IAdjustableLevel
{
    int getLevel();
    
    void setLevel(final int p0);
    
    int getMaxLevel();
    
    int suggestLevel(final Difficulty p0);
}
