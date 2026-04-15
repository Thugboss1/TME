// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.render;

import net.minecraft.client.gui.Gui;
import xaero.common.gui.GuiEditMode;
import java.util.Iterator;
import xaero.common.interfaces.InterfaceManager;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.interfaces.pushbox.PushBox;
import xaero.common.interfaces.InterfaceInstance;
import xaero.common.interfaces.Interface;
import org.lwjgl.input.Mouse;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.gui.ScaledResolution;
import xaero.common.IXaeroMinimap;
import net.minecraft.util.ResourceLocation;

public class InterfaceRenderer
{
    public static final ResourceLocation guiTextures;
    private IXaeroMinimap modMain;
    private final int disabled = 1354612157;
    private final int enabled = 1694498815;
    private final int selected = -2097152001;
    private ScaledResolution scaledresolution;
    
    public InterfaceRenderer(final IXaeroMinimap modMain) {
        this.modMain = modMain;
    }
    
    public void renderInterfaces(final XaeroMinimapSession minimapSession, final float partial) {
        while (GL11.glGetError() != 0) {}
        this.scaledresolution = new ScaledResolution(Minecraft.func_71410_x());
        final int width = this.scaledresolution.func_78326_a();
        final int height = this.scaledresolution.func_78328_b();
        final int scale = this.scaledresolution.func_78325_e();
        final int mouseX = Mouse.getX() * width / Minecraft.func_71410_x().field_71443_c;
        final int mouseY = height - Mouse.getY() * height / Minecraft.func_71410_x().field_71440_d - 1;
        final InterfaceManager interfaceManager = this.modMain.getInterfaces();
        interfaceManager.updateInterfaces(minimapSession, mouseX, mouseY, width, height, scale);
        final Iterator<Interface> iter = this.modMain.getInterfaces().getInterfaceIterator();
        while (iter.hasNext()) {
            final Interface l = iter.next();
            if (this.modMain.getSettings().getBooleanValue(l.getOption())) {
                final InterfaceInstance ii = minimapSession.getInterfaceInstances().get(l);
                final int xBU = l.getX();
                final int yBU = l.getY();
                interfaceManager.pushInterface(l, ii, scale, width, height);
                ii.render(width, height, scale, partial);
                l.setX(xBU);
                l.setY(yBU);
            }
        }
        for (final PushBox pb : interfaceManager.pushBoxes) {
            pb.postUpdate();
        }
        GlStateManager.func_179126_j();
    }
    
    public void renderBoxes(final int mouseX, final int mouseY, final int width, final int height, final int scale) {
        if (this.modMain.getEvents().getLastGuiOpen() instanceof GuiEditMode) {
            final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
            final int mouseOverId = this.modMain.getInterfaces().getInterfaceId(minimapSession, mouseX, mouseY, width, height, scale);
            final InterfaceManager interfaces = this.modMain.getInterfaces();
            final Iterator<Interface> iter = interfaces.getInterfaceIterator();
            int i = -1;
            while (iter.hasNext()) {
                ++i;
                final Interface l = iter.next();
                if (!this.modMain.getSettings().getBooleanValue(l.getOption())) {
                    continue;
                }
                final InterfaceInstance li = minimapSession.getInterfaceInstances().get(l);
                final int x = l.getX();
                final int y = l.getY();
                final int w = li.getW(scale);
                final int h = li.getH(scale);
                final int x2 = x + w;
                final int y2 = y + h;
                if (interfaces.getSelectedId() == i || (!interfaces.overAButton(mouseX, mouseY) && mouseX >= x && mouseX <= x2 && mouseY >= y && mouseY <= y2) || i == interfaces.getDraggingId()) {
                    Gui.func_73734_a(x, y, x2, y2, (interfaces.getSelectedId() == i) ? -2097152001 : 1694498815);
                    if (interfaces.getDraggingId() != -1 || i != mouseOverId) {
                        continue;
                    }
                    l.getcBox().drawBox(mouseX, mouseY, width, height);
                }
                else {
                    Gui.func_73734_a(x, y, x2, y2, 1354612157);
                }
            }
        }
    }
    
    static {
        guiTextures = new ResourceLocation("xaerobetterpvp", "gui/guis.png");
    }
}
