// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.util.List;
import net.optifine.Lang;
import java.util.ArrayList;
import java.awt.Rectangle;

public class TooltipProviderOptions implements TooltipProvider
{
    @Override
    public Rectangle getTooltipBounds(final blk guiScreen, final int x, final int y) {
        final int x2 = guiScreen.l / 2 - 150;
        int y2 = guiScreen.m / 6 - 7;
        if (y <= y2 + 98) {
            y2 += 105;
        }
        final int x3 = x2 + 150 + 150;
        final int y3 = y2 + 84 + 10;
        return new Rectangle(x2, y2, x3 - x2, y3 - y2);
    }
    
    @Override
    public boolean isRenderBorder() {
        return false;
    }
    
    @Override
    public String[] getTooltipLines(final bja btn, final int width) {
        if (!(btn instanceof IOptionControl)) {
            return null;
        }
        final IOptionControl ctl = (IOptionControl)btn;
        final bid.a option = ctl.getOption();
        final String[] lines = getTooltipLines(option.d());
        return lines;
    }
    
    public static String[] getTooltipLines(final String key) {
        final List<String> list = new ArrayList<String>();
        for (int i = 0; i < 10; ++i) {
            final String lineKey = key + ".tooltip." + (i + 1);
            final String line = Lang.get(lineKey, null);
            if (line == null) {
                break;
            }
            list.add(line);
        }
        if (list.size() <= 0) {
            return null;
        }
        final String[] lines = list.toArray(new String[list.size()]);
        return lines;
    }
}
