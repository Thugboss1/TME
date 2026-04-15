// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client;

import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;
import hellfirepvp.modularmachinery.common.integration.preview.StructurePreviewWrapper;
import mezz.jei.api.IRecipesGui;
import net.minecraftforge.client.event.GuiScreenEvent;
import java.lang.reflect.Field;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientMouseJEIGuiEventHandler
{
    private static final Field glMouseEventDWheelField;
    public static int eventDWheelState;
    
    @SubscribeEvent
    public void onMouseEventPre(final GuiScreenEvent.MouseInputEvent.Pre preMouse) {
        if (ClientMouseJEIGuiEventHandler.glMouseEventDWheelField == null) {
            return;
        }
        final GuiScreen cScreen = preMouse.getGui();
        if (cScreen != null && cScreen instanceof IRecipesGui && System.currentTimeMillis() - StructurePreviewWrapper.lastRenderMs <= 200L) {
            try {
                ClientMouseJEIGuiEventHandler.eventDWheelState = Mouse.getEventDWheel();
                ClientMouseJEIGuiEventHandler.glMouseEventDWheelField.set(null, 0);
            }
            catch (final Exception ex) {}
        }
    }
    
    @SubscribeEvent
    public void onMouseEventPost(final GuiScreenEvent.MouseInputEvent.Post postMouse) {
        if (ClientMouseJEIGuiEventHandler.glMouseEventDWheelField == null) {
            return;
        }
        if (ClientMouseJEIGuiEventHandler.eventDWheelState != 0) {
            try {
                ClientMouseJEIGuiEventHandler.glMouseEventDWheelField.set(null, ClientMouseJEIGuiEventHandler.eventDWheelState);
            }
            catch (final Exception ex) {}
        }
    }
    
    static {
        Field f = null;
        try {
            f = Mouse.class.getDeclaredField("event_dwheel");
            f.setAccessible(true);
        }
        catch (final Exception exc) {
            ModularMachinery.log.error("Couldn't find mouseWheelEvent field in current GL context! Scrolling/Zooming in JEI might be problematic!");
            exc.printStackTrace();
        }
        glMouseEventDWheelField = f;
    }
}
