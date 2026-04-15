// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util.helper;

import net.minecraft.util.text.TextFormatting;
import codechicken.nei.guihook.IContainerTooltipHandler;
import java.util.ArrayList;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.init.Blocks;
import codechicken.nei.util.LogHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import codechicken.lib.util.ClientUtils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import java.util.Iterator;
import java.awt.Point;
import codechicken.nei.guihook.IContainerObjectHandler;
import codechicken.nei.handler.NEIClientEventHandler;
import codechicken.lib.gui.GuiDraw;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiHelper
{
    private static int modelviewDepth;
    
    public static ItemStack getStackMouseOver(final GuiContainer window, final boolean useContainerSlots) {
        final Point mousePos = GuiDraw.getMousePosition();
        for (final IContainerObjectHandler objectHandler : NEIClientEventHandler.objectHandlers) {
            final ItemStack item = objectHandler.getStackUnderMouse(window, mousePos.x, mousePos.y);
            if (!item.func_190926_b()) {
                return item;
            }
        }
        if (useContainerSlots) {
            final Slot slot = getSlotMouseOver(window);
            if (slot != null) {
                return slot.func_75211_c();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static Slot getSlotMouseOver(final GuiContainer window) {
        final Point mousePos = GuiDraw.getMousePosition();
        if (objectUnderMouse(window, mousePos.x, mousePos.y)) {
            return null;
        }
        return window.func_146975_c(mousePos.x, mousePos.y);
    }
    
    public static boolean objectUnderMouse(final GuiContainer container, final int mousex, final int mousey) {
        for (final IContainerObjectHandler objectHandler : NEIClientEventHandler.objectHandlers) {
            if (objectHandler.objectUnderMouse(container, mousex, mousey)) {
                return true;
            }
        }
        return false;
    }
    
    public static void clickSlot(final GuiContainer window, final int slotIndex, final int button, final ClickType clickType) {
        window.field_146297_k.field_71442_b.func_187098_a(window.field_147002_h.field_75152_c, slotIndex, button, clickType, (EntityPlayer)window.field_146297_k.field_71439_g);
    }
    
    public static boolean shouldShowTooltip(final GuiScreen window) {
        if (!ClientUtils.inWorld()) {
            return false;
        }
        for (final IContainerObjectHandler handler : NEIClientEventHandler.objectHandlers) {
            if (!handler.shouldShowTooltip(window)) {
                return false;
            }
        }
        return Minecraft.func_71410_x().field_71439_g.field_71071_by.func_70445_o().func_190926_b();
    }
    
    public static void enable3DRender() {
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
    }
    
    public static void enable2DRender() {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
    }
    
    public static void enableMatrixStackLogging() {
        GuiHelper.modelviewDepth = GL11.glGetInteger(2979);
    }
    
    public static void disableMatrixStackLogging() {
        GuiHelper.modelviewDepth = -1;
    }
    
    public static boolean checkMatrixStack() {
        return GuiHelper.modelviewDepth < 0 || GL11.glGetInteger(2979) == GuiHelper.modelviewDepth;
    }
    
    public static void restoreMatrixStack() {
        if (GuiHelper.modelviewDepth >= 0) {
            for (int i = GL11.glGetInteger(2979); i > GuiHelper.modelviewDepth; --i) {
                GlStateManager.func_179121_F();
            }
        }
    }
    
    public static RenderItem getRenderItem() {
        return Minecraft.func_71410_x().func_175599_af();
    }
    
    public static FontRenderer getFontRenderer(final ItemStack stack) {
        if (!stack.func_190926_b() && stack.func_77973_b() != null) {
            final FontRenderer f = stack.func_77973_b().getFontRenderer(stack);
            if (f != null) {
                return f;
            }
        }
        return GuiDraw.fontRenderer;
    }
    
    public static void drawItem(final int i, final int j, final ItemStack itemstack) {
        drawItem(i, j, itemstack, getFontRenderer(itemstack));
    }
    
    public static void drawItem(final int i, final int j, final ItemStack itemstack, final FontRenderer fontRenderer) {
        enable3DRender();
        final RenderItem renderItem;
        final RenderItem drawItems = renderItem = getRenderItem();
        final float field_77023_b = renderItem.field_77023_b + 100.0f;
        renderItem.field_77023_b = field_77023_b;
        final float zLevel = field_77023_b;
        try {
            drawItems.func_180450_b(itemstack, i, j);
            drawItems.func_175030_a(fontRenderer, itemstack, i, j);
            if (!checkMatrixStack()) {
                throw new IllegalStateException("Modelview matrix stack too deep");
            }
            if (Tessellator.func_178181_a().func_178180_c().field_179010_r) {
                throw new IllegalStateException("Still drawing");
            }
        }
        catch (final Exception e) {
            LogHelper.errorOnce(e, itemstack.toString(), "Error whilst rendering: " + itemstack, new Object[0]);
            restoreMatrixStack();
            if (Tessellator.func_178181_a().func_178180_c().field_179010_r) {
                Tessellator.func_178181_a().func_78381_a();
            }
            drawItems.field_77023_b = zLevel;
            drawItems.func_175042_a(new ItemStack(Blocks.field_150348_b), i, j);
        }
        enable2DRender();
        drawItems.field_77023_b = zLevel - 100.0f;
    }
    
    public static List<String> itemDisplayNameMultiline(final ItemStack itemstack, final GuiContainer gui, final boolean includeHandlers) {
        List<String> namelist = null;
        try {
            namelist = itemstack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
        }
        catch (final Throwable t) {}
        if (namelist == null) {
            namelist = new ArrayList<String>();
        }
        if (namelist.size() == 0) {
            namelist.add("Unnamed");
        }
        if (namelist.get(0) == null || namelist.get(0).equals("")) {
            namelist.set(0, "Unnamed");
        }
        if (includeHandlers) {
            for (final IContainerTooltipHandler handler : NEIClientEventHandler.tooltipHandlers) {
                handler.handleItemDisplayName((GuiScreen)gui, itemstack, namelist);
            }
        }
        namelist.set(0, itemstack.func_77953_t().field_77937_e.toString() + namelist.get(0));
        for (int i = 1; i < namelist.size(); ++i) {
            namelist.set(i, "§7" + namelist.get(i));
        }
        return namelist;
    }
    
    public static String itemDisplayNameShort(final ItemStack itemstack) {
        final List<String> list = itemDisplayNameMultiline(itemstack, null, false);
        return list.get(0);
    }
    
    public static String concatenatedDisplayName(final ItemStack itemstack, final boolean includeHandlers) {
        final List<String> list = itemDisplayNameMultiline(itemstack, null, includeHandlers);
        final StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (final String name : list) {
            if (first) {
                first = false;
            }
            else {
                sb.append("#");
            }
            sb.append(name);
        }
        return TextFormatting.func_110646_a(sb.toString());
    }
    
    static {
        GuiHelper.modelviewDepth = -1;
    }
}
