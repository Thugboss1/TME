// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

final class MTRecipe
{
    public final int lineNumber;
    public final String[] parts;
    
    public MTRecipe(final int lineNumber, final String line) {
        this.lineNumber = lineNumber;
        this.parts = line.split(";\\s*");
    }
    
    public boolean isValid() {
        return this.parts.length == 3;
    }
}
