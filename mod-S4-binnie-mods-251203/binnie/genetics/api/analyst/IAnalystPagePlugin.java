// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.api.analyst;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import java.util.List;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;

public interface IAnalystPagePlugin<T extends IIndividual>
{
    boolean handles(final IIndividual p0);
    
    @SideOnly(Side.CLIENT)
    void addAnalystPages(final T p0, final IWidget p1, final IArea p2, final List<ITitledWidget> p3, final IAnalystManager p4);
}
