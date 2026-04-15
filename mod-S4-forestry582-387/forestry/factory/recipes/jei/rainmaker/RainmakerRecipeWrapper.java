// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.rainmaker;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.Translator;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.Collections;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.fuels.RainSubstrate;
import mezz.jei.api.recipe.IRecipeWrapper;

public class RainmakerRecipeWrapper implements IRecipeWrapper
{
    private final RainSubstrate substrate;
    
    public RainmakerRecipeWrapper(final RainSubstrate substrate) {
        this.substrate = substrate;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, (List)Collections.singletonList(this.substrate.getItem()));
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_78276_b(this.getEffectString(), 24, 0, Color.darkGray.getRGB());
        final String speed = Translator.translateToLocalFormatted("for.jei.rainmaker.speed", this.substrate.getSpeed());
        minecraft.field_71466_p.func_78276_b(speed, 24, 10, Color.gray.getRGB());
        if (!this.substrate.isReverse()) {
            final String duration = Translator.translateToLocalFormatted("for.jei.rainmaker.duration", this.substrate.getDuration());
            minecraft.field_71466_p.func_78276_b(duration, 24, 20, Color.gray.getRGB());
        }
    }
    
    private String getEffectString() {
        if (this.substrate.isReverse()) {
            return Translator.translateToLocal("for.jei.rainmaker.stops.rain");
        }
        return Translator.translateToLocal("for.jei.rainmaker.causes.rain");
    }
}
