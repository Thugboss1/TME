// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book.page;

import net.minecraft.client.gui.FontRenderer;
import com.buuz135.industrial.api.book.gui.GUIBookBase;
import com.buuz135.industrial.api.book.CategoryEntry;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import net.minecraft.client.resources.I18n;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import com.buuz135.industrial.api.book.IPage;

public class PageText implements IPage
{
    public static TextFormatting COLOR;
    public static TextFormatting HIGHLIGHT;
    private String text;
    
    public PageText(final String text) {
        this.text = text;
    }
    
    public static String bold(final String s) {
        return TextFormatting.GOLD + s + TextFormatting.RESET + PageText.COLOR;
    }
    
    public static List<IPage> createTranslatedPages(final String string, final String... params) {
        final String translated = I18n.func_135052_a(string, (Object[])params).replaceAll("[{]", PageText.HIGHLIGHT.toString()).replaceAll("[}]", PageText.COLOR.toString()).replaceAll("@L@", "\n");
        return Arrays.stream(translated.split("(@PAGE@)")).map((Function<? super String, ?>)PageText::new).collect((Collector<? super Object, ?, List<IPage>>)Collectors.toList());
    }
    
    @Override
    public void drawScreenPre(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
        renderer.func_78279_b(PageText.COLOR + this.text, base.getGuiLeft() + 20, base.getGuiTop() + 25, base.getGuiXSize() - 35, 16777215);
    }
    
    @Override
    public void drawScreen(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
    }
    
    @Override
    public void drawScreenPost(final CategoryEntry entry, final GUIBookBase base, final int mouseX, final int mouseY, final float partialTicks, final FontRenderer renderer) {
    }
    
    public String getText() {
        return this.text;
    }
    
    static {
        PageText.COLOR = TextFormatting.DARK_GRAY;
        PageText.HIGHLIGHT = TextFormatting.GOLD;
    }
}
