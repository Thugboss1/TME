// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.graphics.CursorBox;
import xaero.common.IXaeroMinimap;
import java.util.function.Function;

public interface ICanTooltip
{
    Function<IXaeroMinimap, CursorBox> getXaero_tooltip();
}
