// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.lib;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;

public interface HoverTextSupplier<T, E extends MGuiElementBase>
{
    T getText(final E p0);
    
    default List<String> getHoverText(final E element) {
        final T hoverText = this.getText(element);
        if (hoverText instanceof String) {
            return Collections.singletonList((String)hoverText);
        }
        if (hoverText instanceof String[]) {
            return Arrays.asList((String[])(String[])(Object)hoverText);
        }
        if (hoverText instanceof List) {
            return (List)hoverText;
        }
        return null;
    }
}
