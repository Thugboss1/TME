// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import java.util.Iterator;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.ControlTextCentered;
import java.util.LinkedHashMap;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.ControlText;
import forestry.api.genetics.IClassification;
import java.util.Map;

public class PageSpeciesClassification extends PageSpecies
{
    private final Map<IClassification.EnumClassLevel, ControlText> levels;
    private final ControlText genus;
    
    public PageSpeciesClassification(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        this.levels = new LinkedHashMap<IClassification.EnumClassLevel, ControlText>();
        int y = 16;
        for (final IClassification.EnumClassLevel level : IClassification.EnumClassLevel.values()) {
            final ControlText text = new ControlTextCentered(this, y, "");
            text.setColor(level.getColour());
            this.levels.put(level, text);
            y += 12;
        }
        (this.genus = new ControlTextCentered(this, y, "")).setColor(16759415);
    }
    
    @Override
    public void onValueChanged(final IAlleleSpecies species) {
        if (species != null) {
            for (final ControlText control : this.levels.values()) {
                control.setValue("- - -");
            }
            this.genus.setValue(species.getBinomial());
            for (IClassification classification = species.getBranch(); classification != null; classification = classification.getParent()) {
                final IClassification.EnumClassLevel level = classification.getLevel();
                final String text = classification.getScientific();
                this.levels.get(level).setValue(text);
            }
        }
    }
}
