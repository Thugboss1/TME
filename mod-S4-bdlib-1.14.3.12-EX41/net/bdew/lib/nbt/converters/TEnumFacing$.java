// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt.converters;

import net.bdew.lib.nbt.Type$;
import scala.runtime.BoxesRunTime;
import scala.Option;
import scala.Some;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.nbt.ConvertedType;

public final class TEnumFacing$ extends ConvertedType<EnumFacing, Object>
{
    public static final TEnumFacing$ MODULE$;
    
    static {
        new TEnumFacing$();
    }
    
    @Override
    public byte encode(final EnumFacing v) {
        return (byte)v.func_176745_a();
    }
    
    public Some<EnumFacing> decode(final byte v) {
        return (Some<EnumFacing>)new Some((Object)EnumFacing.func_82600_a((int)v));
    }
    
    private TEnumFacing$() {
        super(Type$.MODULE$.TByte());
        MODULE$ = this;
    }
}
