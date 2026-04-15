// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.input;

public class CharData
{
    public final char typedChar;
    public final int modfiers;
    
    public CharData(final char c, final int modifiers) {
        this.modfiers = modifiers;
        this.typedChar = c;
    }
}
