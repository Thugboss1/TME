// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import net.minecraft.client.gui.inventory.GuiContainerCreative;
import java.awt.Point;
import codechicken.lib.gui.GuiDraw;
import net.minecraft.inventory.Slot;
import codechicken.nei.util.ItemInfo;
import net.minecraft.client.Minecraft;
import codechicken.nei.util.helper.GuiHelper;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.network.NEIClientPacketHandler;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.nei.api.API;
import codechicken.nei.api.INEIGuiHandler;
import codechicken.nei.api.GuiInfo;
import net.minecraft.client.gui.inventory.GuiContainer;
import codechicken.nei.handler.NEIClientEventHandler;
import net.minecraft.item.ItemStack;
import codechicken.nei.handler.FastTransferManager;
import codechicken.nei.guihook.IInputHandler;

public class NEIController implements IInputHandler
{
    private static NEIController instance;
    public static FastTransferManager fastTransferManager;
    private static boolean deleteMode;
    private static int pickedUpFromSlot;
    private static int selectedItem;
    private ItemStack heldTracker;
    
    public static void load() {
        NEIClientEventHandler.addInputHandler(NEIController.instance);
    }
    
    public static void load(final GuiContainer gui) {
        NEIController.deleteMode = false;
        GuiInfo.clearGuiHandlers();
        NEIController.fastTransferManager = null;
        if (!NEIClientConfig.isEnabled()) {
            return;
        }
        NEIController.fastTransferManager = new FastTransferManager();
        if (gui instanceof INEIGuiHandler) {
            API.registerNEIGuiHandler((INEIGuiHandler)gui);
        }
    }
    
    public static boolean isSpreading(final GuiContainer gui) {
        return gui.field_147007_t && gui.field_147008_s.size() > 1;
    }
    
    public static void processCreativeCycling(final InventoryPlayer inventory) {
        if (NEIClientConfig.invCreativeMode() && NEIClientUtils.controlKey() && NEIController.selectedItem != inventory.field_70461_c) {
            if (inventory.field_70461_c == NEIController.selectedItem + 1 || (inventory.field_70461_c == 0 && NEIController.selectedItem == 8)) {
                NEIClientPacketHandler.sendCreativeScroll(1);
                inventory.field_70461_c = NEIController.selectedItem;
            }
            else if (inventory.field_70461_c == NEIController.selectedItem - 1 || (inventory.field_70461_c == 8 && NEIController.selectedItem == 0)) {
                NEIClientPacketHandler.sendCreativeScroll(-1);
                inventory.field_70461_c = NEIController.selectedItem;
            }
        }
        NEIController.selectedItem = inventory.field_70461_c;
    }
    
    @Override
    public boolean lastKeyTyped(final GuiScreen gui, final char keyChar, final int keyCode) {
        if (gui instanceof GuiContainer) {
            final GuiContainer container = (GuiContainer)gui;
            if (!NEIClientConfig.isEnabled() || GuiInfo.hasCustomSlots(container) || isSpreading(container)) {
                return false;
            }
            final Slot slot = GuiHelper.getSlotMouseOver(container);
            if (slot == null) {
                return false;
            }
            final int slotIndex = slot.field_75222_d;
            if (keyCode == Minecraft.func_71410_x().field_71474_y.field_74316_C.func_151463_i() && NEIClientUtils.shiftKey() && !ItemInfo.fastTransferContainerExemptions.contains(container.getClass())) {
                FastTransferManager.clickSlot(container, slotIndex);
                NEIController.fastTransferManager.throwAll(container, slotIndex);
                FastTransferManager.clickSlot(container, slotIndex);
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean mouseScrolled(final GuiScreen gui, final int mouseX, final int mouseY, int scrolled) {
        if (gui instanceof GuiContainer) {
            final GuiContainer container = (GuiContainer)gui;
            if (!NEIClientConfig.isEnabled() || GuiInfo.hasCustomSlots(container) || !NEIClientConfig.isMouseScrollTransferEnabled()) {
                return false;
            }
            final Point mousePos = GuiDraw.getMousePosition();
            final Slot mouseover = container.func_146975_c(mousePos.x, mousePos.y);
            if (mouseover != null && mouseover.func_75216_d() && !ItemInfo.fastTransferContainerExemptions.contains(container.getClass())) {
                if (NEIClientConfig.shouldInvertMouseScrollTransfer()) {
                    scrolled = -scrolled;
                }
                if (scrolled > 0) {
                    NEIController.fastTransferManager.transferItem(container, mouseover.field_75222_d);
                }
                else {
                    NEIController.fastTransferManager.retrieveItem(container, mouseover.field_75222_d);
                }
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void onMouseClicked(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        if (gui instanceof GuiContainer) {
            final Slot slot = GuiHelper.getSlotMouseOver((GuiContainer)gui);
            if (slot != null) {
                this.heldTracker = NEIClientUtils.getHeldItem();
            }
        }
    }
    
    @Override
    public boolean mouseClicked(final GuiScreen screen, final int mouseX, final int mouseY, final int button) {
        if (!(screen instanceof GuiContainer) || !NEIClientConfig.isEnabled() || isSpreading((GuiContainer)screen)) {
            return false;
        }
        final GuiContainer gui = (GuiContainer)screen;
        final Slot slot = GuiHelper.getSlotMouseOver(gui);
        int slotID = -1;
        final boolean outsideGui = (mouseX < gui.getGuiLeft() || mouseY < gui.getGuiTop() || mouseX >= gui.getGuiLeft() + gui.getXSize() || mouseY >= gui.getGuiTop() + gui.getYSize()) && slot == null;
        if (slot != null) {
            slotID = slot.field_75222_d;
        }
        if (outsideGui) {
            slotID = -999;
        }
        if (NEIController.deleteMode && slot != null && slot.field_75222_d >= 0) {
            if (NEIClientUtils.shiftKey() && button == 0) {
                final ItemStack itemstack1 = slot.func_75211_c();
                if (!itemstack1.func_190926_b()) {
                    NEIClientUtils.deleteItemsOfType(itemstack1);
                }
            }
            else if (button == 1) {
                NEIClientUtils.decreaseSlotStack(slot.field_75222_d);
            }
            else {
                NEIClientUtils.deleteSlotStack(slot.field_75222_d);
            }
            return true;
        }
        if (NEIClientUtils.controlKey() && slot != null && !slot.func_75211_c().func_190926_b() && slot.func_75214_a(slot.func_75211_c())) {
            NEIClientUtils.cheatItem(slot.func_75211_c(), button, 1);
            return true;
        }
        if (GuiInfo.hasCustomSlots(gui) || ItemInfo.fastTransferContainerExemptions.contains(gui.getClass())) {
            return false;
        }
        if (slotID == -999 && NEIClientUtils.shiftKey() && button == 0 && !NEIClientUtils.getHeldItem().func_190926_b()) {
            NEIController.fastTransferManager.throwAll(gui, NEIController.pickedUpFromSlot);
            return true;
        }
        return false;
    }
    
    @Override
    public void onMouseClickedPost(final GuiScreen gui, final int mouseX, final int mouseY, final int button) {
        if (!(gui instanceof GuiContainer) || !NEIClientConfig.isEnabled()) {
            return;
        }
        final Slot slot = GuiHelper.getSlotMouseOver((GuiContainer)gui);
        if (slot != null) {
            final ItemStack nowHeld = NEIClientUtils.getHeldItem();
            if (this.heldTracker != nowHeld) {
                NEIController.pickedUpFromSlot = slot.field_75222_d;
            }
        }
    }
    
    public static boolean canUseDeleteMode() {
        return !(NEIClientUtils.getGuiContainer() instanceof GuiContainerCreative);
    }
    
    public static void toggleDeleteMode() {
        if (canUseDeleteMode()) {
            NEIController.deleteMode = !NEIController.deleteMode;
        }
    }
    
    public static boolean getDeleteMode() {
        return NEIController.deleteMode;
    }
    
    static {
        NEIController.instance = new NEIController();
    }
}
