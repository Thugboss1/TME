// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import noppes.npcs.NoppesStringUtils;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.Style;
import noppes.npcs.TextBlock;

public class TextBlockClient extends TextBlock
{
    private Style style;
    public int color;
    private String name;
    private ICommandSender sender;
    
    public TextBlockClient(final String name, final String text, final int lineWidth, final int color, final Object... obs) {
        this(text, lineWidth, false, obs);
        this.color = color;
        this.name = name;
    }
    
    public TextBlockClient(final ICommandSender sender, final String text, final int lineWidth, final int color, final Object... obs) {
        this(text, lineWidth, false, obs);
        this.color = color;
        this.sender = sender;
    }
    
    public String getName() {
        if (this.sender != null) {
            return this.sender.func_70005_c_();
        }
        return this.name;
    }
    
    public TextBlockClient(String text, final int lineWidth, final boolean mcFont, final Object... obs) {
        this.color = 14737632;
        this.style = new Style();
        text = NoppesStringUtils.formatText(text, obs);
        String line = "";
        text = text.replace("\n", " \n ");
        text = text.replace("\r", " \r ");
        final String[] words = text.split(" ");
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        for (final String word : words) {
            Label_0235: {
                if (!word.isEmpty()) {
                    if (word.length() == 1) {
                        final char c = word.charAt(0);
                        if (c == '\r' || c == '\n') {
                            this.addLine(line);
                            line = "";
                            break Label_0235;
                        }
                    }
                    String newLine;
                    if (line.isEmpty()) {
                        newLine = word;
                    }
                    else {
                        newLine = line + " " + word;
                    }
                    if ((mcFont ? font.func_78256_a(newLine) : ClientProxy.Font.width(newLine)) > lineWidth) {
                        this.addLine(line);
                        line = word.trim();
                    }
                    else {
                        line = newLine;
                    }
                }
            }
        }
        if (!line.isEmpty()) {
            this.addLine(line);
        }
    }
    
    private void addLine(final String text) {
        final TextComponentString line = new TextComponentString(text);
        line.func_150255_a(this.style);
        this.lines.add((ITextComponent)line);
    }
}
