// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy.pages;

public class ManualRawTextPage extends ManualTextPage
{
    public ManualRawTextPage(final String text) {
        super(text);
    }
    
    @Override
    public String getTranslatedText() {
        return this.text;
    }
}
