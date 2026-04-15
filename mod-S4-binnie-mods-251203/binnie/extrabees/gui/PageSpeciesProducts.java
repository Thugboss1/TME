// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.database.PageSpecies;

public class PageSpeciesProducts extends PageSpecies
{
    private final ControlText title;
    private final ControlProductsBox productsBox;
    private final ControlText title2;
    private final ControlProductsBox specialitiesBox;
    
    public PageSpeciesProducts(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        this.title = new ControlTextCentered(this, 8, I18N.localise("genetics.gui.database.products.extrabees.products"));
        this.productsBox = new ControlProductsBox(this, 4, 20, 136, 48, ControlProductsBox.Type.PRODUCTS);
        this.title2 = new ControlTextCentered(this, 68, I18N.localise("genetics.gui.database.products.extrabees.specialties"));
        this.specialitiesBox = new ControlProductsBox(this, 4, 80, 136, 48, ControlProductsBox.Type.SPECIALTIES);
    }
    
    @Override
    public void onValueChanged(final IAlleleSpecies species) {
        this.productsBox.setSpecies((IAlleleBeeSpecies)species);
        this.specialitiesBox.setSpecies((IAlleleBeeSpecies)species);
    }
}
