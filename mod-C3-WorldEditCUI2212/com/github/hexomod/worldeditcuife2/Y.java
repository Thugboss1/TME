// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import org.apache.commons.lang3.Validate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Y implements ar.a
{
    private final E a;
    private final int b;
    private final int c;
    private final Set<K> d;
    private final Map<M, Double> e;
    
    public Y(final E axis) {
        this(axis, 10, 5);
    }
    
    public Y(final E axis, final int padding, final int gap) {
        this.d = new HashSet<K>();
        this.e = new HashMap<M, Double>();
        this.a = axis;
        this.b = padding;
        this.c = gap;
    }
    
    public Y a(final K... widgets) {
        return this.a(Arrays.asList(widgets));
    }
    
    public Y a(final Iterable<K> widgets) {
        Validate.noNullElements((Iterable)widgets, "Can't mark null widgets as squeeze keeps", new Object[0]);
        for (final K widget : widgets) {
            Validate.isTrue(!this.e.containsKey(widget), "Can't add a widget both as squeeze keep and sequeeze weight", new Object[0]);
            this.d.add(widget);
        }
        return this;
    }
    
    public Y a(final double weight, final M... widgets) {
        return this.a(weight, Arrays.asList(widgets));
    }
    
    public Y a(final double weight, final Iterable<M> widgets) {
        Validate.noNullElements((Iterable)widgets, "Can't set the squeeze weight of a null widget", new Object[0]);
        Validate.isTrue(weight > 0.0, "Can't use negative or zero values for squeeze layout weights", new Object[0]);
        for (final M widget : widgets) {
            Validate.isTrue(!this.e.containsKey(widget), "Can't add a widget both as squeeze keep and sequeeze weight", new Object[0]);
            this.e.put(widget, weight);
        }
        return this;
    }
    
    @Override
    public void layout(final ar container) {
        Validate.validState(container instanceof M, "The squeeze layout manager doesn't make any sense in a non-flexible container; did you create a container of the wrong type?", new Object[0]);
        for (final K widget : container.o()) {
            Validate.validState(this.d.contains(widget) || this.e.containsKey(widget), "The widget '%s' neither is in the keeps nor the weights squeeze category; did you miss it?", new Object[] { widget });
        }
        final double weightSum = this.e.values().stream().mapToDouble(w -> w).sum();
        final int unavailableSpace = container.o().stream().filter(w -> this.d.contains(w)).mapToInt(w -> w.b(this.a) + this.c).sum();
        final int availableSpace = container.b(this.a) + this.c - unavailableSpace - 2 * this.b;
        int coord = this.b - this.c / 2;
        for (final K widget2 : container.o()) {
            widget2.a(this.a, coord + this.c / 2);
            int extentWithGaps;
            if (this.e.containsKey(widget2)) {
                final double fraction = this.e.get(widget2) / weightSum;
                extentWithGaps = (int)(fraction * availableSpace);
                ((M)widget2).b(this.a, extentWithGaps - this.c);
            }
            else {
                extentWithGaps = widget2.b(this.a) + this.c;
            }
            coord += extentWithGaps;
        }
    }
}
