// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.element;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextData
{
    public static final TextData LINEBREAK;
    public String text;
    public String color;
    public boolean bold;
    public boolean italic;
    public boolean underlined;
    public boolean strikethrough;
    public boolean obfuscated;
    public boolean paragraph;
    public boolean dropshadow;
    public float scale;
    public String action;
    public String[] tooltip;
    
    public TextData() {
        this.color = "black";
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.paragraph = false;
        this.dropshadow = false;
        this.scale = 1.0f;
        this.action = "";
        this.tooltip = null;
    }
    
    public TextData(final String text) {
        this.color = "black";
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.paragraph = false;
        this.dropshadow = false;
        this.scale = 1.0f;
        this.action = "";
        this.tooltip = null;
        this.text = text;
    }
    
    static {
        LINEBREAK = new TextData("\n");
    }
}
