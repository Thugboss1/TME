// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import xaero.common.minimap.waypoints.WaypointSet;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;

public class GuiClearSet extends GuiYesNo
{
    private String container;
    private String world;
    private String name;
    private GuiWaypoints parent;
    private GuiScreen escapeScreen;
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    
    public GuiClearSet(final IXaeroMinimap modMain, final String setName, final String container, final String world, final String name, final GuiWaypoints parent, final GuiScreen escapeScreen, final XaeroMinimapSession minimapSession) {
        super((GuiYesNoCallback)null, I18n.func_135052_a("gui.xaero_clear_set_message", new Object[0]) + ": " + setName.replace("§§", ":") + "?", I18n.func_135052_a("gui.xaero_clear_set_message2", new Object[0]), 0);
        this.modMain = modMain;
        this.minimapSession = minimapSession;
        this.parent = parent;
        this.escapeScreen = escapeScreen;
        this.container = container;
        this.world = world;
        this.name = name;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        switch (button.field_146127_k) {
            case 0: {
                final WaypointSet set = this.minimapSession.getWaypointsManager().getWorld(this.container, this.world).getSets().get(this.name);
                if (set != null) {
                    set.getList().clear();
                }
                this.modMain.getSettings().saveWaypoints(this.minimapSession.getWaypointsManager().getWorld(this.container, this.world));
            }
            case 1: {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiWaypoints(this.modMain, this.minimapSession, this.parent.parent, this.escapeScreen));
                break;
            }
        }
    }
}
