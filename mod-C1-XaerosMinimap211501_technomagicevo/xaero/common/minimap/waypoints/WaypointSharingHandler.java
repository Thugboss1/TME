// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import xaero.common.gui.GuiAddWaypoint;
import com.google.common.collect.Lists;
import net.minecraft.world.World;
import java.io.IOException;
import java.io.File;
import net.minecraft.world.DimensionType;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.XaeroMinimapSession;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.gui.GuiYesNoCallback;

public class WaypointSharingHandler implements GuiYesNoCallback
{
    public static final String WAYPOINT_OLD_SHARE_PREFIX = "xaero_waypoint:";
    public static final String WAYPOINT_ADD_PREFIX = "xaero_waypoint_add:";
    public static final String WAYPOINT_SHARE_PREFIX = "xaero-waypoint:";
    private IXaeroMinimap modMain;
    private XaeroMinimapSession minimapSession;
    private GuiScreen parent;
    private Waypoint w;
    private WaypointWorld wWorld;
    
    public WaypointSharingHandler(final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        this.modMain = modMain;
        this.minimapSession = minimapSession;
    }
    
    public void shareWaypoint(final GuiScreen parent, final Waypoint w, final WaypointWorld wWorld) {
        this.parent = parent;
        this.w = w;
        this.wWorld = wWorld;
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiYesNo((GuiYesNoCallback)this, I18n.func_135052_a("gui.xaero_share_msg1", new Object[0]), I18n.func_135052_a("gui.xaero_share_msg2", new Object[0]), 0));
    }
    
    public void onWaypointReceived(String text, final ClientChatReceivedEvent e) {
        text = text.replaceAll("§.", "");
        final boolean newFormat = text.contains("xaero-waypoint:");
        final String sharePrefix = newFormat ? "xaero-waypoint:" : "xaero_waypoint:";
        final String[] args = text.substring(text.indexOf(sharePrefix)).split(":");
        if (newFormat) {
            args[1] = this.restoreFormatting(args[1]);
            args[2] = this.restoreFormatting(args[2]);
            if (args.length > 9) {
                args[9] = this.restoreFormatting(args[9]);
            }
        }
        TextComponentString component = null;
        if (args.length < 9) {
            System.out.println("Incorrect format of the shared waypoint! Error: 0");
        }
        else {
            String playerName = text.substring(0, text.indexOf(sharePrefix));
            final int lastGreater = playerName.lastIndexOf(">");
            if (lastGreater != -1) {
                playerName = playerName.substring(0, lastGreater).replaceFirst("<", "");
            }
            final String waypointName = I18n.func_135052_a(Waypoint.getStringFromStringSafe(args[1], "^col^"), new Object[0]);
            String dimensionName = null;
            if (args.length > 9 && args[9].startsWith("Internal_")) {
                try {
                    final String details = args[9].substring(9, args[9].lastIndexOf("_")).replace("^col^", ":");
                    if (details.startsWith("dim%")) {
                        if (details.length() == 4) {
                            dimensionName = I18n.func_135052_a("gui.xaero_waypoint_unknown_dimension", new Object[0]);
                        }
                        else {
                            final Integer dimId = this.minimapSession.getWaypointsManager().getDimensionForDirectoryName(details);
                            if (dimId == null) {
                                dimensionName = I18n.func_135052_a("gui.xaero_waypoint_unknown_dimension", new Object[0]);
                            }
                            else {
                                DimensionType dt = null;
                                try {
                                    dt = DimensionManager.getProviderType((int)dimId);
                                }
                                catch (final IllegalArgumentException ex) {}
                                if (dt == null) {
                                    dimensionName = I18n.func_135052_a("gui.xaero_waypoint_unknown_dimension", new Object[0]);
                                }
                                else {
                                    dimensionName = dt.func_186065_b();
                                }
                            }
                        }
                    }
                    else {
                        dimensionName = details;
                    }
                }
                catch (final IndexOutOfBoundsException ex2) {}
            }
            String newText = I18n.func_135052_a((dimensionName != null) ? "gui.xaero_waypoint_shared_dimension" : "gui.xaero_waypoint_shared", new Object[] { playerName, waypointName, dimensionName });
            newText = newText.replaceAll("§r", "§r§7").replaceAll("§f", "§7");
            component = new TextComponentString(newText);
            final TextComponentString hoverComponent = new TextComponentString(args[3] + ", " + args[4] + ", " + args[5]);
            final StringBuilder addCommandBuilder = new StringBuilder();
            addCommandBuilder.append("xaero_waypoint_add:");
            addCommandBuilder.append(args[1]);
            for (int i = 2; i < args.length; ++i) {
                addCommandBuilder.append(':').append(args[i]);
            }
            final String addCommand = addCommandBuilder.toString();
            component.func_150256_b().func_150238_a(TextFormatting.GRAY).func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, addCommand)).func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)hoverComponent));
        }
        e.setMessage((ITextComponent)component);
    }
    
    public void onWaypointAdd(final String[] args) {
        final String waypointName = Waypoint.getStringFromStringSafe(args[1], "^col^");
        if (waypointName.length() < 1 || waypointName.length() > 32) {
            System.out.println("Incorrect format of the shared waypoint! Error: 1");
            return;
        }
        final String waypointSymbol = Waypoint.getStringFromStringSafe(args[2], "^col^");
        if (waypointSymbol.length() < 1 || waypointSymbol.length() > 3) {
            System.out.println("Incorrect format of the shared waypoint! Error: 2");
            return;
        }
        try {
            if (this.minimapSession.getWaypointsManager().getAutoContainerID() == null) {
                System.out.println("Can't add a waypoint at this time!");
                return;
            }
            final boolean yIsIncluded = !args[4].equals("~");
            final int x = Integer.parseInt(args[3]);
            final int y = yIsIncluded ? Integer.parseInt(args[4]) : 0;
            final int z = Integer.parseInt(args[5]);
            final int color = Integer.parseInt(args[6]);
            final String yawString = args[8];
            if (yawString.length() > 4) {
                System.out.println("Incorrect format of the shared waypoint! Error: 4");
                return;
            }
            final int yaw = Integer.parseInt(yawString);
            final boolean rotation = args[7].equals("true");
            final Waypoint w = new Waypoint(x, y, z, waypointName, waypointSymbol, color, 0, false, yIsIncluded);
            w.setRotation(rotation);
            w.setYaw(yaw);
            final String externalContainerId = this.minimapSession.getWaypointsManager().getCurrentContainerID().split("/")[0];
            final WaypointWorld externalWorld = this.minimapSession.getWaypointsManager().getCurrentWorld();
            String parentContainerId = externalContainerId;
            WaypointWorld currentWorld = externalWorld;
            if (args.length > 9) {
                final String worldDetails = args[9];
                if (worldDetails.length() > 9 && worldDetails.startsWith("Internal_")) {
                    final int divider = worldDetails.lastIndexOf(95);
                    if (divider < 1 || divider == worldDetails.length() - 1) {
                        System.out.println("Incorrect format of the shared waypoint! Error: 5");
                        return;
                    }
                    String worldId = worldDetails.substring(divider + 1);
                    if (!worldId.replaceAll("[^a-zA-Z0-9,\\$-]+", "").equals(worldId)) {
                        System.out.println("Incorrect format of the shared waypoint! Error: 7");
                        return;
                    }
                    boolean destinationDimensionExists = true;
                    String subContainers;
                    try {
                        subContainers = worldDetails.substring(9, divider);
                    }
                    catch (final IndexOutOfBoundsException eoobe) {
                        subContainers = null;
                    }
                    parentContainerId = this.minimapSession.getWaypointsManager().getAutoRootContainerID();
                    String containerId = null;
                    Integer dimId = null;
                    if (subContainers != null) {
                        subContainers = subContainers.replace("^col^", ":");
                        final String[] subContainersArgs = subContainers.split("/");
                        if (subContainersArgs.length > 1) {
                            System.out.println("Incorrect format of the shared waypoint! Error: 8");
                            return;
                        }
                        for (int i = 0; i < subContainersArgs.length; ++i) {
                            final String s = subContainersArgs[i];
                            if (s.isEmpty()) {
                                System.out.println("Incorrect format of the shared waypoint! Error: 11");
                                return;
                            }
                        }
                        final String dimContainer = subContainersArgs[0];
                        if (!dimContainer.startsWith("dim%")) {
                            if (!dimContainer.replaceAll("[^a-zA-Z0-9_]+", "").equals(dimContainer)) {
                                System.out.println("Incorrect format of the shared waypoint! Error: 18");
                                return;
                            }
                            final DimensionType dt = this.minimapSession.getWaypointsManager().findDimensionType(dimContainer);
                            if (dt != null) {
                                final int[] dims = DimensionManager.getDimensions(dt);
                                if (dims.length > 0) {
                                    dimId = dims[0];
                                }
                            }
                        }
                        else {
                            dimId = this.minimapSession.getWaypointsManager().getDimensionForDirectoryName(dimContainer);
                        }
                        if (dimId == null) {
                            System.out.println("Destination dimension doesn't exists! Handling waypoint as external.");
                            parentContainerId = externalContainerId;
                            currentWorld = externalWorld;
                            destinationDimensionExists = false;
                        }
                        else {
                            subContainersArgs[0] = this.minimapSession.getWaypointsManager().getDimensionDirectoryName(dimId);
                            subContainers = String.join("/", (CharSequence[])subContainersArgs);
                            containerId = parentContainerId + "/" + subContainers;
                            final WaypointWorldContainer rootContainer = this.minimapSession.getWaypointsManager().getWorldContainer(parentContainerId);
                            rootContainer.renameOldContainer(containerId);
                        }
                    }
                    else {
                        containerId = parentContainerId;
                    }
                    if (destinationDimensionExists) {
                        final WaypointWorldContainer worldContainer = this.minimapSession.getWaypointsManager().getWorldContainer(containerId);
                        final WaypointWorld autoWorld = this.minimapSession.getWaypointsManager().getAutoWorld();
                        if (worldContainer == autoWorld.getContainer()) {
                            worldId = autoWorld.getId();
                        }
                        else {
                            WaypointWorld firstWorld = worldContainer.getFirstWorldConnectedTo(autoWorld);
                            if (firstWorld == null) {
                                firstWorld = worldContainer.getFirstWorld();
                            }
                            if (firstWorld != null) {
                                worldId = firstWorld.getId();
                            }
                            else {
                                worldId = this.minimapSession.getWaypointsManager().getNewAutoWorldID(dimId, false);
                            }
                        }
                        final File securityTest = new File(this.modMain.getWaypointsFolder(), containerId + "/" + worldId + "_1.txt");
                        try {
                            if (!securityTest.getPath().equals(securityTest.getCanonicalPath())) {
                                System.out.println("Dangerously incorrect format of the shared waypoint! Error: 10");
                                return;
                            }
                        }
                        catch (final IOException e) {
                            System.out.println("IO error adding a shared waypoint!");
                            return;
                        }
                        if (this.modMain.getSupportMods().worldmap() && this.minimapSession.getWaypointsManager().isMultiplayer(containerId) && dimId != null) {
                            final List<String> worldmapMultiworldIds = this.modMain.getSupportMods().worldmapSupport.getMultiworldIds(null, dimId);
                            for (final String mw : worldmapMultiworldIds) {
                                this.minimapSession.getWaypointsManager().addWorld(containerId, mw);
                            }
                        }
                        currentWorld = this.minimapSession.getWaypointsManager().getWorld(containerId, worldId);
                    }
                }
                else if (!worldDetails.equals("External")) {
                    System.out.println("Incorrect format of the shared waypoint! Error: 12");
                    return;
                }
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiAddWaypoint(this.modMain, this.minimapSession.getWaypointsManager(), null, null, Lists.newArrayList((Object[])new Waypoint[] { w }), parentContainerId, currentWorld, currentWorld.getCurrent(), true));
        }
        catch (final NumberFormatException nfe) {
            System.out.println("Incorrect format of the shared waypoint! Error: 3");
        }
    }
    
    public void func_73878_a(final boolean p_confirmResult_1_, final int p_confirmResult_2_) {
        switch (p_confirmResult_2_) {
            case 0: {
                if (p_confirmResult_1_) {
                    final WaypointWorldContainer rootContainer = this.wWorld.getContainer().getRootContainer();
                    final WaypointWorldContainer autoRootContainer = this.minimapSession.getWaypointsManager().getAutoWorld().getContainer().getRootContainer();
                    String worldDetails;
                    if (rootContainer == autoRootContainer) {
                        final String containerId = this.wWorld.getContainer().getKey();
                        final int firstSlashIndex = containerId.indexOf("/");
                        String details;
                        if (firstSlashIndex != -1) {
                            String subContainers = containerId.substring(firstSlashIndex + 1);
                            final String[] subContainersSplit = subContainers.split("/");
                            if (subContainersSplit[0].equals("dim%0")) {
                                subContainersSplit[0] = "overworld";
                            }
                            else if (subContainersSplit[0].equals("dim%-1")) {
                                subContainersSplit[0] = "the_nether";
                            }
                            else if (subContainersSplit[0].equals("dim%1")) {
                                subContainersSplit[0] = "the_end";
                            }
                            subContainers = String.join("/", (CharSequence[])subContainersSplit);
                            details = subContainers.replace(":", "^col^") + "_waypoints";
                        }
                        else {
                            details = "waypoints";
                        }
                        worldDetails = "Internal_" + details;
                    }
                    else {
                        worldDetails = "External";
                    }
                    final String message = "xaero-waypoint:" + this.removeFormatting(this.w.getNameSafe("^col^")) + ":" + this.removeFormatting(this.w.getSymbolSafe("^col^")) + ":" + this.w.getX() + ":" + (this.w.isYIncluded() ? Integer.valueOf(this.w.getY()) : "~") + ":" + this.w.getZ() + ":" + this.w.getColor() + ":" + this.w.isRotation() + ":" + this.w.getYaw() + ":" + this.removeFormatting(worldDetails);
                    Minecraft.func_71410_x().field_71462_r.func_175281_b(message, true);
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)null);
                    return;
                }
                break;
            }
        }
        Minecraft.func_71410_x().func_147108_a(this.parent);
    }
    
    private String removeFormatting(final String s) {
        return s.replace("-", "^min^").replace("_", "-").replace("*", "^ast^");
    }
    
    private String restoreFormatting(final String s) {
        return s.replace("^ast^", "*").replace("-", "_").replace("^min^", "-");
    }
}
