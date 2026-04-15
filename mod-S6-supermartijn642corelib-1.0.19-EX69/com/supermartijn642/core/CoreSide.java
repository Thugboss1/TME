// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core;

import net.minecraftforge.fml.relauncher.Side;

public enum CoreSide
{
    CLIENT(Side.CLIENT), 
    SERVER(Side.SERVER);
    
    private final Side side;
    
    private CoreSide(final Side side) {
        this.side = side;
    }
    
    @Deprecated
    public Side getUnderlyingSide() {
        return this.side;
    }
}
