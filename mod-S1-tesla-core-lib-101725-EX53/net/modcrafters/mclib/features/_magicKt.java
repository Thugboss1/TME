// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.features;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.features.implementations.FeatureWrapper;
import net.modcrafters.mclib.machines.IFeaturesMachine;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0086\b¢\u0006\u0002\u0010\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0086\b\u001a\u0012\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b" }, d2 = { "findFeature", "T", "Lnet/modcrafters/mclib/features/IFeature;", "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "(Lnet/modcrafters/mclib/features/IFeaturesHolder;)Lnet/modcrafters/mclib/features/IFeature;", "findFeatures", "", "wrap", "Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;", "machine", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "tesla-core-lib" })
public final class _magicKt
{
    private static final <T extends IFeature> T findFeature(@NotNull final IFeaturesHolder $receiver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface net/modcrafters/mclib/features/IFeaturesHolder.getFeatures:()Ljava/util/List;
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_2        /* $receiver$iv */
        //    10: aload_2         /* $receiver$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/Collection;
        //    22: astore          destination$iv$iv
        //    24: aload_3         /* $receiver$iv$iv */
        //    25: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    30: astore          5
        //    32: aload           5
        //    34: invokeinterface java/util/Iterator.hasNext:()Z
        //    39: ifeq            78
        //    42: aload           5
        //    44: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    49: astore          element$iv$iv
        //    51: aload           element$iv$iv
        //    53: iconst_3       
        //    54: ldc             "T"
        //    56: invokestatic    kotlin/jvm/internal/Intrinsics.reifiedOperationMarker:(ILjava/lang/String;)V
        //    59: instanceof      Ljava/lang/Object;
        //    62: ifeq            32
        //    65: aload           destination$iv$iv
        //    67: aload           element$iv$iv
        //    69: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    74: pop            
        //    75: goto            32
        //    78: aload           destination$iv$iv
        //    80: checkcast       Ljava/util/List;
        //    83: invokestatic    kotlin/collections/CollectionsKt.firstOrNull:(Ljava/util/List;)Ljava/lang/Object;
        //    86: checkcast       Lnet/modcrafters/mclib/features/IFeature;
        //    89: areturn        
        //    Signature:
        //  <T::Lnet/modcrafters/mclib/features/IFeature;>(Lnet/modcrafters/mclib/features/IFeaturesHolder;)TT;
        //    StackMapTable: 00 02 FF 00 20 00 06 07 00 1F 00 07 00 25 07 00 25 07 00 2D 07 00 33 00 00 2D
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
    
    private static final <T extends IFeature> List<T> findFeatures(@NotNull final IFeaturesHolder $receiver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface net/modcrafters/mclib/features/IFeaturesHolder.getFeatures:()Ljava/util/List;
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_2        /* $receiver$iv */
        //    10: aload_2         /* $receiver$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/Collection;
        //    22: astore          destination$iv$iv
        //    24: aload_3         /* $receiver$iv$iv */
        //    25: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    30: astore          5
        //    32: aload           5
        //    34: invokeinterface java/util/Iterator.hasNext:()Z
        //    39: ifeq            78
        //    42: aload           5
        //    44: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    49: astore          element$iv$iv
        //    51: aload           element$iv$iv
        //    53: iconst_3       
        //    54: ldc             "T"
        //    56: invokestatic    kotlin/jvm/internal/Intrinsics.reifiedOperationMarker:(ILjava/lang/String;)V
        //    59: instanceof      Ljava/lang/Object;
        //    62: ifeq            32
        //    65: aload           destination$iv$iv
        //    67: aload           element$iv$iv
        //    69: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    74: pop            
        //    75: goto            32
        //    78: aload           destination$iv$iv
        //    80: checkcast       Ljava/util/List;
        //    83: areturn        
        //    Signature:
        //  <T::Lnet/modcrafters/mclib/features/IFeature;>(Lnet/modcrafters/mclib/features/IFeaturesHolder;)Ljava/util/List<TT;>;
        //    StackMapTable: 00 02 FF 00 20 00 06 07 00 1F 00 07 00 25 07 00 25 07 00 2D 07 00 33 00 00 2D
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
    
    @NotNull
    public static final FeatureWrapper wrap(@NotNull final IFeature $receiver, @NotNull final IFeaturesMachine machine) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)machine, "machine");
        return new FeatureWrapper(machine, $receiver);
    }
}
