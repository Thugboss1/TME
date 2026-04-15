// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.gui;

import forestry.core.utils.SoundUtil;
import forestry.core.utils.Translator;
import forestry.core.gui.tooltips.ToolTip;
import forestry.api.mail.IPostalCarrier;
import forestry.core.render.TextureManagerForestry;
import net.minecraft.client.renderer.GlStateManager;
import forestry.api.mail.PostManager;
import forestry.core.gui.widgets.WidgetManager;
import forestry.core.gui.widgets.Widget;

public class AddresseeSlot extends Widget
{
    private final ContainerLetter containerLetter;
    
    public AddresseeSlot(final WidgetManager widgetManager, final int xPos, final int yPos, final ContainerLetter containerLetter) {
        super(widgetManager, xPos, yPos);
        this.containerLetter = containerLetter;
        this.width = 26;
        this.height = 15;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        final IPostalCarrier carrier = PostManager.postRegistry.getCarrier(this.containerLetter.getCarrierType());
        if (carrier != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            TextureManagerForestry.getInstance().bindGuiTextureMap();
            this.manager.gui.func_175175_a(startX + this.xPos, startY + this.yPos, carrier.getSprite(), 32, 32);
        }
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final String tooltipString = Translator.translateToLocal("for.gui.addressee." + this.containerLetter.getCarrierType());
        final ToolTip tooltip = new ToolTip();
        tooltip.add(tooltipString);
        return tooltip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        if (!this.containerLetter.getLetter().isProcessed()) {
            this.containerLetter.advanceCarrierType();
            SoundUtil.playButtonClick();
        }
    }
}
