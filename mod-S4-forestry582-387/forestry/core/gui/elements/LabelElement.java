// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.client.Minecraft;
import forestry.api.gui.ITextElement;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Collections;
import java.util.Collection;
import forestry.core.utils.GuiElementUtil;
import forestry.api.gui.GuiElementAlignment;
import forestry.api.gui.style.ITextStyle;
import net.minecraft.client.gui.FontRenderer;
import forestry.api.gui.ILabelElement;

public class LabelElement extends GuiElement implements ILabelElement
{
    public static final FontRenderer FONT_RENDERER;
    protected ITextStyle style;
    protected String text;
    protected String rawText;
    protected boolean textLength;
    
    public LabelElement(final String text, final GuiElementAlignment align, final ITextStyle style) {
        this(0, 0, -1, LabelElement.FONT_RENDERER.field_78288_b, text, align, style);
    }
    
    public LabelElement(final int xPos, final int yPos, final int width, final int height, final String text, final GuiElementAlignment align, final ITextStyle style) {
        super(xPos, yPos, width, height);
        this.textLength = false;
        this.textLength = (width < 0);
        this.style = style;
        this.rawText = text;
        this.text = GuiElementUtil.getFormattedString(style, text);
        this.setAlign(align);
        if (this.textLength) {
            final boolean uni = LabelElement.FONT_RENDERER.func_82883_a();
            LabelElement.FONT_RENDERER.func_78264_a(style.isUnicode());
            this.setWidth(LabelElement.FONT_RENDERER.func_78256_a(this.text));
            LabelElement.FONT_RENDERER.func_78264_a(uni);
        }
    }
    
    @Override
    public ILabelElement setStyle(final ITextStyle style) {
        this.style = style;
        this.text = GuiElementUtil.getFormattedString(style, this.rawText);
        if (this.textLength) {
            final boolean uni = LabelElement.FONT_RENDERER.func_82883_a();
            LabelElement.FONT_RENDERER.func_78264_a(style.isUnicode());
            this.setWidth(LabelElement.FONT_RENDERER.func_78256_a(this.text));
            LabelElement.FONT_RENDERER.func_78264_a(uni);
        }
        return this;
    }
    
    @Override
    public ITextStyle getStyle() {
        return this.style;
    }
    
    @Override
    public String getText() {
        return this.text;
    }
    
    @Override
    public ILabelElement setText(final String text) {
        this.rawText = text;
        this.text = GuiElementUtil.getFormattedString(this.style, text);
        if (this.textLength) {
            final boolean uni = LabelElement.FONT_RENDERER.func_82883_a();
            LabelElement.FONT_RENDERER.func_78264_a(this.style.isUnicode());
            this.setWidth(LabelElement.FONT_RENDERER.func_78256_a(this.text));
            LabelElement.FONT_RENDERER.func_78264_a(uni);
        }
        return this;
    }
    
    @Override
    public String getRawText() {
        return this.rawText;
    }
    
    public Collection<String> getLines() {
        return Collections.singletonList(this.text);
    }
    
    public Map<ITextStyle, String> getRawLines() {
        return (Map<ITextStyle, String>)ImmutableMap.of((Object)this.style, (Object)this.rawText);
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        final boolean unicode = LabelElement.FONT_RENDERER.func_82883_a();
        LabelElement.FONT_RENDERER.func_78264_a(this.style.isUnicode());
        LabelElement.FONT_RENDERER.func_78276_b(this.text, 0, 0, this.style.getColor());
        LabelElement.FONT_RENDERER.func_78264_a(unicode);
    }
    
    static {
        FONT_RENDERER = Minecraft.func_71410_x().field_71466_p;
    }
}
