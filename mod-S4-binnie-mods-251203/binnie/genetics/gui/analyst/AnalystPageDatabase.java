// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.api.gui.events.Event;
import binnie.core.gui.events.EventMouse;
import binnie.core.gui.controls.ControlIndividualDisplay;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.scroll.IControlScrollable;
import binnie.core.gui.controls.scroll.ControlScrollBar;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import java.util.Objects;
import binnie.core.gui.controls.ControlTextEdit;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.controls.listbox.ControlListBox;
import java.util.ArrayList;
import binnie.core.util.I18N;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.window.Panel;
import binnie.core.gui.minecraft.MinecraftGUI;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageDatabase extends Control implements ITitledWidget
{
    private final ControlScrollableContent scroll;
    private final boolean master;
    
    public AnalystPageDatabase(final IWidget parent, final IArea area, final IBreedingSystem system, final boolean master) {
        super(parent, area);
        this.master = master;
        this.setColor(getColor(system));
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        new SpeciesSearch(this, y, system);
        y += 22;
        new Panel(this, 3, y - 1, this.getWidth() - 6, this.getHeight() - y - 8 + 2, MinecraftGUI.PanelType.TAB_OUTLINE).setColor(this.getColor());
        final boolean textView = false;
        final Collection<IAlleleSpecies> options = this.getSpecies(system);
        for (final IAlleleSpecies species : options) {
            final String height = system.getAlleleName((IChromosomeType)EnumTreeChromosome.HEIGHT, system.getIndividual(species.getUID()).getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.HEIGHT));
            final String fertility = system.getAlleleName((IChromosomeType)EnumTreeChromosome.FERTILITY, system.getIndividual(species.getUID()).getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.FERTILITY));
            final String yield = system.getAlleleName((IChromosomeType)EnumTreeChromosome.YIELD, system.getIndividual(species.getUID()).getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.YIELD));
            final String sappiness = system.getAlleleName((IChromosomeType)EnumTreeChromosome.SAPPINESS, system.getIndividual(species.getUID()).getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.SAPPINESS));
            system.getAlleleName((IChromosomeType)EnumTreeChromosome.MATURATION, system.getIndividual(species.getUID()).getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.MATURATION));
        }
        if (textView) {
            this.scroll = new Scroll(this, y, options);
        }
        else {
            (this.scroll = new ControlScrollableContent(this, 4, y, this.getWidth() - 8, this.getHeight() - y - 8, 0)).setScrollableContent(this.getItemScrollList(system, options));
        }
        new DatabaseScrollBar(this);
    }
    
    private static int getColor(final IBreedingSystem system) {
        final int cOfSystem = system.getColour();
        final int cr = (0xFF0000 & cOfSystem) >> 16;
        final int cg = (0xFF00 & cOfSystem) >> 8;
        final int cb = 0xFF & cOfSystem;
        float brightness = 0.1f * cb / 255.0f + 0.35f * cr / 255.0f + 0.55f * cg / 255.0f;
        brightness = 0.3f / brightness;
        if (brightness > 1.0f) {
            brightness = 1.0f;
        }
        return (int)(cr * brightness) * 65536 + (int)(cg * brightness) * 256 + (int)(cb * brightness);
    }
    
    private IWidget getItemScrollList(final IBreedingSystem system, final Collection<IAlleleSpecies> options) {
        return new ItemScrollList(this, options, system);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.registry.title");
    }
    
    private Collection<IAlleleSpecies> getSpecies(final IBreedingSystem system) {
        final Collection<IAlleleSpecies> species = new ArrayList<IAlleleSpecies>(this.master ? system.getAllSpecies() : system.getDiscoveredSpecies(this.getWindow().getWorld(), this.getWindow().getPlayer().func_146103_bH()));
        return species;
    }
    
    private static class Scroll extends ControlListBox<IAlleleSpecies>
    {
        public Scroll(final AnalystPageDatabase analystPageDatabase, final int y, final Collection<IAlleleSpecies> options) {
            super(analystPageDatabase, 4, y, analystPageDatabase.getWidth() - 8, analystPageDatabase.getHeight() - y - 8 - 20, 0);
            this.setOptions(options);
        }
        
        @Override
        public IWidget createOption(final IAlleleSpecies v, final int y) {
            return new ScrollOption(this, y, v);
        }
        
        private static class ScrollOption extends Control
        {
            private final IAlleleSpecies v;
            private final IAlleleSpecies value;
            
            public ScrollOption(final Scroll scroll, final int y, final IAlleleSpecies v) {
                super(((ControlScrollableContent<IWidget>)scroll).getContent(), 0, y, scroll.getWidth(), 12);
                this.v = v;
                this.value = v;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void onRenderBackground(final int guiWidth, final int guiHeight) {
                RenderUtil.drawText(this.getArea(), TextJustification.MIDDLE_CENTER, this.value.getAlleleName(), 16777215);
            }
        }
    }
    
    private static class SpeciesSearch extends ControlTextEdit
    {
        private final IBreedingSystem system;
        private final AnalystPageDatabase analystPageDatabase;
        
        public SpeciesSearch(final AnalystPageDatabase analystPageDatabase, final int y, final IBreedingSystem system) {
            super(analystPageDatabase, 20, y, analystPageDatabase.getWidth() - 40, 16);
            this.system = system;
            this.analystPageDatabase = analystPageDatabase;
        }
        
        public void onTextEdit(final String value) {
            final Collection<IAlleleSpecies> options = new ArrayList<IAlleleSpecies>();
            this.analystPageDatabase.getSpecies(this.system);
            for (final IAlleleSpecies species : this.analystPageDatabase.getSpecies(this.system)) {
                if (value == null || Objects.equals(value, "") || species.getAlleleName().toLowerCase().contains(value.toLowerCase())) {
                    options.add(species);
                }
            }
            this.analystPageDatabase.scroll.deleteAllChildren();
            this.analystPageDatabase.scroll.setScrollableContent(this.analystPageDatabase.getItemScrollList(this.system, options));
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            RenderUtil.setColour(5592405);
            CraftGUI.RENDER.texture(CraftGUITexture.TAB_SOLID, this.getArea().inset(1));
            RenderUtil.setColour(this.analystPageDatabase.getColor());
            CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea());
            this.renderTextField();
        }
    }
    
    private static class DatabaseScrollBar extends ControlScrollBar
    {
        private final AnalystPageDatabase analystPageDatabase;
        
        public DatabaseScrollBar(final AnalystPageDatabase analystPageDatabase) {
            super(analystPageDatabase, analystPageDatabase.scroll.getXPos() + analystPageDatabase.scroll.getWidth() - 6, analystPageDatabase.scroll.getYPos() + 3, 3, analystPageDatabase.scroll.getHeight() - 6, analystPageDatabase.scroll);
            this.analystPageDatabase = analystPageDatabase;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            if (!this.isEnabled()) {
                return;
            }
            RenderUtil.drawGradientRect(this.getArea(), 1140850688 + this.analystPageDatabase.getColor(), 1140850688 + this.analystPageDatabase.getColor());
            RenderUtil.drawSolidRect(this.getRenderArea(), this.analystPageDatabase.getColor());
        }
    }
    
    private static class ItemScrollList extends Control
    {
        private final Collection<IAlleleSpecies> options;
        private final IBreedingSystem system;
        private final AnalystPageDatabase analystPageDatabase;
        
        public ItemScrollList(final AnalystPageDatabase analystPageDatabase, final Collection<IAlleleSpecies> options, final IBreedingSystem system) {
            super(analystPageDatabase.scroll, 0, 0, analystPageDatabase.scroll.getWidth(), analystPageDatabase.scroll.getHeight());
            this.options = options;
            this.system = system;
            this.analystPageDatabase = analystPageDatabase;
            final int maxBiomePerLine = (this.getWidth() - 4 + 2) / 18;
            final int biomeListX = -6 + (this.getWidth() - (maxBiomePerLine * 18 - 2)) / 2;
            int dx = 0;
            int dy = 0;
            for (final IAlleleSpecies species : options) {
                final IIndividual ind = system.getSpeciesRoot().templateAsIndividual(system.getSpeciesRoot().getTemplate(species));
                new SpeciesIndividualDisplay(this, biomeListX, dx, dy, ind, species);
                dx += 18;
                if (dx >= 18 * maxBiomePerLine) {
                    dx = 0;
                    dy += 18;
                }
            }
            this.setSize(new Point(this.getWidth(), 4 + dy + 18));
        }
        
        private static class SpeciesIndividualDisplay extends ControlIndividualDisplay
        {
            private final IIndividual ind;
            private final IAlleleSpecies species;
            private final ItemScrollList itemScrollList;
            
            public SpeciesIndividualDisplay(final ItemScrollList itemScrollList, final int biomeListX, final int dx, final int dy, final IIndividual ind, final IAlleleSpecies species) {
                super(itemScrollList, biomeListX + dx, 2 + dy, ind);
                this.ind = ind;
                this.species = species;
                this.itemScrollList = itemScrollList;
                this.addSelfEventHandler((Class<? super Event>)EventMouse.Down.class, event -> {
                    final WindowAnalyst window = (WindowAnalyst)itemScrollList.analystPageDatabase.getTopParent();
                    window.setIndividual(ind);
                });
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void onRenderBackground(final int guiWidth, final int guiHeight) {
                final WindowAnalyst window = (WindowAnalyst)this.itemScrollList.analystPageDatabase.getTopParent();
                if (window.getIndividual() != null && window.getIndividual().getGenome().getPrimary() == this.species) {
                    RenderUtil.setColour(15658734);
                    CraftGUI.RENDER.texture(CraftGUITexture.TAB_SOLID, this.getArea().outset(1));
                    RenderUtil.setColour(this.itemScrollList.analystPageDatabase.getColor());
                    CraftGUI.RENDER.texture(CraftGUITexture.TAB_OUTLINE, this.getArea().outset(1));
                }
                else if (this.calculateIsMouseOver()) {
                    RenderUtil.setColour(15658734);
                    CraftGUI.RENDER.texture(CraftGUITexture.TAB_SOLID, this.getArea().outset(1));
                }
                super.onRenderBackground(guiWidth, guiHeight);
            }
        }
    }
}
