// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.difficulty;

public class Difficulty
{
    public final int minPercLevel;
    public final int maxPercLevel;
    public final int avgPercLevel;
    
    public Difficulty(final int mil, final int mal, final int al) {
        this.minPercLevel = mil;
        this.maxPercLevel = mal;
        this.avgPercLevel = al;
    }
    
    public boolean isZero() {
        return this.minPercLevel == 0 && this.maxPercLevel == 0;
    }
    
    @Override
    public String toString() {
        return "Difficulty: min_" + this.minPercLevel + " max_" + this.maxPercLevel + " avg_" + this.avgPercLevel;
    }
}
