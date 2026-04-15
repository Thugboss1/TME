// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import java.util.Iterator;
import net.modcrafters.mclib._magic_nbtKt;
import net.minecraft.nbt.NBTBase;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H&J\n\u0010\u0013\u001a\u0004\u0018\u00010\fH\u0016R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014" }, d2 = { "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "", "features", "", "Lnet/modcrafters/mclib/features/IFeature;", "getFeatures", "()Ljava/util/List;", "addFeature", "", "feature", "deserializeFeaturesNBT", "nbt", "Lnet/minecraft/nbt/NBTTagCompound;", "featureChanged", "makeDirty", "", "removeFeature", "key", "", "serializeFeaturesNBT", "tesla-core-lib" })
public interface IFeaturesHolder
{
    void featureChanged(@NotNull final IFeature p0, final boolean p1);
    
    @NotNull
    List<IFeature> getFeatures();
    
    void addFeature(@NotNull final IFeature p0);
    
    void removeFeature(@NotNull final String p0);
    
    void deserializeFeaturesNBT(@Nullable final NBTTagCompound p0);
    
    @Nullable
    NBTTagCompound serializeFeaturesNBT();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static void deserializeFeaturesNBT(final IFeaturesHolder $this, @Nullable final NBTTagCompound nbt) {
            final Iterable $receiver$iv = $this.getFeatures();
            for (final Object element$iv : $receiver$iv) {
                final IFeature feature = (IFeature)element$iv;
                feature.deserializeNBT((NBTBase)((nbt != null) ? _magic_nbtKt.getNullOrCompound(nbt, feature.getKey()) : null));
            }
        }
        
        @Nullable
        public static NBTTagCompound serializeFeaturesNBT(final IFeaturesHolder $this) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: invokeinterface net/modcrafters/mclib/features/IFeaturesHolder.getFeatures:()Ljava/util/List;
            //     6: checkcast       Ljava/lang/Iterable;
            //     9: astore_1        /* $receiver$iv */
            //    10: aload_1         /* $receiver$iv */
            //    11: astore_2       
            //    12: new             Ljava/util/ArrayList;
            //    15: dup            
            //    16: invokespecial   java/util/ArrayList.<init>:()V
            //    19: checkcast       Ljava/util/Collection;
            //    22: astore_3        /* destination$iv$iv */
            //    23: aload_2         /* $receiver$iv$iv */
            //    24: astore          $receiver$iv$iv$iv
            //    26: aload           $receiver$iv$iv$iv
            //    28: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    33: astore          5
            //    35: aload           5
            //    37: invokeinterface java/util/Iterator.hasNext:()Z
            //    42: ifeq            126
            //    45: aload           5
            //    47: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    52: astore          element$iv$iv$iv
            //    54: aload           element$iv$iv$iv
            //    56: astore          element$iv$iv
            //    58: aload           element$iv$iv
            //    60: checkcast       Lnet/modcrafters/mclib/features/IFeature;
            //    63: astore          feature
            //    65: aload           feature
            //    67: invokeinterface net/modcrafters/mclib/features/IFeature.serializeNBT:()Lnet/minecraft/nbt/NBTBase;
            //    72: checkcast       Lnet/minecraft/nbt/NBTTagCompound;
            //    75: astore          featureNBT
            //    77: aload           featureNBT
            //    79: ifnonnull       86
            //    82: aconst_null    
            //    83: goto            98
            //    86: aload           feature
            //    88: invokeinterface net/modcrafters/mclib/features/IFeature.getKey:()Ljava/lang/String;
            //    93: aload           featureNBT
            //    95: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //    98: nop            
            //    99: dup            
            //   100: ifnull          121
            //   103: astore          11
            //   105: aload           11
            //   107: astore          it$iv$iv
            //   109: aload_3         /* destination$iv$iv */
            //   110: aload           it$iv$iv
            //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   117: pop            
            //   118: goto            122
            //   121: pop            
            //   122: nop            
            //   123: goto            35
            //   126: nop            
            //   127: aload_3         /* destination$iv$iv */
            //   128: checkcast       Ljava/util/List;
            //   131: checkcast       Ljava/lang/Iterable;
            //   134: astore_1       
            //   135: new             Lnet/minecraft/nbt/NBTTagCompound;
            //   138: dup            
            //   139: invokespecial   net/minecraft/nbt/NBTTagCompound.<init>:()V
            //   142: astore_2        /* initial$iv */
            //   143: aload_2         /* initial$iv */
            //   144: astore_3        /* accumulator$iv */
            //   145: aload_1         /* $receiver$iv */
            //   146: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   151: astore          4
            //   153: aload           4
            //   155: invokeinterface java/util/Iterator.hasNext:()Z
            //   160: ifeq            219
            //   163: aload           4
            //   165: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   170: astore          element$iv
            //   172: aload_3         /* accumulator$iv */
            //   173: aload           element$iv
            //   175: checkcast       Lkotlin/Pair;
            //   178: astore          6
            //   180: astore          nbt
            //   182: aload           nbt
            //   184: aload           pair
            //   186: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   189: checkcast       Ljava/lang/String;
            //   192: aload           pair
            //   194: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   197: dup            
            //   198: ldc             "pair.second"
            //   200: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //   203: checkcast       Lnet/minecraft/nbt/NBTTagCompound;
            //   206: invokestatic    net/modcrafters/mclib/_magic_nbtKt.checkEmpty:(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;
            //   209: checkcast       Lnet/minecraft/nbt/NBTBase;
            //   212: invokestatic    net/modcrafters/mclib/_magic_nbtKt.setNonNullTag:(Lnet/minecraft/nbt/NBTTagCompound;Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)Lnet/minecraft/nbt/NBTTagCompound;
            //   215: astore_3        /* accumulator$iv */
            //   216: goto            153
            //   219: aload_3         /* accumulator$iv */
            //   220: invokestatic    net/modcrafters/mclib/_magic_nbtKt.checkEmpty:(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;
            //   223: areturn        
            //    StackMapTable: 00 08 FF 00 23 00 06 07 00 10 07 00 1A 07 00 1A 07 00 53 07 00 1A 07 00 20 00 00 FF 00 32 00 0A 07 00 10 07 00 1A 07 00 1A 07 00 53 07 00 1A 07 00 20 07 00 04 07 00 04 07 00 2A 07 00 36 00 00 4B 07 00 5F 56 07 00 5F 00 FF 00 03 00 06 07 00 10 07 00 1A 07 00 1A 07 00 53 07 00 1A 07 00 20 00 00 FF 00 1A 00 06 07 00 10 07 00 1A 07 00 36 07 00 36 07 00 20 07 00 04 00 00 FB 00 41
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
    }
}
