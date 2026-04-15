// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.genetics.analyzer;

import forestry.api.gui.IElementLayout;
import java.util.Collections;
import forestry.api.arboriculture.ITree;
import forestry.api.apiculture.IBee;
import java.util.Collection;
import forestry.api.gui.IElementLayoutHelper;
import forestry.api.gui.IGuiElement;
import forestry.core.gui.elements.ItemElement;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.api.genetics.IIndividual;
import forestry.api.gui.IDatabaseElement;
import net.minecraft.item.ItemStack;
import java.util.function.Supplier;

public class ProductsTab extends DatabaseTab
{
    public ProductsTab(final Supplier<ItemStack> stackSupplier) {
        super("products", stackSupplier);
    }
    
    @Override
    public void createElements(final IDatabaseElement container, final IIndividual individual, final ItemStack itemStack) {
        final IElementLayoutHelper groupHelper = container.layoutHelper((x, y) -> GuiElementFactory.INSTANCE.createHorizontal(x + 4, y, 18).setDistance(2), 90, 0);
        final Collection<ItemStack> products = this.getProducts(individual);
        if (!products.isEmpty()) {
            container.label(Translator.translateToLocal("for.gui.beealyzer.produce"), GuiElementAlignment.TOP_CENTER);
            products.forEach(product -> groupHelper.add(new ItemElement(0, 0, product)));
            groupHelper.finish();
        }
        final Collection<ItemStack> specialties = this.getSpecialties(individual);
        if (specialties.isEmpty()) {
            return;
        }
        container.label(Translator.translateToLocal("for.gui.beealyzer.specialty"), GuiElementAlignment.TOP_CENTER);
        specialties.forEach(specialty -> groupHelper.add(new ItemElement(0, 0, specialty)));
        groupHelper.finish();
    }
    
    private Collection<ItemStack> getSpecialties(final IIndividual individual) {
        if (individual instanceof IBee) {
            final IBee bee = (IBee)individual;
            return (Collection<ItemStack>)bee.getSpecialtyList();
        }
        if (individual instanceof ITree) {
            final ITree tree = (ITree)individual;
            return tree.getSpecialties().keySet();
        }
        return (Collection<ItemStack>)Collections.emptyList();
    }
    
    private Collection<ItemStack> getProducts(final IIndividual individual) {
        if (individual instanceof IBee) {
            final IBee bee = (IBee)individual;
            return (Collection<ItemStack>)bee.getProduceList();
        }
        if (individual instanceof ITree) {
            final ITree tree = (ITree)individual;
            return tree.getProducts().keySet();
        }
        return (Collection<ItemStack>)Collections.emptyList();
    }
}
