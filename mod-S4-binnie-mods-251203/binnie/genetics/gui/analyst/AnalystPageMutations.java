// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import binnie.core.Mods;
import binnie.core.integration.extrabees.ExtraBeesIntegration;
import binnie.core.gui.minecraft.EnumColor;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import java.util.List;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IMutation;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import binnie.core.util.I18N;
import binnie.core.genetics.ForestryAllele;
import forestry.api.apiculture.IBee;
import binnie.core.gui.minecraft.Window;
import binnie.core.Binnie;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageMutations extends Control implements ITitledWidget
{
    public AnalystPageMutations(final IWidget parent, final IArea area, final IIndividual ind, final boolean isMaster) {
        super(parent, area);
        this.setColor(3355392);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 18;
        final IBreedingSystem system = Binnie.GENETICS.getSystem(ind.getGenome().getSpeciesRoot());
        final List<IMutation> discovered = system.getDiscoveredMutations(Window.get(this).getWorld(), Window.get(this).getUsername());
        final IAlleleSpecies speciesCurrent = ind.getGenome().getPrimary();
        final Collection<IMutation> resultant = system.getResultantMutations(speciesCurrent);
        final Collection<IMutation> further = system.getFurtherMutations(speciesCurrent);
        if (ind instanceof IBee) {
            final ItemStack hive = this.getHive(speciesCurrent);
            if (speciesCurrent == ForestryAllele.BeeSpecies.Valiant.getAllele()) {
                new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.mutations.bee.natural")).setColor(this.getColor());
                y += 10;
                new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.mutations.bee.hive")).setColor(this.getColor());
                y += 22;
            }
            else if (speciesCurrent == ForestryAllele.BeeSpecies.Monastic.getAllele()) {
                new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.mutations.bee.natural")).setColor(this.getColor());
                y += 10;
                new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.mutations.bee.villager")).setColor(this.getColor());
                y += 22;
            }
            else if (!hive.func_190926_b()) {
                new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.mutations.bee.natural")).setColor(this.getColor());
                y += 10;
                final ControlItemDisplay display = new ControlItemDisplay(this, (this.getWidth() - 16) / 2, y);
                if (speciesCurrent == ForestryAllele.BeeSpecies.Steadfast.getAllele()) {
                    display.addTooltip(I18N.localise("genetics.gui.analyst.mutations.bee.dungeon"));
                }
                else {
                    display.setTooltip();
                }
                display.setItemStack(hive);
                y += 24;
            }
        }
        int ox = (this.getWidth() - 88 - 8) / 2;
        int dx = 0;
        if (!resultant.isEmpty()) {
            if (resultant.size() == 1) {
                ox = (this.getWidth() - 44) / 2;
            }
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.mutations.resultant")).setColor(this.getColor());
            y += 10;
            for (final IMutation mutation : resultant) {
                final float specificChance = this.getSpecificChance(ind, mutation, system);
                if (!isMaster && !this.isKnown(system, mutation)) {
                    new ControlUnknownMutation(this, ox + dx, y, 44, 16);
                }
                else {
                    new ControlResultantMutation(this, ox + dx, y, mutation, specificChance, system, mutation.getAllele0(), mutation.getAllele1());
                }
                dx = 52 - dx;
                if (dx == 0 || resultant.size() == 1) {
                    y += 18;
                }
            }
            if (dx != 0 && resultant.size() != 1) {
                y += 18;
            }
            y += 10;
        }
        ox = (this.getWidth() - 88 - 8) / 2;
        dx = 0;
        if (!further.isEmpty()) {
            if (further.size() == 1) {
                ox = (this.getWidth() - 44) / 2;
            }
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.mutations.further")).setColor(this.getColor());
            y += 10;
            for (final IMutation mutation : further) {
                final IAllele speciesComb = mutation.getPartner((IAllele)speciesCurrent);
                final float specificChance2 = this.getSpecificChance(ind, mutation, system);
                if (!isMaster && !this.isKnown(system, mutation)) {
                    new ControlUnknownMutation(this, ox + dx, y, 44, 16);
                }
                else {
                    new ControlFurtherMutation(this, ox + dx, y, mutation, specificChance2, system, speciesCurrent, (IAlleleSpecies)speciesComb, (IAlleleSpecies)mutation.getTemplate()[0]);
                }
                dx = 52 - dx;
                if (dx == 0 || further.size() == 1) {
                    y += 18;
                }
            }
            if (dx != 0 && further.size() != 1) {
                y += 18;
            }
        }
        y += 8;
        this.setSize(new Point(this.getWidth(), y));
    }
    
    private boolean isKnown(final IBreedingSystem system, final IMutation mutation) {
        return system.getDiscoveredMutations(this.getWindow().getWorld(), this.getWindow().getPlayer().func_146103_bH()).contains(mutation);
    }
    
    private float getSpecificChance(final IIndividual ind, final IMutation mutation, final IBreedingSystem system) {
        return system.getChance(mutation, this.getWindow().getPlayer(), mutation.getAllele0(), mutation.getAllele1());
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.mutations.title");
    }
    
    protected EnumColor getMutationColour(final float percent) {
        if (percent >= 20.0f) {
            return EnumColor.DARK_GREEN;
        }
        if (percent >= 15.0f) {
            return EnumColor.GREEN;
        }
        if (percent >= 10.0f) {
            return EnumColor.YELLOW;
        }
        if (percent >= 5.0f) {
            return EnumColor.GOLD;
        }
        if (percent > 0.0f) {
            return EnumColor.RED;
        }
        return EnumColor.DARK_RED;
    }
    
    protected ItemStack getHive(final IAlleleSpecies speciesCurrent) {
        if (ExtraBeesIntegration.isLoaded()) {
            final ItemStack hive = ExtraBeesIntegration.getHive(speciesCurrent);
            if (!hive.func_190926_b()) {
                return hive;
            }
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Forest.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 1);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Meadows.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 2);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Modest.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 3);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Tropical.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 4);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Ended.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 5);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Wintry.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 6);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Marshy.getAllele()) {
            return new ItemStack(Mods.Forestry.block("beehives"), 1, 7);
        }
        if (speciesCurrent == ForestryAllele.BeeSpecies.Steadfast.getAllele()) {
            return new ItemStack((Block)Blocks.field_150486_ae);
        }
        return ItemStack.field_190927_a;
    }
    
    static class ControlUnknownMutation extends Control
    {
        public ControlUnknownMutation(final IWidget parent, final int x, final int y, final int w, final int h) {
            super(parent, x, y, w, h);
            this.addAttribute(Attribute.MOUSE_OVER);
            this.addTooltip(I18N.localise("genetics.gui.analyst.mutations.unknown.tooltip"));
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            RenderUtil.drawText(this.getArea(), TextJustification.MIDDLE_CENTER, I18N.localise("genetics.gui.analyst.mutations.unknown"), 11184810);
        }
    }
}
