// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics.gui.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.util.ForestryRecipeUtil;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.gui.controls.ControlText;
import binnie.core.util.TimeUtil;
import forestry.apiculture.ModuleApiculture;
import binnie.core.gui.geometry.CraftGUIUtil;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import forestry.api.apiculture.IBeeGenome;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlFluidDisplay;
import binnie.core.util.FluidStackUtil;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import java.util.Collection;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import binnie.core.util.UniqueItemStackSet;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import binnie.extrabees.ExtraBees;
import binnie.core.util.I18N;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.core.BinnieCore;
import forestry.api.apiculture.BeeManager;
import binnie.genetics.api.analyst.IAnalystManager;
import forestry.api.apiculture.IBee;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageBeeProducts extends Control implements ITitledWidget
{
    public AnalystPageBeeProducts(final IWidget parent, final IArea area, final IBee ind, final IAnalystManager analystManager) {
        super(parent, area);
        this.setColor(13382400);
        final IBeeGenome genome = ind.getGenome();
        final float speed = genome.getSpeed();
        final float modeSpeed = BeeManager.beeRoot.getBeekeepingMode(BinnieCore.getBinnieProxy().getWorld()).getBeeModifier().getProductionModifier(genome, 1.0f);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.products.rate") + ": " + ExtraBees.beeBreedingSystem.getAlleleName((IChromosomeType)EnumBeeChromosome.SPEED, ind.getGenome().getActiveAllele((IChromosomeType)EnumBeeChromosome.SPEED))).setColor(this.getColor());
        y += 20;
        final Collection<ItemStack> refinedProducts = new UniqueItemStackSet();
        final Collection<ItemStack> productList = new UniqueItemStackSet();
        final Collection<ItemStack> specialtyList = new UniqueItemStackSet();
        Map<ItemStack, Float> products = new HashMap<ItemStack, Float>();
        products.putAll(genome.getPrimary().getProductChances());
        products.putAll(genome.getSecondary().getProductChances());
        if (!products.isEmpty()) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.products.natural")).setColor(this.getColor());
            y += 12;
            for (final Map.Entry<ItemStack, Float> entry : products.entrySet()) {
                if (!productList.add(entry.getKey())) {
                    continue;
                }
                refinedProducts.addAll((Collection<? extends ItemStack>)analystManager.getAllProducts(entry.getKey()));
                this.createProductEntry(entry.getKey(), entry.getValue(), y, speed * modeSpeed);
                y += 18;
            }
            y += 12;
        }
        products = genome.getPrimary().getSpecialtyChances();
        if (!products.isEmpty()) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.products.specialty")).setColor(this.getColor());
            y += 12;
            for (final Map.Entry<ItemStack, Float> entry : products.entrySet()) {
                refinedProducts.addAll((Collection<? extends ItemStack>)analystManager.getAllProducts(entry.getKey()));
                this.createProductEntry(entry.getKey(), entry.getValue(), y, speed * modeSpeed);
                y += 18;
            }
            y += 12;
        }
        new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.products.refined")).setColor(this.getColor());
        y += 12;
        Collection<ItemStack> level2Products = new UniqueItemStackSet();
        for (final ItemStack stack : refinedProducts) {
            level2Products.addAll((Collection<? extends ItemStack>)analystManager.getAllProducts(stack));
        }
        refinedProducts.addAll(level2Products);
        level2Products = new UniqueItemStackSet();
        for (final ItemStack stack : refinedProducts) {
            level2Products.addAll((Collection<? extends ItemStack>)analystManager.getAllProducts(stack));
        }
        refinedProducts.addAll(level2Products);
        final NonNullList<FluidStack> allFluids = analystManager.getAllFluidsFromItems(refinedProducts);
        final int maxBiomePerLine = (int)((this.getWidth() + 2.0f - 16.0f) / 18.0f);
        final int biomeListX = (this.getWidth() - (Math.min(maxBiomePerLine, allFluids.size() + refinedProducts.size()) * 18 - 2)) / 2;
        int dx = 0;
        int dy = 0;
        for (final ItemStack soilStack : refinedProducts) {
            if (dx >= 18 * maxBiomePerLine) {
                dx = 0;
                dy += 18;
            }
            final ControlItemDisplay display = new ControlItemDisplay(this, biomeListX + dx, y + dy);
            display.setItemStack(soilStack);
            display.setTooltip();
            dx += 18;
        }
        for (final FluidStack fluidStack : allFluids) {
            if (dx >= 18 * maxBiomePerLine) {
                dx = 0;
                dy += 18;
            }
            final ItemStack container = FluidStackUtil.getContainer(fluidStack);
            if (container == null) {
                final ControlFluidDisplay display2 = new ControlFluidDisplay(this, biomeListX + dx, y + dy);
                display2.setFluidStack(fluidStack);
                display2.setTooltip();
            }
            else {
                final ControlItemDisplay display3 = new ControlItemDisplay(this, biomeListX + dx, y + dy);
                display3.setItemStack(container);
                display3.setTooltip();
            }
            dx += 18;
        }
        this.setSize(new Point(this.getWidth(), y + dy + 18 + 8));
    }
    
    private void createProductEntry(final ItemStack key, final Float value, final int y, final float speed) {
        final ControlItemDisplay item = new BeeProductItem(this, y, key);
        item.setTooltip();
        final ControlText textWidget = new ControlTextCentered(this, y + 4, "");
        textWidget.setColor(this.getColor());
        CraftGUIUtil.moveWidget(textWidget, new Point(12, 0));
        item.setItemStack(key);
        final int time = (int)(ModuleApiculture.ticksPerBeeWorkCycle * 100.0 / (speed * value));
        textWidget.setValue(I18N.localise("genetics.gui.analyst.products.every") + ' ' + TimeUtil.getTimeString(time));
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.products.title");
    }
    
    private static class BeeProductItem extends ControlItemDisplay
    {
        private final ItemStack key;
        
        public BeeProductItem(final AnalystPageBeeProducts analystPageBeeProducts, final int y, final ItemStack key) {
            super(analystPageBeeProducts, 16, y);
            this.key = key;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
            super.getTooltip(tooltip, tooltipFlag);
            final NonNullList<ItemStack> centrifugeProducts = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            ForestryRecipeUtil.getCentrifugeOutputs(this.key, centrifugeProducts);
            if (!centrifugeProducts.isEmpty()) {
                tooltip.add(I18N.localise("genetics.gui.analyst.products.centrifuges") + ": ");
                for (final ItemStack prod : centrifugeProducts) {
                    final NBTTagCompound nbt = new NBTTagCompound();
                    prod.func_77955_b(nbt);
                    tooltip.add(prod, prod.func_82833_r());
                }
            }
            final NonNullList<ItemStack> squeezerProducts = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            ForestryRecipeUtil.getSqueezerOutputs(this.key, squeezerProducts);
            if (!squeezerProducts.isEmpty()) {
                tooltip.add(I18N.localise("genetics.gui.analyst.products.squeezes") + ": ");
                for (final ItemStack prod2 : squeezerProducts) {
                    final NBTTagCompound nbt2 = new NBTTagCompound();
                    prod2.func_77955_b(nbt2);
                    tooltip.add(prod2, prod2.func_82833_r());
                }
            }
        }
    }
}
