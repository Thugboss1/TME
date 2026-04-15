// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.util.EnumFacing;
import scala.Enumeration;

public final class IconType$ extends Enumeration
{
    public static final IconType$ MODULE$;
    private final Enumeration.Value BACK;
    private final Enumeration.Value FRONT;
    private final Enumeration.Value SIDE;
    private final int[][] metaSideMap;
    
    static {
        new IconType$();
    }
    
    public Enumeration.Value BACK() {
        return this.BACK;
    }
    
    public Enumeration.Value FRONT() {
        return this.FRONT;
    }
    
    public Enumeration.Value SIDE() {
        return this.SIDE;
    }
    
    public Enumeration.Value fromSideAndDir(final int side, final EnumFacing facing) {
        return this.apply(this.metaSideMap()[side][facing.ordinal()]);
    }
    
    public int[][] metaSideMap() {
        return this.metaSideMap;
    }
    
    private IconType$() {
        MODULE$ = this;
        this.BACK = this.Value(0, "BACK");
        this.FRONT = this.Value(1, "FRONT");
        this.SIDE = this.Value(2, "SIDE");
        this.metaSideMap = new int[][] { { 1, 0, 2, 2, 2, 2 }, { 0, 1, 2, 2, 2, 2 }, { 2, 2, 1, 0, 2, 2 }, { 2, 2, 0, 1, 2, 2 }, { 2, 2, 2, 2, 1, 0 }, { 2, 2, 2, 2, 0, 1 } };
    }
}
