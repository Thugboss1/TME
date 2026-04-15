// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.ingredient;

import net.minecraft.client.gui.FontRenderer;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidStack;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import hellfirepvp.modularmachinery.common.base.Mods;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.Optional;
import mekanism.client.jei.gas.GasStackRenderer;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.plugins.vanilla.ingredients.fluid.FluidStackRenderer;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class HybridFluidRenderer<T extends HybridFluid> implements IIngredientRenderer<T>
{
    private FluidStackRenderer fluidStackRenderer;
    private IIngredientRenderer gasRenderer;
    
    public HybridFluidRenderer() {
        this.fluidStackRenderer = null;
        this.gasRenderer = null;
    }
    
    public HybridFluidRenderer<T> copyPrepareFluidRender(final int width, final int height, final int capacityMb, final boolean showCapacity, @Nullable final IDrawable overlay) {
        final HybridFluidRenderer<T> copy = new HybridFluidRenderer<T>();
        copy.fluidStackRenderer = new FluidStackRenderer(capacityMb, showCapacity, width, height, overlay);
        copy.gasRenderer = this.gasRenderer;
        return copy;
    }
    
    @Optional.Method(modid = "mekanism")
    public HybridFluidRenderer<T> copyPrepareGasRender(final int width, final int height, final int capacityMb, final boolean showCapacity, @Nullable final IDrawable overlay) {
        final HybridFluidRenderer<T> copy = new HybridFluidRenderer<T>();
        copy.gasRenderer = (IIngredientRenderer)new GasStackRenderer(capacityMb, showCapacity, width, height, overlay);
        copy.fluidStackRenderer = this.fluidStackRenderer;
        return copy;
    }
    
    public void render(@Nonnull final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final T ingredient) {
        if (Mods.MEKANISM.isPresent() && this.attemptRenderGas(minecraft, xPosition, yPosition, ingredient)) {
            return;
        }
        IIngredientRenderer<FluidStack> fluidRenderer = (IIngredientRenderer<FluidStack>)this.fluidStackRenderer;
        if (fluidRenderer == null) {
            fluidRenderer = (IIngredientRenderer<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientRenderer((Class)FluidStack.class);
        }
        fluidRenderer.render(minecraft, xPosition, yPosition, (Object)((ingredient == null) ? null : ingredient.asFluidStack()));
    }
    
    @Optional.Method(modid = "mekanism")
    private boolean attemptRenderGas(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final T ingredient) {
        if (ingredient == null) {
            return false;
        }
        if (ingredient instanceof HybridFluidGas) {
            this.redirectRenderGasStack(minecraft, xPosition, yPosition, (HybridFluidGas)ingredient);
            return true;
        }
        return false;
    }
    
    @Optional.Method(modid = "mekanism")
    private void redirectRenderGasStack(final Minecraft minecraft, final int x, final int y, @Nonnull final HybridFluidGas ingredient) {
        IIngredientRenderer<GasStack> gasRenderer = (IIngredientRenderer<GasStack>)this.gasRenderer;
        if (gasRenderer == null) {
            gasRenderer = (IIngredientRenderer<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientRenderer((Class)GasStack.class);
        }
        gasRenderer.render(minecraft, x, y, (Object)ingredient.asGasStack());
    }
    
    public List<String> getTooltip(final Minecraft minecraft, final T ingredient, final ITooltipFlag tooltipFlag) {
        if (Mods.MEKANISM.isPresent()) {
            final List<String> tooltip = this.attemptGetTooltip(minecraft, ingredient, tooltipFlag);
            if (tooltip != null) {
                return tooltip;
            }
        }
        final FluidStack f = ingredient.asFluidStack();
        if (f == null) {
            return Lists.newArrayList();
        }
        IIngredientRenderer<FluidStack> fluidStackRenderer = (IIngredientRenderer<FluidStack>)this.fluidStackRenderer;
        if (fluidStackRenderer == null) {
            fluidStackRenderer = (IIngredientRenderer<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientRenderer((Class)FluidStack.class);
        }
        return fluidStackRenderer.getTooltip(minecraft, (Object)f, tooltipFlag);
    }
    
    @Optional.Method(modid = "mekanism")
    private List<String> attemptGetTooltip(final Minecraft minecraft, final T ingredient, final ITooltipFlag tooltipFlag) {
        if (ingredient instanceof HybridFluidGas) {
            IIngredientRenderer<GasStack> gasStackRenderer = (IIngredientRenderer<GasStack>)this.gasRenderer;
            if (gasStackRenderer == null) {
                gasStackRenderer = (IIngredientRenderer<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientRenderer((Class)GasStack.class);
            }
            return gasStackRenderer.getTooltip(minecraft, (Object)((HybridFluidGas)ingredient).asGasStack(), tooltipFlag);
        }
        return null;
    }
    
    public FontRenderer getFontRenderer(final Minecraft minecraft, final T ingredient) {
        return minecraft.field_71466_p;
    }
}
