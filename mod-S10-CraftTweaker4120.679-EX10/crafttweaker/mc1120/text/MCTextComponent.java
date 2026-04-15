// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.text;

import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import crafttweaker.api.text.IStyle;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.text.ITextComponent;

public class MCTextComponent implements ITextComponent
{
    private final net.minecraft.util.text.ITextComponent text;
    
    public MCTextComponent(final net.minecraft.util.text.ITextComponent text) {
        this.text = text;
    }
    
    @Override
    public ITextComponent append(final ITextComponent text) {
        final net.minecraft.util.text.ITextComponent copy = this.text.func_150259_f();
        copy.func_150257_a(CraftTweakerMC.getITextComponent(text));
        return CraftTweakerMC.getITextComponent(copy);
    }
    
    @Override
    public void setStyle(final IStyle style) {
        this.text.func_150255_a(CraftTweakerMC.getStyle(style));
    }
    
    @Override
    public IStyle getStyle() {
        return CraftTweakerMC.getIStyle(this.text.func_150256_b());
    }
    
    @Override
    public String getUnformattedComponentText() {
        return this.text.func_150261_e();
    }
    
    @Override
    public String getUnformattedText() {
        return this.text.func_150260_c();
    }
    
    @Override
    public String getFormattedText() {
        return this.text.func_150254_d();
    }
    
    @Override
    public List<ITextComponent> getSiblings() {
        return (List)this.text.func_150253_a().stream().map(CraftTweakerMC::getITextComponent).collect(Collectors.toList());
    }
    
    @Override
    public ITextComponent createCopy() {
        return CraftTweakerMC.getITextComponent(this.text.func_150259_f());
    }
    
    @Override
    public Object getInternal() {
        return this.text;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MCTextComponent that = (MCTextComponent)o;
        return Objects.equals(this.text, that.text);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text);
    }
}
