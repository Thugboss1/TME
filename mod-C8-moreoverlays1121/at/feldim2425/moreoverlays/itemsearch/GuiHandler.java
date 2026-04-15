// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.itemsearch;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Mouse;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import at.feldim2425.moreoverlays.Proxy;

public class GuiHandler
{
    private long firstClick;
    
    public GuiHandler() {
        this.firstClick = 0L;
    }
    
    public static void init() {
        if (Proxy.isJeiInstalled()) {
            MinecraftForge.EVENT_BUS.register((Object)new GuiHandler());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onGuiInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        JeiModule.updateModule();
        GuiRenderer.INSTANCE.guiInit(event.getGui());
    }
    
    @SubscribeEvent
    public void onGuiOpen(final GuiOpenEvent event) {
        GuiRenderer.INSTANCE.guiOpen(event.getGui());
    }
    
    @SubscribeEvent
    public void onGuiClick(final GuiScreenEvent.MouseInputEvent.Pre event) {
        final GuiTextField searchField = JeiModule.getJEITextField();
        if (searchField != null && Mouse.getEventButton() == 0 && Mouse.getEventButtonState() && GuiRenderer.INSTANCE.canShowIn(event.getGui())) {
            final GuiScreen guiScreen = event.getGui();
            final int x = Mouse.getEventX() * guiScreen.field_146294_l / guiScreen.field_146297_k.field_71443_c;
            final int y = guiScreen.field_146295_m - Mouse.getEventY() * guiScreen.field_146295_m / guiScreen.field_146297_k.field_71440_d - 1;
            if (x > searchField.field_146209_f && x < searchField.field_146209_f + searchField.field_146218_h && y > searchField.field_146210_g && y < searchField.field_146210_g + searchField.field_146219_i) {
                final long now = System.currentTimeMillis();
                if (now - this.firstClick < 1000L) {
                    GuiRenderer.INSTANCE.toggleMode();
                    this.firstClick = 0L;
                }
                else {
                    this.firstClick = now;
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Pre event) {
        GuiRenderer.INSTANCE.preDraw();
    }
    
    @SubscribeEvent
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post event) {
        GuiRenderer.INSTANCE.postDraw();
    }
    
    @SubscribeEvent
    public void onRenderTooltip(final RenderTooltipEvent.Pre event) {
        GuiRenderer.INSTANCE.renderTooltip(event.getStack());
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || Minecraft.func_71410_x().field_71439_g == null) {
            return;
        }
        GuiRenderer.INSTANCE.tick();
    }
    
    @Deprecated
    public static void toggleMode() {
        GuiRenderer.INSTANCE.toggleMode();
    }
}
