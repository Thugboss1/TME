// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import java.io.OutputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayOutputStream;
import net.minecraft.nbt.NBTTagCompound;

public final class NBTHelper$
{
    public static final NBTHelper$ MODULE$;
    
    static {
        new NBTHelper$();
    }
    
    public byte[] toBytes(final NBTTagCompound t) {
        final ByteArrayOutputStream bs = new ByteArrayOutputStream();
        CompressedStreamTools.func_74799_a(t, (OutputStream)bs);
        return bs.toByteArray();
    }
    
    public NBTTagCompound fromBytes(final byte[] v, final int maxSize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: new             Ljava/io/BufferedInputStream;
        //     7: dup            
        //     8: new             Ljava/util/zip/GZIPInputStream;
        //    11: dup            
        //    12: new             Ljava/io/ByteArrayInputStream;
        //    15: dup            
        //    16: aload_1         /* v */
        //    17: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
        //    20: invokespecial   java/util/zip/GZIPInputStream.<init>:(Ljava/io/InputStream;)V
        //    23: invokespecial   java/io/BufferedInputStream.<init>:(Ljava/io/InputStream;)V
        //    26: invokespecial   java/io/DataInputStream.<init>:(Ljava/io/InputStream;)V
        //    29: astore_3        /* is */
        //    30: aload_3         /* is */
        //    31: new             Lnet/minecraft/nbt/NBTSizeTracker;
        //    34: dup            
        //    35: iload_2         /* maxSize */
        //    36: i2l            
        //    37: invokespecial   net/minecraft/nbt/NBTSizeTracker.<init>:(J)V
        //    40: invokestatic    net/minecraft/nbt/CompressedStreamTools.func_152456_a:(Ljava/io/DataInput;Lnet/minecraft/nbt/NBTSizeTracker;)Lnet/minecraft/nbt/NBTTagCompound;
        //    43: aload_3         /* is */
        //    44: invokevirtual   java/io/DataInputStream.close:()V
        //    47: areturn        
        //    48: astore          4
        //    50: aload_3        
        //    51: invokevirtual   java/io/DataInputStream.close:()V
        //    54: aload           4
        //    56: athrow         
        //    StackMapTable: 00 01 FF 00 30 00 04 07 00 02 07 00 40 01 07 00 24 00 01 07 00 42
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  30     43     48     57     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public int fromBytes$default$2() {
        return 1048576;
    }
    
    private NBTHelper$() {
        MODULE$ = this;
    }
}
