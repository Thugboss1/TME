// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.api.genetics.IBreedingSystem;
import com.mojang.authlib.GameProfile;
import java.util.List;
import binnie.core.gui.minecraft.Window;
import java.util.Collection;
import java.util.ArrayList;
import binnie.core.gui.controls.listbox.ControlList;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IClassification;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.listbox.ControlListBox;

@SideOnly(Side.CLIENT)
public class ControlSpeciesBox extends ControlListBox<IAlleleSpecies>
{
    private IClassification branch;
    
    public ControlSpeciesBox(final IWidget parent, final int x, final int y, final int width, final int height) {
        super(parent, x, y, width, height, 12);
        this.branch = null;
    }
    
    @Override
    public IWidget createOption(final IAlleleSpecies value, final int y) {
        return new ControlSpeciesBoxOption(((ControlScrollableContent<ControlList<IAlleleSpecies>>)this).getContent(), value, y);
    }
    
    public void setBranch(final IClassification branch) {
        if (branch != this.branch) {
            this.branch = branch;
            final List<IAlleleSpecies> speciesList2 = new ArrayList<IAlleleSpecies>();
            this.movePercentage(-100.0f);
            this.setOptions(speciesList2);
            final GameProfile playerName = Window.get(this).getUsername();
            final WindowAbstractDatabase db = Window.get(this);
            final IBreedingSystem breedingSystem = db.getBreedingSystem();
            final Collection<IAlleleSpecies> speciesList3 = db.isMaster() ? breedingSystem.getAllSpecies() : breedingSystem.getDiscoveredSpecies(db.getWorld(), playerName);
            if (branch != null) {
                for (final IAlleleSpecies species : branch.getMemberSpecies()) {
                    if (speciesList3.contains(species)) {
                        speciesList2.add(species);
                    }
                }
            }
            this.setOptions(speciesList2);
        }
    }
}
