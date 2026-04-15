// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import gnu.trove.map.hash.TIntLongHashMap;
import com.rwtema.extrautils2.backend.save.SaveModule;

public class FrequencyPulses extends SaveModule
{
    public static final float COST_PER_TICK = 0.05f;
    public static FrequencyPulses INSTANCE;
    public static TIntLongHashMap pulsesMap;
    
    public FrequencyPulses() {
        super("FrequencyPulses");
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        final NBTTagList pulses = nbt.func_150295_c("pulses", 10);
        for (int i = 0; i < pulses.func_74745_c(); ++i) {
            final NBTTagCompound pulse = pulses.func_150305_b(i);
            FrequencyPulses.pulsesMap.put(pulse.func_74762_e("freq"), pulse.func_74763_f("timeout"));
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList list = new NBTTagList();
        FrequencyPulses.pulsesMap.forEachEntry((a, b) -> {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("freq", a);
            tag.func_74772_a("timeout", b);
            list.func_74742_a((NBTBase)tag);
            return true;
        });
        nbt.func_74782_a("pulses", (NBTBase)list);
    }
    
    @Override
    public void reset() {
        FrequencyPulses.pulsesMap.clear();
    }
    
    static {
        FrequencyPulses.INSTANCE = new FrequencyPulses();
        FrequencyPulses.pulsesMap = new TIntLongHashMap();
    }
}
