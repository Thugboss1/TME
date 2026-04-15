// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.component;

import java.util.Observer;
import net.minecraft.util.EnumFacing;
import java.util.Observable;

public class SideConfig
{
    private byte[] directions;
    private Observable observable;
    
    public SideConfig() {
        this.directions = new byte[EnumFacing.field_82609_l.length];
        this.observable = new Observable();
    }
    
    public SideConfig(final byte[] b) {
        this(b[0], b[1], b[2], b[3], b[4], b[5]);
        assert b.length == EnumFacing.field_82609_l.length;
    }
    
    public SideConfig(final byte d, final byte u, final byte n, final byte s, final byte w, final byte e) {
        this.directions = new byte[EnumFacing.field_82609_l.length];
        this.observable = new Observable();
        this.setDirections(d, u, n, s, w, e);
    }
    
    public void setDirections(final byte d, final byte u, final byte n, final byte s, final byte w, final byte e) {
        this.directions[0] = d;
        this.directions[1] = u;
        this.directions[2] = n;
        this.directions[3] = s;
        this.directions[4] = w;
        this.directions[5] = e;
        this.observable.notifyObservers(this);
    }
    
    public byte get(final EnumFacing f) {
        return this.directions[f.ordinal()];
    }
    
    public byte[] asByteArray() {
        return this.directions;
    }
    
    public void set(final EnumFacing f, final byte value) {
        this.directions[f.ordinal()] = value;
        this.observable.notifyObservers(this);
    }
    
    public void addObserver(final Observer o) {
        this.observable.addObserver(o);
    }
    
    public void deleteObserver(final Observer o) {
        this.observable.deleteObserver(o);
    }
}
