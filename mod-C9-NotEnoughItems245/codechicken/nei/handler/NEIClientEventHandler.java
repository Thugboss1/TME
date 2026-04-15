// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.handler;

import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import codechicken.lib.math.MathHelper;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraftforge.client.event.GuiContainerEvent;
import codechicken.nei.util.helper.GuiHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Collection;
import net.minecraftforge.client.event.GuiOpenEvent;
import java.awt.Point;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.network.NEIClientPacketHandler;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.config.KeyBindings;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;
import codechicken.nei.guihook.IContainerTooltipHandler;
import codechicken.nei.guihook.IContainerDrawHandler;
import codechicken.nei.guihook.IContainerObjectHandler;
import codechicken.nei.guihook.IInputHandler;
import java.util.LinkedList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class NEIClientEventHandler
{
    public static NEIClientEventHandler INSTANCE;
    public static final LinkedList<IInputHandler> inputHandlers;
    public static final LinkedList<IContainerObjectHandler> objectHandlers;
    public static final LinkedList<IContainerDrawHandler> drawHandlers;
    public static final LinkedList<IContainerTooltipHandler> tooltipHandlers;
    private static List<IContainerTooltipHandler> instanceTooltipHandlers;
    private static GuiScreen lastGui;
    
    public static void addInputHandler(final IInputHandler handler) {
        NEIClientEventHandler.inputHandlers.add(handler);
    }
    
    public static void addTooltipHandler(final IContainerTooltipHandler handler) {
        NEIClientEventHandler.tooltipHandlers.add(handler);
    }
    
    public static void addDrawHandler(final IContainerDrawHandler handler) {
        NEIClientEventHandler.drawHandlers.add(handler);
    }
    
    public static void addObjectHandler(final IContainerObjectHandler handler) {
        NEIClientEventHandler.objectHandlers.add(handler);
    }
    
    private NEIClientEventHandler() {
    }
    
    public void init() {
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onKeyTypedPre(final GuiScreenEvent.KeyboardInputEvent.Pre event) {
        final GuiScreen gui = event.getGui();
        if (gui instanceof GuiContainer) {
            final char c = Keyboard.getEventCharacter();
            final int eventKey = Keyboard.getEventKey();
            if ((eventKey == 0 && c >= ' ') || Keyboard.getEventKeyState()) {
                IInputHandler handler = null;
                NEIClientEventHandler.inputHandlers.forEach(handler -> handler.onKeyTyped(gui, c, eventKey));
                final Iterator<Object> iterator = NEIClientEventHandler.inputHandlers.iterator();
                while (iterator.hasNext()) {
                    handler = iterator.next();
                    if (handler.keyTyped(gui, c, eventKey)) {
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onKeyTypedPost(final GuiScreenEvent.KeyboardInputEvent.Post event) {
        final GuiScreen gui = event.getGui();
        if (gui instanceof GuiContainer) {
            final char c = Keyboard.getEventCharacter();
            final int eventKey = Keyboard.getEventKey();
            if ((eventKey == 0 && c >= ' ') || Keyboard.getEventKeyState()) {
                if (eventKey != 1) {
                    for (final IInputHandler inputhander : NEIClientEventHandler.inputHandlers) {
                        if (inputhander.lastKeyTyped(gui, c, eventKey)) {
                            event.setCanceled(true);
                            return;
                        }
                    }
                }
                if (KeyBindings.get("nei.options.keys.gui.enchant").isActiveAndMatches(eventKey) && NEIClientConfig.canPerformAction("enchant")) {
                    NEIClientPacketHandler.sendOpenEnchantmentWindow();
                    event.setCanceled(true);
                }
                if (KeyBindings.get("nei.options.keys.gui.potion").isActiveAndMatches(eventKey) && NEIClientConfig.canPerformAction("potion")) {
                    NEIClientPacketHandler.sendOpenPotionWindow();
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onMouseEventPre(final GuiScreenEvent.MouseInputEvent.Pre event) {
        final GuiScreen gui = event.getGui();
        if (gui instanceof GuiContainer) {
            final Point mousePos = GuiDraw.getMousePosition();
            final int mouseButton = Mouse.getEventButton();
            if (Mouse.getEventButtonState()) {
                gui.field_146288_g = Minecraft.func_71386_F();
                IInputHandler handler = null;
                NEIClientEventHandler.inputHandlers.forEach(handler -> handler.onMouseClicked(gui, mousePos.x, mousePos.y, mouseButton));
                final Iterator<Object> iterator = NEIClientEventHandler.inputHandlers.iterator();
                while (iterator.hasNext()) {
                    handler = iterator.next();
                    if (handler.mouseClicked(gui, mousePos.x, mousePos.y, mouseButton)) {
                        event.setCanceled(true);
                    }
                }
            }
            else if (mouseButton != -1) {
                final IInputHandler handler;
                NEIClientEventHandler.inputHandlers.forEach(handler -> handler.onMouseUp(gui, mousePos.x, mousePos.y, mouseButton));
            }
            else if (mouseButton != -1 && gui.field_146288_g > 0L) {
                final long heldTime = Minecraft.func_71386_F() - gui.field_146288_g;
                final IInputHandler handler;
                NEIClientEventHandler.inputHandlers.forEach(handler -> handler.onMouseDragged(gui, mousePos.x, mousePos.y, mouseButton, heldTime));
            }
        }
    }
    
    @SubscribeEvent
    public void onMouseEventPost(final GuiScreenEvent.MouseInputEvent.Post event) {
        final GuiScreen gui = event.getGui();
        if (gui instanceof GuiContainer) {
            final Point mousePos = GuiDraw.getMousePosition();
            if (Mouse.getEventButtonState()) {
                final int mouseButton = Mouse.getEventButton();
                final IInputHandler handler;
                NEIClientEventHandler.inputHandlers.forEach(handler -> handler.onMouseClickedPost(gui, mousePos.x, mousePos.y, mouseButton));
            }
            final int i = Mouse.getDWheel();
            if (i != 0) {
                final int scrolled = (i > 0) ? 1 : -1;
                for (final IInputHandler handler : NEIClientEventHandler.inputHandlers) {
                    if (handler.mouseScrolled(gui, mousePos.x, mousePos.y, scrolled)) {
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void potionShiftEvent(final GuiScreenEvent.PotionShiftEvent event) {
        event.setCanceled(true);
    }
    
    @SubscribeEvent
    public void containerInitEvent(final GuiScreenEvent.InitGuiEvent.Pre event) {
        if (event.getGui() instanceof GuiContainer) {
            final GuiContainer container = (GuiContainer)event.getGui();
            NEIClientEventHandler.objectHandlers.forEach(handler -> handler.load(container));
        }
    }
    
    @SubscribeEvent
    public void guiOpenEvent(final GuiOpenEvent event) {
        if (event.getGui() instanceof GuiContainer && NEIClientEventHandler.lastGui != event.getGui()) {
            if (event.getGui() == null) {
                NEIClientEventHandler.instanceTooltipHandlers = null;
            }
            else {
                NEIClientEventHandler.instanceTooltipHandlers = new LinkedList<IContainerTooltipHandler>();
                if (event.getGui() instanceof IContainerTooltipHandler) {
                    NEIClientEventHandler.instanceTooltipHandlers.add((IContainerTooltipHandler)event.getGui());
                }
                NEIClientEventHandler.instanceTooltipHandlers.addAll(NEIClientEventHandler.tooltipHandlers);
            }
            NEIClientEventHandler.lastGui = event.getGui();
        }
    }
    
    @SubscribeEvent
    public void clientTickEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            if (minecraft.field_71462_r instanceof GuiContainer) {
                NEIClientEventHandler.objectHandlers.forEach(handler -> handler.guiTick((GuiContainer)minecraft.field_71462_r));
            }
        }
    }
    
    @SubscribeEvent
    public void drawScreenPost(final GuiScreenEvent.DrawScreenEvent.Post event) {
        final GuiScreen screen = event.getGui();
        final Point mousePos = GuiDraw.getMousePosition();
        final List<String> tooltip = new LinkedList<String>();
        ItemStack stack = ItemStack.field_190927_a;
        if (NEIClientEventHandler.instanceTooltipHandlers != null) {
            NEIClientEventHandler.instanceTooltipHandlers.forEach(handler -> handler.handleTooltip(screen, mousePos.x, mousePos.y, tooltip));
        }
        if (screen instanceof GuiContainer && tooltip.isEmpty() && GuiHelper.shouldShowTooltip(screen)) {
            final GuiContainer container = (GuiContainer)screen;
            stack = GuiHelper.getStackMouseOver(container, false);
            if (!stack.func_190926_b()) {
                tooltip.clear();
                tooltip.addAll(GuiHelper.itemDisplayNameMultiline(stack, container, false));
            }
        }
        GuiDraw.drawMultiLineTip(stack, mousePos.x + 10, mousePos.y - 12, (List)tooltip);
    }
    
    @SubscribeEvent
    public void foregroundRenderEvent(final GuiContainerEvent.DrawForeground event) {
        final GuiContainer container = event.getGuiContainer();
        GlStateTracker.pushState();
        final Point mousePos = GuiDraw.getMousePosition();
        GlStateManager.func_179109_b((float)(-container.getGuiLeft()), (float)(-container.getGuiTop()), 100.0f);
        NEIClientEventHandler.drawHandlers.forEach(handler -> handler.renderObjects(container, mousePos.x, mousePos.y));
        NEIClientEventHandler.drawHandlers.forEach(handler -> handler.postRenderObjects(container, mousePos.x, mousePos.y));
        GlStateManager.func_179109_b((float)container.getGuiLeft(), (float)container.getGuiTop(), -100.0f);
        GuiHelper.enable3DRender();
        GlStateManager.func_179094_E();
        for (final Slot slot : container.field_147002_h.field_75151_b) {
            GlStateTracker.pushState();
            NEIClientEventHandler.drawHandlers.forEach(handler -> handler.renderSlotOverlay(container, slot));
            GlStateTracker.popState();
        }
        GlStateManager.func_179121_F();
        GlStateTracker.popState();
    }
    
    @SubscribeEvent
    public void tooltipPreEvent(final RenderTooltipEvent.Pre event) {
        event.setY(MathHelper.clip(event.getY(), 8, event.getScreenHeight() - 8));
    }
    
    @SubscribeEvent
    public void itemTooltipEvent(final ItemTooltipEvent event) {
        if (NEIClientEventHandler.instanceTooltipHandlers != null && Minecraft.func_71410_x().field_71462_r != null) {
            final GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
            NEIClientEventHandler.instanceTooltipHandlers.forEach(handler -> handler.handleItemDisplayName(screen, event.getItemStack(), event.getToolTip()));
        }
    }
    
    static {
        NEIClientEventHandler.INSTANCE = new NEIClientEventHandler();
        inputHandlers = new LinkedList<IInputHandler>();
        objectHandlers = new LinkedList<IContainerObjectHandler>();
        drawHandlers = new LinkedList<IContainerDrawHandler>();
        tooltipHandlers = new LinkedList<IContainerTooltipHandler>();
    }
}
