// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.collections.CollectionsKt;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.registries.IForgeRegistry;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B0\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\u000bJ7\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00052'\u0010\u0013\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00028\u00000\u0007J\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0005J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018J\u0015\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 " }, d2 = { "Lnet/ndrei/teslacorelib/MaterialRegistry;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "", "configFlag", "", "oreDictify", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "material", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "materials", "", "Lnet/ndrei/teslacorelib/MaterialInfo;", "registeredMaterials", "", "addMaterial", "", "registerCallback", "Lnet/minecraftforge/registries/IForgeRegistry;", "registry", "getMaterial", "getMaterials", "", "postProcessThing", "item", "(Lnet/minecraftforge/registries/IForgeRegistryEntry;)V", "postRegister", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "registerMissing", "tesla-core-lib" })
public abstract class MaterialRegistry<T extends IForgeRegistryEntry<T>>
{
    private final Map<String, MaterialInfo<T>> materials;
    private final List<T> registeredMaterials;
    private final String configFlag;
    private final Function1<String, String> oreDictify;
    
    public final void addMaterial(@NotNull final String material, @NotNull final Function1<? super IForgeRegistry<T>, ? extends T> registerCallback) {
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        Intrinsics.checkParameterIsNotNull((Object)registerCallback, "registerCallback");
        if (!this.materials.containsKey(material)) {
            final String oreDictName = (String)this.oreDictify.invoke((Object)material);
            this.materials.put(oreDictName, new MaterialInfo<T>(oreDictName, registerCallback));
        }
    }
    
    @Nullable
    public final MaterialInfo<T> getMaterial(@NotNull final String material) {
        Intrinsics.checkParameterIsNotNull((Object)material, "material");
        return this.materials.get(material);
    }
    
    @NotNull
    public final Set<String> getMaterials() {
        return CollectionsKt.toSet((Iterable)this.materials.keySet());
    }
    
    public final void registerMissing(@NotNull final IForgeRegistry<T> registry) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "registry"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        net/ndrei/teslacorelib/MaterialRegistry.configFlag:Ljava/lang/String;
        //    10: checkcast       Ljava/lang/CharSequence;
        //    13: astore_2       
        //    14: aload_2        
        //    15: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //    18: ifne            25
        //    21: iconst_1       
        //    22: goto            26
        //    25: iconst_0       
        //    26: ifeq            46
        //    29: getstatic       net/ndrei/teslacorelib/TeslaCoreLib.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreLib;
        //    32: invokevirtual   net/ndrei/teslacorelib/TeslaCoreLib.getModConfigFlags:()Lnet/ndrei/teslacorelib/config/TeslaCoreLibConfig;
        //    35: aload_0         /* this */
        //    36: getfield        net/ndrei/teslacorelib/MaterialRegistry.configFlag:Ljava/lang/String;
        //    39: invokevirtual   net/ndrei/teslacorelib/config/TeslaCoreLibConfig.getFlag:(Ljava/lang/String;)Z
        //    42: ifne            46
        //    45: return         
        //    46: aload_0         /* this */
        //    47: getfield        net/ndrei/teslacorelib/MaterialRegistry.materials:Ljava/util/Map;
        //    50: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //    55: checkcast       Ljava/lang/Iterable;
        //    58: astore_2       
        //    59: nop            
        //    60: aload_2         /* $receiver$iv */
        //    61: astore_3       
        //    62: new             Ljava/util/ArrayList;
        //    65: dup            
        //    66: invokespecial   java/util/ArrayList.<init>:()V
        //    69: checkcast       Ljava/util/Collection;
        //    72: astore          destination$iv$iv
        //    74: aload_3         /* $receiver$iv$iv */
        //    75: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    80: astore          5
        //    82: aload           5
        //    84: invokeinterface java/util/Iterator.hasNext:()Z
        //    89: ifeq            134
        //    92: aload           5
        //    94: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    99: astore          element$iv$iv
        //   101: aload           element$iv$iv
        //   103: checkcast       Lnet/ndrei/teslacorelib/MaterialInfo;
        //   106: astore          it
        //   108: aload           it
        //   110: invokevirtual   net/ndrei/teslacorelib/MaterialInfo.getItems:()Ljava/util/List;
        //   113: invokeinterface java/util/List.isEmpty:()Z
        //   118: ifeq            82
        //   121: aload           destination$iv$iv
        //   123: aload           element$iv$iv
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            82
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: astore_2       
        //   143: nop            
        //   144: aload_2         /* $receiver$iv */
        //   145: astore_3       
        //   146: new             Ljava/util/ArrayList;
        //   149: dup            
        //   150: aload_2         /* $receiver$iv */
        //   151: bipush          10
        //   153: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   156: invokespecial   java/util/ArrayList.<init>:(I)V
        //   159: checkcast       Ljava/util/Collection;
        //   162: astore          destination$iv$iv
        //   164: aload_3         /* $receiver$iv$iv */
        //   165: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   170: astore          5
        //   172: aload           5
        //   174: invokeinterface java/util/Iterator.hasNext:()Z
        //   179: ifeq            240
        //   182: aload           5
        //   184: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   189: astore          item$iv$iv
        //   191: aload           destination$iv$iv
        //   193: aload           item$iv$iv
        //   195: checkcast       Lnet/ndrei/teslacorelib/MaterialInfo;
        //   198: astore          7
        //   200: astore          12
        //   202: aload           it
        //   204: aload_1         /* registry */
        //   205: invokevirtual   net/ndrei/teslacorelib/MaterialInfo.registerItem:(Lnet/minecraftforge/registries/IForgeRegistry;)Lnet/minecraftforge/registries/IForgeRegistryEntry;
        //   208: astore          item
        //   210: aload_0         /* this */
        //   211: getfield        net/ndrei/teslacorelib/MaterialRegistry.registeredMaterials:Ljava/util/List;
        //   214: aload           item
        //   216: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   221: pop            
        //   222: aload           item
        //   224: nop            
        //   225: astore          13
        //   227: aload           12
        //   229: aload           13
        //   231: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   236: pop            
        //   237: goto            172
        //   240: aload           destination$iv$iv
        //   242: checkcast       Ljava/util/List;
        //   245: pop            
        //   246: return         
        //    Signature:
        //  (Lnet/minecraftforge/registries/IForgeRegistry<TT;>;)V
        //    StackMapTable: 00 07 FC 00 19 07 00 71 40 01 13 FF 00 23 00 06 07 00 02 07 00 98 07 00 65 07 00 65 07 00 92 07 00 9A 00 00 33 25 FB 00 43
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
    
    public final void postRegister(@NotNull final ASMDataTable asm) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "asm"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        net/ndrei/teslacorelib/MaterialRegistry.registeredMaterials:Ljava/util/List;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_2       
        //    14: nop            
        //    15: aload_2         /* $receiver$iv */
        //    16: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    21: astore_3       
        //    22: aload_3        
        //    23: invokeinterface java/util/Iterator.hasNext:()Z
        //    28: ifeq            88
        //    31: aload_3        
        //    32: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    37: astore          element$iv
        //    39: aload           element$iv
        //    41: checkcast       Lnet/minecraftforge/registries/IForgeRegistryEntry;
        //    44: astore          it
        //    46: aload           it
        //    48: instanceof      Lnet/ndrei/teslacorelib/compatibility/IItemColorDelegate;
        //    51: ifne            62
        //    54: aload           it
        //    56: instanceof      Lnet/ndrei/teslacorelib/compatibility/IBlockColorDelegate;
        //    59: ifeq            78
        //    62: getstatic       net/ndrei/teslacorelib/annotations/AutoRegisterColoredThingyHandler.INSTANCE:Lnet/ndrei/teslacorelib/annotations/AutoRegisterColoredThingyHandler;
        //    65: invokevirtual   net/ndrei/teslacorelib/annotations/AutoRegisterColoredThingyHandler.getHandler:()Lkotlin/jvm/functions/Function3;
        //    68: aload           it
        //    70: aload_1         /* asm */
        //    71: aconst_null    
        //    72: invokeinterface kotlin/jvm/functions/Function3.invoke:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    77: pop            
        //    78: aload_0         /* this */
        //    79: aload           it
        //    81: invokevirtual   net/ndrei/teslacorelib/MaterialRegistry.postProcessThing:(Lnet/minecraftforge/registries/IForgeRegistryEntry;)V
        //    84: nop            
        //    85: goto            22
        //    88: nop            
        //    89: return         
        //    StackMapTable: 00 04 FD 00 16 07 00 65 07 00 9A FD 00 27 07 00 05 07 00 D0 0F F9 00 09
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
    
    public void postProcessThing(@NotNull final T item) {
        Intrinsics.checkParameterIsNotNull((Object)item, "item");
    }
    
    public MaterialRegistry(@NotNull final String configFlag, @NotNull final Function1<? super String, String> oreDictify) {
        Intrinsics.checkParameterIsNotNull((Object)configFlag, "configFlag");
        Intrinsics.checkParameterIsNotNull((Object)oreDictify, "oreDictify");
        this.configFlag = configFlag;
        this.oreDictify = (Function1<String, String>)oreDictify;
        this.materials = new LinkedHashMap<String, MaterialInfo<T>>();
        this.registeredMaterials = new ArrayList<T>();
        MaterialRegistries.INSTANCE.registerRegistry(this);
    }
}
