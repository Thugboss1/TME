// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;

public interface IBiologyPlugin<T extends IIndividual>
{
    @SideOnly(Side.CLIENT)
    int addBiologyPages(final T p0, final IWidget p1, final int p2, final IAnalystManager p3);
}
