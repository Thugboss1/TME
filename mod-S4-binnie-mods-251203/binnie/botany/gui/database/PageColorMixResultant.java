// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import binnie.botany.core.BotanyCore;
import binnie.botany.api.genetics.IColorMix;
import java.util.ArrayList;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.ControlText;
import binnie.botany.api.genetics.IFlowerColor;
import binnie.core.gui.database.PageAbstract;

public class PageColorMixResultant extends PageAbstract<IFlowerColor>
{
    private final ControlText pageSpeciesFurtherTitle;
    private final ControlColorMixBox pageSpeciesFurtherList;
    
    public PageColorMixResultant(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
        this.pageSpeciesFurtherTitle = new ControlTextCentered(this, 8, I18N.localise("botany.gui.database.pages.species_further.title"));
        this.pageSpeciesFurtherList = new ControlColorMixBox(this, 4, 20, 136, 152, ControlColorMixBox.Type.RESULTANT);
    }
    
    @Override
    public void onValueChanged(final IFlowerColor colour) {
        final List<IColorMix> mixes = new ArrayList<IColorMix>();
        for (final IColorMix mix : BotanyCore.getFlowerRoot().getColorMixes(false)) {
            if (mix.getResult() == colour) {
                mixes.add(mix);
            }
        }
        this.pageSpeciesFurtherList.setOptions(mixes);
    }
}
