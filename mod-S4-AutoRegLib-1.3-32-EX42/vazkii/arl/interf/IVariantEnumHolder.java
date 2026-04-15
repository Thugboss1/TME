// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.interf;

import net.minecraft.util.IStringSerializable;

public interface IVariantEnumHolder<T extends Enum<T> & IStringSerializable>
{
    public static final String HEADER = "variant";
    
    Class<T> getVariantEnum();
}
