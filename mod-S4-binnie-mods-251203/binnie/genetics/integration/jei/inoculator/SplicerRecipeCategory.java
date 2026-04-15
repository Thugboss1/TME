// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.inoculator;

public class SplicerRecipeCategory extends InoculatorRecipeCategory
{
    public SplicerRecipeCategory() {
        super(true);
    }
    
    @Override
    public String getUid() {
        return "binnie.genetics.splicer";
    }
    
    @Override
    public String getTitle() {
        return "Splicing";
    }
}
