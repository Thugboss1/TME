// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

import javax.annotation.Nullable;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public interface IGuiEventDispatcher
{
     <E extends MGuiElementBase> E setListener(final IGuiEventListener p0);
    
    @Nullable
    IGuiEventListener getListener();
}
