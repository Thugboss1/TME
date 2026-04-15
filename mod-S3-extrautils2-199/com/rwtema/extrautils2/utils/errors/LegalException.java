// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.errors;

public class LegalException extends RuntimeException
{
    public LegalException(final LawLevel lawLevel, final String message) {
        super(message);
    }
    
    public enum LawLevel
    {
        CONSTITUTIONAL, 
        FEDERAL, 
        STATE, 
        LOCAL;
    }
}
