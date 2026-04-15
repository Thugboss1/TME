// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import forestry.core.utils.SoundUtil;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketGuiSelectRequest;
import forestry.core.utils.Translator;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.gui.GuiEscritoire;

public class ProbeButton extends Widget
{
    private final GuiEscritoire guiEscritoire;
    private boolean pressed;
    
    public ProbeButton(final GuiEscritoire guiEscritoire, final WidgetManager manager, final int xPos, final int yPos) {
        super(manager, xPos, yPos);
        this.guiEscritoire = guiEscritoire;
        this.width = 22;
        this.height = 25;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.manager.gui.textureFile);
        this.manager.gui.func_73729_b(startX + this.xPos, startY + this.yPos, 228, this.pressed ? 47 : 22, this.width, this.height);
    }
    
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        final ToolTip tooltip = new ToolTip();
        tooltip.add(Translator.translateToLocal("for.gui.escritoire.probe"));
        return tooltip;
    }
    
    @Override
    public void handleMouseClick(final int mouseX, final int mouseY, final int mouseButton) {
        this.pressed = true;
        NetworkUtil.sendToServer(new PacketGuiSelectRequest(-1, 0));
        SoundUtil.playButtonClick();
    }
    
    @Override
    public boolean handleMouseRelease(final int mouseX, final int mouseY, final int eventType) {
        if (this.pressed) {
            this.pressed = false;
        }
        return false;
    }
    
    @Override
    public void handleMouseMove(final int mouseX, final int mouseY, final int mouseButton, final long time) {
        if (this.manager.getAtPosition(mouseX - this.guiEscritoire.getGuiLeft(), mouseY - this.guiEscritoire.getGuiTop()) != this) {
            this.pressed = false;
        }
    }
}
