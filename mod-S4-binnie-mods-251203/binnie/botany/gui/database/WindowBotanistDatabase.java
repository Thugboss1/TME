// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.util.I18N;
import binnie.core.gui.controls.listbox.ControlListBox;
import binnie.core.api.gui.IArea;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.database.PageBreeder;
import binnie.core.gui.database.ModeWidgets;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.botany.api.genetics.IFlowerColor;
import java.util.List;
import binnie.core.gui.controls.page.ControlPage;
import binnie.core.gui.database.PageBranchSpecies;
import binnie.core.gui.database.PageBranchOverview;
import binnie.core.gui.database.PageSpeciesMutations;
import binnie.core.gui.database.PageSpeciesResultant;
import binnie.core.gui.database.PageSpeciesClassification;
import binnie.core.api.gui.IWidget;
import binnie.core.AbstractMod;
import binnie.core.gui.database.DatabaseTab;
import binnie.botany.Botany;
import binnie.core.gui.database.IDatabaseMode;
import binnie.core.gui.database.PageSpeciesOverview;
import binnie.core.gui.minecraft.Window;
import binnie.botany.modules.ModuleFlowers;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.database.WindowAbstractDatabase;

public class WindowBotanistDatabase extends WindowAbstractDatabase
{
    public WindowBotanistDatabase(final EntityPlayer player, final Side side, final boolean nei) {
        super(player, side, nei, ModuleFlowers.flowerBreedingSystem, 130);
    }
    
    public static Window create(final EntityPlayer player, final Side side, final boolean nei) {
        return new WindowBotanistDatabase(player, side, nei);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void addTabs() {
        new PageSpeciesOverview(this.getInfoPages(Mode.SPECIES), new DatabaseTab(Botany.instance, "species.overview"));
        new PageSpeciesFlowerGenome(this.getInfoPages(Mode.SPECIES), new DatabaseTab(Botany.instance, "genome.title"));
        new PageSpeciesClassification(this.getInfoPages(Mode.SPECIES), new DatabaseTab(Botany.instance, "species.classification"));
        new PageSpeciesResultant(this.getInfoPages(Mode.SPECIES), new DatabaseTab(Botany.instance, "species.resultant"));
        new PageSpeciesMutations(this.getInfoPages(Mode.SPECIES), new DatabaseTab(Botany.instance, "species.further"));
        new PageBranchOverview(this.getInfoPages(Mode.BRANCHES), new DatabaseTab(Botany.instance, "branches.overview"));
        new PageBranchSpecies(this.getInfoPages(Mode.BRANCHES), new DatabaseTab(Botany.instance, "branches.species"));
        this.createMode(FlowerMode.Color, new ModeWidgets(FlowerMode.Color, this, (area, modePage) -> {
            final FlowerColorControlListBox listBox = new FlowerColorControlListBox(modePage, area);
            final List<IFlowerColor> colors = Arrays.stream(EnumFlowerColor.values()).map((Function<? super EnumFlowerColor, ?>)EnumFlowerColor::getFlowerColorAllele).collect((Collector<? super Object, ?, List<IFlowerColor>>)Collectors.toList());
            listBox.setOptions(colors);
            return listBox;
        }));
        new PageColorMixResultant(this.getInfoPages(FlowerMode.Color), new DatabaseTab(Botany.instance, "color.resultant"));
        new PageColorMix(this.getInfoPages(FlowerMode.Color), new DatabaseTab(Botany.instance, "color.further"));
        new PageBreeder(this.getInfoPages(Mode.BREEDER), this.getUsername(), new DatabaseTab(Botany.instance, "breeder"));
    }
    
    @Override
    protected String getModId() {
        return Botany.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "FlowerDatabase";
    }
    
    enum FlowerMode implements IDatabaseMode
    {
        Color;
        
        @Override
        public String getName() {
            return I18N.localise("botany.gui.database.tab." + this.name().toLowerCase());
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class FlowerColorControlListBox extends ControlListBox<IFlowerColor>
    {
        public FlowerColorControlListBox(final ControlPage<IDatabaseMode> modePage, final IArea area) {
            super(modePage, area.xPos(), area.yPos(), area.width(), area.height(), 12);
        }
        
        @Override
        public IWidget createOption(final IFlowerColor value, final int y) {
            return new ControlColorOption(((ControlScrollableContent<ControlList<IFlowerColor>>)this).getContent(), value, y);
        }
    }
}
