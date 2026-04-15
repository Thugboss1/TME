// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextData
{
    public String text;
    public String color;
    public boolean bold;
    public boolean italic;
    public boolean underlined;
    public boolean strikethrough;
    public boolean obfuscated;
    public boolean paragraph;
    public boolean dropshadow;
    
    public TextData() {
        this.text = "";
        this.color = "black";
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.paragraph = false;
        this.dropshadow = false;
    }
    
    public TextData(final String text) {
        this.text = "";
        this.color = "black";
        this.bold = false;
        this.italic = false;
        this.underlined = false;
        this.strikethrough = false;
        this.obfuscated = false;
        this.paragraph = false;
        this.dropshadow = false;
        this.text = text;
    }
}
