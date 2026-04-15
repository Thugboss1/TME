// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy.pages;

import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.utils.Joiner;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.hammercore.bookAPI.fancy.HCFontRenderer;
import com.zeitheron.hammercore.bookAPI.fancy.ManualPage;

public class ManualTextPage extends ManualPage
{
    public ManualTextPage(final String text) {
        super(text);
    }
    
    @Override
    public void addPage(final HCFontRenderer fr, final int maxWidth, final int maxHeight, final List<ManualPage> pages) {
        final List<String> lines = fr.listFormattedStringToWidth(this.getTranslatedText(), maxWidth);
        final int lnheight = fr.FONT_HEIGHT;
        if (lines.size() * lnheight > maxHeight) {
            final List<String> cur = new ArrayList<String>();
            for (final String ln : lines) {
                final int splitLim = (maxHeight - (pages.isEmpty() ? 20 : 0)) / lnheight;
                cur.add(ln);
                if (cur.size() >= splitLim) {
                    pages.add(new ManualRawTextPage(Joiner.on(" ").join(cur)));
                    cur.clear();
                }
            }
            if (!cur.isEmpty()) {
                pages.add(new ManualRawTextPage(Joiner.on(" ").join(cur)));
                cur.clear();
            }
        }
        else {
            pages.add(this);
        }
    }
}
