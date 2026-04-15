// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import forestry.api.genetics.IClassification;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.events.EventValueChanged;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.ControlText;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PageBranchSpecies extends PageBranch
{
    private final ControlText pageBranchSpecies_title;
    private final ControlSpeciesBox pageBranchSpecies_speciesList;
    
    public PageBranchSpecies(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        this.pageBranchSpecies_title = new ControlTextCentered(this, 8, I18N.localise("binniecore.gui.database.species"));
        this.addEventHandler(EventValueChanged.class, event -> {
            if (event.isOrigin(this.pageBranchSpecies_speciesList)) {
                ((WindowAbstractDatabase)this.getTopParent()).gotoSpecies(event.getValue());
            }
            return;
        });
        this.pageBranchSpecies_speciesList = new ControlSpeciesBox(this, 4, 20, 136, 152);
    }
    
    @Override
    public void onValueChanged(final IClassification branch) {
        this.pageBranchSpecies_speciesList.setBranch(branch);
    }
}
