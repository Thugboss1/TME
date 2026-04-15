// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.timeline;

import java.util.Collections;
import java.util.Iterator;
import com.creativemd.creativecore.common.utils.type.Pair;
import com.creativemd.creativecore.common.utils.type.PairList;
import java.util.ArrayList;
import java.util.List;

public abstract class TimelineChannel<T>
{
    public int index;
    public String name;
    public List<KeyControl<T>> controls;
    
    public TimelineChannel(final String name) {
        this.controls = new ArrayList<KeyControl<T>>();
        this.name = name;
    }
    
    public TimelineChannel addKeys(final PairList<Integer, T> keys) {
        if (keys == null || keys.isEmpty()) {
            this.addKey(0, this.getDefault());
            return this;
        }
        for (final Pair<Integer, T> pair : keys) {
            this.addKey(pair.key, pair.value);
        }
        return this;
    }
    
    public TimelineChannel<T> addKeyFixed(final int tick, final T value) {
        final KeyControl control = this.addKey(tick, value);
        control.modifiable = false;
        return this;
    }
    
    public KeyControl addKey(final int tick, final T value) {
        final KeyControl control = new KeyControl(this, this.controls.size(), tick, (T)value);
        for (int i = 0; i < this.controls.size(); ++i) {
            final KeyControl other = this.controls.get(i);
            if (other.tick == tick) {
                return null;
            }
            if (other.tick > tick) {
                this.controls.add(i, control);
                return control;
            }
        }
        this.controls.add(control);
        return control;
    }
    
    public void removeKey(final KeyControl control) {
        this.controls.remove(control);
    }
    
    public void movedKey(final KeyControl control) {
        Collections.sort(this.controls);
    }
    
    public boolean isSpaceFor(final KeyControl control, final int tick) {
        for (int i = 0; i < this.controls.size(); ++i) {
            final int otherTick = this.controls.get(i).tick;
            if (otherTick == tick) {
                return false;
            }
            if (otherTick > tick) {
                return true;
            }
        }
        return true;
    }
    
    public T getValueAt(final int tick) {
        if (this.controls.isEmpty()) {
            return this.getDefault();
        }
        int higher = this.controls.size();
        for (int i = 0; i < this.controls.size(); ++i) {
            final int otherTick = this.controls.get(i).tick;
            if (otherTick == tick) {
                return (T)this.controls.get(i).value;
            }
            if (otherTick > tick) {
                higher = i;
                break;
            }
        }
        if (higher == 0 || higher == this.controls.size()) {
            return (T)this.controls.get((higher == 0) ? 0 : (this.controls.size() - 1)).value;
        }
        final KeyControl<T> before = this.controls.get(higher - 1);
        final KeyControl<T> after = this.controls.get(higher);
        final double percentage = (tick - before.tick) / (double)(after.tick - before.tick);
        return this.getValueAt(before, after, percentage);
    }
    
    protected abstract T getValueAt(final KeyControl<T> p0, final KeyControl<T> p1, final double p2);
    
    protected abstract T getDefault();
    
    public PairList<Integer, T> getPairs() {
        if (this.controls.isEmpty()) {
            return null;
        }
        boolean fixed = true;
        final PairList<Integer, T> list = new PairList<Integer, T>();
        for (final KeyControl<T> control : this.controls) {
            if (control.modifiable) {
                fixed = false;
            }
            list.add(control.tick, control.value);
        }
        if (fixed) {
            return null;
        }
        return list;
    }
    
    public static class TimelineChannelInteger extends TimelineChannel<Integer>
    {
        public TimelineChannelInteger(final String name) {
            super(name);
        }
        
        @Override
        protected Integer getValueAt(final KeyControl<Integer> before, final KeyControl<Integer> after, final double percentage) {
            final int dif = after.value - before.value;
            final double current = dif * percentage + before.value;
            return (int)current;
        }
        
        @Override
        protected Integer getDefault() {
            return 0;
        }
    }
    
    public static class TimelineChannelDouble extends TimelineChannel<Double>
    {
        public TimelineChannelDouble(final String name) {
            super(name);
        }
        
        @Override
        protected Double getValueAt(final KeyControl<Double> before, final KeyControl<Double> after, final double percentage) {
            return Math.round(((after.value - before.value) * percentage + before.value) * 100.0) / 100.0;
        }
        
        @Override
        protected Double getDefault() {
            return 0.0;
        }
    }
}
