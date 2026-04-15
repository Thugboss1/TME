// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import forestry.book.gui.GuiForesterBook;
import java.util.Collection;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.gui.GuiConstants;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.gui.Drawable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IMutation;

@SideOnly(Side.CLIENT)
public class MutationElement extends SelectionElement<IMutation>
{
    private static final Drawable SLOT;
    private static final Drawable MUTATION_PLUS;
    private static final Drawable MUTATION_ARROW;
    
    public MutationElement(final int xPos, final int yPos, final IMutation[] mutations) {
        super(xPos, yPos, 108, 20, mutations, 2);
        this.setAlign(GuiElementAlignment.TOP_CENTER);
        this.drawable(0, 2, MutationElement.SLOT);
        this.drawable(21, 4, MutationElement.MUTATION_PLUS);
        this.drawable(39, 2, MutationElement.SLOT);
        this.drawable(84, 2, MutationElement.SLOT);
        this.add(this.selectedElement);
        this.setIndex(0);
    }
    
    @Override
    protected void onIndexUpdate(final int index, final IMutation mutation) {
        final ISpeciesRoot root = mutation.getRoot();
        final Collection<String> conditions = mutation.getSpecialConditions();
        String conditionText;
        if (!conditions.isEmpty()) {
            conditionText = String.format("[%.0f%%]", mutation.getBaseChance());
        }
        else {
            conditionText = String.format("%.0f%%", mutation.getBaseChance());
        }
        this.selectedElement.label(conditionText, 58, 0, -1, 12, GuiElementAlignment.TOP_LEFT, GuiConstants.BLACK_STYLE).addTooltip(conditions);
        this.selectedElement.drawable(62, 6, MutationElement.MUTATION_ARROW).addTooltip(conditions);
        this.selectedElement.item(1, 1, root.getMemberStack(mutation.getAllele0(), root.getTypeForMutation(0)));
        this.selectedElement.item(40, 1, root.getMemberStack(mutation.getAllele1(), root.getTypeForMutation(1)));
        this.selectedElement.item(85, 1, root.getMemberStack(mutation.getTemplate(), root.getTypeForMutation(2)));
    }
    
    static {
        SLOT = new Drawable(GuiForesterBook.TEXTURE, 0, 223, 18, 18);
        MUTATION_PLUS = new Drawable(GuiForesterBook.TEXTURE, 0, 241, 15, 15);
        MUTATION_ARROW = new Drawable(GuiForesterBook.TEXTURE, 15, 241, 18, 15);
    }
}
