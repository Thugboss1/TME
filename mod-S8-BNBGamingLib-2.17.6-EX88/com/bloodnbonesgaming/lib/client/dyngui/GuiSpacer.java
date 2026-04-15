// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.client.dyngui;

import java.beans.ConstructorProperties;

public class GuiSpacer
{
    private final int columns;
    private final int rows;
    
    @ConstructorProperties({ "columns", "rows" })
    public GuiSpacer(final int columns, final int rows) {
        this.columns = columns;
        this.rows = rows;
    }
}
