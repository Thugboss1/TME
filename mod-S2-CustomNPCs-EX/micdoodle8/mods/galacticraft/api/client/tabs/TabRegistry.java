// 
// Decompiled by Procyon v0.6.0
// 

package micdoodle8.mods.galacticraft.api.client.tabs;

import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;

public class TabRegistry
{
    private static ArrayList<AbstractTab> tabList;
    private static Class<?> clazzJEIConfig;
    public static Class<?> clazzNEIConfig;
    private static Minecraft mc;
    private static boolean initWithPotion;
    
    public static void registerTab(final AbstractTab tab) {
        TabRegistry.tabList.add(tab);
    }
    
    public static ArrayList<AbstractTab> getTabList() {
        return TabRegistry.tabList;
    }
    
    public static void addTabsToInventory(final GuiContainer gui) {
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void guiPostInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiInventory) {
            int guiLeft = (event.getGui().field_146294_l - 176) / 2;
            final int guiTop = (event.getGui().field_146295_m - 166) / 2;
            guiLeft += getPotionOffset();
            updateTabValues(guiLeft, guiTop, InventoryTabVanilla.class);
            addTabsToList(event.getButtonList());
        }
    }
    
    public static void openInventoryGui() {
        TabRegistry.mc.field_71439_g.field_71174_a.func_147297_a((Packet)new CPacketCloseWindow(TabRegistry.mc.field_71439_g.field_71070_bA.field_75152_c));
        final GuiInventory inventory = new GuiInventory((EntityPlayer)TabRegistry.mc.field_71439_g);
        TabRegistry.mc.func_147108_a((GuiScreen)inventory);
    }
    
    public static void updateTabValues(final int cornerX, final int cornerY, final Class<?> selectedButton) {
        int count = 2;
        for (int i = 0; i < TabRegistry.tabList.size(); ++i) {
            final AbstractTab t = TabRegistry.tabList.get(i);
            if (t.shouldAddToList()) {
                t.field_146127_k = count;
                t.field_146128_h = cornerX + (count - 2) * 28;
                t.field_146129_i = cornerY - 28;
                t.field_146124_l = !t.getClass().equals(selectedButton);
                t.potionOffsetLast = getPotionOffsetNEI();
                ++count;
            }
        }
    }
    
    public static void addTabsToList(final List buttonList) {
        for (final AbstractTab tab : TabRegistry.tabList) {
            if (tab.shouldAddToList()) {
                buttonList.add(tab);
            }
        }
    }
    
    public static int getPotionOffset() {
        if (!TabRegistry.mc.field_71439_g.func_70651_bq().isEmpty()) {
            TabRegistry.initWithPotion = true;
            return 60 + getPotionOffsetJEI() + getPotionOffsetNEI();
        }
        TabRegistry.initWithPotion = false;
        return 0;
    }
    
    public static int getPotionOffsetJEI() {
        if (TabRegistry.clazzJEIConfig != null) {
            try {
                final Object enabled = TabRegistry.clazzJEIConfig.getMethod("isOverlayEnabled", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                if (enabled instanceof Boolean) {
                    if (!(boolean)enabled) {
                        return 0;
                    }
                    return -60;
                }
            }
            catch (final Exception ex) {}
        }
        return 0;
    }
    
    public static int getPotionOffsetNEI() {
        if (TabRegistry.initWithPotion && TabRegistry.clazzNEIConfig != null) {
            try {
                final Object hidden = TabRegistry.clazzNEIConfig.getMethod("isHidden", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                final Object enabled = TabRegistry.clazzNEIConfig.getMethod("isEnabled", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                if (hidden instanceof Boolean && enabled instanceof Boolean) {
                    if ((boolean)hidden || !(boolean)enabled) {
                        return 0;
                    }
                    return -60;
                }
            }
            catch (final Exception ex) {}
        }
        return 0;
    }
    
    static {
        TabRegistry.tabList = new ArrayList<AbstractTab>();
        TabRegistry.clazzJEIConfig = null;
        TabRegistry.clazzNEIConfig = null;
        try {
            TabRegistry.clazzJEIConfig = Class.forName("mezz.jei.config.Config");
        }
        catch (final Exception ex) {}
        if (TabRegistry.clazzJEIConfig == null) {
            try {
                TabRegistry.clazzNEIConfig = Class.forName("codechicken.nei.NEIClientConfig");
            }
            catch (final Exception ex2) {}
        }
        TabRegistry.mc = FMLClientHandler.instance().getClient();
    }
}
