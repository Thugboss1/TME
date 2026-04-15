// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.analyzer;

import forestry.api.gui.IElementLayout;
import java.util.List;
import forestry.api.genetics.IMutation;
import java.util.Collection;
import forestry.api.gui.IElementLayoutHelper;
import forestry.api.genetics.IBreedingTracker;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IGenome;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.GuiConstants;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import forestry.api.genetics.IAllele;
import forestry.core.gui.elements.GuiElementFactory;
import net.minecraft.client.Minecraft;
import forestry.api.genetics.IIndividual;
import forestry.api.gui.IDatabaseElement;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;

public class MutationsTab extends DatabaseTab
{
    public MutationsTab(final Supplier<ItemStack> stackSupplier) {
        super("mutations", stackSupplier);
    }
    
    @Override
    public void createElements(final IDatabaseElement container, final IIndividual individual, final ItemStack itemStack) {
        final IGenome genome = individual.getGenome();
        final ISpeciesRoot speciesRoot = genome.getSpeciesRoot();
        final IAlleleSpecies species = genome.getPrimary();
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final IBreedingTracker breedingTracker = speciesRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
        final IElementLayoutHelper groupHelper = container.layoutHelper((x, y) -> GuiElementFactory.INSTANCE.createHorizontal(x + 1, y, 16), 100, 0);
        Collection<? extends IMutation> mutations = this.getValidMutations(speciesRoot.getCombinations(species));
        if (!mutations.isEmpty()) {
            container.label(Translator.translateToLocal("for.gui.database.mutations.further"), GuiElementAlignment.TOP_CENTER, GuiConstants.UNDERLINED_STYLE);
            mutations.forEach(mutation -> groupHelper.add(GuiElementFactory.INSTANCE.createMutation(0, 0, 50, 16, mutation, (IAllele)species, breedingTracker)));
            groupHelper.finish(true);
        }
        mutations = this.getValidMutations(speciesRoot.getResultantMutations(species));
        if (mutations.isEmpty()) {
            return;
        }
        container.label(Translator.translateToLocal("for.gui.database.mutations.resultant"), GuiElementAlignment.TOP_CENTER, GuiConstants.UNDERLINED_STYLE);
        mutations.forEach(mutation -> groupHelper.add(GuiElementFactory.INSTANCE.createMutationResultant(0, 0, 50, 16, mutation, breedingTracker)));
        groupHelper.finish(true);
    }
    
    private Collection<? extends IMutation> getValidMutations(final List<? extends IMutation> mutations) {
        mutations.removeIf(IMutation::isSecret);
        return mutations;
    }
}
