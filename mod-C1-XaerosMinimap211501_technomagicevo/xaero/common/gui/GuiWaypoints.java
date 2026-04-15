// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import java.util.Collections;
import xaero.common.misc.KeySortableByOther;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.misc.Misc;
import xaero.common.settings.ModSettings;
import xaero.common.minimap.waypoints.WaypointsSort;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.input.Mouse;
import java.util.Iterator;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.minimap.waypoints.Waypoint;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.XaeroMinimapSession;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentSkipListSet;
import xaero.common.minimap.waypoints.WaypointWorld;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiWaypoints extends ScreenBase implements IDropDownCallback
{
    private static final int TEMPORARY = 0;
    private static final int DISABLED = 1;
    private static final int SERVER = 2;
    public static final int ROTATION = 3;
    private static final int FRAME_TOP_SIZE = 58;
    private static final int FRAME_BOTTOM_SIZE = 61;
    public static double distanceDivided;
    private List list;
    private WaypointWorld displayedWorld;
    private ConcurrentSkipListSet<Integer> selectedListSet;
    private ArrayList<GuiDropDown> dropDowns;
    private GuiWaypointContainers containers;
    private GuiWaypointWorlds worlds;
    private GuiWaypointSets sets;
    private GuiDropDown containersDD;
    private GuiDropDown worldsDD;
    private GuiDropDown setsDD;
    private XaeroMinimapSession minimapSession;
    private WaypointsManager waypointsManager;
    private int draggingFromX;
    private int draggingFromY;
    private int draggingFromSlot;
    private Waypoint draggingWaypoint;
    private boolean dropped;
    private boolean displayingTeleportableWorld;
    private int shiftSelectFirst;
    private ArrayList<Waypoint> waypointsSorted;
    private final String frozenAutoContainerID;
    private final String frozenAutoWorldID;
    private boolean buttonClicked;
    
    public GuiWaypoints(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen par1GuiScreen) {
        this(modMain, minimapSession, par1GuiScreen, null);
    }
    
    public GuiWaypoints(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen par1GuiScreen, final GuiScreen escapeScreen) {
        super(modMain, par1GuiScreen, escapeScreen);
        this.dropped = false;
        this.minimapSession = minimapSession;
        this.waypointsManager = minimapSession.getWaypointsManager();
        this.selectedListSet = new ConcurrentSkipListSet<Integer>();
        this.dropDowns = new ArrayList<GuiDropDown>();
        this.draggingFromX = -1;
        this.draggingFromY = -1;
        this.draggingFromSlot = -1;
        this.frozenAutoContainerID = this.waypointsManager.getAutoContainerID();
        this.frozenAutoWorldID = this.waypointsManager.getAutoWorldID();
        this.displayedWorld = this.waypointsManager.getCurrentWorld(this.frozenAutoContainerID, this.frozenAutoWorldID);
        final String currentContainer = this.displayedWorld.getContainer().getRootContainer().getKey();
        this.containers = new GuiWaypointContainers(modMain, this.waypointsManager, currentContainer, this.frozenAutoContainerID);
        this.worlds = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers.getCurrentKey()), this.waypointsManager, this.displayedWorld.getFullId(), this.frozenAutoContainerID, this.frozenAutoWorldID);
        this.displayingTeleportableWorld = this.waypointsManager.isWorldTeleportable(this.displayedWorld);
        this.waypointsSorted = new ArrayList<Waypoint>();
    }
    
    @Override
    public void func_73866_w_() {
        this.updateSortedList();
        this.sets = new GuiWaypointSets(true, this.displayedWorld, this.displayedWorld.getCurrent());
        this.field_146292_n.clear();
        this.field_146292_n.add(new MyTinyButton(5, this.field_146294_l / 2 + 129, this.field_146295_m - 53, I18n.func_135052_a("gui.xaero_delete", new Object[0])));
        this.field_146292_n.add(new GuiButton(6, this.field_146294_l / 2 - 100, this.field_146295_m - 29, I18n.func_135052_a("gui.done", new Object[0])));
        this.field_146292_n.add(new MyTinyButton(7, this.field_146294_l / 2 - 203, this.field_146295_m - 53, I18n.func_135052_a("gui.xaero_add_edit", new Object[0])));
        this.field_146292_n.add(new MyTinyButton(8, this.field_146294_l / 2 - 120, this.field_146295_m - 53, I18n.func_135052_a("gui.xaero_waypoint_teleport", new Object[0]) + " (T)"));
        this.field_146292_n.add(new MyTinyButton(9, this.field_146294_l / 2 + 46, this.field_146295_m - 53, I18n.func_135052_a("gui.xaero_disable_enable", new Object[0])));
        this.field_146292_n.add(new MyTinyButton(10, this.field_146294_l / 2 + 130, 32, I18n.func_135052_a("gui.xaero_clear", new Object[0])));
        this.field_146292_n.add(new MyTinyButton(11, this.field_146294_l / 2 - 203, 32, I18n.func_135052_a("gui.xaero_options", new Object[0])));
        this.field_146292_n.add(new MyTinyButton(12, this.field_146294_l / 2 - 37, this.field_146295_m - 53, I18n.func_135052_a("gui.xaero_share", new Object[0])));
        (this.list = new List()).func_148134_d(7, 8);
        this.dropDowns.clear();
        this.dropDowns.add(this.containersDD = new GuiDropDown(this.containers.options, this.field_146294_l / 2 - 202, 17, 200, this.containers.current, this));
        this.dropDowns.add(this.worldsDD = new GuiDropDown(this.worlds.options, this.field_146294_l / 2 + 2, 17, 200, this.worlds.current, this));
        this.dropDowns.add(this.setsDD = new GuiDropDown(this.sets.getOptions(), this.field_146294_l / 2 - 100, 33, 200, this.sets.getCurrentSet(), this));
    }
    
    @Override
    protected void func_146284_a(final GuiButton p_146284_1_) {
        this.buttonClicked = true;
        if (p_146284_1_.field_146124_l) {
            switch (p_146284_1_.field_146127_k) {
                case 5: {
                    if (!this.selectedListSet.isEmpty()) {
                        this.undrag();
                        boolean shouldRestore = true;
                        for (final int i : this.selectedListSet) {
                            final Waypoint w = this.list.getWaypoint(i);
                            if (!w.isTemporary()) {
                                shouldRestore = false;
                            }
                            w.setTemporary(true);
                        }
                        if (shouldRestore) {
                            for (final int i : this.selectedListSet) {
                                final Waypoint w = this.list.getWaypoint(i);
                                w.setTemporary(false);
                            }
                        }
                        try {
                            this.modMain.getSettings().saveWaypoints(this.displayedWorld);
                        }
                        catch (final IOException e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    break;
                }
                case 6: {
                    this.goBack();
                    break;
                }
                case 7: {
                    final ArrayList<Waypoint> selectedWaypoints = this.getSelectedWaypointsList(false);
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiAddWaypoint(this.modMain, this.waypointsManager, this, this.escape, selectedWaypoints, this.displayedWorld.getContainer().getRootContainer().getKey(), this.displayedWorld, this.displayedWorld.getCurrent(), selectedWaypoints.isEmpty()));
                    this.list.setSelected(-1);
                    break;
                }
                case 8: {
                    this.displayingTeleportableWorld = this.waypointsManager.isWorldTeleportable(this.displayedWorld);
                    this.waypointsManager.teleportToWaypoint(this.list.getWaypoint(this.selectedListSet.first()), this.displayedWorld, this);
                    break;
                }
                case 9: {
                    final ArrayList<Waypoint> selectedWaypoints = this.getSelectedWaypointsList(true);
                    if (allWaypointsAre(selectedWaypoints, 0)) {
                        for (final Waypoint selected : selectedWaypoints) {
                            this.displayedWorld.getCurrentSet().getList().remove(selected);
                        }
                        this.selectedListSet.clear();
                    }
                    else if (allWaypointsAre(selectedWaypoints, 1)) {
                        for (final Waypoint selected : selectedWaypoints) {
                            selected.setDisabled(false);
                        }
                    }
                    else {
                        for (final Waypoint selected : selectedWaypoints) {
                            selected.setDisabled(true);
                        }
                    }
                    this.updateSortedList();
                    try {
                        this.modMain.getSettings().saveWaypoints(this.displayedWorld);
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    break;
                }
                case 10: {
                    final String[] worldKeys = this.worlds.getCurrentKeys();
                    if (this.shouldDeleteSet()) {
                        this.field_146297_k.func_147108_a((GuiScreen)new GuiDeleteSet(this.modMain, I18n.func_135052_a(this.sets.getOptions()[this.sets.getCurrentSet()], new Object[0]), worldKeys[0], worldKeys[1], this.sets.getOptions()[this.sets.getCurrentSet()], this, this.escape, this.minimapSession));
                        break;
                    }
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiClearSet(this.modMain, I18n.func_135052_a(this.sets.getOptions()[this.sets.getCurrentSet()], new Object[0]), worldKeys[0], worldKeys[1], this.sets.getOptions()[this.sets.getCurrentSet()], this, this.escape, this.minimapSession));
                    break;
                }
                case 11: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiWaypointsOptions(this.modMain, this.minimapSession, this, this.escape, this.displayedWorld, this.frozenAutoContainerID, this.frozenAutoWorldID));
                    break;
                }
                case 12: {
                    final Waypoint selected = this.selectedListSet.isEmpty() ? null : this.list.getWaypoint(this.selectedListSet.first());
                    if (selected != null) {
                        this.minimapSession.getWaypointSharing().shareWaypoint(this, selected, this.displayedWorld);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    private ArrayList<Waypoint> getSelectedWaypointsList(final boolean includeServer) {
        final ArrayList<Waypoint> result = new ArrayList<Waypoint>();
        for (final Integer i : this.selectedListSet) {
            final Waypoint w = this.list.getWaypoint(i);
            if (includeServer || !w.isServerWaypoint()) {
                result.add(w);
            }
        }
        return result;
    }
    
    public static boolean allWaypointsAre(final ArrayList<Waypoint> waypoints, final int predicate) {
        boolean allTrue = true;
        switch (predicate) {
            case 0: {
                for (final Waypoint w : waypoints) {
                    if (!w.isTemporary()) {
                        allTrue = false;
                        break;
                    }
                }
                break;
            }
            case 1: {
                for (final Waypoint w : waypoints) {
                    if (!w.isDisabled()) {
                        allTrue = false;
                        break;
                    }
                }
                break;
            }
            case 2: {
                for (final Waypoint w : waypoints) {
                    if (!w.isServerWaypoint()) {
                        allTrue = false;
                        break;
                    }
                }
                break;
            }
            case 3: {
                for (final Waypoint w : waypoints) {
                    if (!w.isRotation()) {
                        allTrue = false;
                        break;
                    }
                }
                break;
            }
        }
        return allTrue;
    }
    
    public boolean shouldDeleteSet() {
        return !this.sets.getOptions()[this.sets.getCurrentSet()].equals("gui.xaero_default") && this.displayedWorld.getCurrentSet().getList().isEmpty();
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int wheel = Mouse.getEventDWheel() / 120;
        if (wheel != 0) {
            final ScaledResolution scaledResolution = new ScaledResolution(this.field_146297_k);
            final int mouseXScaled = Mouse.getX() / scaledResolution.func_78325_e();
            final int mouseYScaled = scaledResolution.func_78328_b() - 1 - Mouse.getY() / scaledResolution.func_78325_e();
            for (final GuiDropDown d : this.dropDowns) {
                if (!d.isClosed() && d.onDropDown(mouseXScaled, mouseYScaled, this.field_146295_m)) {
                    d.mouseScrolled(wheel, mouseXScaled, mouseYScaled, this.field_146295_m);
                    return;
                }
            }
        }
        this.list.func_178039_p();
    }
    
    private void undrag() {
        this.draggingFromX = -1;
        this.draggingFromY = -1;
        this.draggingFromSlot = -1;
        this.draggingWaypoint = null;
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
        if (par3 == 0) {
            if (par2 >= 58 && par2 < this.field_146295_m - 61 && this.displayedWorld.getContainer().getRootContainer().getSortType() == WaypointsSort.NONE) {
                this.draggingFromX = par1;
                this.draggingFromY = par2;
                this.draggingFromSlot = this.list.func_148124_c(par1, par2);
                if (this.draggingFromSlot >= this.displayedWorld.getCurrentSet().getList().size()) {
                    this.draggingFromSlot = -1;
                }
            }
        }
        else {
            this.list.setSelected(-1);
        }
        this.buttonClicked = false;
        super.func_73864_a(par1, par2, par3);
        if (!this.buttonClicked && Misc.inputMatchesKeyBinding(true, par3, ModSettings.keyWaypoints)) {
            this.goBack();
        }
    }
    
    protected void func_146286_b(final int par1, final int par2, final int par3) {
        try {
            if (this.draggingWaypoint != null) {
                this.modMain.getSettings().saveWaypoints(this.displayedWorld);
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        this.undrag();
        super.func_146286_b(par1, par2, par3);
        for (final GuiDropDown d : this.dropDowns) {
            d.mouseReleased(par1, par2, par3, this.field_146295_m);
        }
    }
    
    @Override
    protected void func_73869_a(final char par1, final int par2) throws IOException {
        super.func_73869_a(par1, par2);
        switch (par2) {
            case 211: {
                if (this.field_146292_n.get(4).field_146124_l) {
                    for (final int i : this.selectedListSet) {
                        this.list.getWaypoint(i).setTemporary(true);
                    }
                    this.func_146284_a(this.field_146292_n.get(4));
                    break;
                }
                break;
            }
            case 20: {
                this.func_146284_a(this.field_146292_n.get(3));
                break;
            }
            default: {
                if (Misc.inputMatchesKeyBinding(false, par2, ModSettings.keyWaypoints)) {
                    this.goBack();
                    break;
                }
                break;
            }
        }
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        if (this.field_146297_k.field_71439_g == null) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            return;
        }
        this.updateButtons();
        this.list.func_148128_a(par1, par2, par3);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_world_server", new Object[0]), this.field_146294_l / 2 - 102, 5, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.xaero_subworld_dimension", new Object[0]), this.field_146294_l / 2 + 102, 5, 16777215);
        if (this.draggingFromSlot != -1) {
            final int distance = (int)Math.sqrt(Math.pow(par1 - this.draggingFromX, 2.0) + Math.pow(par2 - this.draggingFromY, 2.0));
            final int toSlot = Math.min(this.displayedWorld.getCurrentSet().getList().size() - 1, this.list.func_148124_c(par1, par2));
            if (distance > 4 && this.draggingWaypoint == null) {
                this.draggingWaypoint = this.displayedWorld.getCurrentSet().getList().get(this.draggingFromSlot);
                this.list.setSelected(-1);
            }
            if (this.draggingWaypoint != null && this.draggingFromSlot != toSlot && toSlot != -1) {
                for (int direction = (toSlot > this.draggingFromSlot) ? 1 : -1, i = this.draggingFromSlot; i != toSlot; i += direction) {
                    this.displayedWorld.getCurrentSet().getList().set(i, this.displayedWorld.getCurrentSet().getList().get(i + direction));
                }
                this.displayedWorld.getCurrentSet().getList().set(toSlot, this.draggingWaypoint);
                this.draggingFromSlot = toSlot;
            }
            final int fromCenter = this.draggingFromX - this.list.field_148155_a / 2;
            this.list.drawWaypointSlot(this.draggingWaypoint, par1 - 108 - fromCenter, par2 - this.list.field_148149_f / 4);
        }
        if (this.dropped) {
            super.func_73863_a(0, 0, par3);
        }
        else {
            super.func_73863_a(par1, par2, par3);
        }
        this.dropped = false;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 2.0f);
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
        GlStateManager.func_179121_F();
    }
    
    private void updateButtons() {
        final GuiButton guiButton = this.field_146292_n.get(0);
        final GuiButton guiButton2 = this.field_146292_n.get(4);
        final boolean b = !this.selectedListSet.isEmpty();
        guiButton2.field_146124_l = b;
        guiButton.field_146124_l = b;
        this.field_146292_n.get(7).field_146124_l = (this.selectedListSet.size() == 1);
        this.field_146292_n.get(3).field_146124_l = (this.selectedListSet.size() == 1 && (this.modMain.getSettings().allowWrongWorldTeleportation || this.displayingTeleportableWorld) && this.displayedWorld.getContainer().getRootContainer().isTeleportationEnabled());
        final ArrayList<Waypoint> selectedWaypointsList = this.getSelectedWaypointsList(true);
        this.field_146292_n.get(2).field_146124_l = ((this.selectedListSet.isEmpty() && this.field_146297_k.field_71439_g != null) || !allWaypointsAre(selectedWaypointsList, 2));
        this.field_146292_n.get(5).field_146126_j = I18n.func_135052_a(this.shouldDeleteSet() ? "gui.xaero_delete_set" : "gui.xaero_clear", new Object[0]);
        if (!this.selectedListSet.isEmpty() && allWaypointsAre(selectedWaypointsList, 0)) {
            this.field_146292_n.get(4).field_146126_j = I18n.func_135052_a("gui.xaero_delete", new Object[0]);
            this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("gui.xaero_restore", new Object[0]);
        }
        else {
            this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("gui.xaero_delete", new Object[0]);
            final String[] enabledisable = I18n.func_135052_a("gui.xaero_disable_enable", new Object[0]).split("/");
            this.field_146292_n.get(4).field_146126_j = enabledisable[allWaypointsAre(selectedWaypointsList, 1)];
        }
    }
    
    @Override
    public boolean onSelected(final GuiDropDown menu, final int selectedIndex) {
        if (menu == this.containersDD || menu == this.worldsDD) {
            if (menu == this.containersDD) {
                this.containers.current = selectedIndex;
                if (this.containers.current != this.containers.auto) {
                    final WaypointWorld firstWorld = this.waypointsManager.getWorldContainer(this.containers.getCurrentKey()).getFirstWorld();
                    this.waypointsManager.setCustomContainerID(firstWorld.getContainer().getKey());
                    this.waypointsManager.setCustomWorldID(firstWorld.getId());
                }
                else {
                    this.waypointsManager.setCustomContainerID(null);
                    this.waypointsManager.setCustomWorldID(null);
                }
                this.displayedWorld = this.waypointsManager.getCurrentWorld(this.frozenAutoContainerID, this.frozenAutoWorldID);
                this.updateSortedList();
                this.worlds = new GuiWaypointWorlds(this.waypointsManager.getWorldContainer(this.containers.getCurrentKey()), this.waypointsManager, this.displayedWorld.getFullId(), this.frozenAutoContainerID, this.frozenAutoWorldID);
                this.dropDowns.set(1, this.worldsDD = new GuiDropDown(this.worlds.options, this.field_146294_l / 2 + 2, 17, 200, this.worlds.current, this));
            }
            else if (menu == this.worldsDD) {
                this.worlds.current = selectedIndex;
                if (this.worlds.current != this.worlds.auto) {
                    final String[] keys = this.worlds.getCurrentKeys();
                    this.waypointsManager.setCustomContainerID(keys[0]);
                    this.waypointsManager.setCustomWorldID(keys[1]);
                }
                else {
                    this.waypointsManager.setCustomContainerID(null);
                    this.waypointsManager.setCustomWorldID(null);
                }
                this.displayedWorld = this.waypointsManager.getCurrentWorld(this.frozenAutoContainerID, this.frozenAutoWorldID);
                this.updateSortedList();
            }
            this.displayingTeleportableWorld = this.waypointsManager.isWorldTeleportable(this.displayedWorld);
            this.waypointsManager.updateWaypoints();
            this.list.setSelected(-1);
            this.sets = new GuiWaypointSets(true, this.displayedWorld, this.displayedWorld.getCurrent());
            this.dropDowns.set(2, this.setsDD = new GuiDropDown(this.sets.getOptions(), this.field_146294_l / 2 - 100, 33, 200, this.sets.getCurrentSet(), this));
            return true;
        }
        if (menu != this.setsDD) {
            return false;
        }
        this.list.setSelected(-1);
        if (selectedIndex == menu.size() - 1) {
            System.out.println("New waypoint set gui");
            this.field_146297_k.func_147108_a((GuiScreen)new GuiNewSet(this.modMain, this.minimapSession, this, this.escape, this.displayedWorld));
            return false;
        }
        this.sets.setCurrentSet(selectedIndex);
        this.displayedWorld.setCurrent(this.sets.getCurrentSetKey());
        this.updateSortedList();
        this.waypointsManager.updateWaypoints();
        try {
            this.modMain.getSettings().saveWaypoints(this.displayedWorld);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        return true;
    }
    
    private void updateSortedList() {
        final WaypointsSort sortType = this.displayedWorld.getContainer().getRootContainer().getSortType();
        if (sortType == WaypointsSort.NONE) {
            this.waypointsSorted = this.displayedWorld.getCurrentSet().getList();
            return;
        }
        GuiWaypoints.distanceDivided = this.waypointsManager.getDimensionDivision(this.displayedWorld.getContainer().getKey());
        final ArrayList<KeySortableByOther<Waypoint>> sortableKeys = new ArrayList<KeySortableByOther<Waypoint>>();
        for (final Waypoint w : this.displayedWorld.getCurrentSet().getList()) {
            sortableKeys.add(new KeySortableByOther<Waypoint>(w, new Comparable[] { (Comparable)((sortType == WaypointsSort.NAME) ? w.getComparisonName() : ((sortType == WaypointsSort.SYMBOL) ? w.getSymbol() : Double.valueOf(w.getComparisonDistance(this.field_146297_k.func_175606_aa(), GuiWaypoints.distanceDivided)))) }));
        }
        Collections.sort(sortableKeys);
        this.waypointsSorted = new ArrayList<Waypoint>();
        for (final KeySortableByOther<Waypoint> k : sortableKeys) {
            this.waypointsSorted.add(k.getKey());
        }
        if (this.displayedWorld.getContainer().getRootContainer().isSortReversed()) {
            Collections.reverse(this.waypointsSorted);
        }
    }
    
    @SideOnly(Side.CLIENT)
    class List extends GuiSlot
    {
        private int lastClickedThisFrame;
        
        public List() {
            super(GuiWaypoints.this.field_146297_k, GuiWaypoints.this.field_146294_l, GuiWaypoints.this.field_146295_m, 58, Math.max(62, GuiWaypoints.this.field_146295_m - 61), 18);
            this.lastClickedThisFrame = -1;
        }
        
        protected int func_148127_b() {
            int size = GuiWaypoints.this.displayedWorld.getCurrentSet().getList().size();
            if (GuiWaypoints.this.waypointsManager.getServerWaypoints() != null) {
                size += GuiWaypoints.this.waypointsManager.getServerWaypoints().size();
            }
            return size;
        }
        
        private Waypoint getWaypoint(final int slotIndex) {
            Waypoint waypoint = null;
            if (slotIndex < GuiWaypoints.this.displayedWorld.getCurrentSet().getList().size()) {
                waypoint = GuiWaypoints.this.waypointsSorted.get(slotIndex);
            }
            else if (GuiWaypoints.this.waypointsManager.getServerWaypoints() != null) {
                final int serverWPIndex = slotIndex - GuiWaypoints.this.displayedWorld.getCurrentSet().getList().size();
                if (serverWPIndex < GuiWaypoints.this.waypointsManager.getServerWaypoints().size()) {
                    waypoint = GuiWaypoints.this.waypointsManager.getServerWaypoints().get(serverWPIndex);
                }
            }
            return waypoint;
        }
        
        protected void func_148144_a(final int slotIndex, final boolean isDoubleClick, final int mouseX, final int mouseY) {
            if (slotIndex != this.lastClickedThisFrame) {
                this.setSelected(slotIndex);
                this.lastClickedThisFrame = slotIndex;
            }
        }
        
        public void setSelected(final int index) {
            if (index == -1) {
                GuiWaypoints.this.selectedListSet.clear();
                GuiWaypoints.this.shiftSelectFirst = -1;
                return;
            }
            final int currentSize = GuiWaypoints.this.selectedListSet.size();
            final boolean shiftPressed = GuiScreen.func_146272_n();
            if ((currentSize > 1 || (currentSize == 1 && GuiWaypoints.this.selectedListSet.first() != index)) && !GuiScreen.func_146271_m() && !shiftPressed) {
                GuiWaypoints.this.selectedListSet.clear();
            }
            if (currentSize > 0 && shiftPressed) {
                final int direction = (index > GuiWaypoints.this.shiftSelectFirst) ? 1 : -1;
                GuiWaypoints.this.selectedListSet.clear();
                for (int i = GuiWaypoints.this.shiftSelectFirst; i != index + direction; i += direction) {
                    GuiWaypoints.this.selectedListSet.add(i);
                }
            }
            else if (GuiWaypoints.this.selectedListSet.contains(index)) {
                GuiWaypoints.this.selectedListSet.remove(index);
            }
            else {
                GuiWaypoints.this.shiftSelectFirst = index;
                GuiWaypoints.this.selectedListSet.add(index);
            }
        }
        
        protected boolean func_148131_a(final int p_148131_1_) {
            return !GuiWaypoints.this.selectedListSet.isEmpty() && GuiWaypoints.this.selectedListSet.contains(p_148131_1_);
        }
        
        protected int func_148138_e() {
            return this.func_148127_b() * 18;
        }
        
        protected void func_148123_a() {
            this.lastClickedThisFrame = -1;
            GuiWaypoints.this.func_146276_q_();
        }
        
        public void func_192637_a(final int p_192637_1_, final int p_192637_2_, final int p_192637_3_, final int p_192637_4_, final int p_192637_5_, final int p_192637_6_, final float p_192637_7_) {
            final Waypoint w = this.getWaypoint(p_192637_1_);
            if (w == GuiWaypoints.this.draggingWaypoint) {
                return;
            }
            this.drawWaypointSlot(w, p_192637_2_, p_192637_3_);
        }
        
        public void drawWaypointSlot(final Waypoint w, final int p_180791_2_, final int p_180791_3_) {
            if (w == null) {
                return;
            }
            GuiWaypoints.this.func_73732_a(GuiWaypoints.this.field_146289_q, w.getLocalizedName() + (w.isDisabled() ? (" §4" + I18n.func_135052_a("gui.xaero_disabled", new Object[0])) : (w.isTemporary() ? (" §4" + I18n.func_135052_a("gui.xaero_temporary", new Object[0])) : "")), p_180791_2_ + 110, p_180791_3_ + 1, 16777215);
            final int rectX = p_180791_2_ + 8 + 4;
            final int rectY = p_180791_3_ + 6;
            if (w.isGlobal()) {
                GuiWaypoints.this.func_73732_a(GuiWaypoints.this.field_146289_q, "*", rectX - 25, rectY - 3, 16777215);
            }
            GuiWaypoints.this.modMain.getInterfaces().getMinimapInterface().getWaypointsGuiRenderer().drawIconOnGUI(w, GuiWaypoints.this.modMain.getSettings(), rectX, rectY);
        }
        
        public boolean func_148125_i() {
            return !GuiWaypoints.this.dropped && GuiWaypoints.this.draggingWaypoint == null && super.func_148125_i();
        }
    }
}
