// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import mekanism.common.util.UnitDisplayUtils;
import java.util.List;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.LangUtils;
import java.util.Collection;
import java.util.ArrayList;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiEnergyInfo extends GuiElement
{
    private final IInfoHandler infoHandler;
    
    public GuiEnergyInfo(final IInfoHandler handler, final IGuiWrapper gui, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiEnergyInfo.png"), gui, def);
        this.infoHandler = handler;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + 138, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= -21 && xAxis <= -3 && yAxis >= 142 && yAxis <= 160;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiEnergyInfo.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth - 26, guiHeight + 138, 0, 0, 26, 26);
        GuiEnergyInfo.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        if (this.inBounds(xAxis, yAxis)) {
            final List<String> info = new ArrayList<String>(this.infoHandler.getInfo());
            info.add(LangUtils.localize("gui.unit") + ": " + MekanismConfig.current().general.energyUnit.val());
            this.displayTooltips(info, xAxis, yAxis);
        }
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            MekanismConfig.current().general.energyUnit.set(UnitDisplayUtils.EnergyType.values()[(MekanismConfig.current().general.energyUnit.val().ordinal() + 1) % UnitDisplayUtils.EnergyType.values().length]);
        }
    }
}
