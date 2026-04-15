// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gui.database;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.gui.database.ControlItemStackOption;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.util.I18N;
import binnie.core.gui.controls.listbox.ControlListBox;
import binnie.core.api.gui.IArea;
import binnie.core.api.genetics.IBreedingSystem;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.api.ITreeBreedingSystem;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import binnie.design.api.IDesignMaterial;
import binnie.extratrees.wood.WoodManager;
import java.util.List;
import binnie.core.gui.database.ModeWidgets;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import binnie.core.gui.controls.page.ControlPage;
import binnie.core.gui.database.PageBreeder;
import binnie.core.gui.database.PageBranchSpecies;
import binnie.core.gui.database.PageBranchOverview;
import binnie.core.gui.database.PageSpeciesMutations;
import binnie.core.gui.database.PageSpeciesResultant;
import binnie.core.gui.database.PageSpeciesClassification;
import binnie.core.api.gui.IWidget;
import binnie.core.AbstractMod;
import binnie.core.gui.database.DatabaseTab;
import binnie.extratrees.ExtraTrees;
import binnie.core.gui.database.IDatabaseMode;
import binnie.core.gui.database.PageSpeciesOverview;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.TreeManager;
import binnie.core.Binnie;
import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.database.WindowAbstractDatabase;

public class WindowArboristDatabase extends WindowAbstractDatabase
{
    public static Window create(final EntityPlayer player, final Side side, final boolean master) {
        return new WindowArboristDatabase(player, side, master);
    }
    
    private WindowArboristDatabase(final EntityPlayer player, final Side side, final boolean master) {
        super(player, side, master, Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot), 120);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void addTabs() {
        new PageSpeciesOverview(this.getInfoPages(Mode.SPECIES), new DatabaseTab(ExtraTrees.instance, "species.overview"));
        new PageSpeciesTreeGenome(this.getInfoPages(Mode.SPECIES), new DatabaseTab(ExtraTrees.instance, "species.genome"));
        new PageSpeciesClassification(this.getInfoPages(Mode.SPECIES), new DatabaseTab(ExtraTrees.instance, "species.classification"));
        new PageSpeciesResultant(this.getInfoPages(Mode.SPECIES), new DatabaseTab(ExtraTrees.instance, "species.resultant"));
        new PageSpeciesMutations(this.getInfoPages(Mode.SPECIES), new DatabaseTab(ExtraTrees.instance, "species.further"));
        new PageBranchOverview(this.getInfoPages(Mode.BRANCHES), new DatabaseTab(ExtraTrees.instance, "branches.overview"));
        new PageBranchSpecies(this.getInfoPages(Mode.BRANCHES), new DatabaseTab(ExtraTrees.instance, "branches.species"));
        new PageBreeder(this.getInfoPages(Mode.BREEDER), this.getUsername(), new DatabaseTab(ExtraTrees.instance, "breeder"));
        this.createMode(TreeMode.FRUIT, new ModeWidgets(TreeMode.FRUIT, this, (area, modePage) -> {
            final ModeControlListBox controlListBox = new ModeControlListBox(modePage, area);
            final ITreeBreedingSystem breedingSystem = this.getBreedingSystem();
            controlListBox.setOptions(breedingSystem.getAllFruits());
            return controlListBox;
        }));
        this.createMode(TreeMode.WOOD, new ModeWidgets(TreeMode.WOOD, this, (area, modePage) -> {
            final ModeControlListBox controlListBox2 = new ModeControlListBox(modePage, area);
            final ITreeBreedingSystem breedingSystem2 = this.getBreedingSystem();
            controlListBox2.setOptions(breedingSystem2.getAllWoods());
            return controlListBox2;
        }));
        this.createMode(TreeMode.PLANKS, new ModeWidgets(TreeMode.PLANKS, this, (area, modePage) -> {
            final ModeControlListBox controlListBox3 = new ModeControlListBox(modePage, area);
            final List<ItemStack> planks = WoodManager.getAllPlankTypes().stream().map((Function<? super Object, ?>)IDesignMaterial::getStack).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
            controlListBox3.setOptions(planks);
            return controlListBox3;
        }));
        new PageFruit(this.getInfoPages(TreeMode.FRUIT), new DatabaseTab(ExtraTrees.instance, "fruit.natural"), true);
        new PageFruit(this.getInfoPages(TreeMode.FRUIT), new DatabaseTab(ExtraTrees.instance, "fruit.potential"), false);
        new PageWood(this.getInfoPages(TreeMode.WOOD), new DatabaseTab(ExtraTrees.instance, "wood.natural"));
        new PagePlanksOverview(this.getInfoPages(TreeMode.PLANKS), new DatabaseTab(ExtraTrees.instance, "planks.overview"));
        new PagePlanksTrees(this.getInfoPages(TreeMode.PLANKS), new DatabaseTab(ExtraTrees.instance, "planks.natural"));
    }
    
    @Override
    protected String getModId() {
        return ExtraTrees.instance.getModId();
    }
    
    @Override
    protected String getBackgroundTextureName() {
        return "TreeDatabase";
    }
    
    @Override
    public ITreeBreedingSystem getBreedingSystem() {
        return (ITreeBreedingSystem)super.getBreedingSystem();
    }
    
    enum TreeMode implements IDatabaseMode
    {
        FRUIT, 
        WOOD, 
        PLANKS;
        
        @Override
        public String getName() {
            return I18N.localise("extratrees.gui.database.mode." + this.name().toLowerCase());
        }
    }
    
    private static class ModeControlListBox extends ControlListBox<ItemStack>
    {
        public ModeControlListBox(final ControlPage<IDatabaseMode> modePage, final IArea area) {
            super(modePage, area.xPos(), area.yPos(), area.width(), area.height(), 12);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public IWidget createOption(final ItemStack value, final int y) {
            return new ControlItemStackOption(((ControlScrollableContent<ControlList<ItemStack>>)this).getContent(), value, y);
        }
    }
}
