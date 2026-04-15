// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics.gui.analyst;

import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import binnie.core.gui.controls.ControlToleranceBar;
import java.util.Iterator;
import java.util.List;
import forestry.api.genetics.EnumTolerance;
import java.util.EnumSet;
import java.util.ArrayList;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import binnie.botany.blocks.BlockSoil;
import binnie.botany.modules.ModuleGardening;
import binnie.botany.api.gardening.EnumAcidity;
import binnie.core.genetics.Tolerance;
import binnie.botany.api.gardening.EnumMoisture;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.util.I18N;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.genetics.IFlower;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageSoil extends Control implements ITitledWidget
{
    public AnalystPageSoil(final IWidget parent, final IArea area, final IFlower flower) {
        super(parent, area);
        this.setColor(6697728);
        final EnumMoisture moisture = flower.getGenome().getPrimary().getMoisture();
        final EnumTolerance moistureTol = flower.getGenome().getToleranceMoisture();
        final EnumAcidity pH = flower.getGenome().getPrimary().getPH();
        final EnumTolerance pHTol = flower.getGenome().getTolerancePH();
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.soil.tolerance.moisture"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        this.createMoisture(this, (this.getWidth() - 100) / 2, y, 100, 10, moisture, moistureTol);
        y += 16;
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.soil.tolerance.ph"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        this.createAcidity(this, (this.getWidth() - 100) / 2, y, 100, 10, pH, pHTol);
        y += 16;
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.soil.recommended"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        EnumMoisture recomMoisture = EnumMoisture.NORMAL;
        final boolean canTolNormal = Tolerance.canTolerate(moisture, EnumMoisture.NORMAL, moistureTol);
        final boolean canTolDamp = Tolerance.canTolerate(moisture, EnumMoisture.DAMP, moistureTol);
        final boolean canTolDry = Tolerance.canTolerate(moisture, EnumMoisture.DRY, moistureTol);
        if (canTolNormal) {
            if (canTolDamp && !canTolDry) {
                recomMoisture = EnumMoisture.DAMP;
            }
            else if (canTolDry && !canTolDamp) {
                recomMoisture = EnumMoisture.DRY;
            }
        }
        else {
            if (canTolDamp) {
                recomMoisture = EnumMoisture.DAMP;
            }
            if (canTolDry) {
                recomMoisture = EnumMoisture.DRY;
            }
        }
        EnumAcidity recomPH = EnumAcidity.NEUTRAL;
        final boolean canTolNeutral = Tolerance.canTolerate(pH, EnumAcidity.NEUTRAL, pHTol);
        final boolean canTolAcid = Tolerance.canTolerate(pH, EnumAcidity.ACID, pHTol);
        final boolean canTolAlkaline = Tolerance.canTolerate(pH, EnumAcidity.ALKALINE, pHTol);
        if (canTolNeutral) {
            if (canTolAcid && !canTolAlkaline) {
                recomPH = EnumAcidity.ACID;
            }
            else if (canTolAlkaline && !canTolAcid) {
                recomPH = EnumAcidity.ALKALINE;
            }
        }
        else {
            if (canTolAcid) {
                recomPH = EnumAcidity.ACID;
            }
            if (canTolAlkaline) {
                recomPH = EnumAcidity.ALKALINE;
            }
        }
        final ItemStack stack = new ItemStack((Block)ModuleGardening.soil, 1, BlockSoil.getMeta(recomPH, recomMoisture));
        final ControlItemDisplay recomSoil = new ControlItemDisplay(this, (this.getWidth() - 24) / 2, y, 24);
        recomSoil.setItemStack(stack);
        recomSoil.setTooltip();
        y += 32;
        new ControlText(this, new Area(4, y, this.getWidth() - 8, 14), I18N.localise("genetics.gui.analyst.soil.other"), TextJustification.MIDDLE_CENTER).setColor(this.getColor());
        y += 12;
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        for (final EnumAcidity a : EnumSet.range(EnumAcidity.ACID, EnumAcidity.ALKALINE)) {
            for (final EnumMoisture b : EnumSet.range(EnumMoisture.DRY, EnumMoisture.DAMP)) {
                if (Tolerance.canTolerate(pH, a, pHTol) && Tolerance.canTolerate(moisture, b, moistureTol) && (a != recomPH || b != recomMoisture)) {
                    stacks.add(new ItemStack((Block)ModuleGardening.soil, 1, BlockSoil.getMeta(a, b)));
                }
            }
        }
        final int soilListWidth = 17 * stacks.size() - 1;
        final int soilListX = (this.getWidth() - soilListWidth) / 2;
        int t = 0;
        for (final ItemStack soilStack : stacks) {
            final ControlItemDisplay display = new ControlItemDisplay(this, soilListX + 17 * t++, y);
            display.setItemStack(soilStack);
            display.setTooltip();
        }
    }
    
    protected void createMoisture(final IWidget parent, final int x, final int y, final int w, final int h, final EnumMoisture value, final EnumTolerance tol) {
        new MoistureBar(parent, x, y, w, h).setValues(value, tol);
    }
    
    protected void createAcidity(final IWidget parent, final int x, final int y, final int w, final int h, final EnumAcidity value, final EnumTolerance tol) {
        new AcidityBar(parent, x, y, w, h).setValues(value, tol);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.soil.title");
    }
    
    private static class MoistureBar extends ControlToleranceBar<EnumMoisture>
    {
        public MoistureBar(final IWidget parent, final int x, final int y, final int w, final int h) {
            super(parent, x, y, w, h, EnumMoisture.class);
        }
        
        @Override
        protected String getName(final EnumMoisture value) {
            return EnumHelper.getLocalisedName(value, false);
        }
        
        @Override
        protected int getColour(final EnumMoisture value) {
            return (new int[] { 13434828, 6737151, 3368703 })[value.ordinal()];
        }
    }
    
    private static class AcidityBar extends ControlToleranceBar<EnumAcidity>
    {
        public AcidityBar(final IWidget parent, final int x, final int y, final int w, final int h) {
            super(parent, x, y, w, h, EnumAcidity.class);
        }
        
        @Override
        protected String getName(final EnumAcidity value) {
            return EnumHelper.getLocalisedName(value, false);
        }
        
        @Override
        protected int getColour(final EnumAcidity value) {
            return (new int[] { 16711782, 65280, 26367 })[value.ordinal()];
        }
    }
}
