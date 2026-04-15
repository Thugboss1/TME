// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.enervation;

import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.block.dynamo.TileDynamoEnervation;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelWrapper;

public class EnervationFuelWrapper extends BaseFuelWrapper
{
    protected List<ItemStack> inputs;
    protected int maxEnergy;
    
    public EnervationFuelWrapper(final IGuiHelper guiHelper, final ItemStack fuel, final int energy) {
        this(guiHelper, fuel, energy, 0);
    }
    
    public EnervationFuelWrapper(final IGuiHelper guiHelper, final ItemStack fuel, final int energy, final int maxEnergy) {
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        recipeInputs.add(fuel);
        this.inputs = recipeInputs;
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(6);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.durationFill = guiHelper.createAnimatedDrawable(progressDrawable, Math.max(1, energy / TileDynamoEnervation.basePower), IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        super.drawInfo(minecraft, recipeWidth, recipeHeight, mouseX, mouseY);
        if (this.maxEnergy > 0) {
            minecraft.field_71466_p.func_78276_b(StringHelper.formatNumber((long)this.maxEnergy) + " RF", 96, 10 + (recipeHeight - 9) / 2, 13631488);
        }
    }
}
