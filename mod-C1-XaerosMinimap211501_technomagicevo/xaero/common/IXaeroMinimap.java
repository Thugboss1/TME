// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common;

import xaero.common.interfaces.render.InterfaceRenderer;
import xaero.common.interfaces.InterfaceManager;
import xaero.common.events.ForgeEventHandler;
import xaero.common.controls.ControlsRegister;
import xaero.common.validator.FieldValidatorHolder;
import xaero.common.gui.GuiHelper;
import xaero.common.mods.SupportMods;
import xaero.common.gui.widget.WidgetLoadingHandler;
import xaero.common.gui.widget.WidgetScreenHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import java.io.IOException;
import xaero.common.patreon.PatreonMod;
import xaero.common.settings.ModSettings;
import java.io.File;

public interface IXaeroMinimap
{
    public static final File old_waypointsFile = new File("xaerowaypoints.txt");
    public static final File wrongWaypointsFile = new File("config/xaerowaypoints.txt");
    public static final File wrongWaypointsFolder = new File("mods/XaeroWaypoints");
    
    File getOldOptionsFile();
    
    File getOldConfigFile();
    
    String getVersionID();
    
    String getFileLayoutID();
    
    File getConfigFile();
    
    File getModJAR();
    
    ModSettings getSettings();
    
    void setSettings(final ModSettings p0);
    
    boolean isOutdated();
    
    void setOutdated(final boolean p0);
    
    String getMessage();
    
    void setMessage(final String p0);
    
    String getLatestVersion();
    
    String getLatestVersionMD5();
    
    void setLatestVersion(final String p0);
    
    void setLatestVersionMD5(final String p0);
    
    int getNewestUpdateID();
    
    void setNewestUpdateID(final int p0);
    
    PatreonMod getPatreon();
    
    String getVersionsURL();
    
    void resetSettings() throws IOException;
    
    String getUpdateLink();
    
    Object getSettingsKey();
    
    SimpleNetworkWrapper getNetwork();
    
    File getWaypointsFile();
    
    File getWaypointsFolder();
    
    WidgetScreenHandler getWidgetScreenHandler();
    
    WidgetLoadingHandler getWidgetLoader();
    
    XaeroMinimapSession createSession();
    
    SupportMods getSupportMods();
    
    GuiHelper getGuiHelper();
    
    FieldValidatorHolder getFieldValidators();
    
    ControlsRegister getControlsRegister();
    
    ForgeEventHandler getEvents();
    
    InterfaceManager getInterfaces();
    
    InterfaceRenderer getInterfaceRenderer();
    
    boolean isStandalone();
}
