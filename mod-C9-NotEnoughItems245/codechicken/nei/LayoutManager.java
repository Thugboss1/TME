// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import net.minecraft.client.Minecraft;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.inventory.Slot;
import java.util.Set;
import java.util.Comparator;
import codechicken.nei.widget.WidgetZOrder;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import codechicken.nei.gui.GuiExtendedCreativeInv;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import codechicken.nei.util.ItemList;
import codechicken.nei.network.NEIClientPacketHandler;
import codechicken.nei.widget.action.NEIActions;
import codechicken.lib.vec.Rectangle4i;
import codechicken.lib.gui.GuiDraw;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.widget.SearchField;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.api.GuiInfo;
import codechicken.nei.util.helper.GuiHelper;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import codechicken.nei.config.KeyBindings;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.Iterator;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.handler.NEIClientEventHandler;
import codechicken.nei.layout.LayoutStyleTMIOld;
import codechicken.nei.api.API;
import codechicken.nei.layout.LayoutStyleMinecraft;
import codechicken.nei.layout.LayoutStyle;
import java.util.HashMap;
import codechicken.nei.widget.ButtonCycled;
import codechicken.nei.widget.Label;
import codechicken.nei.widget.Button;
import codechicken.nei.widget.TextField;
import codechicken.nei.widget.SubsetWidget;
import codechicken.nei.widget.ItemPanel;
import java.util.TreeSet;
import codechicken.nei.widget.Widget;
import codechicken.nei.handler.KeyManager;
import codechicken.nei.guihook.IContainerObjectHandler;
import codechicken.nei.guihook.IContainerDrawHandler;
import codechicken.nei.guihook.IContainerTooltipHandler;
import codechicken.nei.guihook.IInputHandler;

public class LayoutManager implements IInputHandler, IContainerTooltipHandler, IContainerDrawHandler, IContainerObjectHandler, KeyManager.IKeyStateTracker
{
    private static LayoutManager instance;
    private static Widget inputFocused;
    private static TreeSet<Widget> drawWidgets;
    private static TreeSet<Widget> controlWidgets;
    private static boolean showItemPanel;
    public static ItemPanel itemPanel;
    public static SubsetWidget dropDown;
    public static TextField searchField;
    public static Button options;
    public static Button prev;
    public static Button next;
    public static Label pageLabel;
    public static Button more;
    public static Button less;
    public static ItemQuantityField quantity;
    public static SaveLoadButton[] stateButtons;
    public static Button[] deleteButtons;
    public static Button delete;
    public static ButtonCycled gamemode;
    public static Button rain;
    public static Button magnet;
    public static Button[] timeButtons;
    public static Button heal;
    public static HashMap<Integer, LayoutStyle> layoutStyles;
    
    public static void load() {
        API.addLayoutStyle(0, new LayoutStyleMinecraft());
        API.addLayoutStyle(1, new LayoutStyleTMIOld());
        LayoutManager.instance = new LayoutManager();
        KeyManager.trackers.add(LayoutManager.instance);
        NEIClientEventHandler.addInputHandler(LayoutManager.instance);
        NEIClientEventHandler.addTooltipHandler(LayoutManager.instance);
        NEIClientEventHandler.addDrawHandler(LayoutManager.instance);
        NEIClientEventHandler.addObjectHandler(LayoutManager.instance);
        init();
    }
    
    @Override
    public void onMouseClicked(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        if (NEIClientConfig.isHidden()) {
            return;
        }
        for (final Widget widget : LayoutManager.controlWidgets) {
            widget.onGuiClick(mouseX, mouseY);
        }
    }
    
    @Override
    public boolean mouseClicked(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        if (NEIClientConfig.isHidden()) {
            return false;
        }
        if (!NEIClientConfig.isEnabled()) {
            return LayoutManager.options.contains(mouseX, mouseY) && LayoutManager.options.handleClick(mouseX, mouseY, button);
        }
        for (final Widget widget : LayoutManager.controlWidgets) {
            widget.onGuiClick(mouseX, mouseY);
            if (widget.contains(mouseX, mouseY)) {
                if (widget.handleClick(mouseX, mouseY, button)) {
                    return true;
                }
                continue;
            }
            else {
                if (widget.handleClickExt(mouseX, mouseY, button)) {
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public boolean objectUnderMouse(final GuiContainer gui, final int mousex, final int mousey) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled()) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                if (widget.contains(mousex, mousey)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean keyTyped(final GuiScreen gui, final char keyChar, final int keyID) {
        if (NEIClientConfig.isEnabled() && !NEIClientConfig.isHidden()) {
            if (LayoutManager.inputFocused != null) {
                return LayoutManager.inputFocused.handleKeyPress(keyID, keyChar);
            }
            for (final Widget widget : LayoutManager.controlWidgets) {
                if (widget.handleKeyPress(keyID, keyChar)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public void onKeyTyped(final GuiScreen gui, final char keyChar, final int keyID) {
    }
    
    @Override
    public boolean lastKeyTyped(final GuiScreen gui, final char keyChar, final int keyID) {
        if (KeyBindings.get("nei.options.keys.gui.hide").isActiveAndMatches(keyID)) {
            NEIClientConfig.toggleBooleanSetting("inventory.hidden");
            return false;
        }
        if (NEIClientConfig.isEnabled() && !NEIClientConfig.isHidden()) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                if (LayoutManager.inputFocused == null) {
                    widget.lastKeyTyped(keyID, keyChar);
                }
            }
        }
        return false;
    }
    
    @Override
    public void onMouseUp(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled()) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                widget.mouseUp(mouseX, mouseY, button);
            }
        }
    }
    
    @Override
    public void onMouseDragged(final GuiScreen gui, final int mouseX, final int mouseY, final int button, final long heldTime) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled()) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                widget.mouseDragged(mouseX, mouseY, button, heldTime);
            }
        }
    }
    
    @Override
    public ItemStack getStackUnderMouse(final GuiContainer gui, final int mousex, final int mousey) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled()) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                final ItemStack stack = widget.getStackMouseOver(mousex, mousey);
                if (!stack.func_190926_b()) {
                    return stack;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void renderObjects(final GuiContainer gui, final int mousex, final int mousey) {
        if (!NEIClientConfig.isHidden()) {
            layout(gui);
            if (NEIClientConfig.isEnabled()) {
                getLayoutStyle().drawBackground(gui);
                for (final Widget widget : LayoutManager.drawWidgets) {
                    widget.draw(mousex, mousey);
                }
            }
            else {
                LayoutManager.options.draw(mousex, mousey);
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179097_i();
        }
        else {
            LayoutManager.showItemPanel = false;
        }
    }
    
    @Override
    public void postRenderObjects(final GuiContainer gui, final int mousex, final int mousey) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled()) {
            for (final Widget widget : LayoutManager.drawWidgets) {
                widget.postDraw(mousex, mousey);
            }
        }
    }
    
    @Override
    public void handleTooltip(final GuiScreen gui, final int mousex, final int mousey, final List<String> currenttip) {
        if (!NEIClientConfig.isHidden() && NEIClientConfig.isEnabled() && GuiHelper.shouldShowTooltip(gui)) {
            for (final Widget widget : LayoutManager.controlWidgets) {
                widget.handleTooltip(mousex, mousey, currenttip);
            }
        }
    }
    
    @Override
    public void handleItemDisplayName(final GuiScreen gui, final ItemStack stack, final List<String> currenttip) {
    }
    
    public static void layout(final GuiContainer gui) {
        final VisibilityData visiblity = new VisibilityData();
        if (NEIClientConfig.isHidden()) {
            visiblity.showNEI = false;
        }
        if (gui.field_146295_m - gui.getYSize() <= 40) {
            visiblity.showSearchSection = false;
        }
        if (gui.getGuiLeft() - 4 < 76) {
            visiblity.showWidgets = false;
        }
        for (final INEIGuiHandler handler : GuiInfo.guiHandlers) {
            handler.modifyVisibility(gui, visiblity);
        }
        visiblity.translateDependencies();
        getLayoutStyle().layout(gui, visiblity);
        updateWidgetVisiblities(gui, visiblity);
    }
    
    private static void init() {
        LayoutManager.itemPanel = new ItemPanel();
        LayoutManager.dropDown = new SubsetWidget();
        LayoutManager.searchField = new SearchField("search");
        LayoutManager.options = new Button("Options") {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    NEIClientConfig.getOptionList().openGui((GuiScreen)NEIClientUtils.getGuiContainer(), false);
                    return true;
                }
                return false;
            }
            
            @Override
            public String getRenderLabel() {
                return NEIClientUtils.translate("inventory.options", new Object[0]);
            }
        };
        LayoutManager.prev = new Button("Prev") {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    LayoutManager.itemPanel.scroll(-1);
                    return true;
                }
                return false;
            }
            
            @Override
            public String getRenderLabel() {
                return NEIClientUtils.translate("inventory.prev", new Object[0]);
            }
        };
        LayoutManager.next = new Button("Next") {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    LayoutManager.itemPanel.scroll(1);
                    return true;
                }
                return false;
            }
            
            @Override
            public String getRenderLabel() {
                return NEIClientUtils.translate("inventory.next", new Object[0]);
            }
        };
        LayoutManager.pageLabel = new Label("(0/0)", true);
        LayoutManager.more = new Button("+") {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (rightclick) {
                    return false;
                }
                final int modifier = NEIClientUtils.controlKey() ? 64 : (NEIClientUtils.shiftKey() ? 10 : 1);
                int quantity = NEIClientConfig.getItemQuantity() + modifier;
                if (quantity < 0) {
                    quantity = 0;
                }
                NEIClientUtils.setItemQuantity(quantity);
                return true;
            }
        };
        LayoutManager.less = new Button("-") {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (rightclick) {
                    return false;
                }
                final int modifier = NEIClientUtils.controlKey() ? -64 : (NEIClientUtils.shiftKey() ? -10 : -1);
                int quantity = NEIClientConfig.getItemQuantity() + modifier;
                if (quantity < 0) {
                    quantity = 0;
                }
                NEIClientUtils.setItemQuantity(quantity);
                return true;
            }
        };
        LayoutManager.quantity = new ItemQuantityField("quantity");
        LayoutManager.stateButtons = new SaveLoadButton[7];
        LayoutManager.deleteButtons = new Button[7];
        for (int i = 0; i < 7; ++i) {
            final int savestate = i;
            LayoutManager.stateButtons[i] = new SaveLoadButton("") {
                @Override
                public boolean onButtonPress(final boolean rightclick) {
                    if (NEIClientConfig.isStateSaved(savestate)) {
                        NEIClientConfig.loadState(savestate);
                    }
                    else {
                        NEIClientConfig.saveState(savestate);
                    }
                    return true;
                }
                
                @Override
                public void onTextChange() {
                    final NBTTagCompound statelist = NEIClientConfig.global.nbt.func_74775_l("statename");
                    NEIClientConfig.global.nbt.func_74782_a("statename", (NBTBase)statelist);
                    statelist.func_74778_a("" + savestate, this.label);
                    NEIClientConfig.global.saveNBT();
                }
            };
            LayoutManager.deleteButtons[i] = new Button("x") {
                @Override
                public boolean onButtonPress(final boolean rightclick) {
                    if (!rightclick) {
                        NEIClientConfig.clearState(savestate);
                        return true;
                    }
                    return false;
                }
            };
        }
        LayoutManager.delete = new Button() {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if ((this.state & 0x3) == 0x2) {
                    return false;
                }
                final ItemStack held = NEIClientUtils.getHeldItem();
                if (!held.func_190926_b()) {
                    if (NEIClientUtils.shiftKey()) {
                        NEIClientUtils.deleteHeldItem();
                        NEIClientUtils.deleteItemsOfType(held);
                    }
                    else if (rightclick) {
                        NEIClientUtils.decreaseSlotStack(-999);
                    }
                    else {
                        NEIClientUtils.deleteHeldItem();
                    }
                }
                else if (NEIClientUtils.shiftKey()) {
                    NEIClientUtils.deleteEverything();
                }
                else {
                    NEIController.toggleDeleteMode();
                }
                return true;
            }
            
            @Override
            public String getButtonTip() {
                if ((this.state & 0x3) != 0x2) {
                    if (NEIClientUtils.shiftKey()) {
                        return NEIClientUtils.translate("inventory.delete.inv", new Object[0]);
                    }
                    if (NEIController.canUseDeleteMode()) {
                        return getStateTip("delete", this.state);
                    }
                }
                return null;
            }
            
            @Override
            public void postDraw(final int mousex, final int mousey) {
                if (this.contains(mousex, mousey) && !NEIClientUtils.getHeldItem().func_190926_b() && (this.state & 0x3) != 0x2) {
                    GuiDraw.drawTip(mousex + 9, mousey, NEIClientUtils.translate("inventory.delete." + (NEIClientUtils.shiftKey() ? "all" : "one"), GuiHelper.itemDisplayNameShort(NEIClientUtils.getHeldItem())));
                }
            }
        };
        LayoutManager.gamemode = new ButtonCycled() {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    NEIClientUtils.cycleGamemode();
                    return true;
                }
                return false;
            }
            
            @Override
            public String getButtonTip() {
                return NEIClientUtils.translate("inventory.gamemode." + NEIClientUtils.getNextGamemode(), new Object[0]);
            }
        };
        LayoutManager.gamemode.icons = new Rectangle4i[3];
        LayoutManager.rain = new Button() {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (handleDisabledButtonPress("rain", rightclick)) {
                    return true;
                }
                if (!rightclick) {
                    NEIClientUtils.toggleRaining();
                    return true;
                }
                return false;
            }
            
            @Override
            public String getButtonTip() {
                return getStateTip("rain", this.state);
            }
        };
        LayoutManager.magnet = new Button() {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    NEIClientUtils.toggleMagnetMode();
                    return true;
                }
                return false;
            }
            
            @Override
            public String getButtonTip() {
                return getStateTip("magnet", this.state);
            }
        };
        for (int i = 0; i < 4; ++i) {
            final int zone = i;
            LayoutManager.timeButtons[i] = new Button() {
                @Override
                public boolean onButtonPress(final boolean rightclick) {
                    if (handleDisabledButtonPress(NEIActions.timeZones[zone], rightclick)) {
                        return true;
                    }
                    if (!rightclick) {
                        NEIClientUtils.setHourForward(zone * 6);
                        return true;
                    }
                    return false;
                }
                
                @Override
                public String getButtonTip() {
                    return getTimeTip(NEIActions.timeZones[zone], this.state);
                }
            };
        }
        LayoutManager.heal = new Button() {
            @Override
            public boolean onButtonPress(final boolean rightclick) {
                if (!rightclick) {
                    NEIClientUtils.healPlayer();
                    return true;
                }
                return false;
            }
            
            @Override
            public String getButtonTip() {
                return NEIClientUtils.translate("inventory.heal", new Object[0]);
            }
        };
        final Button delete = LayoutManager.delete;
        delete.state |= 0x4;
        final ButtonCycled gamemode = LayoutManager.gamemode;
        gamemode.state |= 0x4;
        final Button rain = LayoutManager.rain;
        rain.state |= 0x4;
        final Button magnet = LayoutManager.magnet;
        magnet.state |= 0x4;
    }
    
    private static String getStateTip(final String name, final int state) {
        final String sfx = ((state & 0x3) == 0x2) ? "enable" : (((state & 0x3) == 0x1) ? "0" : "1");
        return NEIClientUtils.translate("inventory." + name + "." + sfx, new Object[0]);
    }
    
    private static String getTimeTip(final String name, final int state) {
        final String sfx = ((state & 0x3) == 0x2) ? "enable" : "set";
        return NEIClientUtils.translate("inventory." + name + "." + sfx, new Object[0]);
    }
    
    private static boolean handleDisabledButtonPress(final String ident, final boolean rightclick) {
        return NEIActions.canDisable.contains(ident) && rightclick != NEIClientConfig.disabledActions.contains(ident) && setPropertyDisabled(ident, rightclick);
    }
    
    private static boolean setPropertyDisabled(final String ident, final boolean disable) {
        if (disable && NEIActions.base(ident).equals("time")) {
            int count = 0;
            for (int i = 0; i < 4; ++i) {
                if (NEIClientConfig.disabledActions.contains(NEIActions.timeZones[i])) {
                    ++count;
                }
            }
            if (count == 3) {
                return false;
            }
        }
        if (NEIClientConfig.hasSMPCounterPart()) {
            NEIClientPacketHandler.sendActionDisableStateChange(ident, disable);
        }
        return true;
    }
    
    @Override
    public void load(final GuiContainer gui) {
        if (NEIClientConfig.isEnabled()) {
            setInputFocused(null);
            ItemList.loadItems.restart();
            getLayoutStyle().init();
            layout(gui);
        }
        NEIController.load(gui);
        if (this.checkCreativeInv(gui) && gui.field_146297_k.field_71462_r instanceof GuiContainerCreative) {
            gui.field_146297_k.func_147108_a((GuiScreen)null);
        }
    }
    
    @Override
    public void refresh(final GuiContainer gui) {
    }
    
    public boolean checkCreativeInv(final GuiContainer gui) {
        if (gui instanceof GuiContainerCreative && NEIClientConfig.invCreativeMode()) {
            NEIClientPacketHandler.sendCreativeInv(true);
            return true;
        }
        if (gui instanceof GuiExtendedCreativeInv && !NEIClientConfig.invCreativeMode()) {
            NEIClientPacketHandler.sendCreativeInv(false);
            return true;
        }
        return false;
    }
    
    public static void updateWidgetVisiblities(final GuiContainer gui, final VisibilityData visiblity) {
        final Set<Widget> newWidgets = new HashSet<Widget>();
        if (!visiblity.showNEI) {
            return;
        }
        newWidgets.add(LayoutManager.options);
        LayoutManager.showItemPanel = visiblity.showItemPanel;
        if (visiblity.showItemPanel) {
            newWidgets.add(LayoutManager.itemPanel);
            newWidgets.add(LayoutManager.prev);
            newWidgets.add(LayoutManager.next);
            newWidgets.add(LayoutManager.pageLabel);
            if (NEIClientConfig.canPerformAction("item")) {
                newWidgets.add(LayoutManager.more);
                newWidgets.add(LayoutManager.less);
                newWidgets.add(LayoutManager.quantity);
            }
        }
        if (visiblity.showSearchSection) {
            newWidgets.add(LayoutManager.dropDown);
            newWidgets.add(LayoutManager.searchField);
        }
        if (NEIClientConfig.canPerformAction("item") && NEIClientConfig.hasSMPCounterPart() && visiblity.showStateButtons) {
            for (int i = 0; i < 7; ++i) {
                newWidgets.add(LayoutManager.stateButtons[i]);
                if (NEIClientConfig.isStateSaved(i)) {
                    newWidgets.add(LayoutManager.deleteButtons[i]);
                }
            }
        }
        if (visiblity.showUtilityButtons) {
            if (NEIClientConfig.canPerformAction("time")) {
                newWidgets.addAll(Arrays.asList(LayoutManager.timeButtons).subList(0, 4));
            }
            if (NEIClientConfig.canPerformAction("rain")) {
                newWidgets.add(LayoutManager.rain);
            }
            if (NEIClientConfig.canPerformAction("heal")) {
                newWidgets.add(LayoutManager.heal);
            }
            if (NEIClientConfig.canPerformAction("magnet")) {
                newWidgets.add(LayoutManager.magnet);
            }
            if (NEIClientUtils.isValidGamemode("creative") || NEIClientUtils.isValidGamemode("creative+") || NEIClientUtils.isValidGamemode("adventure")) {
                newWidgets.add(LayoutManager.gamemode);
            }
            if (NEIClientConfig.canPerformAction("delete")) {
                newWidgets.add(LayoutManager.delete);
            }
        }
        final TreeSet<Widget> newDrawWidgets = new TreeSet<Widget>(new WidgetZOrder(false));
        final TreeSet<Widget> newControlWidgets = new TreeSet<Widget>(new WidgetZOrder(true));
        newDrawWidgets.addAll(newWidgets);
        newControlWidgets.addAll(newWidgets);
        LayoutManager.drawWidgets = newDrawWidgets;
        LayoutManager.controlWidgets = newControlWidgets;
    }
    
    public static LayoutStyle getLayoutStyle(final int id) {
        LayoutStyle style = LayoutManager.layoutStyles.get(id);
        if (style == null) {
            style = LayoutManager.layoutStyles.get(0);
        }
        return style;
    }
    
    public static LayoutStyle getLayoutStyle() {
        return getLayoutStyle(NEIClientConfig.getLayoutStyle());
    }
    
    @Deprecated
    private static void addWidget(final Widget widget) {
        LayoutManager.drawWidgets.add(widget);
        LayoutManager.controlWidgets.add(widget);
    }
    
    @Override
    public void guiTick(final GuiContainer gui) {
        if (this.checkCreativeInv(gui)) {
            return;
        }
        if (!NEIClientConfig.isEnabled()) {
            return;
        }
        for (final Widget widget : LayoutManager.controlWidgets) {
            widget.update();
        }
    }
    
    @Override
    public boolean mouseScrolled(final GuiScreen gui, final int mouseX, final int mouseY, final int scrolled) {
        if (NEIClientConfig.isHidden() || !NEIClientConfig.isEnabled()) {
            return false;
        }
        for (final Widget widget : LayoutManager.controlWidgets) {
            if (widget.onMouseWheel(scrolled, mouseX, mouseY)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean shouldShowTooltip(final GuiScreen gui) {
        return LayoutManager.itemPanel.draggedStack.func_190926_b() && gui instanceof GuiContainer;
    }
    
    public static Widget getInputFocused() {
        return LayoutManager.inputFocused;
    }
    
    public static void setInputFocused(final Widget widget) {
        if (LayoutManager.inputFocused != null) {
            LayoutManager.inputFocused.loseFocus();
        }
        LayoutManager.inputFocused = widget;
        if (LayoutManager.inputFocused != null) {
            LayoutManager.inputFocused.gainFocus();
        }
    }
    
    @Override
    public void renderSlotOverlay(final GuiContainer window, final Slot slot) {
        final ItemStack item = slot.func_75211_c();
        if (NEIClientConfig.world.nbt.func_74767_n("searchinventories")) {
            if (item == null) {
                if (NEIClientConfig.getSearchExpression().equals("")) {
                    return;
                }
            }
            else if (ItemList.getItemListFilter().matches(item)) {
                return;
            }
            GlStateManager.func_179140_f();
            GlStateManager.func_179109_b(0.0f, 0.0f, 350.0f);
            GuiDraw.drawRect(slot.field_75223_e, slot.field_75221_f, 16, 16, Integer.MIN_VALUE);
            GlStateManager.func_179109_b(0.0f, 0.0f, -350.0f);
            GlStateManager.func_179145_e();
        }
    }
    
    public static void drawIcon(final int x, final int y, final Rectangle4i image) {
        TextureUtils.changeTexture("nei:textures/nei_sprites.png");
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GuiDraw.drawTexturedModalRect(x, y, image.x, image.y, image.w, image.h);
        GlStateManager.func_179084_k();
    }
    
    public static void drawButtonBackground(final int x, final int y, final int w, final int h, final boolean edges, final int type) {
        int wtiles = 0;
        int ew = w;
        if (w / 2 > 100) {
            wtiles = (w - 200) / 50 + 1;
            ew = 200;
        }
        final int w2 = ew / 2;
        final int h2 = h / 2;
        final int w3 = (ew + 1) / 2;
        final int h3 = (h + 1) / 2;
        final int x2 = x + w - w3;
        final int y2 = y + h - h3;
        final int ty = 46 + type * 20;
        final int te = edges ? 0 : 1;
        final int ty2 = ty + te;
        final int tx1 = te;
        final int tx2 = 75;
        final int ty3 = ty + 20 - h3 - te;
        final int tx3 = 200 - w3 - te;
        TextureUtils.changeTexture("textures/gui/widgets.png");
        GuiDraw.drawTexturedModalRect(x, y, tx1, ty2, w2, h2);
        GuiDraw.drawTexturedModalRect(x, y2, tx1, ty3, w2, h3);
        for (int tile = 0; tile < wtiles; ++tile) {
            final int tilex = x + w2 + 50 * tile;
            GuiDraw.drawTexturedModalRect(tilex, y, tx2, ty2, 50, h2);
            GuiDraw.drawTexturedModalRect(tilex, y2, tx2, ty3, 50, h3);
        }
        GuiDraw.drawTexturedModalRect(x2, y, tx3, ty2, w3, h2);
        GuiDraw.drawTexturedModalRect(x2, y2, tx3, ty3, w3, h3);
    }
    
    public static LayoutManager instance() {
        return LayoutManager.instance;
    }
    
    @Override
    public void tickKeyStates() {
        if (Minecraft.func_71410_x().field_71462_r != null) {
            return;
        }
        if (KeyBindings.get("nei.options.keys.world.dawn").func_151468_f()) {
            LayoutManager.timeButtons[0].onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.noon").func_151468_f()) {
            LayoutManager.timeButtons[1].onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.dusk").func_151468_f()) {
            LayoutManager.timeButtons[2].onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.midnight").func_151468_f()) {
            LayoutManager.timeButtons[3].onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.rain").func_151468_f()) {
            LayoutManager.rain.onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.heal").func_151468_f()) {
            LayoutManager.heal.onButtonPress(false);
        }
        if (KeyBindings.get("nei.options.keys.world.creative").func_151468_f()) {
            LayoutManager.gamemode.onButtonPress(false);
        }
    }
    
    public static boolean isItemPanelActive() {
        return LayoutManager.showItemPanel;
    }
    
    static {
        LayoutManager.drawWidgets = new TreeSet<Widget>(new WidgetZOrder(false));
        LayoutManager.controlWidgets = new TreeSet<Widget>(new WidgetZOrder(true));
        LayoutManager.timeButtons = new Button[4];
        LayoutManager.layoutStyles = new HashMap<Integer, LayoutStyle>();
    }
}
