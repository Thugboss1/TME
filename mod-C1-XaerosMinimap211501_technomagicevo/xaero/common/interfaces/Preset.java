// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces;

import net.minecraft.client.resources.I18n;

public class Preset
{
    private int[][] coords;
    private boolean[][] types;
    private String name;
    
    public Preset(final String name, final int[][] coords, final boolean[][] types) {
        this.coords = coords;
        this.types = types;
        this.name = name;
    }
    
    public String getName() {
        return I18n.func_135052_a(this.name, new Object[0]);
    }
    
    public int[] getCoords(final int i) {
        return this.coords[i];
    }
    
    public boolean[] getTypes(final int i) {
        return this.types[i];
    }
}
