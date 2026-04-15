// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import net.minecraftforge.common.config.Configuration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.TypeCastException;
import net.ndrei.teslacorelib.gui.EnergyDisplayType;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0014R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002R\u0016\u0010\b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0002R\u0016\u0010\n\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0002R\u0016\u0010\f\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0002R\u0016\u0010\u000e\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000f\u0010\u0002R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u0016\u0010\u0013\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0002R\u0016\u0010\u0015\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0002R\u0016\u0010\u0017\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0002R\u0016\u0010\u0019\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u0002R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006(" }, d2 = { "Lnet/ndrei/teslacorelib/config/TeslaCoreLibConfig;", "Lnet/ndrei/teslacorelib/config/GenericModConfigFlags;", "()V", "ALLOW_ENERGY_DISPLAY_CHANGE", "", "ALLOW_ENERGY_DISPLAY_CHANGE$annotations", "MACHINES_SPAWN_ITEMS", "MACHINES_SPAWN_ITEMS$annotations", "REGISTER_ADDONS", "REGISTER_ADDONS$annotations", "REGISTER_BATTERY", "REGISTER_BATTERY$annotations", "REGISTER_ENERGY_ADDONS", "REGISTER_ENERGY_ADDONS$annotations", "REGISTER_GEARS", "REGISTER_GEARS$annotations", "REGISTER_GEAR_TYPES", "REGISTER_MACHINE_CASE", "REGISTER_MACHINE_CASE$annotations", "REGISTER_POWDERS", "REGISTER_POWDERS$annotations", "REGISTER_SHEETS", "REGISTER_SHEETS$annotations", "REGISTER_SPEED_ADDONS", "REGISTER_SPEED_ADDONS$annotations", "REGISTER_TEST_MACHINES", "REGISTER_TEST_MACHINES$annotations", "value", "Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "energyDisplay", "getEnergyDisplay", "()Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;", "setEnergyDisplay", "(Lnet/ndrei/teslacorelib/gui/EnergyDisplayType;)V", "allowMachinesToSpawnItems", "", "loadConfig", "", "config", "Lnet/minecraftforge/common/config/Configuration;", "tesla-core-lib" })
public final class TeslaCoreLibConfig extends GenericModConfigFlags
{
    @NotNull
    public static final String MACHINES_SPAWN_ITEMS = "allowMachinesToSpawnItems";
    @NotNull
    public static final String REGISTER_SHEETS = "registerSheets";
    @NotNull
    public static final String REGISTER_GEARS = "registerGears";
    @NotNull
    public static final String REGISTER_GEAR_TYPES = "registerGearTypes";
    @NotNull
    public static final String REGISTER_POWDERS = "registerPowders";
    @NotNull
    public static final String REGISTER_TEST_MACHINES = "registerTestMachines";
    @NotNull
    public static final String REGISTER_ADDONS = "registerAddons";
    @NotNull
    public static final String REGISTER_SPEED_ADDONS = "registerSpeedAddons";
    @NotNull
    public static final String REGISTER_ENERGY_ADDONS = "registerEnergyAddons";
    @NotNull
    public static final String REGISTER_BATTERY = "registerBattery";
    @NotNull
    public static final String REGISTER_MACHINE_CASE = "registerMachineCase";
    @NotNull
    public static final String ALLOW_ENERGY_DISPLAY_CHANGE = "allowChangeEnergyDisplay";
    public static final TeslaCoreLibConfig INSTANCE;
    
    @NotNull
    public final EnergyDisplayType getEnergyDisplay() {
        final String it = this.getConfiguration().getString("energyDisplay", "gui", "RF", "Specifies the energy display type for the energy GUI piece.");
        for (final EnergyDisplayType edt : EnergyDisplayType.values()) {
            final Object element$iv = edt;
            final String name = edt.name();
            if (name == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String lowerCase = name.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull((Object)lowerCase, "(this as java.lang.String).toLowerCase()");
            final String s = it;
            Intrinsics.checkExpressionValueIsNotNull((Object)s, "it");
            final String s2 = s;
            final String s3 = lowerCase;
            final String s4 = s2;
            if (s4 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            final String lowerCase2 = s4.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull((Object)lowerCase2, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual((Object)s3, (Object)lowerCase2)) {
                return edt;
            }
        }
        return EnergyDisplayType.TESLA;
    }
    
    public final void setEnergyDisplay(@NotNull final EnergyDisplayType value) {
        Intrinsics.checkParameterIsNotNull((Object)value, "value");
        this.getConfiguration().get("gui", "energyDisplay", "rf").set(value.name());
        this.checkIfConfigChanged();
    }
    
    public final boolean allowMachinesToSpawnItems() {
        return this.getFlag("allowMachinesToSpawnItems");
    }
    
    @Override
    protected void loadConfig(@NotNull final Configuration config) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "config"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_1         /* config */
        //     8: invokespecial   net/ndrei/teslacorelib/config/GenericModConfigFlags.loadConfig:(Lnet/minecraftforge/common/config/Configuration;)V
        //    11: aload_0         /* this */
        //    12: ldc             "registerGearTypes"
        //    14: new             Ljava/lang/StringBuilder;
        //    17: dup            
        //    18: invokespecial   java/lang/StringBuilder.<init>:()V
        //    21: ldc             "Specify the type of gear to be registered.\nValid types are: "
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    26: invokestatic    net/ndrei/teslacorelib/items/gears/CoreGearType.values:()[Lnet/ndrei/teslacorelib/items/gears/CoreGearType;
        //    29: astore_2       
        //    30: astore          15
        //    32: astore          14
        //    34: astore          13
        //    36: aload_2         /* $receiver$iv */
        //    37: astore_3       
        //    38: new             Ljava/util/ArrayList;
        //    41: dup            
        //    42: aload_2         /* $receiver$iv */
        //    43: arraylength    
        //    44: invokespecial   java/util/ArrayList.<init>:(I)V
        //    47: checkcast       Ljava/util/Collection;
        //    50: astore          destination$iv$iv
        //    52: aload_3         /* $receiver$iv$iv */
        //    53: arraylength    
        //    54: istore          5
        //    56: iconst_0       
        //    57: istore          6
        //    59: iload           6
        //    61: iload           5
        //    63: if_icmpge       130
        //    66: aload_3         /* $receiver$iv$iv */
        //    67: iload           6
        //    69: aaload         
        //    70: astore          item$iv$iv
        //    72: aload           destination$iv$iv
        //    74: aload           item$iv$iv
        //    76: astore          8
        //    78: astore          16
        //    80: aload           it
        //    82: invokevirtual   net/ndrei/teslacorelib/items/gears/CoreGearType.name:()Ljava/lang/String;
        //    85: astore          9
        //    87: aload           9
        //    89: dup            
        //    90: ifnonnull       103
        //    93: new             Lkotlin/TypeCastException;
        //    96: dup            
        //    97: ldc             "null cannot be cast to non-null type java.lang.String"
        //    99: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   102: athrow         
        //   103: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   106: dup            
        //   107: ldc             "(this as java.lang.String).toLowerCase()"
        //   109: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: astore          17
        //   114: aload           16
        //   116: aload           17
        //   118: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   123: pop            
        //   124: iinc            6, 1
        //   127: goto            59
        //   130: aload           destination$iv$iv
        //   132: checkcast       Ljava/util/List;
        //   135: astore          16
        //   137: aload           13
        //   139: aload           14
        //   141: aload           15
        //   143: aload           16
        //   145: checkcast       Ljava/lang/Iterable;
        //   148: ldc             ", "
        //   150: checkcast       Ljava/lang/CharSequence;
        //   153: aconst_null    
        //   154: aconst_null    
        //   155: iconst_0       
        //   156: aconst_null    
        //   157: aconst_null    
        //   158: bipush          62
        //   160: aconst_null    
        //   161: invokestatic    kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   164: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   167: bipush          46
        //   169: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   172: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   175: ldc             "flags.gears"
        //   177: iconst_2       
        //   178: anewarray       Ljava/lang/String;
        //   181: dup            
        //   182: iconst_0       
        //   183: ldc             "wood"
        //   185: aastore        
        //   186: dup            
        //   187: iconst_1       
        //   188: ldc             "stone"
        //   190: aastore        
        //   191: invokevirtual   net/ndrei/teslacorelib/config/TeslaCoreLibConfig.readFlags:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
        //   194: return         
        //    StackMapTable: 00 03 FF 00 3B 00 10 07 00 02 07 00 6F 07 00 DA 07 00 DA 07 00 D8 01 01 00 00 00 00 00 00 07 00 02 07 00 7B 07 00 C4 00 00 FF 00 2B 00 11 07 00 02 07 00 6F 07 00 DA 07 00 DA 07 00 D8 01 01 07 00 CE 07 00 CE 07 00 7B 00 00 00 07 00 02 07 00 7B 07 00 C4 07 00 D8 00 01 07 00 7B FF 00 1A 00 10 07 00 02 07 00 6F 07 00 DA 07 00 DA 07 00 D8 01 01 00 00 00 00 00 00 07 00 02 07 00 7B 07 00 C4 00 00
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
    
    private TeslaCoreLibConfig() {
    }
    
    static {
        INSTANCE = new TeslaCoreLibConfig();
    }
}
