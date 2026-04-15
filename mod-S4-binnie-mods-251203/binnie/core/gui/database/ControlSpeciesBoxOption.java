// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.database;

import binnie.core.gui.CraftGUI;
import binnie.core.gui.geometry.CraftGUIUtil;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.listbox.ControlList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.controls.listbox.ControlTextOption;

@SideOnly(Side.CLIENT)
class ControlSpeciesBoxOption extends ControlTextOption<IAlleleSpecies>
{
    private final ControlIndividualDisplay controlBee;
    
    public ControlSpeciesBoxOption(final ControlList<IAlleleSpecies> controlList, final IAlleleSpecies option, final int y) {
        super(controlList, option, option.getAlleleName(), y);
        this.setSize(new Point(this.getSize().xPos(), 20));
        (this.controlBee = new ControlIndividualDisplay(this, 2, 2)).setSpecies(this.getValue(), EnumDiscoveryState.UNDETERMINED);
        EnumDiscoveryState discovered = this.controlBee.getDiscovered();
        if (discovered == EnumDiscoveryState.DISCOVERED) {
            this.controlBee.setDiscovered(discovered = EnumDiscoveryState.SHOW);
        }
        this.textWidget.setValue((discovered == EnumDiscoveryState.SHOW) ? option.getAlleleName() : "binniecore.gui.database.control.undiscovered");
        if (discovered == EnumDiscoveryState.SHOW) {
            this.addAttribute(Attribute.MOUSE_OVER);
        }
        CraftGUIUtil.moveWidget(this.textWidget, new Point(22, 0));
        this.textWidget.setSize(this.textWidget.getSize().sub(new Point(24, 0)));
        final int th = CraftGUI.RENDER.textHeight(this.textWidget.getValue(), this.textWidget.getSize().xPos());
        final int height = Math.max(20, th + 6);
        this.setSize(new Point(this.getSize().xPos(), height));
        this.textWidget.setSize(new Point(this.textWidget.getSize().xPos(), height));
        this.controlBee.setPosition(new Point(this.controlBee.getPosition().xPos(), (height - 18) / 2));
    }
}
