// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import java.util.Map;
import java.util.List;
import net.minecraftforge.fml.common.eventhandler.Event;
import noppes.npcs.constants.EnumScriptType;

public interface IScriptHandler
{
    void runScript(final EnumScriptType p0, final Event p1);
    
    boolean isClient();
    
    boolean getEnabled();
    
    void setEnabled(final boolean p0);
    
    String getLanguage();
    
    void setLanguage(final String p0);
    
    List<ScriptContainer> getScripts();
    
    String noticeString();
    
    Map<Long, String> getConsoleText();
    
    void clearConsole();
}
