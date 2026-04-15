// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent$Register;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.ModContainer;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import kotlin.Metadata;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "teslacorelib_registries", version = "1.0.17.25", name = "Tesla Core Lib Registries", acceptedMinecraftVersions = "1.12.2", dependencies = "required-after:forgelin@[1.7,);required-after:forge@[14.23.5.2806,);after:*;", useMetadata = true, modLanguage = "kotlin", modLanguageAdapter = "net.shadowfacts.forgelin.KotlinAdapter")
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0007J\u0016\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0007J\u0016\u0010\u0013\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0007J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/TeslaCoreRegistries;", "", "()V", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "init", "", "event", "Lnet/minecraftforge/fml/common/event/FMLInitializationEvent;", "postInit", "Lnet/minecraftforge/fml/common/event/FMLPostInitializationEvent;", "preInit", "Lnet/minecraftforge/fml/common/event/FMLPreInitializationEvent;", "registerBlocks", "ev", "Lnet/minecraftforge/event/RegistryEvent$Register;", "Lnet/minecraft/block/Block;", "registerItems", "Lnet/minecraft/item/Item;", "registerRecipes", "Lnet/minecraft/item/crafting/IRecipe;", "registerRenderers", "Lnet/minecraftforge/client/event/ModelRegistryEvent;", "tesla-core-lib" })
public final class TeslaCoreRegistries
{
    private static ASMDataTable asm;
    public static final TeslaCoreRegistries INSTANCE;
    
    @Mod.EventHandler
    public final void preInit(@NotNull final FMLPreInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final ASMDataTable asmData = event.getAsmData();
        Intrinsics.checkExpressionValueIsNotNull((Object)asmData, "event.asmData");
        TeslaCoreRegistries.asm = asmData;
        final TeslaCoreRegistries$preInit.TeslaCoreRegistries$preInit$1 teslaCoreRegistries$preInit$1 = new TeslaCoreRegistries$preInit.TeslaCoreRegistries$preInit$1((Function3)TeslaCoreRegistries$preInit.TeslaCoreRegistries$preInit$2.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AfterAllModsRegistry.class) });
        final ASMDataTable asm = TeslaCoreRegistries.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        teslaCoreRegistries$preInit$1.process(asm, (ModContainer)null);
    }
    
    @Mod.EventHandler
    public final void init(@NotNull final FMLInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final TeslaCoreRegistries$init.TeslaCoreRegistries$init$1 teslaCoreRegistries$init$1 = new TeslaCoreRegistries$init.TeslaCoreRegistries$init$1((Function3)TeslaCoreRegistries$init.TeslaCoreRegistries$init$2.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AfterAllModsRegistry.class) });
        final ASMDataTable asm = TeslaCoreRegistries.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        teslaCoreRegistries$init$1.process(asm, (ModContainer)null);
    }
    
    @Mod.EventHandler
    public final void postInit(@NotNull final FMLPostInitializationEvent event) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "event"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: getstatic       net/ndrei/teslacorelib/MaterialRegistries.INSTANCE:Lnet/ndrei/teslacorelib/MaterialRegistries;
        //     9: invokevirtual   net/ndrei/teslacorelib/MaterialRegistries.getRegistries:()Ljava/util/List;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_2       
        //    16: nop            
        //    17: aload_2         /* $receiver$iv */
        //    18: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    23: astore_3       
        //    24: aload_3        
        //    25: invokeinterface java/util/Iterator.hasNext:()Z
        //    30: ifeq            69
        //    33: aload_3        
        //    34: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    39: astore          element$iv
        //    41: aload           element$iv
        //    43: checkcast       Lnet/ndrei/teslacorelib/MaterialRegistry;
        //    46: astore          it
        //    48: aload           it
        //    50: getstatic       net/ndrei/teslacorelib/TeslaCoreRegistries.asm:Lnet/minecraftforge/fml/common/discovery/ASMDataTable;
        //    53: dup            
        //    54: ifnonnull       62
        //    57: ldc             "asm"
        //    59: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    62: invokevirtual   net/ndrei/teslacorelib/MaterialRegistry.postRegister:(Lnet/minecraftforge/fml/common/discovery/ASMDataTable;)V
        //    65: nop            
        //    66: goto            24
        //    69: nop            
        //    70: new             Lnet/ndrei/teslacorelib/TeslaCoreRegistries$postInit$2;
        //    73: dup            
        //    74: getstatic       net/ndrei/teslacorelib/TeslaCoreRegistries$postInit$3.INSTANCE:Lnet/ndrei/teslacorelib/TeslaCoreRegistries$postInit$3;
        //    77: checkcast       Lkotlin/jvm/functions/Function3;
        //    80: iconst_1       
        //    81: anewarray       Lkotlin/reflect/KClass;
        //    84: dup            
        //    85: iconst_0       
        //    86: ldc             Lnet/ndrei/teslacorelib/AfterAllModsRegistry;.class
        //    88: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    91: aastore        
        //    92: invokespecial   net/ndrei/teslacorelib/TeslaCoreRegistries$postInit$2.<init>:(Lkotlin/jvm/functions/Function3;[Lkotlin/reflect/KClass;)V
        //    95: getstatic       net/ndrei/teslacorelib/TeslaCoreRegistries.asm:Lnet/minecraftforge/fml/common/discovery/ASMDataTable;
        //    98: dup            
        //    99: ifnonnull       107
        //   102: ldc             "asm"
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   107: aconst_null    
        //   108: invokevirtual   net/ndrei/teslacorelib/TeslaCoreRegistries$postInit$2.process:(Lnet/minecraftforge/fml/common/discovery/ASMDataTable;Lnet/minecraftforge/fml/common/ModContainer;)V
        //   111: return         
        //    StackMapTable: 00 04 FD 00 18 07 00 A3 07 00 A9 FF 00 25 00 06 07 00 02 07 00 B5 07 00 A3 07 00 A9 07 00 04 07 00 B3 00 02 07 00 B3 07 00 8A F9 00 06 FF 00 25 00 04 07 00 02 07 00 B5 07 00 A3 07 00 A9 00 02 07 00 46 07 00 8A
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
    
    @SubscribeEvent
    public final void registerBlocks(@NotNull final RegistryEvent$Register<Block> ev) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "ev"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Lnet/ndrei/teslacorelib/TeslaCoreRegistries$registerBlocks$1;
        //     9: dup            
        //    10: aload_1         /* ev */
        //    11: new             Lnet/ndrei/teslacorelib/TeslaCoreRegistries$registerBlocks$2;
        //    14: dup            
        //    15: aload_1         /* ev */
        //    16: invokespecial   net/ndrei/teslacorelib/TeslaCoreRegistries$registerBlocks$2.<init>:(Lnet/minecraftforge/event/RegistryEvent$Register;)V
        //    19: checkcast       Lkotlin/jvm/functions/Function3;
        //    22: iconst_1       
        //    23: anewarray       Lkotlin/reflect/KClass;
        //    26: dup            
        //    27: iconst_0       
        //    28: ldc             Lnet/ndrei/teslacorelib/AfterAllModsRegistry;.class
        //    30: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    33: aastore        
        //    34: invokespecial   net/ndrei/teslacorelib/TeslaCoreRegistries$registerBlocks$1.<init>:(Lnet/minecraftforge/event/RegistryEvent$Register;Lkotlin/jvm/functions/Function3;[Lkotlin/reflect/KClass;)V
        //    37: getstatic       net/ndrei/teslacorelib/TeslaCoreRegistries.asm:Lnet/minecraftforge/fml/common/discovery/ASMDataTable;
        //    40: dup            
        //    41: ifnonnull       49
        //    44: ldc             "asm"
        //    46: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    49: aconst_null    
        //    50: invokevirtual   net/ndrei/teslacorelib/TeslaCoreRegistries$registerBlocks$1.process:(Lnet/minecraftforge/fml/common/discovery/ASMDataTable;Lnet/minecraftforge/fml/common/ModContainer;)V
        //    53: getstatic       net/ndrei/teslacorelib/MaterialRegistries.INSTANCE:Lnet/ndrei/teslacorelib/MaterialRegistries;
        //    56: invokevirtual   net/ndrei/teslacorelib/MaterialRegistries.getRegistries:()Ljava/util/List;
        //    59: checkcast       Ljava/lang/Iterable;
        //    62: astore_2       
        //    63: nop            
        //    64: aload_2         /* $receiver$iv */
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore_3       
        //    71: aload_3        
        //    72: invokeinterface java/util/Iterator.hasNext:()Z
        //    77: ifeq            129
        //    80: aload_3        
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv
        //    88: aload           element$iv
        //    90: checkcast       Lnet/ndrei/teslacorelib/MaterialRegistry;
        //    93: astore          it
        //    95: aload           it
        //    97: astore          6
        //    99: aload           6
        //   101: instanceof      Lnet/ndrei/teslacorelib/MaterialBlockRegistry;
        //   104: ifeq            125
        //   107: aload           it
        //   109: checkcast       Lnet/ndrei/teslacorelib/MaterialBlockRegistry;
        //   112: aload_1         /* ev */
        //   113: invokevirtual   net/minecraftforge/event/RegistryEvent$Register.getRegistry:()Lnet/minecraftforge/registries/IForgeRegistry;
        //   116: dup            
        //   117: ldc             "ev.registry"
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   122: invokevirtual   net/ndrei/teslacorelib/MaterialBlockRegistry.registerMissing:(Lnet/minecraftforge/registries/IForgeRegistry;)V
        //   125: nop            
        //   126: goto            71
        //   129: nop            
        //   130: return         
        //    Signature:
        //  (Lnet/minecraftforge/event/RegistryEvent$Register<Lnet/minecraft/block/Block;>;)V
        //    StackMapTable: 00 04 FF 00 31 00 02 07 00 02 07 00 D1 00 02 07 00 4A 07 00 8A FD 00 15 07 00 A3 07 00 A9 FE 00 35 07 00 04 07 00 B3 07 00 B3 F8 00 03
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
    
    @SubscribeEvent
    public final void registerItems(@NotNull final RegistryEvent$Register<Item> ev) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "ev"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Lnet/ndrei/teslacorelib/TeslaCoreRegistries$registerItems$1;
        //     9: dup            
        //    10: aload_1         /* ev */
        //    11: new             Lnet/ndrei/teslacorelib/TeslaCoreRegistries$registerItems$2;
        //    14: dup            
        //    15: aload_1         /* ev */
        //    16: invokespecial   net/ndrei/teslacorelib/TeslaCoreRegistries$registerItems$2.<init>:(Lnet/minecraftforge/event/RegistryEvent$Register;)V
        //    19: checkcast       Lkotlin/jvm/functions/Function3;
        //    22: iconst_1       
        //    23: anewarray       Lkotlin/reflect/KClass;
        //    26: dup            
        //    27: iconst_0       
        //    28: ldc             Lnet/ndrei/teslacorelib/AfterAllModsRegistry;.class
        //    30: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    33: aastore        
        //    34: invokespecial   net/ndrei/teslacorelib/TeslaCoreRegistries$registerItems$1.<init>:(Lnet/minecraftforge/event/RegistryEvent$Register;Lkotlin/jvm/functions/Function3;[Lkotlin/reflect/KClass;)V
        //    37: getstatic       net/ndrei/teslacorelib/TeslaCoreRegistries.asm:Lnet/minecraftforge/fml/common/discovery/ASMDataTable;
        //    40: dup            
        //    41: ifnonnull       49
        //    44: ldc             "asm"
        //    46: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    49: aconst_null    
        //    50: invokevirtual   net/ndrei/teslacorelib/TeslaCoreRegistries$registerItems$1.process:(Lnet/minecraftforge/fml/common/discovery/ASMDataTable;Lnet/minecraftforge/fml/common/ModContainer;)V
        //    53: getstatic       net/ndrei/teslacorelib/MaterialRegistries.INSTANCE:Lnet/ndrei/teslacorelib/MaterialRegistries;
        //    56: invokevirtual   net/ndrei/teslacorelib/MaterialRegistries.getRegistries:()Ljava/util/List;
        //    59: checkcast       Ljava/lang/Iterable;
        //    62: astore_2       
        //    63: nop            
        //    64: aload_2         /* $receiver$iv */
        //    65: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    70: astore_3       
        //    71: aload_3        
        //    72: invokeinterface java/util/Iterator.hasNext:()Z
        //    77: ifeq            129
        //    80: aload_3        
        //    81: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    86: astore          element$iv
        //    88: aload           element$iv
        //    90: checkcast       Lnet/ndrei/teslacorelib/MaterialRegistry;
        //    93: astore          it
        //    95: aload           it
        //    97: astore          6
        //    99: aload           6
        //   101: instanceof      Lnet/ndrei/teslacorelib/MaterialItemRegistry;
        //   104: ifeq            125
        //   107: aload           it
        //   109: checkcast       Lnet/ndrei/teslacorelib/MaterialItemRegistry;
        //   112: aload_1         /* ev */
        //   113: invokevirtual   net/minecraftforge/event/RegistryEvent$Register.getRegistry:()Lnet/minecraftforge/registries/IForgeRegistry;
        //   116: dup            
        //   117: ldc             "ev.registry"
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   122: invokevirtual   net/ndrei/teslacorelib/MaterialItemRegistry.registerMissing:(Lnet/minecraftforge/registries/IForgeRegistry;)V
        //   125: nop            
        //   126: goto            71
        //   129: nop            
        //   130: return         
        //    Signature:
        //  (Lnet/minecraftforge/event/RegistryEvent$Register<Lnet/minecraft/item/Item;>;)V
        //    StackMapTable: 00 04 FF 00 31 00 02 07 00 02 07 00 D1 00 02 07 00 4E 07 00 8A FD 00 15 07 00 A3 07 00 A9 FE 00 35 07 00 04 07 00 B3 07 00 B3 F8 00 03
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
    
    @SubscribeEvent
    public final void registerRecipes(@NotNull final RegistryEvent$Register<IRecipe> ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        final TeslaCoreRegistries$registerRecipes.TeslaCoreRegistries$registerRecipes$1 teslaCoreRegistries$registerRecipes$1 = new TeslaCoreRegistries$registerRecipes.TeslaCoreRegistries$registerRecipes$1((RegistryEvent$Register)ev, (Function3)new TeslaCoreRegistries$registerRecipes.TeslaCoreRegistries$registerRecipes$2((RegistryEvent$Register)ev), new KClass[] { Reflection.getOrCreateKotlinClass((Class)AfterAllModsRegistry.class) });
        final ASMDataTable asm = TeslaCoreRegistries.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        teslaCoreRegistries$registerRecipes$1.process(asm, (ModContainer)null);
    }
    
    @SubscribeEvent
    public final void registerRenderers(@NotNull final ModelRegistryEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        final TeslaCoreRegistries$registerRenderers.TeslaCoreRegistries$registerRenderers$1 teslaCoreRegistries$registerRenderers$1 = new TeslaCoreRegistries$registerRenderers.TeslaCoreRegistries$registerRenderers$1((Function3)TeslaCoreRegistries$registerRenderers.TeslaCoreRegistries$registerRenderers$2.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AfterAllModsRegistry.class) });
        final ASMDataTable asm = TeslaCoreRegistries.asm;
        if (asm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("asm");
        }
        teslaCoreRegistries$registerRenderers$1.process(asm, (ModContainer)null);
    }
    
    private TeslaCoreRegistries() {
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)(INSTANCE = new TeslaCoreRegistries()));
    }
}
