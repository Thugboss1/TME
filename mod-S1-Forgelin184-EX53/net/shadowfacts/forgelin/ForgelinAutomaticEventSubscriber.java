// 
// Decompiled by Procyon v0.6.0
// 

package net.shadowfacts.forgelin;

import java.util.LinkedHashSet;
import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import net.minecraftforge.fml.common.discovery.asm.ModAnnotation$EnumHolder;
import java.util.List;
import net.minecraftforge.fml.common.discovery.ASMDataTable$ASMData;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.ModContainer;
import java.util.Set;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumSet;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002J\u0014\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\fH\u0002J \u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f" }, d2 = { "Lnet/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber;", "", "()V", "DEFAULT_SUBSCRIPTION_SIDES", "Ljava/util/EnumSet;", "Lnet/minecraftforge/fml/relauncher/Side;", "kotlin.jvm.PlatformType", "LOGGER", "Lorg/apache/logging/log4j/Logger;", "registered", "", "unregistered", "Ljava/lang/Class;", "hasObjectEventHandlers", "", "objectInstance", "hasStaticEventHandlers", "clazz", "parseModId", "", "containedMods", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;", "subscriber", "parseTargetSides", "subscribeAutomatic", "", "mod", "Lnet/minecraftforge/fml/common/ModContainer;", "asm", "Lnet/minecraftforge/fml/common/discovery/ASMDataTable;", "currentSide", "Forgelin" })
public final class ForgelinAutomaticEventSubscriber
{
    private static final EnumSet<Side> DEFAULT_SUBSCRIPTION_SIDES;
    private static final Logger LOGGER;
    private static final Set<Class<?>> unregistered;
    private static final Set<Object> registered;
    public static final ForgelinAutomaticEventSubscriber INSTANCE;
    
    public final void subscribeAutomatic(@NotNull final ModContainer mod, @NotNull final ASMDataTable asm, @NotNull final Side currentSide) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "mod"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* asm */
        //     7: ldc             "asm"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* currentSide */
        //    13: ldc             "currentSide"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* asm */
        //    19: aload_1         /* mod */
        //    20: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable.getAnnotationsFor:(Lnet/minecraftforge/fml/common/ModContainer;)Lcom/google/common/collect/SetMultimap;
        //    23: dup            
        //    24: ifnull          30
        //    27: goto            32
        //    30: pop            
        //    31: return         
        //    32: astore          modAnnotations
        //    34: aload           modAnnotations
        //    36: ldc             Lnet/minecraftforge/fml/common/Mod;.class
        //    38: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //    41: invokeinterface com/google/common/collect/SetMultimap.get:(Ljava/lang/Object;)Ljava/util/Set;
        //    46: astore          containedMods
        //    48: aload           modAnnotations
        //    50: ldc             Lnet/minecraftforge/fml/common/Mod$EventBusSubscriber;.class
        //    52: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //    55: invokeinterface com/google/common/collect/SetMultimap.get:(Ljava/lang/Object;)Ljava/util/Set;
        //    60: dup            
        //    61: ldc             "modAnnotations.get(Mod.E\u2026scriber::class.java.name)"
        //    63: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    66: checkcast       Ljava/lang/Iterable;
        //    69: astore          $this$filter$iv
        //    71: iconst_0       
        //    72: istore          $i$f$filter
        //    74: aload           $this$filter$iv
        //    76: astore          9
        //    78: new             Ljava/util/ArrayList;
        //    81: dup            
        //    82: invokespecial   java/util/ArrayList.<init>:()V
        //    85: checkcast       Ljava/util/Collection;
        //    88: astore          destination$iv$iv
        //    90: iconst_0       
        //    91: istore          $i$f$filterTo
        //    93: aload           $this$filterTo$iv$iv
        //    95: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   100: astore          12
        //   102: aload           12
        //   104: invokeinterface java/util/Iterator.hasNext:()Z
        //   109: ifeq            165
        //   112: aload           12
        //   114: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   119: astore          element$iv$iv
        //   121: aload           element$iv$iv
        //   123: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   126: astore          it
        //   128: iconst_0       
        //   129: istore          $i$a$-filter-ForgelinAutomaticEventSubscriber$subscribeAutomatic$subscribers$1
        //   131: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.INSTANCE:Lnet/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber;
        //   134: aload           it
        //   136: dup            
        //   137: ldc             "it"
        //   139: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   142: invokespecial   net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.parseTargetSides:(Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;)Ljava/util/EnumSet;
        //   145: aload_3         /* currentSide */
        //   146: invokevirtual   java/util/EnumSet.contains:(Ljava/lang/Object;)Z
        //   149: ifeq            102
        //   152: aload           destination$iv$iv
        //   154: aload           element$iv$iv
        //   156: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   161: pop            
        //   162: goto            102
        //   165: aload           destination$iv$iv
        //   167: checkcast       Ljava/util/List;
        //   170: astore          subscribers
        //   172: invokestatic    net/minecraftforge/fml/common/Loader.instance:()Lnet/minecraftforge/fml/common/Loader;
        //   175: dup            
        //   176: ldc             "Loader.instance()"
        //   178: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   181: invokevirtual   net/minecraftforge/fml/common/Loader.getModClassLoader:()Lnet/minecraftforge/fml/common/ModClassLoader;
        //   184: astore          loader
        //   186: aload           containedMods
        //   188: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   193: astore          9
        //   195: aload           9
        //   197: invokeinterface java/util/Iterator.hasNext:()Z
        //   202: ifeq            701
        //   205: aload           9
        //   207: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   212: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   215: astore          containedMod
        //   217: aload           containedMod
        //   219: dup            
        //   220: ldc             "containedMod"
        //   222: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   225: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getAnnotationInfo:()Ljava/util/Map;
        //   228: ldc             "modid"
        //   230: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   235: dup            
        //   236: ifnonnull       249
        //   239: new             Lkotlin/TypeCastException;
        //   242: dup            
        //   243: ldc             "null cannot be cast to non-null type kotlin.String"
        //   245: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   248: athrow         
        //   249: checkcast       Ljava/lang/String;
        //   252: astore          containedModId
        //   254: aload           containedMod
        //   256: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getAnnotationInfo:()Ljava/util/Map;
        //   259: ldc             "modLanguageAdapter"
        //   261: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   266: ldc             Lnet/shadowfacts/forgelin/KotlinAdapter;.class
        //   268: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   271: invokeinterface kotlin/reflect/KClass.getQualifiedName:()Ljava/lang/String;
        //   276: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   279: iconst_1       
        //   280: ixor           
        //   281: ifeq            299
        //   284: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   287: ldc             "Skipping @EventBusSubscriber injection for {} since it does not use KotlinAdapter"
        //   289: aload           containedModId
        //   291: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;)V
        //   296: goto            698
        //   299: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   302: ldc             "Attempting to register Kotlin @EventBusSubscriber objects for {}"
        //   304: aload           containedModId
        //   306: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;)V
        //   311: aload           subscribers
        //   313: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   318: astore          12
        //   320: aload           12
        //   322: invokeinterface java/util/Iterator.hasNext:()Z
        //   327: ifeq            698
        //   330: aload           12
        //   332: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   337: checkcast       Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;
        //   340: astore          subscriber
        //   342: nop            
        //   343: aload_0         /* this */
        //   344: aload           containedMods
        //   346: dup            
        //   347: ldc             "containedMods"
        //   349: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   352: aload           subscriber
        //   354: dup            
        //   355: ldc             "subscriber"
        //   357: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   360: invokespecial   net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.parseModId:(Ljava/util/Set;Lnet/minecraftforge/fml/common/discovery/ASMDataTable$ASMData;)Ljava/lang/String;
        //   363: astore          ownerModId
        //   365: aload           ownerModId
        //   367: checkcast       Ljava/lang/CharSequence;
        //   370: astore          14
        //   372: iconst_0       
        //   373: istore          15
        //   375: iconst_0       
        //   376: istore          16
        //   378: aload           14
        //   380: ifnull          393
        //   383: aload           14
        //   385: invokeinterface java/lang/CharSequence.length:()I
        //   390: ifne            397
        //   393: iconst_1       
        //   394: goto            398
        //   397: iconst_0       
        //   398: ifeq            425
        //   401: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   404: ldc             "Could not determine owning mod for @EventBusSubscriber on {} for mod {}"
        //   406: aload           subscriber
        //   408: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   411: aload_1         /* mod */
        //   412: invokeinterface net/minecraftforge/fml/common/ModContainer.getModId:()Ljava/lang/String;
        //   417: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
        //   422: goto            695
        //   425: aload           containedModId
        //   427: aload           ownerModId
        //   429: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   432: iconst_1       
        //   433: ixor           
        //   434: ifeq            457
        //   437: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   440: ldc             "Skipping @EventBusSubscriber injection for {} since it is not for mod {}"
        //   442: aload           subscriber
        //   444: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   447: aload           containedModId
        //   449: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
        //   454: goto            695
        //   457: aload           subscriber
        //   459: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   462: iconst_0       
        //   463: aload           loader
        //   465: checkcast       Ljava/lang/ClassLoader;
        //   468: invokestatic    java/lang/Class.forName:(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
        //   471: dup            
        //   472: ifnull          478
        //   475: goto            482
        //   478: pop            
        //   479: goto            695
        //   482: astore          subscriberClass
        //   484: aload           subscriberClass
        //   486: invokestatic    kotlin/jvm/JvmClassMappingKt.getKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //   489: astore          kotlinClass
        //   491: aload           kotlinClass
        //   493: invokeinterface kotlin/reflect/KClass.getObjectInstance:()Ljava/lang/Object;
        //   498: dup            
        //   499: ifnull          505
        //   502: goto            511
        //   505: pop            
        //   506: aload           kotlinClass
        //   508: invokestatic    kotlin/reflect/full/KClasses.getCompanionObjectInstance:(Lkotlin/reflect/KClass;)Ljava/lang/Object;
        //   511: dup            
        //   512: ifnull          518
        //   515: goto            522
        //   518: pop            
        //   519: goto            695
        //   522: astore          objectInstance
        //   524: aload_0         /* this */
        //   525: aload           subscriberClass
        //   527: invokespecial   net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.hasStaticEventHandlers:(Ljava/lang/Class;)Z
        //   530: ifne            591
        //   533: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.unregistered:Ljava/util/Set;
        //   536: aload           subscriberClass
        //   538: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   543: ifne            591
        //   546: getstatic       net/minecraftforge/common/MinecraftForge.EVENT_BUS:Lnet/minecraftforge/fml/common/eventhandler/EventBus;
        //   549: aload           subscriberClass
        //   551: invokevirtual   net/minecraftforge/fml/common/eventhandler/EventBus.unregister:(Ljava/lang/Object;)V
        //   554: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.unregistered:Ljava/util/Set;
        //   557: checkcast       Ljava/util/Collection;
        //   560: astore          17
        //   562: iconst_0       
        //   563: istore          18
        //   565: aload           17
        //   567: aload           subscriberClass
        //   569: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   574: pop            
        //   575: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   578: ldc_w           "Unregistered static @EventBusSubscriber class {}"
        //   581: aload           subscriber
        //   583: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   586: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;)V
        //   591: aload_0         /* this */
        //   592: aload           objectInstance
        //   594: invokespecial   net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.hasObjectEventHandlers:(Ljava/lang/Object;)Z
        //   597: ifeq            695
        //   600: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.registered:Ljava/util/Set;
        //   603: aload           objectInstance
        //   605: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //   610: ifne            695
        //   613: getstatic       net/minecraftforge/common/MinecraftForge.EVENT_BUS:Lnet/minecraftforge/fml/common/eventhandler/EventBus;
        //   616: aload           objectInstance
        //   618: invokevirtual   net/minecraftforge/fml/common/eventhandler/EventBus.register:(Ljava/lang/Object;)V
        //   621: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.registered:Ljava/util/Set;
        //   624: checkcast       Ljava/util/Collection;
        //   627: astore          17
        //   629: iconst_0       
        //   630: istore          18
        //   632: aload           17
        //   634: aload           objectInstance
        //   636: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   641: pop            
        //   642: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   645: ldc_w           "Registered @EventBusSubscriber object instance {}"
        //   648: aload           subscriber
        //   650: invokevirtual   net/minecraftforge/fml/common/discovery/ASMDataTable$ASMData.getClassName:()Ljava/lang/String;
        //   653: invokeinterface org/apache/logging/log4j/Logger.debug:(Ljava/lang/String;Ljava/lang/Object;)V
        //   658: goto            695
        //   661: astore          e
        //   663: getstatic       net/shadowfacts/forgelin/ForgelinAutomaticEventSubscriber.LOGGER:Lorg/apache/logging/log4j/Logger;
        //   666: ldc_w           "An error occurred trying to load an @EventBusSubscriber object {} for modid {}"
        //   669: aload_1         /* mod */
        //   670: invokeinterface net/minecraftforge/fml/common/ModContainer.getModId:()Ljava/lang/String;
        //   675: aload           e
        //   677: invokeinterface org/apache/logging/log4j/Logger.error:(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
        //   682: new             Lnet/minecraftforge/fml/common/LoaderException;
        //   685: dup            
        //   686: aload           e
        //   688: invokespecial   net/minecraftforge/fml/common/LoaderException.<init>:(Ljava/lang/Throwable;)V
        //   691: checkcast       Ljava/lang/Throwable;
        //   694: athrow         
        //   695: goto            320
        //   698: goto            195
        //   701: return         
        //    StackMapTable: 00 18 5E 07 00 46 41 07 00 46 FF 00 45 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 00 07 00 5B 01 07 00 5B 07 00 62 01 07 00 6E 00 00 3E FF 00 1D 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 00 07 00 6E 07 00 04 00 07 00 6E 00 00 FF 00 35 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 04 00 07 00 6E 00 01 07 00 04 FF 00 31 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 00 07 00 6E 00 00 14 FF 00 48 00 11 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 07 00 78 07 00 6E 07 00 AF 07 00 D6 01 01 00 00 03 40 01 1A 1F 54 07 00 4A 43 07 00 4A FF 00 16 00 11 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 07 00 78 07 00 6E 07 00 AF 07 00 4A 07 00 BB 01 00 01 07 00 04 45 07 00 04 46 07 00 04 43 07 00 04 FF 00 44 00 11 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 07 00 78 07 00 6E 07 00 AF 07 00 4A 07 00 BB 07 00 04 00 00 FF 00 45 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 07 00 78 07 00 6E 00 01 07 00 35 FD 00 21 07 00 AF 07 00 04 FF 00 02 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 07 00 78 07 00 6E 07 00 AF 00 07 00 6E 00 00 FF 00 02 00 0D 07 00 02 07 00 68 07 00 40 07 00 6A 07 00 46 07 00 6C 07 00 8A 07 00 99 00 07 00 6E 07 00 04 00 07 00 6E 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  342    658    661    695    Ljava/lang/Throwable;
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
    
    private final boolean hasObjectEventHandlers(final Object objectInstance) {
        final Method[] methods = objectInstance.getClass().getMethods();
        Intrinsics.checkExpressionValueIsNotNull(methods, "objectInstance.javaClass.methods");
        final Object[] $this$any$iv = methods;
        final int $i$f$any = 0;
        for (final Method it : $this$any$iv) {
            final Object element$iv = it;
            final int n = 0;
            final Method value = it;
            Intrinsics.checkExpressionValueIsNotNull(value, "it");
            if (!Modifier.isStatic(value.getModifiers()) && it.isAnnotationPresent((Class<? extends Annotation>)SubscribeEvent.class)) {
                return true;
            }
        }
        return false;
    }
    
    private final boolean hasStaticEventHandlers(final Class<?> clazz) {
        final Method[] methods = clazz.getMethods();
        Intrinsics.checkExpressionValueIsNotNull(methods, "clazz.methods");
        final Object[] $this$any$iv = methods;
        final int $i$f$any = 0;
        for (final Method it : $this$any$iv) {
            final Object element$iv = it;
            final int n = 0;
            final Method value = it;
            Intrinsics.checkExpressionValueIsNotNull(value, "it");
            if (Modifier.isStatic(value.getModifiers()) && it.isAnnotationPresent((Class<? extends Annotation>)SubscribeEvent.class)) {
                return true;
            }
        }
        return false;
    }
    
    private final String parseModId(final Set<ASMDataTable$ASMData> containedMods, final ASMDataTable$ASMData subscriber) {
        String value;
        if (!((value = subscriber.getAnnotationInfo().get("modid")) instanceof String)) {
            value = null;
        }
        final String parsedModId = value;
        final CharSequence charSequence = parsedModId;
        if (charSequence == null || charSequence.length() == 0) {
            return parsedModId;
        }
        return ASMDataTable.getOwnerModID((Set)containedMods, subscriber);
    }
    
    private final EnumSet<Side> parseTargetSides(final ASMDataTable$ASMData subscriber) {
        List value;
        if (!((value = subscriber.getAnnotationInfo().get("value")) instanceof List)) {
            value = null;
        }
        final List parsedSides = value;
        if (parsedSides != null) {
            final EnumSet targetSides = EnumSet.noneOf(Side.class);
            for (final ModAnnotation$EnumHolder parsed : parsedSides) {
                final EnumSet set = targetSides;
                final String value2 = parsed.getValue();
                Intrinsics.checkExpressionValueIsNotNull(value2, "parsed.value");
                set.add(Side.valueOf(value2));
            }
            final EnumSet value3 = targetSides;
            Intrinsics.checkExpressionValueIsNotNull(value3, "targetSides");
            return value3;
        }
        final EnumSet<Side> default_SUBSCRIPTION_SIDES = ForgelinAutomaticEventSubscriber.DEFAULT_SUBSCRIPTION_SIDES;
        Intrinsics.checkExpressionValueIsNotNull(default_SUBSCRIPTION_SIDES, "DEFAULT_SUBSCRIPTION_SIDES");
        return default_SUBSCRIPTION_SIDES;
    }
    
    private ForgelinAutomaticEventSubscriber() {
    }
    
    static {
        INSTANCE = new ForgelinAutomaticEventSubscriber();
        DEFAULT_SUBSCRIPTION_SIDES = EnumSet.allOf(Side.class);
        LOGGER = LogManager.getLogger((Class)ForgelinAutomaticEventSubscriber.class);
        unregistered = new LinkedHashSet<Class<?>>();
        registered = new LinkedHashSet<Object>();
    }
}
