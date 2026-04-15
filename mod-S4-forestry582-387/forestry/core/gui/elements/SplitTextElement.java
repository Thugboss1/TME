// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Collection;
import forestry.core.utils.GuiElementUtil;
import java.util.ArrayList;
import forestry.api.gui.GuiElementAlignment;
import forestry.api.gui.style.ITextStyle;
import java.util.List;
import forestry.api.gui.ITextElement;

public class SplitTextElement extends GuiElement implements ITextElement
{
    private List<String> lines;
    private String rawText;
    private ITextStyle style;
    
    public SplitTextElement(final int xPos, final int yPos, final int width, final String rawText, final GuiElementAlignment align, final ITextStyle style) {
        super(xPos, yPos, width, 0);
        this.lines = new ArrayList<String>();
        this.rawText = rawText;
        this.style = style;
        this.setAlign(align);
        final boolean uni = LabelElement.FONT_RENDERER.func_82883_a();
        LabelElement.FONT_RENDERER.func_78264_a(style.isUnicode());
        this.lines.addAll(LabelElement.FONT_RENDERER.func_78271_c(GuiElementUtil.getFormattedString(style, rawText), width));
        LabelElement.FONT_RENDERER.func_78264_a(uni);
        this.setHeight(this.lines.size() * LabelElement.FONT_RENDERER.field_78288_b);
    }
    
    @Override
    public Collection<String> getLines() {
        return this.lines;
    }
    
    @Override
    public ITextElement setText(final String text) {
        this.rawText = text;
        final boolean uni = LabelElement.FONT_RENDERER.func_82883_a();
        LabelElement.FONT_RENDERER.func_78264_a(this.style.isUnicode());
        this.lines.clear();
        this.lines.addAll(LabelElement.FONT_RENDERER.func_78271_c(GuiElementUtil.getFormattedString(this.style, this.rawText), this.width));
        LabelElement.FONT_RENDERER.func_78264_a(uni);
        this.setHeight(this.lines.size() * LabelElement.FONT_RENDERER.field_78288_b);
        return this;
    }
    
    @Override
    public Map<ITextStyle, String> getRawLines() {
        return (Map<ITextStyle, String>)ImmutableMap.of((Object)this.style, (Object)this.rawText);
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        final boolean unicode = LabelElement.FONT_RENDERER.func_82883_a();
        LabelElement.FONT_RENDERER.func_78264_a(this.style.isUnicode());
        int posY = 0;
        for (final String text : this.lines) {
            int posX = this.width - LabelElement.FONT_RENDERER.func_78256_a(text);
            posX *= (int)this.getAlign().getXOffset();
            LabelElement.FONT_RENDERER.func_78276_b(text, posX, posY, this.style.getColor());
            posY += LabelElement.FONT_RENDERER.field_78288_b;
        }
        LabelElement.FONT_RENDERER.func_78264_a(unicode);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
    }
}
