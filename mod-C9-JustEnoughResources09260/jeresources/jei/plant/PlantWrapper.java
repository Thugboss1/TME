// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.plant;

import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCrops;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import jeresources.api.drop.PlantDrop;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.block.state.IBlockState;
import jeresources.entry.PlantEntry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PlantWrapper implements IRecipeWrapper, ITooltipCallback<ItemStack>
{
    private final PlantEntry plantEntry;
    private IBlockState state;
    private long timer;
    private static final int TICKS = 1000;
    
    public PlantWrapper(final PlantEntry entry) {
        this.timer = -1L;
        this.plantEntry = entry;
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)this.plantEntry.getPlantItemStack());
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.plantEntry.getLootDropStacks());
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        RenderHelper.renderBlock(this.getFarmland(), 26.0f, 50.0f, -10.0f, 20.0f, 0.4f);
        RenderHelper.renderBlock(this.getBlockState(), 26.0f, 32.0f, 10.0f, 20.0f, 0.4f);
    }
    
    public void onTooltip(final int slotIndex, final boolean input, final ItemStack ingredient, final List<String> tooltip) {
        if (!input) {
            tooltip.add(this.getChanceString(ingredient));
        }
    }
    
    public float getChance(final ItemStack itemStack) {
        final PlantDrop drop = this.plantEntry.getDrop(itemStack);
        switch (drop.getDropKind()) {
            case chance: {
                return drop.getChance();
            }
            case weight: {
                return drop.getWeight() / (float)this.plantEntry.getTotalWeight();
            }
            case minMax: {
                return Float.NaN;
            }
            default: {
                return 0.0f;
            }
        }
    }
    
    public int[] getMinMax(final ItemStack itemStack) {
        final PlantDrop drop = this.plantEntry.getDrop(itemStack);
        return new int[] { drop.getMinDrop(), drop.getMaxDrop() };
    }
    
    private String getChanceString(final ItemStack itemStack) {
        final float chance = this.getChance(itemStack);
        String toPrint;
        if (Float.isNaN(chance)) {
            final int[] minMax = this.getMinMax(itemStack);
            toPrint = minMax[0] + ((minMax[0] == minMax[1]) ? "" : (" - " + minMax[1]));
        }
        else {
            toPrint = String.format("%2.2f", chance * 100.0f).replace(",", ".") + "%";
        }
        return toPrint;
    }
    
    private IBlockState getBlockState() {
        if (this.plantEntry.getPlant() != null) {
            if (this.timer == -1L) {
                this.timer = System.currentTimeMillis() + 1000L;
            }
            if (this.state == null) {
                this.state = this.plantEntry.getPlant().getPlant((IBlockAccess)null, (BlockPos)null);
            }
            if (System.currentTimeMillis() > this.timer) {
                this.state = this.state.func_177231_a((IProperty)BlockCrops.field_176488_a);
                this.timer = System.currentTimeMillis() + 1000L;
            }
            return this.state;
        }
        return Block.func_149634_a(this.plantEntry.getPlantItemStack().func_77973_b()).func_176203_a(this.plantEntry.getPlantItemStack().func_77952_i());
    }
    
    private IBlockState getFarmland() {
        if (this.plantEntry.getSoil() != null) {
            return this.plantEntry.getSoil();
        }
        return Blocks.field_150458_ak.func_176223_P();
    }
}
