// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.gui.GuiButton;
import java.util.LinkedHashMap;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.gui.FontRenderer;
import com.feed_the_beast.ftblib.lib.util.text_components.Notification;
import com.feed_the_beast.ftblib.net.MessageAdminPanelGui;
import com.feed_the_beast.ftblib.net.MessageMyTeamGui;
import com.feed_the_beast.ftblib.events.client.CustomClickEvent;
import java.lang.reflect.Field;
import com.feed_the_beast.ftblib.FTBLibConfig;
import com.feed_the_beast.ftblib.lib.icon.IconPresets;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.icon.AtlasSpriteIcon;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraftforge.client.event.TextureStitchEvent;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.ScaledResolution;
import com.feed_the_beast.ftblib.lib.icon.IconRenderer;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import java.util.Set;
import com.feed_the_beast.ftblib.lib.util.InvUtils;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.text.ChatType;
import com.feed_the_beast.ftblib.lib.ClientATHelper;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraft.client.gui.chat.IChatListener;
import java.awt.Rectangle;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftblib", value = { Side.CLIENT })
public class FTBLibClientEventHandler
{
    private static Temp currentNotification;
    public static Rectangle lastDrawnArea;
    public static boolean shouldRenderIcons;
    private static final IChatListener CHAT_LISTENER;
    
    @SubscribeEvent
    public static void onConnected(final FMLNetworkEvent.ClientConnectedToServerEvent event) {
        SidedUtils.UNIVERSE_UUID_CLIENT = null;
        FTBLibClientEventHandler.currentNotification = null;
        Temp.MAP.clear();
        ClientATHelper.getChatListeners().get(ChatType.GAME_INFO).clear();
        ClientATHelper.getChatListeners().get(ChatType.GAME_INFO).add(FTBLibClientEventHandler.CHAT_LISTENER);
    }
    
    @SubscribeEvent
    public static void onTooltip(final ItemTooltipEvent event) {
        if (FTBLibClientConfig.item_ore_names) {
            final Collection<String> ores = InvUtils.getOreNames(null, event.getItemStack());
            if (!ores.isEmpty()) {
                event.getToolTip().add(I18n.func_135052_a("ftblib_client.general.item_ore_names.item_tooltip", new Object[0]));
                for (final String or : ores) {
                    event.getToolTip().add("> " + or);
                }
            }
        }
        if (FTBLibClientConfig.item_nbt && GuiScreen.func_146272_n() && Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            final NBTTagCompound nbt = GuiScreen.func_175283_s() ? event.getItemStack().func_77973_b().getNBTShareTag(event.getItemStack()) : event.getItemStack().func_77978_p();
            if (nbt != null) {
                event.getToolTip().add(NBTUtils.getColoredNBTString((NBTBase)nbt));
            }
        }
    }
    
    @SubscribeEvent
    public static void onGuiInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (areButtonsVisible(event.getGui())) {
            event.getButtonList().add(new GuiButtonSidebarGroup((InventoryEffectRenderer)event.getGui()));
        }
    }
    
    public static boolean areButtonsVisible(@Nullable final GuiScreen gui) {
        return FTBLibClientConfig.action_buttons != EnumSidebarButtonPlacement.DISABLED && gui instanceof InventoryEffectRenderer && !SidebarButtonManager.INSTANCE.groups.isEmpty();
    }
    
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            if (Minecraft.func_71410_x().field_71441_e == null) {
                FTBLibClientEventHandler.currentNotification = null;
                Temp.MAP.clear();
            }
            if (FTBLibClientEventHandler.currentNotification != null && FTBLibClientEventHandler.currentNotification.tick()) {
                FTBLibClientEventHandler.currentNotification = null;
            }
            if (FTBLibClientEventHandler.currentNotification == null && !Temp.MAP.isEmpty()) {
                FTBLibClientEventHandler.currentNotification = new Temp((ITextComponent)Temp.MAP.values().iterator().next());
                Temp.MAP.remove(FTBLibClientEventHandler.currentNotification.widget.id);
            }
        }
        else if (event.phase == TickEvent.Phase.END && !ClientUtils.RUN_LATER.isEmpty()) {
            for (final Runnable runnable : new ArrayList(ClientUtils.RUN_LATER)) {
                runnable.run();
            }
            ClientUtils.RUN_LATER.clear();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    public static void onGameOverlayRender(final RenderGameOverlayEvent.Text event) {
        if (FTBLibClientEventHandler.currentNotification != null && !FTBLibClientEventHandler.currentNotification.isImportant()) {
            FTBLibClientEventHandler.currentNotification.render(event.getResolution(), event.getPartialTicks());
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179098_w();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST, receiveCanceled = true)
    public static void onRenderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            if (FTBLibClientEventHandler.shouldRenderIcons) {
                IconRenderer.render();
            }
        }
        else if (FTBLibClientEventHandler.currentNotification != null && FTBLibClientEventHandler.currentNotification.isImportant()) {
            FTBLibClientEventHandler.currentNotification.render(new ScaledResolution(Minecraft.func_71410_x()), event.renderTickTime);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179098_w();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onFrameStart(final TickEvent.RenderTickEvent e) {
    }
    
    @SubscribeEvent
    public static void onDebugInfoEvent(final RenderGameOverlayEvent.Text event) {
        if (FTBLibClientConfig.debug_helper && !Minecraft.func_71410_x().field_71474_y.field_74330_P && Keyboard.isKeyDown(61)) {
            event.getLeft().add(I18n.func_135052_a("debug.help.help", new Object[0]));
        }
    }
    
    @SubscribeEvent
    public static void onBeforeTexturesStitched(final TextureStitchEvent.Pre event) {
        try {
            for (final Field field : GuiIcons.class.getDeclaredFields()) {
                field.setAccessible(true);
                final Object o = field.get(null);
                if (o instanceof AtlasSpriteIcon) {
                    final AtlasSpriteIcon a = (AtlasSpriteIcon)o;
                    event.getMap().func_174942_a(new ResourceLocation(a.name));
                    IconPresets.MAP.put(a.name, a);
                }
            }
        }
        catch (final Exception ex) {
            if (FTBLibConfig.debugging.print_more_errors) {
                ex.printStackTrace();
            }
        }
    }
    
    @SubscribeEvent
    public static void onCustomClick(final CustomClickEvent event) {
        if (event.getID().func_110624_b().equals("ftblib")) {
            final String func_110623_a = event.getID().func_110623_a();
            switch (func_110623_a) {
                case "client_config_gui": {
                    new GuiClientConfig().openGui();
                    break;
                }
                case "my_team_gui": {
                    new MessageMyTeamGui().sendToServer();
                    break;
                }
                case "admin_panel_gui": {
                    new MessageAdminPanelGui().sendToServer();
                    break;
                }
            }
            event.setCanceled(true);
        }
    }
    
    static {
        FTBLibClientEventHandler.lastDrawnArea = new Rectangle();
        FTBLibClientEventHandler.shouldRenderIcons = false;
        CHAT_LISTENER = ((type, component) -> {
            if (type == ChatType.GAME_INFO) {
                if (component instanceof Notification || FTBLibClientConfig.replace_vanilla_status_messages) {
                    final ResourceLocation id = (component instanceof Notification) ? ((Notification)component).getId() : Notification.VANILLA_STATUS;
                    Temp.MAP.remove(id);
                    if (FTBLibClientEventHandler.currentNotification != null && FTBLibClientEventHandler.currentNotification.widget.id.equals((Object)id)) {
                        FTBLibClientEventHandler.currentNotification = null;
                    }
                    Temp.MAP.put(id, component);
                }
                else {
                    Minecraft.func_71410_x().field_71456_v.func_110326_a(component.func_150254_d(), false);
                }
            }
        });
    }
    
    public static class NotificationWidget
    {
        public final ITextComponent notification;
        public final ResourceLocation id;
        public final List<String> text;
        public int width;
        public int height;
        public final FontRenderer font;
        public final long timer;
        
        public NotificationWidget(final ITextComponent n, final FontRenderer f) {
            this.notification = n;
            this.id = ((n instanceof Notification) ? ((Notification)n).getId() : Notification.VANILLA_STATUS);
            this.width = 0;
            this.font = f;
            this.text = new ArrayList<String>();
            this.timer = ((n instanceof Notification) ? ((Notification)n).getTimer().ticks() : 60L);
            String s0;
            try {
                s0 = this.notification.func_150254_d();
            }
            catch (final Exception ex) {
                s0 = TextFormatting.RED + ex.toString();
            }
            for (final String s2 : this.font.func_78271_c(s0, new ScaledResolution(Minecraft.func_71410_x()).func_78326_a())) {
                for (String line : s2.split("\n")) {
                    if (!line.isEmpty()) {
                        line = line.trim();
                        this.text.add(line);
                        this.width = Math.max(this.width, this.font.func_78256_a(line));
                    }
                }
            }
            this.width += 4;
            this.height = this.text.size() * 11;
            if (this.text.isEmpty()) {
                this.width = 20;
                this.height = 20;
            }
        }
    }
    
    private static class Temp
    {
        private static final LinkedHashMap<ResourceLocation, ITextComponent> MAP;
        private long tick;
        private long endTick;
        private NotificationWidget widget;
        
        private Temp(final ITextComponent n) {
            this.widget = new NotificationWidget(n, Minecraft.func_71410_x().field_71466_p);
            final long n2 = -1L;
            this.endTick = n2;
            this.tick = n2;
        }
        
        public void render(final ScaledResolution screen, final float partialTicks) {
            if (this.tick == -1L || this.tick >= this.endTick) {
                return;
            }
            final int alpha = (int)Math.min(255.0f, (this.endTick - this.tick - partialTicks) * 255.0f / 20.0f);
            if (alpha <= 2) {
                return;
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(int)(screen.func_78326_a() / 2.0f), (float)(int)(screen.func_78328_b() - 67.0f), 0.0f);
            GlStateManager.func_179097_i();
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179140_f();
            GlStateManager.func_179147_l();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int offy = -(this.widget.text.size() * 11) / 2;
            for (int i = 0; i < this.widget.text.size(); ++i) {
                final String string = this.widget.text.get(i);
                this.widget.font.func_175063_a(string, -this.widget.font.func_78256_a(string) / 2.0f, (float)(offy + i * 11), 0xFFFFFF | alpha << 24);
            }
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
            GlStateManager.func_179126_j();
        }
        
        private boolean tick() {
            this.tick = Minecraft.func_71410_x().field_71441_e.func_82737_E();
            if (this.endTick == -1L) {
                this.endTick = this.tick + this.widget.timer;
            }
            return this.tick >= this.endTick || Math.min(255.0f, (this.endTick - this.tick) * 255.0f / 20.0f) <= 2.0f;
        }
        
        private boolean isImportant() {
            return this.widget.notification instanceof Notification && ((Notification)this.widget.notification).isImportant();
        }
        
        static {
            MAP = new LinkedHashMap<ResourceLocation, ITextComponent>();
        }
    }
    
    private static class GuiButtonSidebar
    {
        public final int buttonX;
        public final int buttonY;
        public final SidebarButton button;
        public int x;
        public int y;
        
        public GuiButtonSidebar(final int x, final int y, final SidebarButton b) {
            this.buttonX = x;
            this.buttonY = y;
            this.button = b;
        }
    }
    
    private static class GuiButtonSidebarGroup extends GuiButton
    {
        private final InventoryEffectRenderer gui;
        public final List<GuiButtonSidebar> buttons;
        private GuiButtonSidebar mouseOver;
        
        public GuiButtonSidebarGroup(final InventoryEffectRenderer g) {
            super(495829, 0, 0, 0, 0, "");
            this.gui = g;
            this.buttons = new ArrayList<GuiButtonSidebar>();
        }
        
        public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
            this.buttons.clear();
            this.mouseOver = null;
            int ry = 0;
            final boolean top = FTBLibClientConfig.action_buttons.top() || !this.gui.field_146297_k.field_71439_g.func_70651_bq().isEmpty() || (this.gui instanceof GuiInventory && ((GuiInventory)this.gui).func_194310_f().func_191878_b());
            for (final SidebarButtonGroup group : SidebarButtonManager.INSTANCE.groups) {
                int rx = 0;
                boolean addedAny = false;
                for (final SidebarButton button : group.getButtons()) {
                    if (button.isActuallyVisible()) {
                        this.buttons.add(new GuiButtonSidebar(rx, ry, button));
                        ++rx;
                        addedAny = true;
                    }
                }
                if (addedAny) {
                    ++ry;
                }
            }
            final int guiLeft = this.gui.getGuiLeft();
            final int guiTop = this.gui.getGuiTop();
            if (top) {
                for (final GuiButtonSidebar button2 : this.buttons) {
                    button2.x = 1 + button2.buttonX * 17;
                    button2.y = 1 + button2.buttonY * 17;
                }
            }
            else {
                int offsetY = 8;
                if (this.gui instanceof GuiContainerCreative) {
                    offsetY = 6;
                }
                for (final GuiButtonSidebar button3 : this.buttons) {
                    button3.x = guiLeft - 18 - button3.buttonY * 17;
                    button3.y = guiTop + offsetY + button3.buttonX * 17;
                }
            }
            this.field_146128_h = Integer.MAX_VALUE;
            this.field_146129_i = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int maxY = Integer.MIN_VALUE;
            for (final GuiButtonSidebar b : this.buttons) {
                if (b.x >= 0 && b.y >= 0) {
                    this.field_146128_h = Math.min(this.field_146128_h, b.x);
                    this.field_146129_i = Math.min(this.field_146129_i, b.y);
                    maxX = Math.max(maxX, b.x + 16);
                    maxY = Math.max(maxY, b.y + 16);
                }
                if (mx >= b.x && my >= b.y && mx < b.x + 16 && my < b.y + 16) {
                    this.mouseOver = b;
                }
            }
            this.field_146128_h -= 2;
            this.field_146129_i -= 2;
            maxX += 2;
            maxY += 2;
            this.field_146120_f = maxX - this.field_146128_h;
            this.field_146121_g = maxY - this.field_146129_i;
            this.field_73735_i = 0.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
            final FontRenderer font = mc.field_71466_p;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            for (final GuiButtonSidebar b2 : this.buttons) {
                b2.button.getIcon().draw(b2.x, b2.y, 16, 16);
                if (b2 == this.mouseOver) {
                    Color4I.WHITE.withAlpha(33).draw(b2.x, b2.y, 16, 16);
                }
                if (b2.button.getCustomTextHandler() != null) {
                    final String text = b2.button.getCustomTextHandler().get();
                    if (text.isEmpty()) {
                        continue;
                    }
                    final int nw = font.func_78256_a(text);
                    final int width = 16;
                    Color4I.LIGHT_RED.draw(b2.x + width - nw, b2.y - 1, nw + 1, 9);
                    font.func_78276_b(text, b2.x + width - nw + 1, b2.y, -1);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
            if (this.mouseOver != null) {
                final int mx2 = mx + 10;
                final int my2 = Math.max(3, my - 9);
                final List<String> list = new ArrayList<String>();
                list.add(I18n.func_135052_a(this.mouseOver.button.getLangKey(), new Object[0]));
                if (this.mouseOver.button.getTooltipHandler() != null) {
                    this.mouseOver.button.getTooltipHandler().accept(list);
                }
                int tw = 0;
                for (final String s : list) {
                    tw = Math.max(tw, font.func_78256_a(s));
                }
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 500.0f);
                GlStateManager.func_179147_l();
                GlStateManager.func_179112_b(770, 771);
                Color4I.DARK_GRAY.draw(mx2 - 3, my2 - 2, tw + 6, 2 + list.size() * 10);
                for (int i = 0; i < list.size(); ++i) {
                    font.func_78276_b((String)list.get(i), mx2, my2 + i * 10, -1);
                }
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            this.field_73735_i = 0.0f;
            FTBLibClientEventHandler.lastDrawnArea = new Rectangle(this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g);
        }
        
        public boolean func_146116_c(final Minecraft mc, final int mx, final int my) {
            if (super.func_146116_c(mc, mx, my)) {
                if (this.mouseOver != null) {
                    this.mouseOver.button.onClicked(GuiScreen.func_146272_n());
                }
                return true;
            }
            return false;
        }
    }
}
