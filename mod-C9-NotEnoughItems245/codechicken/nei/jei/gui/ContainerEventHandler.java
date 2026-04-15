// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.jei.gui;

import codechicken.lib.util.ClientUtils;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mezz.jei.input.GuiTextFieldFilter;
import java.awt.Point;
import codechicken.nei.LayoutManager;
import codechicken.nei.widget.SearchField;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.jei.EnumItemBrowser;
import codechicken.nei.jei.JEIIntegrationManager;
import codechicken.lib.gui.GuiDraw;
import org.lwjgl.input.Mouse;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContainerEventHandler
{
    private long lastSearchBoxClickTime;
    
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public void onGuiMouseEventpre(final GuiScreenEvent.MouseInputEvent.Pre event) {
        if (Mouse.getEventButton() == -1 || event.getGui() == null || !Mouse.getEventButtonState()) {
            return;
        }
        final Point mouse = GuiDraw.getMousePosition();
        final int eventButton = Mouse.getEventButton();
        if (JEIIntegrationManager.searchBoxOwner == EnumItemBrowser.JEI) {
            final GuiTextFieldFilter fieldFilter = JEIIntegrationManager.getTextFieldFilter();
            if (fieldFilter != null && fieldFilter.isMouseOver(mouse.x, mouse.y)) {
                if (eventButton == 0) {
                    if (fieldFilter.func_146206_l() && System.currentTimeMillis() - this.lastSearchBoxClickTime < 500L) {
                        NEIClientConfig.world.nbt.func_74757_a("searchinventories", !SearchField.searchInventories());
                        NEIClientConfig.world.saveNBT();
                        this.lastSearchBoxClickTime = 0L;
                    }
                    else {
                        this.lastSearchBoxClickTime = System.currentTimeMillis();
                    }
                }
                else if (eventButton == 1) {
                    NEIClientConfig.setSearchExpression("", false);
                    LayoutManager.searchField.setText("", false);
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true)
    public void onKeyTypedPost(final GuiScreenEvent.KeyboardInputEvent.Post event) {
        final GuiTextFieldFilter fieldFilter = JEIIntegrationManager.getTextFieldFilter();
        if (fieldFilter != null && JEIIntegrationManager.searchBoxOwner == EnumItemBrowser.JEI && this.isNEIInWorld() && fieldFilter.func_146206_l()) {
            NEIClientConfig.setSearchExpression(fieldFilter.func_146179_b(), false);
            LayoutManager.searchField.setText(fieldFilter.func_146179_b(), false);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDrawBackgroundEventPost(final GuiScreenEvent.BackgroundDrawnEvent event) {
        final GuiTextFieldFilter fieldFilter = JEIIntegrationManager.getTextFieldFilter();
        if (!ClientUtils.inWorld() || !this.isNEIInWorld() || fieldFilter == null || !SearchField.searchInventories() || JEIIntegrationManager.searchBoxOwner != EnumItemBrowser.JEI || JEIIntegrationManager.itemPanelOwner == EnumItemBrowser.NEI) {
            return;
        }
        final int x = fieldFilter.field_146209_f;
        final int y = fieldFilter.field_146210_g;
        final int h = fieldFilter.field_146219_i;
        final int w = fieldFilter.field_146218_h;
        GuiDraw.drawGradientRect(x - 1, y - 1, 1, h + 2, -256, -4149248);
        GuiDraw.drawGradientRect(x - 1, y - 1, w + 2, 1, -256, -4149248);
        GuiDraw.drawGradientRect(x + w, y - 1, 1, h + 2, -256, -4149248);
        GuiDraw.drawGradientRect(x - 1, y + h, w + 2, 1, -256, -4149248);
    }
    
    private boolean isNEIInWorld() {
        return NEIClientConfig.world != null && NEIClientConfig.world.nbt != null;
    }
}
