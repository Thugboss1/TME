// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import java.util.Iterator;
import java.util.ArrayList;
import forestry.factory.recipes.FabricatorSmeltingRecipeManager;
import java.util.HashMap;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import java.util.List;
import net.minecraftforge.fluids.Fluid;
import java.util.Map;
import forestry.book.gui.elements.FabricatorElement;
import forestry.api.gui.IGuiElement;
import javax.annotation.Nullable;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.book.data.CraftingData;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class FabricatorContent extends BookContent<CraftingData>
{
    @Override
    public Class<? extends CraftingData> getDataClass() {
        return CraftingData.class;
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.data == null || (((CraftingData)this.data).stack.func_190926_b() && ((CraftingData)this.data).stacks.length == 0)) {
            return false;
        }
        if (!((CraftingData)this.data).stack.func_190926_b()) {
            page.add(new FabricatorElement(0, 0, ((CraftingData)this.data).stack));
        }
        else {
            page.add(new FabricatorElement(0, 0, ((CraftingData)this.data).stacks));
        }
        return true;
    }
    
    private static Map<Fluid, List<IFabricatorSmeltingRecipe>> getSmeltingInputs() {
        final Map<Fluid, List<IFabricatorSmeltingRecipe>> smeltingInputs = new HashMap<Fluid, List<IFabricatorSmeltingRecipe>>();
        for (final IFabricatorSmeltingRecipe smelting : FabricatorSmeltingRecipeManager.recipes) {
            final Fluid fluid = smelting.getProduct().getFluid();
            if (!smeltingInputs.containsKey(fluid)) {
                smeltingInputs.put(fluid, new ArrayList<IFabricatorSmeltingRecipe>());
            }
            smeltingInputs.get(fluid).add(smelting);
        }
        return smeltingInputs;
    }
}
