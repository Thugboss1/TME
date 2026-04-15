// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.gui.IElementLayout;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.EnumFlutterType;
import java.util.Collection;
import forestry.api.gui.IElementLayoutHelper;
import forestry.api.gui.IGuiElement;
import forestry.core.gui.elements.ItemElement;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import forestry.core.gui.elements.GuiElementFactory;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.IDatabaseTab;

@SideOnly(Side.CLIENT)
public class ButterflyProductsTab implements IDatabaseTab<IButterfly>
{
    ButterflyProductsTab() {
    }
    
    @Override
    public void createElements(final IDatabaseElement container, final IButterfly individual, final ItemStack itemStack) {
        final IElementLayoutHelper groupHelper = container.layoutHelper((x, y) -> GuiElementFactory.INSTANCE.createHorizontal(x + 4, y, 18).setDistance(2), 90, 0);
        final Collection<ItemStack> butterflyLoot = individual.getGenome().getPrimary().getButterflyLoot().keySet();
        if (!butterflyLoot.isEmpty()) {
            container.label(Translator.translateToLocal("for.gui.loot.butterfly"), GuiElementAlignment.TOP_CENTER);
            butterflyLoot.forEach(stack -> groupHelper.add(new ItemElement(0, 0, stack)));
            groupHelper.finish();
        }
        final Collection<ItemStack> caterpillarLoot = individual.getGenome().getPrimary().getCaterpillarLoot().keySet();
        if (!caterpillarLoot.isEmpty()) {
            container.label(Translator.translateToLocal("for.gui.loot.caterpillar"), GuiElementAlignment.TOP_CENTER);
            caterpillarLoot.forEach(stack -> groupHelper.add(new ItemElement(0, 0, stack)));
            groupHelper.finish();
        }
        final Collection<ItemStack> cocoonLoot = individual.getGenome().getCocoon().getCocoonLoot().keySet();
        if (!cocoonLoot.isEmpty()) {
            container.label(Translator.translateToLocal("for.gui.loot.cocoon"), GuiElementAlignment.TOP_CENTER);
            cocoonLoot.forEach(stack -> groupHelper.add(new ItemElement(0, 0, stack)));
            groupHelper.finish();
        }
    }
    
    @Override
    public ItemStack getIconStack() {
        return ButterflyDefinition.Aurora.getMemberStack(EnumFlutterType.SERUM);
    }
}
