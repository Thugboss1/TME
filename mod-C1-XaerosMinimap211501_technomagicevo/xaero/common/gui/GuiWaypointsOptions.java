// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashMap;
import xaero.common.minimap.waypoints.Waypoint;
import xaero.common.minimap.waypoints.WaypointSet;
import java.io.File;
import java.nio.file.Path;
import org.apache.commons.io.FileUtils;
import java.nio.file.CopyOption;
import java.nio.file.LinkOption;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import xaero.common.minimap.waypoints.WaypointWorldContainer;
import net.minecraft.client.gui.GuiYesNo;
import java.io.IOException;
import xaero.common.settings.ModSettings;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import xaero.common.graphics.CursorBox;
import xaero.common.minimap.waypoints.WaypointWorldRootContainer;
import xaero.common.minimap.waypoints.WaypointWorld;
import xaero.common.minimap.waypoints.WaypointsManager;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.gui.GuiYesNoCallback;

public class GuiWaypointsOptions extends ScreenBase implements GuiYesNoCallback
{
    private XaeroMinimapSession minimapSession;
    private WaypointsManager waypointsManager;
    private MySmallButton automaticButton;
    private MySmallButton subAutomaticButton;
    private MySmallButton deleteButton;
    private MySmallButton subDeleteButton;
    private MySmallButton connectButton;
    private boolean buttonTest;
    private WaypointWorld waypointWorld;
    private WaypointWorld automaticWaypointWorld;
    private WaypointWorldRootContainer rootContainer;
    private boolean teleportationOptionShown;
    private boolean selectedWorldIsConnected;
    public CursorBox mwTooltip;
    public CursorBox teleportationTooltip;
    public CursorBox connectionTooltip;
    
    public GuiWaypointsOptions(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession, final GuiScreen parent, final GuiScreen escapeScreen, final WaypointWorld waypointWorld, final String frozenAutoContainerID, final String frozenAutoWorldID) {
        super(modMain, parent, escapeScreen);
        this.mwTooltip = new CursorBox("gui.xaero_use_multiworld_tooltip");
        this.teleportationTooltip = new CursorBox("gui.xaero_teleportation_tooltip", "§c");
        this.connectionTooltip = new CursorBox("gui.xaero_world_connection_tooltip");
        this.minimapSession = minimapSession;
        this.waypointsManager = minimapSession.getWaypointsManager();
        this.waypointWorld = waypointWorld;
        this.rootContainer = waypointWorld.getContainer().getRootContainer();
        this.automaticWaypointWorld = this.waypointsManager.getWorld(frozenAutoContainerID, frozenAutoWorldID);
        this.teleportationOptionShown = this.rootContainer.isTeleportationEnabled();
    }
    
    @Override
    public void func_73866_w_() {
        this.parent.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        this.selectedWorldIsConnected = this.rootContainer.getSubWorldConnections().isConnected(this.automaticWaypointWorld, this.waypointWorld);
        this.field_146292_n.clear();
        this.field_146292_n.add(new MyTinyButton(5, this.field_146294_l / 2 - 203, 32, I18n.func_135052_a("gui.xaero_close", new Object[0])));
        this.field_146292_n.add(new MySmallButton(6, this.field_146294_l / 2 - 203, 57, I18n.func_135052_a("gui.xaero_transfer", new Object[0])));
        this.field_146292_n.add(this.automaticButton = new MySmallButton(7, this.field_146294_l / 2 - 203, 82, I18n.func_135052_a("gui.xaero_make_automatic", new Object[0])));
        this.field_146292_n.add(this.subAutomaticButton = new MySmallButton(8, this.field_146294_l / 2 - 203, 107, I18n.func_135052_a("gui.xaero_make_multi_automatic", new Object[0])));
        this.field_146292_n.add(this.deleteButton = new MySmallButton(9, this.field_146294_l / 2 - 203, 132, I18n.func_135052_a("gui.xaero_delete_world", new Object[0])));
        this.field_146292_n.add(this.subDeleteButton = new MySmallButton(10, this.field_146294_l / 2 - 203, 157, I18n.func_135052_a("gui.xaero_delete_multi_world", new Object[0])));
        this.field_146292_n.add(new MySmallButton(11, this.field_146294_l / 2 - 203, 182, I18n.func_135052_a("gui.xaero_multiply_all_by_8", new Object[0])));
        this.field_146292_n.add(new MySmallButton(12, this.field_146294_l / 2 - 203, 207, I18n.func_135052_a("gui.xaero_divide_all_by_8", new Object[0])));
        this.field_146292_n.add(new MySmallButton(200, this.field_146294_l / 2 + 53, 57, this.getConfigButtonName(0)));
        final MySmallButton teleportationEnabledButton;
        this.field_146292_n.add(teleportationEnabledButton = new MySmallButton(201, this.field_146294_l / 2 + 53, 82, this.getConfigButtonName(1)));
        teleportationEnabledButton.field_146124_l = this.teleportationOptionShown;
        this.func_189646_b((GuiButton)new MySmallButton(13, this.field_146294_l / 2 + 53, 107, I18n.func_135052_a("gui.xaero_world_teleport_command", new Object[0])));
        this.func_189646_b((GuiButton)(this.connectButton = new MySmallButton(14, this.field_146294_l / 2 + 53, 132, this.getConfigButtonName(4))));
        this.connectButton.field_146124_l = (this.waypointsManager.isMultiplayer(this.rootContainer.getKey()) && this.waypointWorld.getContainer() != this.automaticWaypointWorld.getContainer() && this.rootContainer == this.automaticWaypointWorld.getContainer().getRootContainer());
        this.func_189646_b((GuiButton)new MySmallButton(202, this.field_146294_l / 2 + 53, 182, this.getConfigButtonName(2)));
        this.func_189646_b((GuiButton)new MySmallButton(203, this.field_146294_l / 2 + 53, 207, this.getConfigButtonName(3)));
    }
    
    private String getConfigButtonName(final int buttonId) {
        switch (buttonId) {
            case 0: {
                return I18n.func_135052_a("gui.xaero_use_multiworld", new Object[0]) + ": " + ModSettings.getTranslation(this.rootContainer.isUsingMultiworldDetection());
            }
            case 1: {
                return I18n.func_135052_a("gui.xaero_teleportation", new Object[0]) + ": " + ModSettings.getTranslation(this.rootContainer.isTeleportationEnabled());
            }
            case 2: {
                return I18n.func_135052_a("gui.xaero_sort", new Object[0]) + ": " + I18n.func_135052_a(this.rootContainer.getSortType().optionName, new Object[0]);
            }
            case 3: {
                return I18n.func_135052_a("gui.xaero_sort_reversed", new Object[0]) + ": " + ModSettings.getTranslation(this.rootContainer.isSortReversed());
            }
            case 4: {
                return this.selectedWorldIsConnected ? I18n.func_135052_a("gui.xaero_disconnect_from_auto", new Object[0]) : I18n.func_135052_a("gui.xaero_connect_with_auto", new Object[0]);
            }
            default: {
                return "";
            }
        }
    }
    
    private void onConfigButtonClick(final MySmallButton button) {
        this.buttonTest = true;
        final WaypointWorldRootContainer wc = this.rootContainer;
        switch (button.getId() - 200) {
            case 0: {
                wc.setUsingMultiworldDetection(!this.rootContainer.isUsingMultiworldDetection());
                wc.setDefaultMultiworldId(null);
                break;
            }
            case 1: {
                wc.setTeleportationEnabled(!wc.isTeleportationEnabled());
                break;
            }
            case 2: {
                this.rootContainer.toggleSortType();
                this.parent.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
                break;
            }
            case 3: {
                this.rootContainer.toggleSortReversed();
                this.parent.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
                break;
            }
        }
        wc.saveConfig();
        button.field_146126_j = this.getConfigButtonName(button.getId() - 200);
    }
    
    protected void func_73864_a(final int par1, final int par2, final int par3) throws IOException {
        this.buttonTest = false;
        super.func_73864_a(par1, par2, par3);
        if (!this.buttonTest) {
            this.goBack();
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton p_146284_1_) {
        this.buttonTest = true;
        if (p_146284_1_.field_146124_l) {
            if (p_146284_1_.field_146127_k >= 200) {
                this.onConfigButtonClick((MySmallButton)p_146284_1_);
                return;
            }
            switch (p_146284_1_.field_146127_k) {
                case 5: {
                    this.goBack();
                    break;
                }
                case 6: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiTransfer(this.modMain, this.minimapSession, this.parent, this.escape));
                    break;
                }
                case 7: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_make_automatic_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_make_automatic_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 8: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_make_multi_automatic_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_make_multi_automatic_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 9: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_delete_world_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_delete_world_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 10: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_delete_multi_world_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_delete_multi_world_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 11: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_multiply_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_multiply_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 12: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_multiply_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_divide_msg2", new Object[0]), p_146284_1_.field_146127_k));
                    break;
                }
                case 13: {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiWorldTpCommand(this.modMain, this, this.escape, this.waypointWorld));
                    break;
                }
                case 14: {
                    final WaypointWorldContainer autoContainer = this.automaticWaypointWorld.getContainer();
                    final WaypointWorldContainer selectedContainer = this.waypointWorld.getContainer();
                    final String autoWorldName = autoContainer.getFullName(this.automaticWaypointWorld.getId(), autoContainer.getSubName()) + " (auto)";
                    final String selectedWorldName = selectedContainer.getFullName(this.waypointWorld.getId(), selectedContainer.getSubName());
                    final String connectionDisplayString = autoWorldName + "   §e<=>§r   " + selectedWorldName;
                    if (this.selectedWorldIsConnected) {
                        this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_disconnect_from_auto_msg", new Object[0]), connectionDisplayString, p_146284_1_.field_146127_k));
                        break;
                    }
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_connect_with_auto_msg", new Object[0]), connectionDisplayString, p_146284_1_.field_146127_k));
                    break;
                }
            }
        }
    }
    
    public void func_73878_a(final boolean result, final int id) {
        final boolean differentRoot = this.isDifferentRootContainer();
        final boolean differentSub = this.isDifferentSubWorld(differentRoot);
        final boolean exitOptions = true;
        if (result) {
            switch (id) {
                case 7: {
                    if (!differentRoot) {
                        break;
                    }
                    final WaypointWorldRootContainer selected = this.rootContainer;
                    final WaypointWorldRootContainer auto = this.waypointsManager.getWaypointMap().get(this.waypointsManager.getAutoRootContainerID());
                    if (selected == null) {
                        break;
                    }
                    if (auto == null) {
                        break;
                    }
                    final String buKey = selected.getKey();
                    this.waypointsManager.getWaypointMap().put(auto.getKey(), selected);
                    this.waypointsManager.getWaypointMap().put(buKey, auto);
                    selected.setKey(auto.getKey());
                    auto.setKey(buKey);
                    selected.updateConnectionsField(this.minimapSession);
                    auto.updateConnectionsField(this.minimapSession);
                    final Path selectedPath = selected.getDirectory().toPath();
                    final Path autoPath = auto.getDirectory().toPath();
                    final Path tempFolder = this.modMain.getWaypointsFolder().toPath().resolve("temp_to_add");
                    try {
                        Files.createDirectories(tempFolder, (FileAttribute<?>[])new FileAttribute[0]);
                        final Path selectedTemp = tempFolder.resolve(selectedPath.getFileName());
                        if (Files.exists(selectedPath, new LinkOption[0])) {
                            Files.move(selectedPath, selectedTemp, new CopyOption[0]);
                        }
                        if (Files.exists(autoPath, new LinkOption[0])) {
                            Files.move(autoPath, selectedPath, new CopyOption[0]);
                        }
                        if (Files.exists(selectedTemp, new LinkOption[0])) {
                            Files.move(selectedTemp, autoPath, new CopyOption[0]);
                        }
                        Files.deleteIfExists(tempFolder);
                    }
                    catch (final Throwable e) {
                        this.modMain.getInterfaces().getMinimapInterface().setCrashedWith(e);
                    }
                    selected.loadConfig();
                    auto.loadConfig();
                    this.waypointsManager.setCustomWorldID(null);
                    this.waypointsManager.setCustomContainerID(null);
                    this.waypointsManager.updateWaypoints();
                    break;
                }
                case 8: {
                    if (differentSub) {
                        final WaypointWorld autoWorld = this.automaticWaypointWorld;
                        final WaypointWorld selectedWorld = this.waypointWorld;
                        try {
                            final Path autoFile = this.modMain.getSettings().getWaypointsFile(autoWorld).toPath();
                            final Path selectedFile = this.modMain.getSettings().getWaypointsFile(selectedWorld).toPath();
                            final Path autoTempFile = autoFile.getParent().resolve("temp_to_add").resolve(autoFile.getFileName());
                            Files.createDirectories(autoTempFile.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
                            if (!Files.exists(autoFile, new LinkOption[0])) {
                                Files.createFile(autoFile, (FileAttribute<?>[])new FileAttribute[0]);
                            }
                            Files.move(autoFile, autoTempFile, new CopyOption[0]);
                            if (!Files.exists(selectedFile, new LinkOption[0])) {
                                Files.createFile(selectedFile, (FileAttribute<?>[])new FileAttribute[0]);
                            }
                            Files.move(selectedFile, autoFile, new CopyOption[0]);
                            if (Files.exists(autoTempFile, new LinkOption[0])) {
                                Files.move(autoTempFile, selectedFile, new CopyOption[0]);
                            }
                            Files.deleteIfExists(autoTempFile.getParent());
                        }
                        catch (final Throwable e2) {
                            this.modMain.getInterfaces().getMinimapInterface().setCrashedWith(e2);
                            break;
                        }
                        final WaypointWorldContainer autoWc = autoWorld.getContainer();
                        final WaypointWorldContainer selectedWc = selectedWorld.getContainer();
                        autoWorld.setContainer(selectedWc);
                        selectedWorld.setContainer(autoWc);
                        selectedWc.worlds.put(selectedWorld.getId(), autoWorld);
                        autoWc.worlds.put(autoWorld.getId(), selectedWorld);
                        final String buSelected = selectedWorld.getId();
                        selectedWorld.setId(autoWorld.getId());
                        autoWorld.setId(buSelected);
                        this.rootContainer.getSubWorldConnections().swapConnections(autoWorld, selectedWorld);
                        this.rootContainer.saveConfig();
                        this.waypointsManager.setCustomWorldID(null);
                        this.waypointsManager.setCustomContainerID(null);
                        this.waypointsManager.updateWaypoints();
                        break;
                    }
                    break;
                }
                case 9: {
                    if (differentRoot) {
                        final String selectedRootContainerId = this.rootContainer.getKey();
                        try {
                            final File directory = this.modMain.getWaypointsFolder().toPath().resolve(selectedRootContainerId).toFile();
                            if (directory.exists()) {
                                FileUtils.deleteDirectory(directory);
                            }
                        }
                        catch (final Throwable e3) {
                            this.modMain.getInterfaces().getMinimapInterface().setCrashedWith(e3);
                            break;
                        }
                        this.waypointsManager.getWaypointMap().remove(selectedRootContainerId);
                        this.waypointsManager.setCustomWorldID(null);
                        this.waypointsManager.setCustomContainerID(null);
                        this.waypointsManager.updateWaypoints();
                        break;
                    }
                    break;
                }
                case 10: {
                    if (differentSub) {
                        final WaypointWorld selectedWorld2 = this.waypointWorld;
                        try {
                            Files.deleteIfExists(this.modMain.getSettings().getWaypointsFile(selectedWorld2).toPath());
                        }
                        catch (final IOException e4) {
                            e4.printStackTrace();
                        }
                        selectedWorld2.getContainer().worlds.remove(selectedWorld2.getId());
                        selectedWorld2.getContainer().removeName(selectedWorld2.getId());
                        this.waypointsManager.setCustomWorldID(null);
                        this.waypointsManager.setCustomContainerID(null);
                        this.waypointsManager.updateWaypoints();
                        break;
                    }
                    break;
                }
                case 11: {
                    this.multiplyWaypoints(this.waypointWorld, 8.0);
                    break;
                }
                case 12: {
                    this.multiplyWaypoints(this.waypointWorld, 0.125);
                    break;
                }
                case 14: {
                    if (!this.selectedWorldIsConnected) {
                        this.rootContainer.getSubWorldConnections().addConnection(this.automaticWaypointWorld, this.waypointWorld);
                    }
                    else {
                        this.rootContainer.getSubWorldConnections().removeConnection(this.automaticWaypointWorld, this.waypointWorld);
                    }
                    this.rootContainer.saveConfig();
                    break;
                }
            }
            if (exitOptions) {
                if (this.parent instanceof GuiWaypoints) {
                    this.field_146297_k.func_147108_a((GuiScreen)new GuiWaypoints(this.modMain, this.minimapSession, ((GuiWaypoints)this.parent).parent, this.escape));
                }
                else {
                    this.goBack();
                }
            }
        }
        else {
            this.field_146297_k.func_147108_a((GuiScreen)this);
        }
    }
    
    private void multiplyWaypoints(final WaypointWorld world, final double factor) {
        final HashMap<String, WaypointSet> sets = world.getSets();
        final Iterator<WaypointSet> iter = sets.values().iterator();
        while (iter.hasNext()) {
            final ArrayList<Waypoint> wpList = iter.next().getList();
            for (int i = 0; i < wpList.size(); ++i) {
                final Waypoint wp = wpList.get(i);
                wp.setX((int)Math.floor(wp.getX() * factor));
                wp.setZ((int)Math.floor(wp.getZ() * factor));
            }
        }
        try {
            this.modMain.getSettings().saveWaypoints(world);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private boolean isDifferentRootContainer() {
        return this.waypointsManager.getAutoRootContainerID() != null && !this.waypointsManager.getAutoRootContainerID().equals(this.rootContainer.getKey());
    }
    
    private boolean isDifferentSubWorld(final boolean differentRoot) {
        return !differentRoot && this.waypointWorld != this.automaticWaypointWorld;
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        final MySmallButton automaticButton = this.automaticButton;
        final MySmallButton deleteButton = this.deleteButton;
        final boolean differentRootContainer = this.isDifferentRootContainer();
        deleteButton.field_146124_l = differentRootContainer;
        automaticButton.field_146124_l = differentRootContainer;
        final MySmallButton subAutomaticButton = this.subAutomaticButton;
        final MySmallButton subDeleteButton = this.subDeleteButton;
        final boolean differentSubWorld = this.isDifferentSubWorld(this.automaticButton.field_146124_l);
        subDeleteButton.field_146124_l = differentSubWorld;
        subAutomaticButton.field_146124_l = differentSubWorld;
        this.parent.func_73863_a(0, 0, par3);
        this.func_146276_q_();
        super.func_73863_a(par1, par2, par3);
        for (int k = 0; k < this.field_146292_n.size(); ++k) {
            final GuiButton w = this.field_146292_n.get(k);
            if (w instanceof MySmallButton) {
                final MySmallButton b = (MySmallButton)w;
                if (par1 >= b.field_146128_h && par2 >= b.field_146129_i && par1 < b.field_146128_h + 150 && par2 < b.field_146129_i + 20) {
                    if (b.getId() >= 200) {
                        switch (b.getId() - 200) {
                            case 0: {
                                this.mwTooltip.drawBox(par1, par2, this.field_146294_l, this.field_146295_m);
                                break;
                            }
                            case 1: {
                                this.teleportationTooltip.drawBox(par1, par2, this.field_146294_l, this.field_146295_m);
                                break;
                            }
                        }
                    }
                    else if (b.getId() == 14 && b.field_146124_l) {
                        this.connectionTooltip.drawBox(par1, par2, this.field_146294_l, this.field_146295_m);
                    }
                }
            }
        }
    }
}
