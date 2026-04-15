// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import java.util.TreeMap;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import com.google.common.base.MoreObjects;
import java.util.Iterator;
import noppes.npcs.EventHooks;
import noppes.npcs.controllers.ScriptController;
import net.minecraftforge.fml.common.eventhandler.Event;
import noppes.npcs.constants.EnumScriptType;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.controllers.ScriptContainer;
import java.util.List;
import noppes.npcs.controllers.IScriptHandler;

public class DataScript implements IScriptHandler
{
    private List<ScriptContainer> scripts;
    private String scriptLanguage;
    private EntityNPCInterface npc;
    private boolean enabled;
    public long lastInited;
    
    public DataScript(final EntityNPCInterface npc) {
        this.scripts = new ArrayList<ScriptContainer>();
        this.scriptLanguage = "ECMAScript";
        this.enabled = false;
        this.lastInited = -1L;
        this.npc = npc;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.scripts = NBTTags.GetScript(compound.func_150295_c("Scripts", 10), this);
        this.scriptLanguage = compound.func_74779_i("ScriptLanguage");
        this.enabled = compound.func_74767_n("ScriptEnabled");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("Scripts", (NBTBase)NBTTags.NBTScript(this.scripts));
        compound.func_74778_a("ScriptLanguage", this.scriptLanguage);
        compound.func_74757_a("ScriptEnabled", this.enabled);
        return compound;
    }
    
    @Override
    public void runScript(final EnumScriptType type, final Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (ScriptController.Instance.lastLoaded > this.lastInited) {
            this.lastInited = ScriptController.Instance.lastLoaded;
            if (type != EnumScriptType.INIT) {
                EventHooks.onNPCInit(this.npc);
            }
        }
        for (final ScriptContainer script : this.scripts) {
            script.run(type, event);
        }
    }
    
    public boolean isEnabled() {
        return this.enabled && ScriptController.HasStart && !this.npc.field_70170_p.field_72995_K;
    }
    
    @Override
    public boolean isClient() {
        return this.npc.isRemote();
    }
    
    @Override
    public boolean getEnabled() {
        return this.enabled;
    }
    
    @Override
    public void setEnabled(final boolean bo) {
        this.enabled = bo;
    }
    
    @Override
    public String getLanguage() {
        return this.scriptLanguage;
    }
    
    @Override
    public void setLanguage(final String lang) {
        this.scriptLanguage = lang;
    }
    
    @Override
    public List<ScriptContainer> getScripts() {
        return this.scripts;
    }
    
    @Override
    public String noticeString() {
        final BlockPos pos = this.npc.func_180425_c();
        return MoreObjects.toStringHelper((Object)this.npc).add("x", pos.func_177958_n()).add("y", pos.func_177956_o()).add("z", pos.func_177952_p()).toString();
    }
    
    @Override
    public Map<Long, String> getConsoleText() {
        final Map<Long, String> map = new TreeMap<Long, String>();
        int tab = 0;
        for (final ScriptContainer script : this.getScripts()) {
            ++tab;
            for (final Map.Entry<Long, String> entry : script.console.entrySet()) {
                map.put(entry.getKey(), " tab " + tab + ":\n" + entry.getValue());
            }
        }
        return map;
    }
    
    @Override
    public void clearConsole() {
        for (final ScriptContainer script : this.getScripts()) {
            script.console.clear();
        }
    }
}
