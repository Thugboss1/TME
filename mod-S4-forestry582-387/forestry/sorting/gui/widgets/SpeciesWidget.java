// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui.widgets;

import java.util.Collection;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.gui.GuiForestry;
import forestry.core.utils.SoundUtil;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.TextureManager;
import forestry.api.genetics.IFilterLogic;
import net.minecraft.client.Minecraft;
import forestry.core.gui.GuiUtil;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IBreedingTracker;
import java.util.Iterator;
import net.minecraft.world.World;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.core.gui.widgets.WidgetManager;
import forestry.sorting.gui.GuiGeneticFilter;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableMap;
import forestry.api.genetics.IAlleleSpecies;
import forestry.sorting.gui.ISelectableProvider;
import forestry.core.gui.widgets.Widget;

public class SpeciesWidget extends Widget implements ISelectableProvider<IAlleleSpecies>
{
    private static final ImmutableMap<IAlleleSpecies, ItemStack> ITEMS;
    private final ImmutableSet<IAlleleSpecies> entries;
    private final EnumFacing facing;
    private final int index;
    private final boolean active;
    private final GuiGeneticFilter gui;
    
    public SpeciesWidget(final WidgetManager manager, final int xPos, final int yPos, final EnumFacing facing, final int index, final boolean active, final GuiGeneticFilter gui) {
        super(manager, xPos, yPos);
        this.facing = facing;
        this.index = index;
        this.active = active;
        this.gui = gui;
        final ImmutableSet.Builder<IAlleleSpecies> entries = (ImmutableSet.Builder<IAlleleSpecies>)ImmutableSet.builder();
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            final IBreedingTracker tracker = root.getBreedingTracker((World)manager.minecraft.field_71441_e, manager.minecraft.field_71439_g.func_146103_bH());
            for (final String uid : tracker.getDiscoveredSpecies()) {
                final IAllele allele = AlleleManager.alleleRegistry.getAllele(uid);
                if (allele instanceof IAlleleSpecies) {
                    final IAlleleSpecies species = (IAlleleSpecies)allele;
                    entries.add((Object)species);
                }
            }
        }
        this.entries = (ImmutableSet<IAlleleSpecies>)entries.build();
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        final int x = this.xPos + startX;
        final int y = this.yPos + startY;
        final IFilterLogic logic = this.gui.getLogic();
        final IAlleleSpecies allele = (IAlleleSpecies)logic.getGenomeFilter(this.facing, this.index, this.active);
        if (allele != null) {
            GuiUtil.drawItemStack(this.manager.gui, (ItemStack)SpeciesWidget.ITEMS.getOrDefault((Object)allele, (Object)ItemStack.field_190927_a), x, y);
        }
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        if (this.gui.selection.isSame(this)) {
            textureManager.func_110577_a(SelectionWidget.TEXTURE);
            this.gui.func_73729_b(x - 1, y - 1, 212, 0, 18, 18);
        }
    }
    
    public ImmutableSet<IAlleleSpecies> getEntries() {
        return this.entries;
    }
    
    @Override
    public void onSelect(@Nullable final IAlleleSpecies selectable) {
        final IFilterLogic logic = this.gui.getLogic();
        if (logic.setGenomeFilter(this.facing, this.index, this.active, selectable)) {
            logic.sendToServer(this.facing, (short)this.index, this.active, selectable);
        }
        if (this.gui.selection.isSame(this)) {
            this.gui.onModuleClick((ISelectableProvider<Object>)this);
        }
        SoundUtil.playButtonClick();
    }
    
    @Override
    public void draw(final GuiForestry gui, final IAlleleSpecies selectable, final int x, final int y) {
        GuiUtil.drawItemStack(gui, (ItemStack)SpeciesWidget.ITEMS.getOrDefault((Object)selectable, (Object)ItemStack.field_190927_a), x, y);
    }
    
    @Override
    public String getName(final IAlleleSpecies selectable) {
        return selectable.getAlleleName();
    }
    
    @Nullable
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final IFilterLogic logic = this.gui.getLogic();
        final IAlleleSpecies allele = (IAlleleSpecies)logic.getGenomeFilter(this.facing, this.index, this.active);
        if (allele == null) {
            return null;
        }
        final ToolTip tooltip = new ToolTip();
        tooltip.add(this.getName(allele));
        return tooltip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        final ItemStack stack = this.gui.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
        if (!stack.func_190926_b()) {
            final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(stack);
            if (individual != null) {
                final IGenome genome = individual.getGenome();
                this.onSelect((mouseButton == 0) ? genome.getPrimary() : genome.getSecondary());
                return;
            }
        }
        if (mouseButton == 1) {
            this.onSelect(null);
        }
        else {
            SoundUtil.playButtonClick();
            this.gui.onModuleClick((ISelectableProvider<Object>)this);
        }
    }
    
    private static ImmutableMap<IAlleleSpecies, ItemStack> createEntries() {
        final ImmutableMap.Builder<IAlleleSpecies, ItemStack> entries = (ImmutableMap.Builder<IAlleleSpecies, ItemStack>)ImmutableMap.builder();
        for (final ISpeciesRoot root : AlleleManager.alleleRegistry.getSpeciesRoot().values()) {
            for (final IIndividual individual : root.getIndividualTemplates()) {
                final IAlleleSpecies species = individual.getGenome().getPrimary();
                final ItemStack itemStack = root.getMemberStack(root.templateAsIndividual(root.getTemplate(species)), root.getIconType());
                entries.put((Object)species, (Object)itemStack);
            }
        }
        return (ImmutableMap<IAlleleSpecies, ItemStack>)entries.build();
    }
    
    static {
        ITEMS = createEntries();
    }
}
