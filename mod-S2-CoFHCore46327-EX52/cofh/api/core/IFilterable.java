// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.core;

public interface IFilterable
{
    public static final int FLAG_WHITELIST = 0;
    public static final int FLAG_ORE_DICT = 1;
    public static final int FLAG_NBT = 2;
    public static final int FLAG_METADATA = 3;
    
    void setFlag(final int p0, final boolean p1);
}
