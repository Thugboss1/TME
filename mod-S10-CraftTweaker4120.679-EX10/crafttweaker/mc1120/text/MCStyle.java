// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.text;

import java.util.Objects;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.util.text.TextFormatting;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.util.text.Style;
import crafttweaker.api.text.IStyle;

public class MCStyle implements IStyle
{
    private final Style style;
    
    public MCStyle(final Style style) {
        this.style = style;
    }
    
    @Override
    public IStyle getParent() {
        return CraftTweakerMC.getIStyle(this.style.func_150224_n());
    }
    
    @Override
    public void setParent(final IStyle style) {
        this.style.func_150221_a(CraftTweakerMC.getStyle(style));
    }
    
    @Override
    public boolean getBold() {
        return this.style.func_150223_b();
    }
    
    @Override
    public void setBold(final boolean bold) {
        this.style.func_150227_a(Boolean.valueOf(bold));
    }
    
    @Override
    public boolean getItalic() {
        return this.style.func_150242_c();
    }
    
    @Override
    public void setItalic(final boolean italic) {
        this.style.func_150217_b(Boolean.valueOf(italic));
    }
    
    @Override
    public boolean getUnderline() {
        return this.style.func_150234_e();
    }
    
    @Override
    public void setUnderline(final boolean underline) {
        this.style.func_150228_d(Boolean.valueOf(underline));
    }
    
    @Override
    public boolean getStrikethrough() {
        return this.style.func_150236_d();
    }
    
    @Override
    public void setStrikethrough(final boolean strikethrough) {
        this.style.func_150225_c(Boolean.valueOf(strikethrough));
    }
    
    @Override
    public boolean getObfuscated() {
        return this.style.func_150233_f();
    }
    
    @Override
    public void setObfuscated(final boolean obfuscated) {
        this.style.func_150237_e(Boolean.valueOf(obfuscated));
    }
    
    @Override
    public String getInsertion() {
        return this.style.func_179986_j();
    }
    
    @Override
    public void setInsertion(final String insertion) {
        this.style.func_179989_a(insertion);
    }
    
    @Override
    public String getColor() {
        return (this.style.func_150215_a() == null) ? "null" : this.style.func_150215_a().name();
    }
    
    @Override
    public void setColor(final String color) {
        final TextFormatting formatting = TextFormatting.func_96300_b(color);
        if (formatting == null) {
            CraftTweakerAPI.logError("Invalid Color Name: " + color);
        }
        else {
            this.style.func_150238_a(formatting);
        }
    }
    
    @Override
    public IStyle createDeepCopy() {
        return CraftTweakerMC.getIStyle(this.style.func_150206_m());
    }
    
    @Override
    public IStyle createShallowCopy() {
        return CraftTweakerMC.getIStyle(this.style.func_150232_l());
    }
    
    @Override
    public Object getInternal() {
        return this.style;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCStyle mcStyle = (MCStyle)o;
        return Objects.equals(this.style, mcStyle.style);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.style);
    }
}
