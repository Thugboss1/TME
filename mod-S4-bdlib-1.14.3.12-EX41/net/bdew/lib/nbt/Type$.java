// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt;

import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagShort;
import scala.runtime.BoxesRunTime;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import scala.Predef$;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public final class Type$
{
    public static final Type$ MODULE$;
    private final Type<Object> TByte;
    private final Type<Object> TShort;
    private final Type<Object> TInt;
    private final Type<Object> TLong;
    private final Type<Object> TFloat;
    private final Type<Object> TDouble;
    private final Type<byte[]> TByteArray;
    private final Type<String> TString;
    private final Type<NBTTagList> TList;
    private final Type<NBTTagCompound> TCompound;
    private final Type<int[]> TIntArray;
    
    static {
        new Type$();
    }
    
    public <R> Type<R> apply(final Type<R> evidence$1) {
        return (Type)Predef$.MODULE$.implicitly((Object)evidence$1);
    }
    
    public Type<Object> TByte() {
        return this.TByte;
    }
    
    public Type<Object> TShort() {
        return this.TShort;
    }
    
    public Type<Object> TInt() {
        return this.TInt;
    }
    
    public Type<Object> TLong() {
        return this.TLong;
    }
    
    public Type<Object> TFloat() {
        return this.TFloat;
    }
    
    public Type<Object> TDouble() {
        return this.TDouble;
    }
    
    public Type<byte[]> TByteArray() {
        return this.TByteArray;
    }
    
    public Type<String> TString() {
        return this.TString;
    }
    
    public Type<NBTTagList> TList() {
        return this.TList;
    }
    
    public Type<NBTTagCompound> TCompound() {
        return this.TCompound;
    }
    
    public Type<int[]> TIntArray() {
        return this.TIntArray;
    }
    
    private Type$() {
        MODULE$ = this;
        this.TByte = new Type.TypeDef<NBTTagByte, Object>() {
            @Override
            public byte toValDirect(final NBTTagByte p) {
                return p.func_150290_f();
            }
            
            public NBTTagByte toNBT(final byte p) {
                return new NBTTagByte(p);
            }
        };
        this.TShort = new Type.TypeDef<NBTTagShort, Object>() {
            @Override
            public short toValDirect(final NBTTagShort p) {
                return p.func_150289_e();
            }
            
            public NBTTagShort toNBT(final short p) {
                return new NBTTagShort(p);
            }
        };
        this.TInt = new Type.TypeDef<NBTTagInt, Object>() {
            @Override
            public int toValDirect(final NBTTagInt p) {
                return p.func_150287_d();
            }
            
            public NBTTagInt toNBT(final int p) {
                return new NBTTagInt(p);
            }
        };
        this.TLong = new Type.TypeDef<NBTTagLong, Object>() {
            @Override
            public long toValDirect(final NBTTagLong p) {
                return p.func_150291_c();
            }
            
            public NBTTagLong toNBT(final long p) {
                return new NBTTagLong(p);
            }
        };
        this.TFloat = new Type.TypeDef<NBTTagFloat, Object>() {
            @Override
            public float toValDirect(final NBTTagFloat p) {
                return p.func_150288_h();
            }
            
            public NBTTagFloat toNBT(final float p) {
                return new NBTTagFloat(p);
            }
        };
        this.TDouble = new Type.TypeDef<NBTTagDouble, Object>() {
            @Override
            public double toValDirect(final NBTTagDouble p) {
                return p.func_150286_g();
            }
            
            public NBTTagDouble toNBT(final double p) {
                return new NBTTagDouble(p);
            }
        };
        this.TByteArray = new Type.TypeDef<NBTTagByteArray, byte[]>() {
            @Override
            public byte[] toValDirect(final NBTTagByteArray p) {
                return p.func_150292_c();
            }
            
            public NBTTagByteArray toNBT(final byte[] p) {
                return new NBTTagByteArray(p);
            }
        };
        this.TString = new Type.TypeDef<NBTTagString, String>() {
            @Override
            public String toValDirect(final NBTTagString p) {
                return p.func_150285_a_();
            }
            
            public NBTTagString toNBT(final String p) {
                return new NBTTagString(p);
            }
        };
        this.TList = (Type<NBTTagList>)new Type.TypeDefSimple(9, (Class<NBTBase>)NBTTagList.class);
        this.TCompound = (Type<NBTTagCompound>)new Type.TypeDefSimple(10, (Class<NBTBase>)NBTTagCompound.class);
        this.TIntArray = new Type.TypeDef<NBTTagIntArray, int[]>() {
            @Override
            public int[] toValDirect(final NBTTagIntArray p) {
                return p.func_150302_c();
            }
            
            public NBTTagIntArray toNBT(final int[] p) {
                return new NBTTagIntArray(p);
            }
        };
    }
}
