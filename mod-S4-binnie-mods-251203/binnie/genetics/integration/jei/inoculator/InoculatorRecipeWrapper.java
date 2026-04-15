// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.inoculator;

import binnie.genetics.item.GeneticLiquid;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.commons.lang3.time.DurationFormatUtils;
import java.awt.Color;
import java.text.NumberFormat;
import net.minecraftforge.client.MinecraftForgeClient;
import binnie.genetics.machine.inoculator.InoculatorLogic;
import binnie.genetics.machine.splicer.SplicerLogic;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.Arrays;
import mezz.jei.api.ingredients.IIngredients;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class InoculatorRecipeWrapper implements IRecipeWrapper
{
    private static final FluidStack BACTERIA_VECTOR;
    private final ItemStack inputSerum;
    private final ItemStack wildcardTarget;
    private final boolean splicer;
    @Nullable
    private Map<Integer, ? extends IGuiIngredient<ItemStack>> currentIngredients;
    
    public InoculatorRecipeWrapper(final ItemStack inputSerum, final ItemStack wildcardTarget) {
        this(inputSerum, wildcardTarget, false);
    }
    
    protected InoculatorRecipeWrapper(final ItemStack inputSerum, final ItemStack wildcardTarget, final boolean splicer) {
        this.inputSerum = inputSerum;
        this.wildcardTarget = wildcardTarget;
        this.splicer = splicer;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)Arrays.asList(this.inputSerum, this.wildcardTarget));
        ingredients.setOutput((Class)ItemStack.class, (Object)this.wildcardTarget);
        if (!this.splicer) {
            ingredients.setInput((Class)FluidStack.class, (Object)InoculatorRecipeWrapper.BACTERIA_VECTOR);
        }
    }
    
    public void setCurrentIngredients(final Map<Integer, ? extends IGuiIngredient<ItemStack>> currentIngredients) {
        this.currentIngredients = currentIngredients;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.currentIngredients == null) {
            return;
        }
        ItemStack inputSerum = null;
        ItemStack targetStack = null;
        IGuiIngredient<ItemStack> guiIngredient = (IGuiIngredient<ItemStack>)this.currentIngredients.get(0);
        if (guiIngredient != null) {
            inputSerum = (ItemStack)guiIngredient.getDisplayedIngredient();
        }
        guiIngredient = (IGuiIngredient<ItemStack>)this.currentIngredients.get(1);
        if (guiIngredient != null) {
            targetStack = (ItemStack)guiIngredient.getDisplayedIngredient();
        }
        if (inputSerum != null && targetStack != null) {
            int power;
            int processTicks;
            if (this.splicer) {
                final int numGenes = SplicerLogic.getGenesToUse(inputSerum, targetStack);
                power = SplicerLogic.getProcessEnergy(numGenes);
                processTicks = SplicerLogic.getProcessLength(numGenes);
            }
            else {
                power = InoculatorLogic.getProcessBaseEnergy(inputSerum);
                processTicks = InoculatorLogic.getProcessLength(inputSerum);
            }
            final NumberFormat decimalFormat = NumberFormat.getIntegerInstance(MinecraftForgeClient.getLocale());
            final String powerString = decimalFormat.format(power) + " RF";
            final int xPower = 15 + (recipeWidth - minecraft.field_71466_p.func_78256_a(powerString)) / 2;
            minecraft.field_71466_p.func_78276_b(powerString, xPower, 5, Color.gray.getRGB());
            final String processTime = DurationFormatUtils.formatDurationWords((long)(processTicks * 1000 / 20), true, true);
            final int xTime = 15 + (recipeWidth - minecraft.field_71466_p.func_78256_a(processTime)) / 2;
            minecraft.field_71466_p.func_78276_b(processTime, xTime, 45, Color.gray.getRGB());
        }
    }
    
    public ItemStack getInputSerum() {
        return this.inputSerum;
    }
    
    public ItemStack getWildcardTarget() {
        return this.wildcardTarget;
    }
    
    static {
        BACTERIA_VECTOR = GeneticLiquid.BacteriaVector.get(15);
    }
}
