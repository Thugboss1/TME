// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;

public class BiteableEntry
{
    public final int blood;
    public final boolean convertible;
    public final IConvertingHandler convertingHandler;
    
    public BiteableEntry(final int blood, final IConvertingHandler convertingHandler) {
        this.blood = blood;
        this.convertible = true;
        this.convertingHandler = convertingHandler;
    }
    
    public BiteableEntry(final int blood) {
        this.blood = blood;
        this.convertible = false;
        this.convertingHandler = null;
    }
    
    public BiteableEntry modifyBloodValue(final int blood) {
        return this.convertible ? new BiteableEntry(blood, this.convertingHandler) : new BiteableEntry(blood);
    }
}
