// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import java.util.LinkedHashMap;
import kotlin.TypeCastException;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import java.util.Map;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0004J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\nH\u0016J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0014J,\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u000bH\u0004J;\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\n2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u001d\"\u00020\nH\u0004¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000bH\u0016J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u000bH\u0004J\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0004J\b\u0010#\u001a\u00020\u000fH\u0002J\u000e\u0010$\u001a\u00020\n*\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%" }, d2 = { "Lnet/ndrei/teslacorelib/config/GenericModConfigFlags;", "Lnet/ndrei/teslacorelib/config/IModConfigFlags;", "()V", "config", "Lnet/minecraftforge/common/config/Configuration;", "configuration", "getConfiguration", "()Lnet/minecraftforge/common/config/Configuration;", "defaults", "", "", "", "map", "options", "checkIfConfigChanged", "", "getDefaultFlag", "key", "defaultValue", "getFlag", "init", "configurationFile", "Ljava/io/File;", "loadConfig", "readFlag", "description", "category", "readFlags", "defaultValues", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "setDefaultFlag", "value", "setFlag", "setOption", "update", "normalize", "tesla-core-lib" })
public abstract class GenericModConfigFlags implements IModConfigFlags
{
    private final Map<String, Boolean> defaults;
    private final Map<String, Boolean> map;
    private final Map<String, String> options;
    private Configuration config;
    
    public final void init(@NotNull final File configurationFile) {
        Intrinsics.checkParameterIsNotNull((Object)configurationFile, "configurationFile");
        this.config = new Configuration(configurationFile);
        this.update();
    }
    
    @NotNull
    @Override
    public Configuration getConfiguration() {
        final Configuration config = this.config;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        return config;
    }
    
    @Override
    public boolean setDefaultFlag(@NotNull final String key, final boolean value) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        final String k = this.normalize(key);
        this.defaults.put(k, value || this.defaults.getOrDefault(k, false));
        return this.defaults.getOrDefault(k, false);
    }
    
    private final String normalize(@Nullable final String $receiver) {
        String s = $receiver;
        if ($receiver == null) {
            s = "";
        }
        final String s2 = s;
        if (s2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        final String lowerCase = s2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull((Object)lowerCase, "(this as java.lang.String).toLowerCase()");
        return lowerCase;
    }
    
    protected final boolean getDefaultFlag(@NotNull final String key, final boolean defaultValue) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return this.defaults.getOrDefault(this.normalize(key), defaultValue);
    }
    
    protected final void setFlag(@NotNull final String key, final boolean value) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        this.map.put(this.normalize(key), value);
    }
    
    protected final void setOption(@NotNull final String key, @NotNull final String value) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)value, "value");
        this.options.put(this.normalize(key), value);
    }
    
    @Override
    public boolean getFlag(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return this.map.getOrDefault(this.normalize(key), false);
    }
    
    protected final void readFlag(@NotNull final String key, @NotNull final String description, @NotNull final String category, final boolean defaultValue) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)description, "description");
        Intrinsics.checkParameterIsNotNull((Object)category, "category");
        final String normalize;
        final String k = normalize = this.normalize(key);
        final Configuration config = this.config;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        this.setFlag(normalize, config.getBoolean(key, category, this.getDefaultFlag(k, defaultValue), description + "\n"));
    }
    
    protected final void readFlags(@NotNull final String key, @NotNull final String description, @NotNull final String category, @NotNull final String... defaultValues) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "key"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* description */
        //     7: ldc             "description"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* category */
        //    13: ldc             "category"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           defaultValues
        //    20: ldc             "defaultValues"
        //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: aload_1         /* key */
        //    27: invokespecial   net/ndrei/teslacorelib/config/GenericModConfigFlags.normalize:(Ljava/lang/String;)Ljava/lang/String;
        //    30: astore          k
        //    32: aload           defaultValues
        //    34: dup            
        //    35: arraylength    
        //    36: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //    39: checkcast       [Ljava/lang/String;
        //    42: invokestatic    kotlin/collections/CollectionsKt.mutableListOf:([Ljava/lang/Object;)Ljava/util/List;
        //    45: astore          defaults
        //    47: aload_0         /* this */
        //    48: getfield        net/ndrei/teslacorelib/config/GenericModConfigFlags.defaults:Ljava/util/Map;
        //    51: astore          7
        //    53: nop            
        //    54: new             Ljava/util/LinkedHashMap;
        //    57: dup            
        //    58: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    61: astore          result$iv
        //    63: aload           $receiver$iv
        //    65: astore          9
        //    67: aload           9
        //    69: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    74: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    79: astore          10
        //    81: aload           10
        //    83: invokeinterface java/util/Iterator.hasNext:()Z
        //    88: ifeq            169
        //    91: aload           10
        //    93: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    98: checkcast       Ljava/util/Map$Entry;
        //   101: astore          entry$iv
        //   103: aload           entry$iv
        //   105: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   110: checkcast       Ljava/lang/String;
        //   113: astore          it
        //   115: aload           it
        //   117: new             Ljava/lang/StringBuilder;
        //   120: dup            
        //   121: invokespecial   java/lang/StringBuilder.<init>:()V
        //   124: aload           k
        //   126: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   129: bipush          35
        //   131: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   134: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   137: iconst_0       
        //   138: iconst_2       
        //   139: aconst_null    
        //   140: invokestatic    kotlin/text/StringsKt.startsWith$default:(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
        //   143: ifeq            166
        //   146: aload           result$iv
        //   148: aload           entry$iv
        //   150: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   155: aload           entry$iv
        //   157: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   162: invokevirtual   java/util/LinkedHashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   165: pop            
        //   166: goto            81
        //   169: aload           result$iv
        //   171: checkcast       Ljava/util/Map;
        //   174: astore          null
        //   176: nop            
        //   177: aload           $receiver$iv
        //   179: astore          8
        //   181: new             Ljava/util/LinkedHashMap;
        //   184: dup            
        //   185: aload           $receiver$iv
        //   187: invokeinterface java/util/Map.size:()I
        //   192: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //   195: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   198: checkcast       Ljava/util/Map;
        //   201: astore          destination$iv$iv
        //   203: aload           $receiver$iv$iv
        //   205: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   210: checkcast       Ljava/lang/Iterable;
        //   213: astore          $receiver$iv$iv$iv
        //   215: aload           $receiver$iv$iv$iv
        //   217: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   222: astore          11
        //   224: aload           11
        //   226: invokeinterface java/util/Iterator.hasNext:()Z
        //   231: ifeq            368
        //   234: aload           11
        //   236: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   241: astore          element$iv$iv$iv
        //   243: aload           destination$iv$iv
        //   245: aload           element$iv$iv$iv
        //   247: checkcast       Ljava/util/Map$Entry;
        //   250: astore          13
        //   252: astore          26
        //   254: aload           $it_$_$
        //   256: astore          14
        //   258: aload           14
        //   260: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   265: checkcast       Ljava/lang/String;
        //   268: astore          it
        //   270: aload           it
        //   272: astore          14
        //   274: new             Ljava/lang/StringBuilder;
        //   277: dup            
        //   278: invokespecial   java/lang/StringBuilder.<init>:()V
        //   281: aload           k
        //   283: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   286: bipush          35
        //   288: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   291: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   294: invokevirtual   java/lang/String.length:()I
        //   297: istore          16
        //   299: aload           14
        //   301: dup            
        //   302: ifnonnull       315
        //   305: new             Lkotlin/TypeCastException;
        //   308: dup            
        //   309: ldc             "null cannot be cast to non-null type java.lang.String"
        //   311: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   314: athrow         
        //   315: iload           16
        //   317: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //   320: dup            
        //   321: ldc_w           "(this as java.lang.String).substring(startIndex)"
        //   324: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   327: astore          27
        //   329: aload           26
        //   331: aload           27
        //   333: aload           element$iv$iv$iv
        //   335: checkcast       Ljava/util/Map$Entry;
        //   338: astore          18
        //   340: astore          19
        //   342: astore          20
        //   344: aload           it$iv$iv
        //   346: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   351: astore          21
        //   353: aload           20
        //   355: aload           19
        //   357: aload           21
        //   359: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   364: pop            
        //   365: goto            224
        //   368: aload           destination$iv$iv
        //   370: nop            
        //   371: nop            
        //   372: astore          null
        //   374: nop            
        //   375: new             Ljava/util/LinkedHashMap;
        //   378: dup            
        //   379: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   382: astore          result$iv
        //   384: aload           $receiver$iv
        //   386: astore          9
        //   388: aload           9
        //   390: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   395: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   400: astore          10
        //   402: aload           10
        //   404: invokeinterface java/util/Iterator.hasNext:()Z
        //   409: ifeq            467
        //   412: aload           10
        //   414: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   419: checkcast       Ljava/util/Map$Entry;
        //   422: astore          entry$iv
        //   424: aload           entry$iv
        //   426: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   431: checkcast       Ljava/lang/Boolean;
        //   434: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   437: istore          it
        //   439: iload           it
        //   441: ifeq            464
        //   444: aload           result$iv
        //   446: aload           entry$iv
        //   448: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   453: aload           entry$iv
        //   455: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   460: invokevirtual   java/util/LinkedHashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   463: pop            
        //   464: goto            402
        //   467: aload           result$iv
        //   469: checkcast       Ljava/util/Map;
        //   472: astore          null
        //   474: nop            
        //   475: aload           $receiver$iv
        //   477: astore          8
        //   479: aload           8
        //   481: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   486: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   491: astore          9
        //   493: aload           9
        //   495: invokeinterface java/util/Iterator.hasNext:()Z
        //   500: ifeq            551
        //   503: aload           9
        //   505: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   510: checkcast       Ljava/util/Map$Entry;
        //   513: astore          item$iv
        //   515: aload           defaults
        //   517: checkcast       Ljava/util/Collection;
        //   520: aload           item$iv
        //   522: astore          11
        //   524: astore          26
        //   526: aload           it
        //   528: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   533: checkcast       Ljava/lang/String;
        //   536: astore          27
        //   538: aload           26
        //   540: aload           27
        //   542: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   547: pop            
        //   548: goto            493
        //   551: aload           defaults
        //   553: checkcast       Ljava/util/Collection;
        //   556: pop            
        //   557: aload_0         /* this */
        //   558: getfield        net/ndrei/teslacorelib/config/GenericModConfigFlags.config:Lnet/minecraftforge/common/config/Configuration;
        //   561: dup            
        //   562: ifnonnull       570
        //   565: ldc             "config"
        //   567: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   570: aload_1         /* key */
        //   571: aload_3         /* category */
        //   572: aload           defaults
        //   574: checkcast       Ljava/lang/Iterable;
        //   577: invokestatic    kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   580: checkcast       Ljava/util/Collection;
        //   583: astore          8
        //   585: astore          28
        //   587: astore          27
        //   589: astore          26
        //   591: aload           $receiver$iv
        //   593: dup            
        //   594: ifnonnull       608
        //   597: new             Lkotlin/TypeCastException;
        //   600: dup            
        //   601: ldc_w           "null cannot be cast to non-null type java.util.Collection<T>"
        //   604: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   607: athrow         
        //   608: astore          thisCollection$iv
        //   610: aload           thisCollection$iv
        //   612: iconst_0       
        //   613: anewarray       Ljava/lang/String;
        //   616: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   621: dup            
        //   622: ifnonnull       636
        //   625: new             Lkotlin/TypeCastException;
        //   628: dup            
        //   629: ldc_w           "null cannot be cast to non-null type kotlin.Array<T>"
        //   632: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   635: athrow         
        //   636: astore          29
        //   638: aload           26
        //   640: aload           27
        //   642: aload           28
        //   644: aload           29
        //   646: checkcast       [Ljava/lang/String;
        //   649: new             Ljava/lang/StringBuilder;
        //   652: dup            
        //   653: invokespecial   java/lang/StringBuilder.<init>:()V
        //   656: aload_2         /* description */
        //   657: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   660: ldc             "\n"
        //   662: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   665: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   668: invokevirtual   net/minecraftforge/common/config/Configuration.getStringList:(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
        //   671: astore          list
        //   673: aload           list
        //   675: dup            
        //   676: ldc_w           "list"
        //   679: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   682: astore          $receiver$iv
        //   684: aload           $receiver$iv
        //   686: arraylength    
        //   687: istore          9
        //   689: iconst_0       
        //   690: istore          10
        //   692: iload           10
        //   694: iload           9
        //   696: if_icmpge       749
        //   699: aload           $receiver$iv
        //   701: iload           10
        //   703: aaload         
        //   704: astore          element$iv
        //   706: aload           element$iv
        //   708: astore          it
        //   710: aload_0         /* this */
        //   711: aload_0         /* this */
        //   712: new             Ljava/lang/StringBuilder;
        //   715: dup            
        //   716: invokespecial   java/lang/StringBuilder.<init>:()V
        //   719: aload_1         /* key */
        //   720: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   723: bipush          35
        //   725: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   728: aload           it
        //   730: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   733: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   736: invokespecial   net/ndrei/teslacorelib/config/GenericModConfigFlags.normalize:(Ljava/lang/String;)Ljava/lang/String;
        //   739: iconst_1       
        //   740: invokevirtual   net/ndrei/teslacorelib/config/GenericModConfigFlags.setFlag:(Ljava/lang/String;Z)V
        //   743: iinc            10, 1
        //   746: goto            692
        //   749: nop            
        //   750: return         
        //    StackMapTable: 00 10 FF 00 51 00 0B 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 BF 07 00 5E 07 00 CE 00 00 FD 00 54 07 00 D7 07 00 68 F9 00 02 FF 00 36 00 0C 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 5E 07 00 5E 07 00 F6 07 00 CE 00 00 FF 00 5A 00 1B 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 5E 07 00 5E 07 00 F6 07 00 CE 07 00 04 07 00 D7 07 00 68 07 00 68 01 00 00 00 00 00 00 00 00 00 07 00 5E 00 01 07 00 68 FF 00 34 00 0C 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 5E 07 00 5E 07 00 F6 07 00 CE 00 00 FF 00 21 00 0C 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 BF 07 00 5E 07 00 CE 07 00 04 00 00 FF 00 3D 00 0D 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 BF 07 00 5E 07 00 CE 07 00 D7 01 00 00 FF 00 02 00 0C 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 BF 07 00 5E 07 00 CE 07 00 04 00 00 FF 00 19 00 0C 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 00 5E 07 00 CE 07 00 04 07 00 04 00 00 39 52 07 00 42 FF 00 25 00 1D 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 01 02 07 00 CE 07 00 04 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 42 07 00 68 07 00 68 00 01 07 01 02 FF 00 1B 00 1D 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 5E 07 01 02 07 01 02 07 00 04 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 42 07 00 68 07 00 68 00 01 07 01 14 FF 00 37 00 1E 07 00 02 07 00 68 07 00 68 07 00 68 07 00 B7 07 00 68 07 00 CC 07 00 B7 07 00 B7 01 01 07 00 04 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 42 07 00 68 07 00 68 07 01 14 00 00 38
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
    
    private final void update() {
        try {
            final Configuration config = this.config;
            if (config == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            config.load();
            final Configuration config2 = this.config;
            if (config2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            this.loadConfig(config2);
        }
        finally {
            final Configuration config3 = this.config;
            if (config3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            if (config3.hasChanged()) {
                final Configuration config4 = this.config;
                if (config4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                }
                config4.save();
            }
        }
    }
    
    @Override
    public void checkIfConfigChanged() {
        final Configuration config = this.config;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        if (config.hasChanged()) {
            final Configuration config2 = this.config;
            if (config2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            this.loadConfig(config2);
            final Configuration config3 = this.config;
            if (config3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            config3.save();
        }
    }
    
    protected void loadConfig(@NotNull final Configuration config) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "config"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    10: invokestatic    kotlin/jvm/internal/Reflection.getOrCreateKotlinClass:(Ljava/lang/Class;)Lkotlin/reflect/KClass;
        //    13: invokeinterface kotlin/reflect/KClass.getMembers:()Ljava/util/Collection;
        //    18: checkcast       Ljava/lang/Iterable;
        //    21: astore_2        /* $receiver$iv */
        //    22: aload_2         /* $receiver$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: invokespecial   java/util/ArrayList.<init>:()V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: aload_3         /* $receiver$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          5
        //    44: aload           5
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            84
        //    54: aload           5
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          element$iv$iv
        //    63: aload           element$iv$iv
        //    65: instanceof      Lkotlin/reflect/KProperty;
        //    68: ifeq            44
        //    71: aload           destination$iv$iv
        //    73: aload           element$iv$iv
        //    75: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    80: pop            
        //    81: goto            44
        //    84: aload           destination$iv$iv
        //    86: checkcast       Ljava/util/List;
        //    89: checkcast       Ljava/lang/Iterable;
        //    92: astore_2       
        //    93: nop            
        //    94: aload_2         /* $receiver$iv */
        //    95: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   100: astore_3       
        //   101: aload_3        
        //   102: invokeinterface java/util/Iterator.hasNext:()Z
        //   107: ifeq            348
        //   110: aload_3        
        //   111: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   116: astore          element$iv
        //   118: aload           element$iv
        //   120: checkcast       Lkotlin/reflect/KProperty;
        //   123: astore          thing
        //   125: aload           thing
        //   127: invokeinterface kotlin/reflect/KProperty.getParameters:()Ljava/util/List;
        //   132: checkcast       Ljava/lang/Iterable;
        //   135: astore          $receiver$iv
        //   137: aload           $receiver$iv
        //   139: instanceof      Ljava/util/Collection;
        //   142: ifeq            162
        //   145: aload           $receiver$iv
        //   147: checkcast       Ljava/util/Collection;
        //   150: invokeinterface java/util/Collection.isEmpty:()Z
        //   155: ifeq            162
        //   158: iconst_1       
        //   159: goto            223
        //   162: aload           $receiver$iv
        //   164: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   169: astore          7
        //   171: aload           7
        //   173: invokeinterface java/util/Iterator.hasNext:()Z
        //   178: ifeq            222
        //   181: aload           7
        //   183: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   188: astore          element$iv
        //   190: aload           element$iv
        //   192: checkcast       Lkotlin/reflect/KParameter;
        //   195: astore          it
        //   197: aload           it
        //   199: invokeinterface kotlin/reflect/KParameter.getKind:()Lkotlin/reflect/KParameter$Kind;
        //   204: getstatic       kotlin/reflect/KParameter$Kind.INSTANCE:Lkotlin/reflect/KParameter$Kind;
        //   207: if_acmpeq       214
        //   210: iconst_1       
        //   211: goto            215
        //   214: iconst_0       
        //   215: ifeq            171
        //   218: iconst_0       
        //   219: goto            223
        //   222: iconst_1       
        //   223: ifeq            343
        //   226: aload           thing
        //   228: invokeinterface kotlin/reflect/KProperty.getAnnotations:()Ljava/util/List;
        //   233: checkcast       Ljava/lang/Iterable;
        //   236: astore          $receiver$iv
        //   238: aload           $receiver$iv
        //   240: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   245: astore          7
        //   247: aload           7
        //   249: invokeinterface java/util/Iterator.hasNext:()Z
        //   254: ifeq            342
        //   257: aload           7
        //   259: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   264: astore          element$iv
        //   266: aload           element$iv
        //   268: checkcast       Ljava/lang/annotation/Annotation;
        //   271: astore          it
        //   273: aload           it
        //   275: astore          10
        //   277: aload           10
        //   279: instanceof      Lnet/ndrei/teslacorelib/config/ConfigFlag;
        //   282: ifeq            338
        //   285: aload_0         /* this */
        //   286: aload           thing
        //   288: invokeinterface kotlin/reflect/KProperty.getGetter:()Lkotlin/reflect/KProperty$Getter;
        //   293: iconst_0       
        //   294: anewarray       Ljava/lang/Object;
        //   297: invokeinterface kotlin/reflect/KProperty$Getter.call:([Ljava/lang/Object;)Ljava/lang/Object;
        //   302: checkcast       Ljava/lang/String;
        //   305: aload           it
        //   307: checkcast       Lnet/ndrei/teslacorelib/config/ConfigFlag;
        //   310: invokeinterface net/ndrei/teslacorelib/config/ConfigFlag.description:()Ljava/lang/String;
        //   315: aload           it
        //   317: checkcast       Lnet/ndrei/teslacorelib/config/ConfigFlag;
        //   320: invokeinterface net/ndrei/teslacorelib/config/ConfigFlag.category:()Ljava/lang/String;
        //   325: aload           it
        //   327: checkcast       Lnet/ndrei/teslacorelib/config/ConfigFlag;
        //   330: invokeinterface net/ndrei/teslacorelib/config/ConfigFlag.default:()Z
        //   335: invokevirtual   net/ndrei/teslacorelib/config/GenericModConfigFlags.readFlag:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
        //   338: nop            
        //   339: goto            247
        //   342: nop            
        //   343: nop            
        //   344: nop            
        //   345: goto            101
        //   348: nop            
        //   349: return         
        //    StackMapTable: 00 0E FF 00 2C 00 06 07 00 02 07 00 42 07 00 F6 07 00 F6 07 01 02 07 00 CE 00 00 27 FF 00 10 00 06 07 00 02 07 00 42 07 00 F6 07 00 CE 07 00 04 07 00 04 00 00 FF 00 3C 00 07 07 00 02 07 00 42 07 00 F6 07 00 CE 07 00 04 07 01 65 07 00 F6 00 00 FC 00 08 07 00 CE FD 00 2A 07 00 04 07 01 6E 40 01 F9 00 06 FF 00 00 00 07 07 00 02 07 00 42 07 00 F6 07 00 CE 07 00 04 07 01 65 07 00 F6 00 01 01 FC 00 17 07 00 CE FE 00 5A 07 00 04 07 01 7D 07 01 7D F8 00 03 FA 00 00 FF 00 04 00 06 07 00 02 07 00 42 07 00 F6 07 00 CE 07 00 04 07 00 04 00 00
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
    
    public GenericModConfigFlags() {
        this.defaults = new LinkedHashMap<String, Boolean>();
        this.map = new LinkedHashMap<String, Boolean>();
        this.options = new LinkedHashMap<String, String>();
    }
}
