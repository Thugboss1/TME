// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffect;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.client.gui.GuiFusionCraftingCore;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.resources.I18n;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.LinkedList;
import mezz.jei.api.gui.ITickTimer;
import java.util.List;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import com.brandon3055.brandonscore.client.gui.effects.GuiEffectRenderer;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class FusionRecipeWrapper extends BlankRecipeWrapper
{
    private GuiEffectRenderer effectRenderer;
    public final IFusionRecipe recipe;
    private final List inputs;
    private int timeout;
    private int xSize;
    private int ySize;
    private int lastTick;
    private ITickTimer timer;
    
    public FusionRecipeWrapper(final IFusionRecipe recipe) {
        this.effectRenderer = new GuiEffectRenderer();
        this.inputs = new LinkedList();
        this.timeout = 0;
        this.xSize = 164;
        this.ySize = 111;
        this.lastTick = 0;
        this.recipe = recipe;
        this.inputs.add(recipe.getRecipeCatalyst());
        for (final Object o : recipe.getRecipeIngredients()) {
            if (o instanceof Item) {
                this.inputs.add(new ItemStack((Item)o));
            }
            else if (o instanceof Block) {
                this.inputs.add(new ItemStack((Block)o));
            }
            else {
                this.inputs.add(o);
            }
        }
        this.timer = DEJEIPlugin.jeiHelpers.getGuiHelper().createTickTimer(1000000, 1000000, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> list = DEJEIPlugin.jeiHelpers.getStackHelper().expandRecipeItemStackInputs(this.inputs);
        ingredients.setInputLists((Class)ItemStack.class, (List)list);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.recipe.getRecipeOutput(ItemStack.field_190927_a));
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.timeout = 0;
        if (minecraft.field_71466_p != null) {
            final int tier = this.recipe.getRecipeTier();
            final int colour = (tier == 0) ? 5263615 : ((tier == 1) ? 8388863 : ((tier == 2) ? 16737792 : 5263440));
            GuiHelper.drawCenteredString(minecraft.field_71466_p, I18n.func_135052_a("gui.jeiFusion.tier." + this.recipe.getRecipeTier(), new Object[0]), this.xSize / 2, 5, colour, false);
            GuiHelper.drawCenteredString(minecraft.field_71466_p, I18n.func_135052_a("generic.de.energyCost.txt", new Object[0]), this.xSize / 2, this.ySize - 20, 4474111, false);
            GuiHelper.drawCenteredString(minecraft.field_71466_p, Utils.addCommas(this.recipe.getIngredientEnergyCost() * this.recipe.getRecipeIngredients().size()) + "RF", this.xSize / 2, this.ySize - 10, 4500223, false);
        }
        this.drawAnimations(minecraft, recipeWidth, recipeHeight);
    }
    
    public void drawAnimations(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight) {
        if (ClientEventHandler.elapsedTicks != this.lastTick) {
            this.lastTick = ClientEventHandler.elapsedTicks;
            this.tick();
        }
        this.effectRenderer.renderEffects(minecraft.func_184121_ak());
        GuiHelper.drawBorderedRect(this.xSize / 2 - 10, 22, 20, 66, 1, 1090519039, -16711681);
        if (this.recipe.getRecipeIngredients().size() > 16) {
            GuiHelper.drawBorderedRect(1, 6, 18, 100, 1, 1090519039, -5635841);
            GuiHelper.drawBorderedRect(18, 6, 18, 100, 1, 1090519039, -5635841);
            GuiHelper.drawBorderedRect(this.xSize - 20, 6, 18, 100, 1, 1090519039, -5635841);
            GuiHelper.drawBorderedRect(this.xSize - 37, 6, 18, 100, 1, 1090519039, -5635841);
        }
        else {
            GuiHelper.drawBorderedRect(8, 6, 20, 100, 1, 1090519039, -5635841);
            GuiHelper.drawBorderedRect(this.xSize - 28, 6, 20, 100, 1, 1090519039, -5635841);
        }
    }
    
    public void tick() {
        this.effectRenderer.updateEffects();
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        if (world != null) {
            final List ingredients = this.recipe.getRecipeIngredients();
            final int centerX = this.xSize / 2;
            final int centerY = this.ySize / 2;
            for (int i = 0; i < ingredients.size(); ++i) {
                final boolean isLeft = i % 2 == 0;
                final boolean isOdd = ingredients.size() % 2 == 1;
                int sideCount = ingredients.size() / 2;
                if (isOdd && !isLeft) {
                    --sideCount;
                }
                int xPos;
                int yPos;
                if (isLeft) {
                    xPos = centerX - 65;
                    int ySize = 80 / Math.max(sideCount - (isOdd ? 0 : 1), 1);
                    int sideIndex = i / 2;
                    if (sideCount <= 1 && (!isOdd || ingredients.size() == 1)) {
                        sideIndex = 1;
                        ySize = 40;
                    }
                    yPos = centerY - 40 + sideIndex * ySize;
                }
                else {
                    xPos = centerX + 65;
                    int ySize = 80 / Math.max(sideCount - (isOdd ? 0 : 1), 1);
                    int sideIndex = i / 2;
                    if (isOdd) {
                        ++sideCount;
                    }
                    if (sideCount <= 1) {
                        sideIndex = 1;
                        ySize = 40;
                    }
                    yPos = centerY - 40 + sideIndex * ySize;
                }
                if (world.field_73012_v.nextInt(10) == 0) {
                    xPos += (int)(-8.0 + world.field_73012_v.nextDouble() * 16.0);
                    yPos += (int)(-8.0 + world.field_73012_v.nextDouble() * 16.0);
                    final double ty = centerY + (-20.0 + world.field_73012_v.nextDouble() * 40.0);
                    this.effectRenderer.addEffect((GuiEffect)new GuiFusionCraftingCore.EnergyEffect((World)Minecraft.func_71410_x().field_71441_e, xPos, yPos, centerX, ty, 0));
                }
            }
            final double xPos2 = centerX - 8 + world.field_73012_v.nextDouble() * 16.0;
            final double yTop = 27.0 + world.field_73012_v.nextDouble() * 16.0;
            this.effectRenderer.addEffect((GuiEffect)new GuiFusionCraftingCore.EnergyEffect((World)Minecraft.func_71410_x().field_71441_e, xPos2, yTop, centerX, 78.0, 1));
            this.effectRenderer.updateEffects();
        }
        else {
            this.effectRenderer.clearEffects();
        }
    }
    
    public static class Factory implements IRecipeWrapperFactory<IFusionRecipe>
    {
        public IRecipeWrapper getRecipeWrapper(final IFusionRecipe recipe) {
            return (IRecipeWrapper)new FusionRecipeWrapper(recipe);
        }
    }
}
