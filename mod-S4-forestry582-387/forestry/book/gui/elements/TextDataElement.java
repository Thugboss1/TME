// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import forestry.book.data.TextData;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.GuiElement;

@SideOnly(Side.CLIENT)
public class TextDataElement extends GuiElement
{
    private final List<TextData> textElements;
    
    public TextDataElement(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
        this.textElements = new ArrayList<TextData>();
    }
    
    @Override
    public int getHeight() {
        if (this.height >= 0) {
            return this.height;
        }
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = fontRenderer.func_82883_a();
        fontRenderer.func_78264_a(true);
        boolean lastEmpty = false;
        for (final TextData data : this.textElements) {
            if (data.text.equals("\n")) {
                if (lastEmpty) {
                    this.height += fontRenderer.field_78288_b;
                }
                lastEmpty = true;
            }
            else {
                lastEmpty = false;
                if (data.paragraph) {
                    this.height += (int)(fontRenderer.field_78288_b * 1.6);
                }
                String modifiers = "";
                modifiers += TextFormatting.func_96300_b(data.color);
                if (data.bold) {
                    modifiers += TextFormatting.BOLD;
                }
                if (data.italic) {
                    modifiers += TextFormatting.ITALIC;
                }
                if (data.underlined) {
                    modifiers += TextFormatting.UNDERLINE;
                }
                if (data.strikethrough) {
                    modifiers += TextFormatting.STRIKETHROUGH;
                }
                if (data.obfuscated) {
                    modifiers += TextFormatting.OBFUSCATED;
                }
                this.height += fontRenderer.func_78267_b(modifiers + data.text, this.width);
            }
        }
        fontRenderer.func_78264_a(unicode);
        return this.height;
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final boolean unicode = fontRenderer.func_82883_a();
        fontRenderer.func_78264_a(true);
        int x = 0;
        int y = 0;
        for (final TextData data : this.textElements) {
            if (data.text.equals("\n")) {
                x = 0;
                y += fontRenderer.field_78288_b;
            }
            else {
                if (data.paragraph) {
                    x = 0;
                    y += (int)(fontRenderer.field_78288_b * 1.6);
                }
                final String text = this.getFormattedString(data);
                final List<String> split = fontRenderer.func_78271_c(text, this.width);
                for (int i = 0; i < split.size(); ++i) {
                    final String s = split.get(i);
                    final int textLength = fontRenderer.func_175065_a(s, (float)x, (float)y, 0, data.dropshadow);
                    if (i == split.size() - 1) {
                        x += textLength;
                    }
                    else {
                        y += fontRenderer.field_78288_b;
                    }
                }
            }
        }
        fontRenderer.func_78264_a(unicode);
    }
    
    private String getFormattedString(final TextData data) {
        final StringBuilder modifiers = new StringBuilder();
        modifiers.append(TextFormatting.func_96300_b(data.color));
        if (data.bold) {
            modifiers.append(TextFormatting.BOLD);
        }
        if (data.italic) {
            modifiers.append(TextFormatting.ITALIC);
        }
        if (data.underlined) {
            modifiers.append(TextFormatting.UNDERLINE);
        }
        if (data.strikethrough) {
            modifiers.append(TextFormatting.STRIKETHROUGH);
        }
        if (data.obfuscated) {
            modifiers.append(TextFormatting.OBFUSCATED);
        }
        modifiers.append(data.text);
        return modifiers.toString();
    }
    
    public void addData(final TextData textData) {
        this.textElements.add(textData);
        this.setHeight(-1);
    }
}
