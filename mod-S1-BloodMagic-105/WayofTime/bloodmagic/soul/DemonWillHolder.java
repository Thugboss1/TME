// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;

public class DemonWillHolder
{
    public HashMap<EnumDemonWillType, Double> willMap;
    
    public DemonWillHolder() {
        this.willMap = new HashMap<EnumDemonWillType, Double>();
    }
    
    public double addWill(final EnumDemonWillType type, final double amount, final double max) {
        double current = 0.0;
        if (this.willMap.containsKey(type)) {
            current = this.willMap.get(type);
        }
        final double added = Math.min(max - current, amount);
        this.addWill(type, amount);
        return added;
    }
    
    public void addWill(final EnumDemonWillType type, final double amount) {
        if (this.willMap.containsKey(type)) {
            this.willMap.put(type, amount + this.willMap.get(type));
        }
        else {
            this.willMap.put(type, amount);
        }
    }
    
    public double drainWill(final EnumDemonWillType type, final double amount) {
        if (this.willMap.containsKey(type)) {
            final double current = this.willMap.get(type);
            final double reduced = Math.min(current, amount);
            if (reduced >= current) {
                this.willMap.remove(type);
            }
            else {
                this.willMap.put(type, current - reduced);
            }
            return reduced;
        }
        return 0.0;
    }
    
    public double getWill(final EnumDemonWillType type) {
        if (this.willMap.containsKey(type)) {
            return this.willMap.get(type);
        }
        return 0.0;
    }
    
    public void readFromNBT(final NBTTagCompound tag, final String key) {
        final NBTTagCompound willTag = tag.func_74775_l(key);
        this.willMap.clear();
        for (final EnumDemonWillType type : EnumDemonWillType.values()) {
            final double amount = willTag.func_74769_h("EnumWill" + type.func_176610_l());
            if (amount > 0.0) {
                this.willMap.put(type, amount);
            }
        }
    }
    
    public void writeToNBT(final NBTTagCompound tag, final String key) {
        final NBTTagCompound willTag = new NBTTagCompound();
        for (final Map.Entry<EnumDemonWillType, Double> entry : this.willMap.entrySet()) {
            willTag.func_74780_a("EnumWill" + entry.getKey().func_176610_l(), (double)entry.getValue());
        }
        tag.func_74782_a(key, (NBTBase)willTag);
    }
    
    public void clearWill() {
        this.willMap.clear();
    }
}
