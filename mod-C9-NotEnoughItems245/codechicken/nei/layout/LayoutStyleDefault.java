// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.layout;

import net.minecraft.nbt.NBTTagCompound;
import codechicken.nei.widget.ButtonCycled;
import codechicken.nei.widget.ItemPanel;
import codechicken.lib.gui.GuiDraw;
import net.minecraft.nbt.NBTBase;
import codechicken.nei.widget.action.NEIActions;
import codechicken.nei.widget.Button;
import codechicken.nei.util.NEIClientUtils;
import codechicken.nei.NEIController;
import codechicken.nei.NEIClientConfig;
import codechicken.nei.LayoutManager;
import codechicken.nei.VisibilityData;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class LayoutStyleDefault extends LayoutStyle
{
    @Override
    public void layout(final GuiContainer gui, final VisibilityData visiblity) {
        final int windowWidth = gui.field_146294_l;
        final int windowHeight = gui.field_146295_m;
        final int containerWidth = gui.getXSize();
        final int containerLeft = gui.getGuiLeft();
        this.reset();
        LayoutManager.prev.y = 2;
        LayoutManager.prev.h = 16;
        LayoutManager.prev.w = containerLeft / 3;
        LayoutManager.prev.x = (containerWidth + windowWidth) / 2 + 2;
        LayoutManager.next.x = windowWidth - LayoutManager.prev.w - 2;
        LayoutManager.next.y = LayoutManager.prev.y;
        LayoutManager.next.w = LayoutManager.prev.w;
        LayoutManager.next.h = LayoutManager.prev.h;
        LayoutManager.pageLabel.x = containerLeft * 3 / 2 + containerWidth + 1;
        LayoutManager.pageLabel.y = LayoutManager.prev.y + 5;
        LayoutManager.pageLabel.text = "(" + LayoutManager.itemPanel.getPage() + "/" + LayoutManager.itemPanel.getNumPages() + ")";
        LayoutManager.itemPanel.y = LayoutManager.prev.h + LayoutManager.prev.y;
        LayoutManager.itemPanel.x = (containerWidth + windowWidth) / 2 + 3;
        LayoutManager.itemPanel.w = windowWidth - 3 - LayoutManager.itemPanel.x;
        LayoutManager.itemPanel.h = windowHeight - 15 - LayoutManager.itemPanel.y;
        if (!NEIClientConfig.canPerformAction("item")) {
            final ItemPanel itemPanel = LayoutManager.itemPanel;
            itemPanel.h += 15;
        }
        LayoutManager.itemPanel.resize();
        final Button more = LayoutManager.more;
        final Button more2 = LayoutManager.more;
        final Button less = LayoutManager.less;
        final Button less2 = LayoutManager.less;
        final int n = 16;
        less2.h = n;
        less.w = n;
        more2.h = n;
        more.w = n;
        LayoutManager.less.x = LayoutManager.prev.x;
        LayoutManager.more.x = windowWidth - LayoutManager.less.w - 2;
        final Button more3 = LayoutManager.more;
        final Button less3 = LayoutManager.less;
        final int n2 = windowHeight - LayoutManager.more.h - 2;
        less3.y = n2;
        more3.y = n2;
        LayoutManager.quantity.x = LayoutManager.less.x + LayoutManager.less.w + 2;
        LayoutManager.quantity.y = LayoutManager.less.y;
        LayoutManager.quantity.w = LayoutManager.more.x - LayoutManager.quantity.x - 2;
        LayoutManager.quantity.h = LayoutManager.less.h;
        LayoutManager.options.x = (NEIClientConfig.isEnabled() ? 0 : 6);
        LayoutManager.options.y = (NEIClientConfig.isEnabled() ? (windowHeight - 22) : (windowHeight - 28));
        LayoutManager.options.w = 80;
        LayoutManager.options.h = 22;
        LayoutManager.delete.state = 4;
        if (NEIController.getDeleteMode()) {
            final Button delete = LayoutManager.delete;
            delete.state |= 0x1;
        }
        else if (!visiblity.enableDeleteMode) {
            final Button delete2 = LayoutManager.delete;
            delete2.state |= 0x2;
        }
        LayoutManager.rain.state = 4;
        if (NEIClientConfig.disabledActions.contains("rain")) {
            final Button rain = LayoutManager.rain;
            rain.state |= 0x2;
        }
        else if (NEIClientUtils.isRaining()) {
            final Button rain2 = LayoutManager.rain;
            rain2.state |= 0x1;
        }
        LayoutManager.gamemode.state = 4;
        if (NEIClientUtils.getGamemode() != 0) {
            final ButtonCycled gamemode = LayoutManager.gamemode;
            gamemode.state |= 0x1;
            LayoutManager.gamemode.index = NEIClientUtils.getGamemode() - 1;
        }
        else if (NEIClientUtils.isValidGamemode("creative")) {
            LayoutManager.gamemode.index = 0;
        }
        else if (NEIClientUtils.isValidGamemode("creative+")) {
            LayoutManager.gamemode.index = 1;
        }
        else if (NEIClientUtils.isValidGamemode("adventure")) {
            LayoutManager.gamemode.index = 2;
        }
        LayoutManager.magnet.state = (0x4 | (NEIClientConfig.isMagnetModeEnabled() ? 1 : 0));
        if (NEIClientConfig.canPerformAction("delete")) {
            this.layoutButton(LayoutManager.delete);
        }
        if (NEIClientConfig.canPerformAction("rain")) {
            this.layoutButton(LayoutManager.rain);
        }
        if (NEIClientUtils.isValidGamemode("creative") || NEIClientUtils.isValidGamemode("creative+") || NEIClientUtils.isValidGamemode("adventure")) {
            this.layoutButton(LayoutManager.gamemode);
        }
        if (NEIClientConfig.canPerformAction("magnet")) {
            this.layoutButton(LayoutManager.magnet);
        }
        if (NEIClientConfig.canPerformAction("time")) {
            for (int i = 0; i < 4; ++i) {
                LayoutManager.timeButtons[i].state = (NEIClientConfig.disabledActions.contains(NEIActions.timeZones[i]) ? 2 : 0);
                this.layoutButton(LayoutManager.timeButtons[i]);
            }
        }
        if (NEIClientConfig.canPerformAction("heal")) {
            this.layoutButton(LayoutManager.heal);
        }
        LayoutManager.searchField.y = windowHeight - LayoutManager.searchField.h - 2;
        LayoutManager.dropDown.h = 20;
        LayoutManager.dropDown.w = LayoutManager.prev.x - LayoutManager.dropDown.x - 3;
        LayoutManager.searchField.h = 20;
        LayoutManager.searchField.w = 150;
        LayoutManager.searchField.x = (windowWidth - LayoutManager.searchField.w) / 2;
        if (!visiblity.showSearchSection) {
            LayoutManager.searchField.setFocus(false);
        }
        int maxWidth = 0;
        for (int j = 0; j < 7; ++j) {
            LayoutManager.deleteButtons[j].w = 16;
            LayoutManager.deleteButtons[j].h = 16;
            final NBTTagCompound statelist = NEIClientConfig.global.nbt.func_74775_l("statename");
            NEIClientConfig.global.nbt.func_74782_a("statename", (NBTBase)statelist);
            String name = statelist.func_74779_i("" + j);
            if (statelist.func_74781_a("" + j) == null) {
                name = "" + (j + 1);
                statelist.func_74778_a("" + j, name);
            }
            LayoutManager.stateButtons[j].label = name;
            LayoutManager.stateButtons[j].saved = NEIClientConfig.isStateSaved(j);
            int width = GuiDraw.getStringWidth(LayoutManager.stateButtons[j].getRenderLabel()) + 26;
            if (width + 22 > containerLeft) {
                width = containerLeft - 22;
            }
            if (width > maxWidth) {
                maxWidth = width;
            }
        }
        for (int j = 0; j < 7; ++j) {
            LayoutManager.stateButtons[j].x = 0;
            LayoutManager.stateButtons[j].y = 58 + j * 22;
            LayoutManager.stateButtons[j].h = 20;
            LayoutManager.stateButtons[j].x = 0;
            LayoutManager.stateButtons[j].w = maxWidth;
            LayoutManager.deleteButtons[j].x = LayoutManager.stateButtons[j].w + 3;
            LayoutManager.deleteButtons[j].y = LayoutManager.stateButtons[j].y + 2;
        }
    }
    
    public abstract void layoutButton(final Button p0);
}
