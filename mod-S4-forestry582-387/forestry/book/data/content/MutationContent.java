// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.api.genetics.ISpeciesRoot;
import forestry.book.gui.elements.MutationElement;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.AlleleManager;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class MutationContent extends BookContent
{
    public String species;
    
    public MutationContent() {
        this.species = "";
    }
    
    @Nullable
    @Override
    public Class getDataClass() {
        return null;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(this.species);
        if (!(allele instanceof IAlleleSpecies)) {
            return false;
        }
        final IAlleleSpecies s = (IAlleleSpecies)allele;
        final ISpeciesRoot root = s.getRoot();
        page.add(new MutationElement(0, 0, root.getResultantMutations(s).toArray(new IMutation[0])));
        return true;
    }
}
