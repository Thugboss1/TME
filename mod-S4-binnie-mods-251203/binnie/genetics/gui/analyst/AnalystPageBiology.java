// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.util.I18N;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.genetics.api.analyst.IBiologyPlugin;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;
import forestry.api.genetics.IIndividual;

@SideOnly(Side.CLIENT)
public class AnalystPageBiology<T extends IIndividual> extends Control implements ITitledWidget
{
    public AnalystPageBiology(final IWidget parent, final IArea area, final T ind, final IBiologyPlugin<T> plugin, final IAnalystManager analystManager) {
        super(parent, area);
        this.setColor(26214);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        y = plugin.addBiologyPages(ind, this, y, analystManager);
        this.setSize(new Point(this.getWidth(), y));
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.biology");
    }
}
