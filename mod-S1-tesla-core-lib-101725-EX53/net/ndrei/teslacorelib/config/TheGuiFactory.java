// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.client.Minecraft;
import java.util.LinkedHashSet;
import net.minecraftforge.fml.client.IModGuiFactory$RuntimeOptionCategoryElement;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.gui.GuiScreen;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.fml.client.IModGuiFactory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u001a" }, d2 = { "Lnet/ndrei/teslacorelib/config/TheGuiFactory;", "Lnet/minecraftforge/fml/client/IModGuiFactory;", "()V", "modId", "", "getModId", "()Ljava/lang/String;", "setModId", "(Ljava/lang/String;)V", "modName", "getModName", "setModName", "createConfigGui", "Lnet/minecraft/client/gui/GuiScreen;", "parentScreen", "hasConfigGui", "", "initialize", "", "minecraftInstance", "Lnet/minecraft/client/Minecraft;", "runtimeGuiCategories", "", "Lnet/minecraftforge/fml/client/IModGuiFactory$RuntimeOptionCategoryElement;", "Companion", "GuiConfigScreen", "tesla-core-lib" })
public final class TheGuiFactory implements IModGuiFactory
{
    @NotNull
    public String modId;
    @NotNull
    public String modName;
    @NotNull
    public static final String CLASS_NAME = "net.ndrei.teslacorelib.config.TheGuiFactory";
    public static final Companion Companion;
    
    @NotNull
    public final String getModId() {
        final String modId = this.modId;
        if (modId == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modId");
        }
        return modId;
    }
    
    public final void setModId(@NotNull final String <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.modId = <set-?>;
    }
    
    @NotNull
    public final String getModName() {
        final String modName = this.modName;
        if (modName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modName");
        }
        return modName;
    }
    
    public final void setModName(@NotNull final String <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.modName = <set-?>;
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    @NotNull
    public GuiScreen createConfigGui(@Nullable final GuiScreen parentScreen) {
        final String modId = this.modId;
        if (modId == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modId");
        }
        final String modName = this.modName;
        if (modName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modName");
        }
        return (GuiScreen)new GuiConfigScreen(parentScreen, modId, modName);
    }
    
    @NotNull
    public Set<IModGuiFactory$RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return new LinkedHashSet<IModGuiFactory$RuntimeOptionCategoryElement>();
    }
    
    public void initialize(@Nullable final Minecraft minecraftInstance) {
        final ModContainer activeModContainer = Loader.instance().activeModContainer();
        if (activeModContainer == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull((Object)activeModContainer, "Loader.instance().activeModContainer()!!");
        final String modId = activeModContainer.getModId();
        Intrinsics.checkExpressionValueIsNotNull((Object)modId, "Loader.instance().activeModContainer()!!.modId");
        this.modId = modId;
        final ModContainer activeModContainer2 = Loader.instance().activeModContainer();
        if (activeModContainer2 == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull((Object)activeModContainer2, "Loader.instance().activeModContainer()!!");
        final String name = activeModContainer2.getName();
        Intrinsics.checkExpressionValueIsNotNull((Object)name, "Loader.instance().activeModContainer()!!.name");
        this.modName = name;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/config/TheGuiFactory$GuiConfigScreen;", "Lnet/minecraftforge/fml/client/config/GuiConfig;", "parent", "Lnet/minecraft/client/gui/GuiScreen;", "modId", "", "modName", "(Lnet/minecraft/client/gui/GuiScreen;Ljava/lang/String;Ljava/lang/String;)V", "getModId", "()Ljava/lang/String;", "onGuiClosed", "", "Companion", "tesla-core-lib" })
    public static final class GuiConfigScreen extends GuiConfig
    {
        @NotNull
        private final String modId;
        public static final Companion Companion;
        
        public void func_146281_b() {
            super.func_146281_b();
            final Loader instance = Loader.instance();
            Intrinsics.checkExpressionValueIsNotNull((Object)instance, "Loader.instance()");
            final List modList = instance.getModList();
            Intrinsics.checkExpressionValueIsNotNull((Object)modList, "Loader.instance().modList");
            final Iterable $receiver$iv = modList;
            while (true) {
                for (final Object element$iv : $receiver$iv) {
                    final ModContainer modContainer;
                    final ModContainer it = modContainer = (ModContainer)element$iv;
                    Intrinsics.checkExpressionValueIsNotNull((Object)modContainer, "it");
                    if (Intrinsics.areEqual((Object)modContainer.getModId(), (Object)this.modId)) {
                        final Object o = element$iv;
                        final ModContainer modContainer2 = (ModContainer)o;
                        if (modContainer2 != null) {
                            final ModContainer mod = modContainer2;
                            Object mod2;
                            if (!((mod2 = mod.getMod()) instanceof IModConfigFlagsProvider)) {
                                mod2 = null;
                            }
                            final IModConfigFlagsProvider modConfigFlagsProvider = (IModConfigFlagsProvider)mod2;
                            if (modConfigFlagsProvider != null) {
                                final IModConfigFlags modConfigFlags = modConfigFlagsProvider.getModConfigFlags();
                                if (modConfigFlags != null) {
                                    final IModConfigFlags config = modConfigFlags;
                                    config.checkIfConfigChanged();
                                }
                            }
                        }
                        return;
                    }
                }
                final Object o = null;
                continue;
            }
        }
        
        @NotNull
        public final String getModId() {
            return this.modId;
        }
        
        public GuiConfigScreen(@Nullable final GuiScreen parent, @NotNull final String modId, @NotNull final String modName) {
            Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
            Intrinsics.checkParameterIsNotNull((Object)modName, "modName");
            super(parent, GuiConfigScreen.Companion.getConfigElements(modId), modId, true, true, modName + " Config");
            this.modId = modId;
        }
        
        static {
            Companion = new Companion(null);
        }
        
        @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/config/TheGuiFactory$GuiConfigScreen$Companion;", "", "()V", "getConfigElements", "", "Lnet/minecraftforge/fml/client/config/IConfigElement;", "modId", "", "tesla-core-lib" })
        public static final class Companion
        {
            private final List<IConfigElement> getConfigElements(final String modId) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     3: dup            
                //     4: invokespecial   java/util/ArrayList.<init>:()V
                //     7: checkcast       Ljava/util/List;
                //    10: astore_2       
                //    11: aload_2        
                //    12: astore_3        /* it */
                //    13: invokestatic    net/minecraftforge/fml/common/Loader.instance:()Lnet/minecraftforge/fml/common/Loader;
                //    16: dup            
                //    17: ldc             "Loader.instance()"
                //    19: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    22: invokevirtual   net/minecraftforge/fml/common/Loader.getModList:()Ljava/util/List;
                //    25: dup            
                //    26: ldc             "Loader.instance().modList"
                //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    31: checkcast       Ljava/lang/Iterable;
                //    34: astore          $receiver$iv
                //    36: aload           $receiver$iv
                //    38: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //    43: astore          5
                //    45: aload           5
                //    47: invokeinterface java/util/Iterator.hasNext:()Z
                //    52: ifeq            96
                //    55: aload           5
                //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //    62: astore          element$iv
                //    64: aload           element$iv
                //    66: checkcast       Lnet/minecraftforge/fml/common/ModContainer;
                //    69: astore          it
                //    71: aload           it
                //    73: dup            
                //    74: ldc             "it"
                //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //    79: invokeinterface net/minecraftforge/fml/common/ModContainer.getModId:()Ljava/lang/String;
                //    84: aload_1         /* modId */
                //    85: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
                //    88: ifeq            45
                //    91: aload           element$iv
                //    93: goto            97
                //    96: aconst_null    
                //    97: checkcast       Lnet/minecraftforge/fml/common/ModContainer;
                //   100: dup            
                //   101: ifnull          107
                //   104: goto            111
                //   107: pop            
                //   108: goto            423
                //   111: astore          mod
                //   113: aload           mod
                //   115: invokeinterface net/minecraftforge/fml/common/ModContainer.getMod:()Ljava/lang/Object;
                //   120: dup            
                //   121: instanceof      Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;
                //   124: ifne            129
                //   127: pop            
                //   128: aconst_null    
                //   129: checkcast       Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;
                //   132: dup            
                //   133: ifnull          157
                //   136: invokeinterface net/ndrei/teslacorelib/config/IModConfigFlagsProvider.getModConfigFlags:()Lnet/ndrei/teslacorelib/config/IModConfigFlags;
                //   141: dup            
                //   142: ifnull          157
                //   145: invokeinterface net/ndrei/teslacorelib/config/IModConfigFlags.getConfiguration:()Lnet/minecraftforge/common/config/Configuration;
                //   150: dup            
                //   151: ifnull          157
                //   154: goto            161
                //   157: pop            
                //   158: goto            423
                //   161: astore          config
                //   163: aload           config
                //   165: invokevirtual   net/minecraftforge/common/config/Configuration.getCategoryNames:()Ljava/util/Set;
                //   168: dup            
                //   169: ldc             "config.categoryNames"
                //   171: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
                //   174: checkcast       Ljava/lang/Iterable;
                //   177: astore          5
                //   179: nop            
                //   180: aload           $receiver$iv
                //   182: astore          6
                //   184: new             Ljava/util/ArrayList;
                //   187: dup            
                //   188: aload           $receiver$iv
                //   190: bipush          10
                //   192: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
                //   195: invokespecial   java/util/ArrayList.<init>:(I)V
                //   198: checkcast       Ljava/util/Collection;
                //   201: astore          destination$iv$iv
                //   203: aload           $receiver$iv$iv
                //   205: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   210: astore          9
                //   212: aload           9
                //   214: invokeinterface java/util/Iterator.hasNext:()Z
                //   219: ifeq            264
                //   222: aload           9
                //   224: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   229: astore          item$iv$iv
                //   231: aload           destination$iv$iv
                //   233: aload           item$iv$iv
                //   235: checkcast       Ljava/lang/String;
                //   238: astore          11
                //   240: astore          12
                //   242: aload           config
                //   244: aload           it
                //   246: invokevirtual   net/minecraftforge/common/config/Configuration.getCategory:(Ljava/lang/String;)Lnet/minecraftforge/common/config/ConfigCategory;
                //   249: astore          13
                //   251: aload           12
                //   253: aload           13
                //   255: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   260: pop            
                //   261: goto            212
                //   264: aload           destination$iv$iv
                //   266: checkcast       Ljava/util/List;
                //   269: checkcast       Ljava/lang/Iterable;
                //   272: astore          5
                //   274: nop            
                //   275: aload           $receiver$iv
                //   277: astore          6
                //   279: new             Ljava/util/ArrayList;
                //   282: dup            
                //   283: invokespecial   java/util/ArrayList.<init>:()V
                //   286: checkcast       Ljava/util/Collection;
                //   289: astore          destination$iv$iv
                //   291: aload           $receiver$iv$iv
                //   293: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   298: astore          9
                //   300: aload           9
                //   302: invokeinterface java/util/Iterator.hasNext:()Z
                //   307: ifeq            355
                //   310: aload           9
                //   312: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   317: astore          element$iv$iv
                //   319: aload           element$iv$iv
                //   321: checkcast       Lnet/minecraftforge/common/config/ConfigCategory;
                //   324: astore          it
                //   326: aload           it
                //   328: getfield        net/minecraftforge/common/config/ConfigCategory.parent:Lnet/minecraftforge/common/config/ConfigCategory;
                //   331: ifnonnull       338
                //   334: iconst_1       
                //   335: goto            339
                //   338: iconst_0       
                //   339: ifeq            300
                //   342: aload           destination$iv$iv
                //   344: aload           element$iv$iv
                //   346: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
                //   351: pop            
                //   352: goto            300
                //   355: aload           destination$iv$iv
                //   357: checkcast       Ljava/util/List;
                //   360: checkcast       Ljava/lang/Iterable;
                //   363: astore          5
                //   365: nop            
                //   366: aload           $receiver$iv
                //   368: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
                //   373: astore          6
                //   375: aload           6
                //   377: invokeinterface java/util/Iterator.hasNext:()Z
                //   382: ifeq            421
                //   385: aload           6
                //   387: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
                //   392: astore          element$iv
                //   394: aload           element$iv
                //   396: checkcast       Lnet/minecraftforge/common/config/ConfigCategory;
                //   399: astore          category
                //   401: aload_3         /* it */
                //   402: new             Lnet/minecraftforge/common/config/ConfigElement;
                //   405: dup            
                //   406: aload           category
                //   408: invokespecial   net/minecraftforge/common/config/ConfigElement.<init>:(Lnet/minecraftforge/common/config/ConfigCategory;)V
                //   411: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
                //   416: pop            
                //   417: nop            
                //   418: goto            375
                //   421: nop            
                //   422: nop            
                //   423: nop            
                //   424: aload_2        
                //   425: areturn        
                //    Signature:
                //  (Ljava/lang/String;)Ljava/util/List<Lnet/minecraftforge/fml/client/config/IConfigElement;>;
                //    StackMapTable: 00 11 FF 00 2D 00 06 07 00 02 07 00 41 07 00 25 07 00 25 07 00 3B 07 00 43 00 00 32 40 07 00 04 49 07 00 4D 43 07 00 4D FF 00 11 00 09 07 00 02 07 00 41 07 00 25 07 00 25 07 00 3B 07 00 43 00 00 07 00 4D 00 01 07 00 04 5B 07 00 04 43 07 00 68 FF 00 32 00 0A 07 00 02 07 00 41 07 00 25 07 00 25 07 00 68 07 00 3B 07 00 3B 07 00 79 07 00 4D 07 00 43 00 00 33 23 FD 00 25 07 00 04 07 00 83 40 01 F9 00 0F FF 00 13 00 0A 07 00 02 07 00 41 07 00 25 07 00 25 07 00 68 07 00 3B 07 00 43 07 00 04 07 00 4D 07 00 04 00 00 2D FF 00 01 00 06 07 00 02 07 00 41 07 00 25 07 00 25 07 00 04 07 00 04 00 00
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
            
            private Companion() {
            }
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lnet/ndrei/teslacorelib/config/TheGuiFactory$Companion;", "", "()V", "CLASS_NAME", "", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
