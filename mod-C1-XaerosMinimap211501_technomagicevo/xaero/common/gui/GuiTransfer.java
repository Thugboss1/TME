// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;
import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.minimap.waypoints.Waypoint;
import xaero.common.minimap.waypoints.WaypointSet;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.XaeroMinimapSession;
import java.util.ArrayList;

public class GuiTransfer extends ScreenBase implements IDropDownCallback
{
    private MySmallButton transferButton;
    private ArrayList<GuiDropDown> dropDowns;
    private GuiWaypointContainers containers1;
    private GuiWaypointWorlds worlds1;
    private GuiWaypointContainers containers2;
    private GuiWaypointWorlds worlds2;
    private GuiDropDown containers1DD;
    private GuiDropDown worlds1DD;
    private GuiDropDown containers2DD;
    private GuiDropDown worlds2DD;
    private XaeroMinimapSession minimapSession;
    private WaypointsManager waypointsManager;
    private final String frozenAutoContainerID;
    private final String frozenAutoWorldID;
    private boolean dropped;
    
    public GuiTransfer(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen par1, final GuiScreen escapeScreen) {
        super(modMain, par1, escapeScreen);
        this.dropDowns = new ArrayList<GuiDropDown>();
        this.dropped = false;
        this.minimapSession = minimapSession;
        this.waypointsManager = minimapSession.getWaypointsManager();
        this.frozenAutoContainerID = this.waypointsManager.getAutoContainerID();
        this.frozenAutoWorldID = this.waypointsManager.getAutoWorldID();
        final String currentContainer = this.waypointsManager.getCurrentContainerID(this.frozenAutoContainerID).split("/")[0];
        this.containers1 = new GuiWaypointContainers(modMain, this.waypointsManager, currentContainer, this.frozenAutoContainerID);
        this.containers2 = new GuiWaypointContainers(modMain, this.waypointsManager, currentContainer, this.frozenAutoContainerID);
        final String currentWorld = this.waypointsManager.getCurrentContainerAndWorldID(this.frozenAutoContainerID, this.frozenAutoWorldID);
        this.worlds1 = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers1.getCurrentKey()), this.waypointsManager, currentWorld, this.frozenAutoContainerID, this.frozenAutoWorldID);
        this.worlds2 = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers2.getCurrentKey()), this.waypointsManager, currentWorld, this.frozenAutoContainerID, this.frozenAutoWorldID);
    }
    
    @Override
    public void func_73866_w_() {
        this.field_146292_n.clear();
        this.field_146292_n.add(this.transferButton = new MySmallButton(5, this.field_146294_l / 2 - 155, this.field_146295_m / 7 + 120, I18n.func_135052_a("gui.xaero_transfer", new Object[0])));
        this.transferButton.field_146124_l = false;
        this.field_146292_n.add(new MySmallButton(6, this.field_146294_l / 2 + 5, this.field_146295_m / 7 + 120, I18n.func_135052_a("gui.xaero_cancel", new Object[0])));
        this.dropDowns.clear();
        this.dropDowns.add(this.worlds1DD = new GuiDropDown(this.worlds1.options, this.field_146294_l / 2 + 2, this.field_146295_m / 7 + 20, 200, this.worlds1.current, this));
        this.dropDowns.add(this.worlds2DD = new GuiDropDown(this.worlds2.options, this.field_146294_l / 2 + 2, this.field_146295_m / 7 + 50, 200, this.worlds2.current, this));
        this.dropDowns.add(this.containers1DD = new GuiDropDown(this.containers1.options, this.field_146294_l / 2 - 202, this.field_146295_m / 7 + 20, 200, this.containers1.current, this));
        this.dropDowns.add(this.containers2DD = new GuiDropDown(this.containers2.options, this.field_146294_l / 2 - 202, this.field_146295_m / 7 + 50, 200, this.containers2.current, this));
    }
    
    private void openParent() {
        if (this.parent instanceof GuiWaypoints) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiWaypoints(this.modMain, this.minimapSession, ((GuiWaypoints)this.parent).parent, this.escape));
        }
        else {
            this.goBack();
        }
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        for (final GuiDropDown d : this.dropDowns) {
            if (!d.isClosed() && d.onDropDown(par1, par2, this.field_146295_m)) {
                d.mouseClicked(par1, par2, par3, this.field_146295_m);
                return;
            }
            d.setClosed(true);
        }
        for (final GuiDropDown d : this.dropDowns) {
            if (d.onDropDown(par1, par2, this.field_146295_m)) {
                d.mouseClicked(par1, par2, par3, this.field_146295_m);
                return;
            }
            d.setClosed(true);
        }
        if (this.dropped) {
            return;
        }
        super.func_73864_a(par1, par2, par3);
    }
    
    protected void func_146286_b(final int par1, final int par2, final int par3) {
        super.func_146286_b(par1, par2, par3);
        for (final GuiDropDown d : this.dropDowns) {
            d.mouseReleased(par1, par2, par3, this.field_146295_m);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton p_146284_1_) {
        if (p_146284_1_.field_146124_l) {
            switch (p_146284_1_.field_146127_k) {
                case 5: {
                    this.transfer();
                    break;
                }
                case 6: {
                    this.openParent();
                    break;
                }
            }
        }
    }
    
    public void transfer() {
        try {
            final String[] keys1 = this.worlds1.getCurrentKeys();
            final String[] keys2 = this.worlds2.getCurrentKeys();
            final WaypointWorld from = this.waypointsManager.getWorld(keys1[0], keys1[1]);
            final WaypointWorld to = this.waypointsManager.getWorld(keys2[0], keys2[1]);
            final Object[] keys3 = from.getSets().keySet().toArray();
            final Object[] values = from.getSets().values().toArray();
            for (int i = 0; i < keys3.length; ++i) {
                final String setName = (String)keys3[i];
                final WaypointSet fromSet = (WaypointSet)values[i];
                WaypointSet toSet = to.getSets().get(setName);
                if (toSet == null) {
                    toSet = new WaypointSet(setName);
                }
                final ArrayList<Waypoint> list = fromSet.getList();
                for (int j = 0; j < list.size(); ++j) {
                    final Waypoint w = list.get(j);
                    final Waypoint copy = new Waypoint(w.getX(), w.getY(), w.getZ(), w.getName(), w.getSymbol(), w.getColor(), w.getType());
                    copy.setRotation(w.isRotation());
                    copy.setDisabled(w.isDisabled());
                    copy.setYaw(w.getYaw());
                    toSet.getList().add(copy);
                }
                to.getSets().put(setName, toSet);
            }
            if (keys2[0] != null && !keys2[0].equals(this.waypointsManager.getCustomContainerID())) {
                this.waypointsManager.setCustomContainerID(keys2[0]);
            }
            if (keys2[1] != null && !keys2[1].equals(this.waypointsManager.getCustomWorldID())) {
                this.waypointsManager.setCustomWorldID(keys2[1]);
            }
            this.waypointsManager.updateWaypoints();
            this.openParent();
            this.modMain.getSettings().saveWaypoints(to);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        super.func_146276_q_();
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_transfer_all", new Object[0]), this.field_146294_l / 2, 5, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_from", new Object[0]).replace("§§", ":") + ":", this.field_146294_l / 2, this.field_146295_m / 7 + 10, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_to", new Object[0]).replace("§§", ":") + ":", this.field_146294_l / 2, this.field_146295_m / 7 + 40, 16777215);
        if (this.dropped) {
            super.func_73863_a(0, 0, par3);
        }
        else {
            super.func_73863_a(par1, par2, par3);
        }
        this.dropped = false;
        for (int k = 0; k < this.dropDowns.size(); ++k) {
            if (this.dropDowns.get(k).isClosed()) {
                this.dropDowns.get(k).drawButton(par1, par2, this.field_146295_m);
            }
            else {
                this.dropped = true;
            }
        }
        for (int k = 0; k < this.dropDowns.size(); ++k) {
            if (!this.dropDowns.get(k).isClosed()) {
                this.dropDowns.get(k).drawButton(par1, par2, this.field_146295_m);
            }
        }
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int wheel = Mouse.getEventDWheel() / 120;
        if (wheel != 0) {
            final ScaledResolution var3 = new ScaledResolution(this.field_146297_k);
            final int mouseXScaled = Mouse.getX() / var3.func_78325_e();
            final int mouseYScaled = var3.func_78328_b() - 1 - Mouse.getY() / var3.func_78325_e();
            for (final GuiDropDown d : this.dropDowns) {
                if (!d.isClosed() && d.onDropDown(mouseXScaled, mouseYScaled, this.field_146295_m)) {
                    d.mouseScrolled(wheel, mouseXScaled, mouseYScaled, this.field_146295_m);
                }
            }
        }
    }
    
    @Override
    public boolean onSelected(final GuiDropDown menu, final int selected) {
        if (menu == this.containers1DD) {
            this.containers1.current = selected;
            this.worlds1 = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers1.getCurrentKey()), this.waypointsManager, this.waypointsManager.getCurrentContainerAndWorldID(this.frozenAutoContainerID, this.frozenAutoWorldID), this.frozenAutoContainerID, this.frozenAutoWorldID);
            this.dropDowns.set(0, this.worlds1DD = new GuiDropDown(this.worlds1.options, this.field_146294_l / 2 + 2, this.field_146295_m / 7 + 20, 200, this.worlds1.current, this));
        }
        else if (menu == this.containers2DD) {
            this.containers2.current = selected;
            this.worlds2 = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers2.getCurrentKey()), this.waypointsManager, this.waypointsManager.getCurrentContainerAndWorldID(this.frozenAutoContainerID, this.frozenAutoWorldID), this.frozenAutoContainerID, this.frozenAutoWorldID);
            this.dropDowns.set(1, this.worlds2DD = new GuiDropDown(this.worlds2.options, this.field_146294_l / 2 + 2, this.field_146295_m / 7 + 50, 200, this.worlds2.current, this));
        }
        else if (menu == this.worlds1DD) {
            this.worlds1.current = selected;
        }
        else if (menu == this.worlds2DD) {
            this.worlds2.current = selected;
        }
        this.transferButton.field_146124_l = (this.containers1.current != this.containers2.current || this.worlds1.current != this.worlds2.current);
        return true;
    }
}
