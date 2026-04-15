// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks.tiles;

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
import noppes.npcs.controllers.IScriptHandler;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.wrapper.BlockScriptedDoorWrapper;
import java.util.ArrayList;
import noppes.npcs.entity.data.DataTimers;
import noppes.npcs.api.block.IBlock;
import noppes.npcs.controllers.ScriptContainer;
import java.util.List;
import noppes.npcs.controllers.IScriptBlockHandler;
import net.minecraft.util.ITickable;

public class TileScriptedDoor extends TileDoor implements ITickable, IScriptBlockHandler
{
    public List<ScriptContainer> scripts;
    public boolean shouldRefreshData;
    public String scriptLanguage;
    public boolean enabled;
    private IBlock blockDummy;
    public DataTimers timers;
    public long lastInited;
    private short ticksExisted;
    public int newPower;
    public int prevPower;
    public float blockHardness;
    public float blockResistance;
    
    public TileScriptedDoor() {
        this.scripts = new ArrayList<ScriptContainer>();
        this.shouldRefreshData = false;
        this.scriptLanguage = "ECMAScript";
        this.enabled = false;
        this.blockDummy = null;
        this.timers = new DataTimers(this);
        this.lastInited = -1L;
        this.ticksExisted = 0;
        this.newPower = 0;
        this.prevPower = 0;
        this.blockHardness = 5.0f;
        this.blockResistance = 10.0f;
    }
    
    public IBlock getBlock() {
        if (this.blockDummy == null) {
            this.blockDummy = new BlockScriptedDoorWrapper(this.func_145831_w(), this.func_145838_q(), this.func_174877_v());
        }
        return this.blockDummy;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.setNBT(compound);
        this.timers.readFromNBT(compound);
    }
    
    public void setNBT(final NBTTagCompound compound) {
        this.scripts = NBTTags.GetScript(compound.func_150295_c("Scripts", 10), this);
        this.scriptLanguage = compound.func_74779_i("ScriptLanguage");
        this.enabled = compound.func_74767_n("ScriptEnabled");
        this.prevPower = compound.func_74762_e("BlockPrevPower");
        if (compound.func_74764_b("BlockHardness")) {
            this.blockHardness = compound.func_74760_g("BlockHardness");
            this.blockResistance = compound.func_74760_g("BlockResistance");
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        this.getNBT(compound);
        this.timers.writeToNBT(compound);
        return super.func_189515_b(compound);
    }
    
    public NBTTagCompound getNBT(final NBTTagCompound compound) {
        compound.func_74782_a("Scripts", (NBTBase)NBTTags.NBTScript(this.scripts));
        compound.func_74778_a("ScriptLanguage", this.scriptLanguage);
        compound.func_74757_a("ScriptEnabled", this.enabled);
        compound.func_74768_a("BlockPrevPower", this.prevPower);
        compound.func_74776_a("BlockHardness", this.blockHardness);
        compound.func_74776_a("BlockResistance", this.blockResistance);
        return compound;
    }
    
    public void runScript(final EnumScriptType type, final Event event) {
        if (!this.isEnabled()) {
            return;
        }
        if (ScriptController.Instance.lastLoaded > this.lastInited) {
            this.lastInited = ScriptController.Instance.lastLoaded;
            if (type != EnumScriptType.INIT) {
                EventHooks.onScriptBlockInit(this);
            }
        }
        for (final ScriptContainer script : this.scripts) {
            script.run(type, event);
        }
    }
    
    private boolean isEnabled() {
        return this.enabled && ScriptController.HasStart && !this.field_145850_b.field_72995_K;
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        ++this.ticksExisted;
        if (this.prevPower != this.newPower) {
            EventHooks.onScriptBlockRedstonePower(this, this.prevPower, this.newPower);
            this.prevPower = this.newPower;
        }
        this.timers.update();
        if (this.ticksExisted >= 10) {
            EventHooks.onScriptBlockUpdate(this);
            this.ticksExisted = 0;
        }
    }
    
    public boolean isClient() {
        return this.func_145831_w().field_72995_K;
    }
    
    public boolean getEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean bo) {
        this.enabled = bo;
    }
    
    public String getLanguage() {
        return this.scriptLanguage;
    }
    
    public void setLanguage(final String lang) {
        this.scriptLanguage = lang;
    }
    
    public List<ScriptContainer> getScripts() {
        return this.scripts;
    }
    
    public String noticeString() {
        final BlockPos pos = this.func_174877_v();
        return MoreObjects.toStringHelper((Object)this).add("x", pos.func_177958_n()).add("y", pos.func_177956_o()).add("z", pos.func_177952_p()).toString();
    }
    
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
    
    public void clearConsole() {
        for (final ScriptContainer script : this.getScripts()) {
            script.console.clear();
        }
    }
}
