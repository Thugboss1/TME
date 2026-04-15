// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import java.util.ArrayList;
import java.util.List;

public class PacketPayload
{
    private final List<Integer> intPayload;
    private final List<Float> floatPayload;
    private final List<String> stringPayload;
    
    public PacketPayload() {
        this.intPayload = new ArrayList<Integer>();
        this.floatPayload = new ArrayList<Float>();
        this.stringPayload = new ArrayList<String>();
        this.intPayload.clear();
        this.floatPayload.clear();
        this.stringPayload.clear();
    }
    
    public void addInteger(final int a) {
        this.intPayload.add(a);
    }
    
    public void addFloat(final float a) {
        this.floatPayload.add(a);
    }
    
    public void addString(final String a) {
        this.stringPayload.add(a);
    }
    
    public List<Integer> getIntPayload() {
        return this.intPayload;
    }
    
    public List<Float> getFloatPayload() {
        return this.floatPayload;
    }
    
    public List<String> getStringPayload() {
        return this.stringPayload;
    }
}
