// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.database.PageSpecies;

public class PageSpeciesClimate extends PageSpecies
{
    private final ControlClimateBar tempBar;
    private final ControlClimateBar humidBar;
    private final ControlBiomes biomes;
    
    public PageSpeciesClimate(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        new ControlTextCentered(this, 8, "Climate");
        this.tempBar = new ControlClimateBar(this, 8, 24, 128, 12);
        this.humidBar = new ControlClimateBar(this, 8, 42, 128, 12, true);
        new ControlTextCentered(this, 70, "Biomes");
        this.biomes = new ControlBiomes(this, 8, 90, 8, 4);
    }
    
    @Override
    public void onValueChanged(final IAlleleSpecies species) {
        this.tempBar.setSpecies((IAlleleBeeSpecies)species);
        this.humidBar.setSpecies((IAlleleBeeSpecies)species);
        this.biomes.setSpecies((IAlleleBeeSpecies)species);
    }
}
