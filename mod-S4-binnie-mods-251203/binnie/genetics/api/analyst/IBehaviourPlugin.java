// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;

public interface IBehaviourPlugin<T extends IIndividual>
{
    int addBehaviourPages(final T p0, final IWidget p1, final int p2);
}
