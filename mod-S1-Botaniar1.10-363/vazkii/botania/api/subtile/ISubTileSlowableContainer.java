// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile;

public interface ISubTileSlowableContainer extends ISubTileContainer
{
    public static final int SLOWDOWN_FACTOR_PODZOL = 5;
    public static final int SLOWDOWN_FACTOR_MYCEL = 10;
    
    int getSlowdownFactor();
}
