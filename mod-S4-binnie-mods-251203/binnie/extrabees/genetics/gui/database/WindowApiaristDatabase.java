// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics.gui.database;

import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.database.PageBreeder;
import binnie.core.gui.database.PageBranchSpecies;
import binnie.core.gui.database.PageBranchOverview;
import binnie.core.gui.database.PageSpeciesMutations;
import binnie.core.gui.database.PageSpeciesResultant;
import binnie.extrabees.gui.PageSpeciesClimate;
import binnie.extrabees.gui.PageSpeciesProducts;
import binnie.extrabees.gui.PageSpeciesGenome;
import binnie.core.gui.database.PageSpeciesClassification;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.gui.database.IDatabaseMode;
import binnie.core.gui.database.PageSpeciesOverview;
import binnie.core.gui.minecraft.Window;
import binnie.extrabees.ExtraBees;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.database.WindowAbstractDatabase;

public class WindowApiaristDatabase extends WindowAbstractDatabase
{
    public WindowApiaristDatabase(final EntityPlayer player, final Side side, final boolean master) {
        super(player, side, master, ExtraBees.beeBreedingSystem, 110);
    }
    
    public static Window create(final EntityPlayer player, final Side side, final boolean master) {
        return new WindowApiaristDatabase(player, side, master);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    protected void addTabs() {
        new PageSpeciesOverview(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.overview"));
        new PageSpeciesClassification(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.classification"));
        new PageSpeciesGenome(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.genome"));
        new PageSpeciesProducts(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.products"));
        new PageSpeciesClimate(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.climate"));
        new PageSpeciesResultant(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.resultant"));
        new PageSpeciesMutations(this.getInfoPages(Mode.SPECIES), new DatabaseTab("genetics", "species.further"));
        new PageBranchOverview(this.getInfoPages(Mode.BRANCHES), new DatabaseTab("genetics", "branches.overview"));
        new PageBranchSpecies(this.getInfoPages(Mode.BRANCHES), new DatabaseTab("genetics", "branches.species"));
        new PageBreeder(this.getInfoPages(Mode.BREEDER), this.getUsername(), new DatabaseTab("genetics", "breeder"));
    }
    
    public String getModId() {
        return "extrabees";
    }
    
    public String getBackgroundTextureName() {
        return "Database";
    }
    
    enum SpeciesTab
    {
        Overview(255), 
        Genome(16776960), 
        Productivity(65535), 
        Climate(16711680), 
        ResultantMutations(16711935), 
        FurtherMutations(65280);
        
        private final int color;
        
        private SpeciesTab(final int color) {
            this.color = color;
        }
        
        public int getColor() {
            return this.color;
        }
    }
    
    enum BranchesTab
    {
        Overview(255), 
        Species(16711680);
        
        private final int color;
        
        private BranchesTab(final int color) {
            this.color = color;
        }
        
        public int getColor() {
            return this.color;
        }
    }
}
