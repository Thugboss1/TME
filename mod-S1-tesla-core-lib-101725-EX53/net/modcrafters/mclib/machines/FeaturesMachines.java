// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.machines;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.Iterator;
import net.modcrafters.mclib._magic_nbtKt;
import net.minecraft.nbt.NBTBase;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import kotlin.collections.MapsKt;
import net.modcrafters.mclib.features._magicKt;
import net.modcrafters.mclib.features.IFeaturesHolder;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.features.IFeature;
import kotlin.collections.CollectionsKt;
import java.util.List;
import java.util.Set;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.features.implementations.FeatureWrapper;
import java.util.Map;
import kotlin.Metadata;
import net.minecraft.tileentity.TileEntity;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000fJ\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0002J\n\u0010)\u001a\u0004\u0018\u00010*H\u0002J\b\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0006H\u0014J\b\u0010/\u001a\u00020#H&J\b\u00100\u001a\u00020#H\u0002J\u0010\u00101\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0006H\u0014J\u0010\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020*H\u0003J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020*H\u0016J\u0010\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020\u0006H\u0016J\u0010\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020\u0018H\u0016J\u0010\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\u001cH\u0016J\u0010\u0010<\u001a\u00020#2\u0006\u0010;\u001a\u00020\u001cH\u0014J\b\u0010=\u001a\u00020#H\u0002J\u0010\u0010>\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R<\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00112\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0011@BX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@" }, d2 = { "Lnet/modcrafters/mclib/machines/FeaturesMachines;", "Lnet/minecraft/tileentity/TileEntity;", "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "()V", "_featuresMap", "", "", "Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;", "dirtyFeatures", "", "features", "", "getFeatures", "()Ljava/util/List;", "featuresInitialized", "", "<set-?>", "", "featuresMap", "getFeaturesMap", "()Ljava/util/Map;", "setFeaturesMap", "(Ljava/util/Map;)V", "machinePos", "Lnet/minecraft/util/math/BlockPos;", "getMachinePos", "()Lnet/minecraft/util/math/BlockPos;", "machineWorld", "Lnet/minecraft/world/World;", "getMachineWorld", "()Lnet/minecraft/world/World;", "posSet", "worldCreateSet", "worldSet", "addFeature", "", "feature", "Lnet/modcrafters/mclib/features/IFeature;", "featureChanged", "makeDirty", "findDirtyFeatures", "getFeaturesUpdatePacket", "Lnet/minecraft/nbt/NBTTagCompound;", "getUpdatePacket", "Lnet/minecraft/network/play/server/SPacketUpdateTileEntity;", "handleFeatureChanged", "featureKey", "initFeatures", "initializeFeatures", "onFeatureChanged", "readFeaturesFromNBT", "nbt", "readFromNBT", "compound", "removeFeature", "key", "setPos", "posIn", "setWorld", "worldIn", "setWorldCreate", "writeFeaturesToNBT", "writeToNBT", "Companion", "tesla-core-lib" })
public abstract class FeaturesMachines extends TileEntity implements IFeaturesMachine
{
    private final Map<String, FeatureWrapper> _featuresMap;
    @NotNull
    private Map<String, FeatureWrapper> featuresMap;
    private boolean featuresInitialized;
    private World worldCreateSet;
    private boolean worldSet;
    private boolean posSet;
    private final Set<String> dirtyFeatures;
    @NotNull
    public static final String FEATURES_NBT_KEY = "features";
    @NotNull
    public static final String SYNC_PACKAGE_KEY = "_sync_";
    public static final Companion Companion;
    
    @NotNull
    protected final Map<String, FeatureWrapper> getFeaturesMap() {
        return this.featuresMap;
    }
    
    private final void setFeaturesMap(final Map<String, FeatureWrapper> <set-?>) {
        this.featuresMap = <set-?>;
    }
    
    @NotNull
    public List<FeatureWrapper> getFeatures() {
        return CollectionsKt.toList((Iterable)this.featuresMap.values());
    }
    
    public void addFeature(@NotNull final IFeature feature) {
        Intrinsics.checkParameterIsNotNull((Object)feature, "feature");
        if (this.featuresMap.containsKey(feature.getKey())) {
            throw new Exception("A feature with key '" + feature.getKey() + "' already exists!");
        }
        if (!feature.canBeAddedTo(this)) {
            throw new Exception("Feature '" + feature.getKey() + "' cannot be added to this machine!");
        }
        this._featuresMap.put(feature.getKey(), _magicKt.wrap(feature, this));
        this.featuresMap = MapsKt.toMap((Map)this._featuresMap);
        feature.added(this);
    }
    
    public void removeFeature(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        if (this.featuresMap.containsKey(key)) {
            final FeatureWrapper featureWrapper = this.featuresMap.get(key);
            if (featureWrapper == null) {
                return;
            }
            final FeatureWrapper feature = featureWrapper;
            this._featuresMap.remove(key);
            this.featuresMap = MapsKt.toMap((Map)this._featuresMap);
            feature.removed(this);
        }
    }
    
    private final void initializeFeatures() {
        this.featuresInitialized = true;
        this.initFeatures();
    }
    
    public abstract void initFeatures();
    
    @NotNull
    public World getMachineWorld() {
        World func_145831_w;
        World worldCreateSet;
        if ((worldCreateSet = (func_145831_w = this.func_145831_w())) == null) {
            func_145831_w = (worldCreateSet = this.worldCreateSet);
        }
        if (worldCreateSet != null) {
            return func_145831_w;
        }
        throw new Exception("World was not set yet!");
    }
    
    @NotNull
    public BlockPos getMachinePos() {
        final BlockPos func_174877_v = this.func_174877_v();
        if (func_174877_v != null) {
            return func_174877_v;
        }
        throw new Exception("Pos was not set yet!");
    }
    
    public final void featureChanged(@NotNull final IFeature feature, final boolean makeDirty) {
        Intrinsics.checkParameterIsNotNull((Object)feature, "feature");
        final World func_145831_w = this.func_145831_w();
        if (func_145831_w != null) {
            if (!func_145831_w.field_72995_K) {
                if (makeDirty) {
                    this.func_70296_d();
                }
                this.handleFeatureChanged(feature.getKey());
            }
        }
        this.onFeatureChanged(feature.getKey());
    }
    
    protected void onFeatureChanged(@NotNull final String featureKey) {
        Intrinsics.checkParameterIsNotNull((Object)featureKey, "featureKey");
    }
    
    protected void handleFeatureChanged(@NotNull final String featureKey) {
        Intrinsics.checkParameterIsNotNull((Object)featureKey, "featureKey");
        final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
        this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
    }
    
    private final List<FeatureWrapper> findDirtyFeatures() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/modcrafters/mclib/machines/FeaturesMachines.dirtyFeatures:Ljava/util/Set;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: nop            
        //     9: aload_1         /* $receiver$iv */
        //    10: astore_2       
        //    11: new             Ljava/util/ArrayList;
        //    14: dup            
        //    15: invokespecial   java/util/ArrayList.<init>:()V
        //    18: checkcast       Ljava/util/Collection;
        //    21: astore_3        /* destination$iv$iv */
        //    22: aload_2         /* $receiver$iv$iv */
        //    23: astore          $receiver$iv$iv$iv
        //    25: aload           $receiver$iv$iv$iv
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          5
        //    34: aload           5
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            105
        //    44: aload           5
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv$iv$iv
        //    53: aload           element$iv$iv$iv
        //    55: astore          element$iv$iv
        //    57: aload           element$iv$iv
        //    59: checkcast       Ljava/lang/String;
        //    62: astore          key
        //    64: aload_0         /* this */
        //    65: getfield        net/modcrafters/mclib/machines/FeaturesMachines.featuresMap:Ljava/util/Map;
        //    68: aload           key
        //    70: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: checkcast       Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;
        //    78: dup            
        //    79: ifnull          100
        //    82: astore          10
        //    84: aload           10
        //    86: astore          it$iv$iv
        //    88: aload_3         /* destination$iv$iv */
        //    89: aload           it$iv$iv
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            101
        //   100: pop            
        //   101: nop            
        //   102: goto            34
        //   105: nop            
        //   106: aload_3         /* destination$iv$iv */
        //   107: checkcast       Ljava/util/List;
        //   110: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;>;
        //    StackMapTable: 00 04 FF 00 22 00 06 07 00 02 07 00 67 07 00 67 07 00 F4 07 00 67 07 00 FA 00 00 FF 00 41 00 09 07 00 02 07 00 67 07 00 67 07 00 F4 07 00 67 07 00 FA 07 01 09 07 01 09 07 01 04 00 01 07 00 BD 00 F8 00 03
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
    
    private final NBTTagCompound getFeaturesUpdatePacket() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   net/modcrafters/mclib/machines/FeaturesMachines.findDirtyFeatures:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_1       
        //     8: new             Lnet/minecraft/nbt/NBTTagCompound;
        //    11: dup            
        //    12: invokespecial   net/minecraft/nbt/NBTTagCompound.<init>:()V
        //    15: astore_2        /* initial$iv */
        //    16: aload_2         /* initial$iv */
        //    17: astore_3        /* accumulator$iv */
        //    18: aload_1         /* $receiver$iv */
        //    19: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    24: astore          4
        //    26: aload           4
        //    28: invokeinterface java/util/Iterator.hasNext:()Z
        //    33: ifeq            77
        //    36: aload           4
        //    38: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    43: astore          element$iv
        //    45: aload_3         /* accumulator$iv */
        //    46: aload           element$iv
        //    48: checkcast       Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;
        //    51: astore          6
        //    53: astore          nbt
        //    55: aload           nbt
        //    57: aload           feature
        //    59: invokevirtual   net/modcrafters/mclib/features/implementations/FeatureWrapper.getKey:()Ljava/lang/String;
        //    62: aload           feature
        //    64: invokevirtual   net/modcrafters/mclib/features/implementations/FeatureWrapper.writeSyncNBT:()Lnet/minecraft/nbt/NBTTagCompound;
        //    67: checkcast       Lnet/minecraft/nbt/NBTBase;
        //    70: invokestatic    net/modcrafters/mclib/_magic_nbtKt.setNonNullTag:(Lnet/minecraft/nbt/NBTTagCompound;Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)Lnet/minecraft/nbt/NBTTagCompound;
        //    73: astore_3        /* accumulator$iv */
        //    74: goto            26
        //    77: aload_3         /* accumulator$iv */
        //    78: invokestatic    net/modcrafters/mclib/_magic_nbtKt.checkEmpty:(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;
        //    81: areturn        
        //    StackMapTable: 00 02 FF 00 1A 00 05 07 00 02 07 00 67 07 01 21 07 01 21 07 00 FA 00 00 32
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
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 42, this.func_189517_E_());
    }
    
    public void func_145834_a(@NotNull final World worldIn) {
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        this.worldSet = true;
        super.func_145834_a(worldIn);
        this.worldCreateSet = null;
        if (this.posSet && !this.featuresInitialized) {
            this.initializeFeatures();
        }
    }
    
    public void func_174878_a(@NotNull final BlockPos posIn) {
        Intrinsics.checkParameterIsNotNull((Object)posIn, "posIn");
        this.posSet = true;
        super.func_174878_a(posIn);
        if (this.worldSet && !this.featuresInitialized) {
            this.initializeFeatures();
        }
    }
    
    protected void func_190201_b(@NotNull final World worldIn) {
        Intrinsics.checkParameterIsNotNull((Object)worldIn, "worldIn");
        super.func_190201_b(this.worldCreateSet = worldIn);
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        if (this.worldCreateSet != null && !this.featuresInitialized) {
            this.field_174879_c = new BlockPos(compound.func_74762_e("x"), compound.func_74762_e("y"), compound.func_74762_e("z"));
            this.initializeFeatures();
            this.worldCreateSet = null;
        }
        super.func_145839_a(compound);
        this.readFeaturesFromNBT(compound);
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        this.writeFeaturesToNBT();
        final NBTTagCompound func_189515_b = super.func_189515_b(compound);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_189515_b, "super.writeToNBT(compound)");
        return func_189515_b;
    }
    
    private final void writeFeaturesToNBT() {
        final NBTTagCompound tileData = super.getTileData();
        Intrinsics.checkExpressionValueIsNotNull((Object)tileData, "super.getTileData()");
        _magic_nbtKt.setNonNullTag(tileData, "features", (NBTBase)this.serializeFeaturesNBT());
    }
    
    @Deprecated(message = "Remove once 1.13 arrives.", replaceWith = @ReplaceWith(imports = {}, expression = "refreshFeaturesFromNBT"))
    @java.lang.Deprecated
    private final void readFeaturesFromNBT(final NBTTagCompound nbt) {
        final NBTTagCompound tileData = this.getTileData();
        Intrinsics.checkExpressionValueIsNotNull((Object)tileData, "this.tileData");
        final NBTTagCompound featuresNBT = _magic_nbtKt.getNullOrCompound(tileData, "features");
        final Iterable $receiver$iv = this.getFeatures();
        for (final Object element$iv : $receiver$iv) {
            final FeatureWrapper featureWrapper;
            final FeatureWrapper feature = featureWrapper = (FeatureWrapper)element$iv;
            final NBTTagCompound $receiver = featuresNBT;
            NBTTagCompound nbt2;
            if ($receiver == null || (nbt2 = _magic_nbtKt.getNullOrCompound($receiver, feature.getKey())) == null) {
                nbt2 = _magic_nbtKt.getNullOrCompound(nbt, feature.getKey());
            }
            featureWrapper.deserializeNBT(nbt2);
        }
    }
    
    public FeaturesMachines() {
        this._featuresMap = new LinkedHashMap<String, FeatureWrapper>();
        this.dirtyFeatures = new LinkedHashSet<String>();
        this.featuresMap = MapsKt.toMap((Map)this._featuresMap);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public void deserializeFeaturesNBT(@Nullable final NBTTagCompound nbt) {
        DefaultImpls.deserializeFeaturesNBT(this, nbt);
    }
    
    @Nullable
    public NBTTagCompound serializeFeaturesNBT() {
        return DefaultImpls.serializeFeaturesNBT(this);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lnet/modcrafters/mclib/machines/FeaturesMachines$Companion;", "", "()V", "FEATURES_NBT_KEY", "", "SYNC_PACKAGE_KEY", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
