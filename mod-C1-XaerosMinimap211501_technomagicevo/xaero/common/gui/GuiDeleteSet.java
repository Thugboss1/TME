// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.io.IOException;
import xaero.common.minimap.waypoints.WaypointsManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;

public class GuiDeleteSet extends GuiYesNo
{
    private String container;
    private String world;
    private String name;
    private GuiScreen parent;
    private GuiScreen escapeScreen;
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    
    public GuiDeleteSet(final IXaeroMinimap modMain, final String setName, final String container, final String world, final String name, final GuiScreen parent, final GuiScreen escapeScreen, final XaeroMinimapSession minimapSession) {
        super((GuiYesNoCallback)null, I18n.func_135052_a("gui.xaero_delete_set_message", new Object[0]) + ": " + setName.replace("§§", ":") + "?", I18n.func_135052_a("gui.xaero_delete_set_message2", new Object[0]), 0);
        this.modMain = modMain;
        this.parent = parent;
        this.escapeScreen = escapeScreen;
        this.container = container;
        this.world = world;
        this.name = name;
        this.minimapSession = minimapSession;
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        switch (button.field_146127_k) {
            case 0: {
                final WaypointsManager waypointsManager = this.minimapSession.getWaypointsManager();
                waypointsManager.getWorld(this.container, this.world).getSets().remove(this.name);
                waypointsManager.getWorld(this.container, this.world).setCurrent("gui.xaero_default");
                waypointsManager.updateWaypoints();
                this.modMain.getSettings().saveWaypoints(waypointsManager.getWorld(this.container, this.world));
                this.field_146297_k.func_147108_a((GuiScreen)new GuiWaypoints(this.modMain, this.minimapSession, ((GuiWaypoints)this.parent).parent, this.escapeScreen));
                break;
            }
            case 1: {
                this.field_146297_k.func_147108_a(this.parent);
                break;
            }
        }
    }
}
