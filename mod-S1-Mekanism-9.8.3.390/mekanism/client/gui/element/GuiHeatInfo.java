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
public class GuiHeatInfo extends GuiElement
{
    private final IInfoHandler infoHandler;
    
    public GuiHeatInfo(final IInfoHandler handler, final IGuiWrapper gui, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiHeatInfo.png"), gui, def);
        this.infoHandler = handler;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth - 26, guiHeight + 138, 26, 26);
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= -21 && xAxis <= -3 && yAxis >= 116 && yAxis <= 134;
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiHeatInfo.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth - 26, guiHeight + 112, 0, 0, 26, 26);
        GuiHeatInfo.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        if (this.inBounds(xAxis, yAxis)) {
            final List<String> info = new ArrayList<String>(this.infoHandler.getInfo());
            info.add(LangUtils.localize("gui.unit") + ": " + MekanismConfig.current().general.tempUnit.val());
            this.displayTooltips(info, xAxis, yAxis);
        }
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
        if (button == 0 && this.inBounds(xAxis, yAxis)) {
            MekanismConfig.current().general.tempUnit.set(UnitDisplayUtils.TempType.values()[(MekanismConfig.current().general.tempUnit.val().ordinal() + 1) % UnitDisplayUtils.TempType.values().length]);
        }
    }
}
