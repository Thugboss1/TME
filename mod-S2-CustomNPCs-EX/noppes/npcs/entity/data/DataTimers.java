// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import noppes.npcs.controllers.IScriptBlockHandler;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.EventHooks;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.CustomNPCsException;
import java.util.HashMap;
import java.util.Map;
import noppes.npcs.api.ITimers;

public class DataTimers implements ITimers
{
    private Object parent;
    private Map<Integer, Timer> timers;
    
    public DataTimers(final Object parent) {
        this.timers = new HashMap<Integer, Timer>();
        this.parent = parent;
    }
    
    @Override
    public void start(final int id, final int ticks, final boolean repeat) {
        if (this.timers.containsKey(id)) {
            throw new CustomNPCsException("There is already a timer with id: " + id, new Object[0]);
        }
        this.timers.put(id, new Timer(id, ticks, repeat));
    }
    
    @Override
    public void forceStart(final int id, final int ticks, final boolean repeat) {
        this.timers.put(id, new Timer(id, ticks, repeat));
    }
    
    @Override
    public boolean has(final int id) {
        return this.timers.containsKey(id);
    }
    
    @Override
    public boolean stop(final int id) {
        return this.timers.remove(id) != null;
    }
    
    @Override
    public void reset(final int id) {
        final Timer timer = this.timers.get(id);
        if (timer == null) {
            throw new CustomNPCsException("There is no timer with id: " + id, new Object[0]);
        }
        timer.ticks = 0;
    }
    
    public void writeToNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final Timer timer : this.timers.values()) {
            final NBTTagCompound c = new NBTTagCompound();
            c.func_74768_a("ID", timer.id);
            c.func_74768_a("TimerTicks", timer.id);
            c.func_74757_a("Repeat", timer.repeat);
            c.func_74768_a("Ticks", timer.ticks);
            list.func_74742_a((NBTBase)c);
        }
        compound.func_74782_a("NpcsTimers", (NBTBase)list);
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        final Map<Integer, Timer> timers = new HashMap<Integer, Timer>();
        final NBTTagList list = compound.func_150295_c("NpcsTimers", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound c = list.func_150305_b(i);
            final Timer t = new Timer(c.func_74762_e("ID"), c.func_74762_e("TimerTicks"), c.func_74767_n("Repeat"));
            t.ticks = c.func_74762_e("Ticks");
            timers.put(t.id, t);
        }
        this.timers = timers;
    }
    
    public void update() {
        for (final Timer timer : new ArrayList(this.timers.values())) {
            timer.update();
        }
    }
    
    @Override
    public void clear() {
        this.timers = new HashMap<Integer, Timer>();
    }
    
    class Timer
    {
        public int id;
        private boolean repeat;
        private int timerTicks;
        private int ticks;
        
        public Timer(final int id, final int ticks, final boolean repeat) {
            this.ticks = 0;
            this.id = id;
            this.repeat = repeat;
            this.timerTicks = ticks;
            this.ticks = ticks;
        }
        
        public void update() {
            if (this.ticks-- > 0) {
                return;
            }
            if (this.repeat) {
                this.ticks = this.timerTicks;
            }
            else {
                DataTimers.this.stop(this.id);
            }
            final Object ob = DataTimers.this.parent;
            if (ob instanceof EntityNPCInterface) {
                EventHooks.onNPCTimer((EntityNPCInterface)ob, this.id);
            }
            else if (ob instanceof PlayerData) {
                EventHooks.onPlayerTimer((PlayerData)ob, this.id);
            }
            else {
                EventHooks.onScriptBlockTimer((IScriptBlockHandler)ob, this.id);
            }
        }
    }
}
