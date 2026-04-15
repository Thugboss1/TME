// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.tileentities;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagInt;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import kotlin.jvm.functions.Function0;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import java.util.function.Consumer;
import java.util.Iterator;
import kotlin.text.StringsKt;
import kotlin.collections.CollectionsKt;
import java.util.Collection;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.ndrei.teslacorelib.netsync.SimpleNBTMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTBase;
import java.util.function.BiConsumer;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.EntityPlayerMP;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import net.ndrei.teslacorelib.netsync.ISimpleNBTMessageHandler;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0003\b&\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002PQB\u000f\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u00020\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001aJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u0010H\u0004J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\nH\u0015J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\nH\u0014J\u001a\u0010!\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020#H\u0004J&\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010&\u001a\u00020\u0018H\u0014J\u001c\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020\u0018H\u0014J\u001a\u0010'\u001a\u0004\u0018\u00010\u001a2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u0018H\u0014J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0018H\u0004J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0018H\u0016J8\u0010)\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0.2\b\b\u0002\u0010/\u001a\u000200H\u0004J8\u00101\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002020+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020.2\b\b\u0002\u0010/\u001a\u000200H\u0004J8\u00103\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002040+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040.2\b\b\u0002\u0010/\u001a\u000200H\u0004J8\u00105\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002060+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060.2\b\b\u0002\u0010/\u001a\u000200H\u0004J(\u00105\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u00107\u001a\b\u0012\u0004\u0012\u000206082\b\b\u0002\u0010/\u001a\u000200H\u0004JF\u00109\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u00052\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00100;2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0=2\b\b\u0002\u0010/\u001a\u000200H\u0004J8\u0010>\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020?0+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0.2\b\b\u0002\u0010/\u001a\u000200H\u0004J8\u0010@\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180+2\u000e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180.2\b\b\u0002\u0010/\u001a\u000200H\u0004J(\u0010@\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\n2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0018082\b\b\u0002\u0010/\u001a\u000200H\u0004J\u000e\u0010A\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0018J\u0012\u0010B\u001a\u00020\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\nJ\b\u0010C\u001a\u00020\u0010H\u0002J\b\u0010D\u001a\u00020\u0010H\u0016J\u0016\u0010E\u001a\u00020\u00182\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\n0GH\u0002J\b\u0010H\u001a\u00020\u0018H\u0004J\u0010\u0010H\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u0018H\u0016J7\u0010I\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00100;\"\n\b\u0000\u0010J\u0018\u0001*\u00020<*\b\u0012\u0004\u0012\u0002HJ0+2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0082\bJ)\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0=\"\n\b\u0000\u0010J\u0018\u0001*\u00020<*\n\u0012\u0006\u0012\u0004\u0018\u0001HJ0.H\u0082\bJ\f\u0010L\u001a\u00020\u0010*\u00020\u0018H\u0002J \u0010M\u001a\u00020\u0018*\u00020\u00182\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0OH\u0002R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity;", "Lnet/minecraft/tileentity/TileEntity;", "Lnet/minecraft/util/ITickable;", "Lnet/ndrei/teslacorelib/netsync/ISimpleNBTMessageHandler;", "entityTypeId", "", "(I)V", "containerRefCount", "syncKeys", "", "", "syncParts", "", "Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo;", "syncTick", "containerClosed", "", "container", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "player", "Lnet/minecraft/entity/player/EntityPlayerMP;", "containerOpened", "forceSync", "getUpdateTag", "Lnet/minecraft/nbt/NBTTagCompound;", "handleClientMessage", "Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;", "message", "handleServerMessage", "notifyNeighbours", "onSyncPartSynced", "key", "onSyncPartUpdated", "partialSync", "markDirty", "", "processClientMessage", "messageType", "compound", "processServerMessage", "readFromNBT", "registerSyncBytePart", "reader", "Ljava/util/function/Consumer;", "Lnet/minecraft/nbt/NBTTagByte;", "writer", "Ljava/util/function/Supplier;", "level", "Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;", "registerSyncFloatPart", "Lnet/minecraft/nbt/NBTTagFloat;", "registerSyncIntPart", "Lnet/minecraft/nbt/NBTTagInt;", "registerSyncListPart", "Lnet/minecraft/nbt/NBTTagList;", "thing", "Lnet/minecraftforge/common/util/INBTSerializable;", "registerSyncPart", "nbtType", "Lkotlin/Function1;", "Lnet/minecraft/nbt/NBTBase;", "Lkotlin/Function0;", "registerSyncStringPart", "Lnet/minecraft/nbt/NBTTagString;", "registerSyncTagPart", "sendToServer", "setupSpecialNBTMessage", "testSync", "update", "writePartialNBT", "keys", "", "writeToNBT", "makeReader", "TT", "makeWriter", "readSyncParts", "writeSyncParts", "parts", "", "Companion", "SyncPartInfo", "tesla-core-lib" })
public abstract class SyncTileEntity extends TileEntity implements ITickable, ISimpleNBTMessageHandler
{
    private int syncTick;
    private final Set<String> syncKeys;
    private final Map<String, SyncPartInfo> syncParts;
    private int containerRefCount;
    private final int entityTypeId;
    private static final int SYNC_ON_TICK = 20;
    public static final Companion Companion;
    
    public final void containerOpened(@NotNull final BasicTeslaContainer<?> container, @NotNull final EntityPlayerMP player) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        this.containerRefCount++;
        this.forceSync();
        this.testSync();
    }
    
    public final void containerClosed(@NotNull final BasicTeslaContainer<?> container, @NotNull final EntityPlayerMP player) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        Intrinsics.checkParameterIsNotNull((Object)player, "player");
        this.containerRefCount--;
    }
    
    public void func_145839_a(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        super.func_145839_a(compound);
        this.readSyncParts(compound);
    }
    
    private final void readSyncParts(@NotNull final NBTTagCompound $receiver) {
        this.syncParts.forEach((BiConsumer<? super String, ? super SyncPartInfo>)new SyncTileEntity$readSyncParts.SyncTileEntity$readSyncParts$1(this, $receiver));
    }
    
    @NotNull
    protected final NBTTagCompound writeToNBT() {
        final NBTTagCompound it = setupSpecialNBTMessage$default(this, (String)null, 1, (Object)null);
        this.func_189515_b(it);
        return it;
    }
    
    @NotNull
    public NBTTagCompound func_189515_b(@NotNull final NBTTagCompound compound) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "compound"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: aload_0         /* this */
        //     8: aload_1         /* compound */
        //     9: invokespecial   net/minecraft/tileentity/TileEntity.func_189515_b:(Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;
        //    12: dup            
        //    13: ldc             "super.writeToNBT(compound)"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: getfield        net/ndrei/teslacorelib/tileentities/SyncTileEntity.syncParts:Ljava/util/Map;
        //    22: astore_2       
        //    23: astore          13
        //    25: astore          12
        //    27: aload_2         /* $receiver$iv */
        //    28: astore_3       
        //    29: new             Ljava/util/LinkedHashMap;
        //    32: dup            
        //    33: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    36: checkcast       Ljava/util/Map;
        //    39: astore          destination$iv$iv
        //    41: aload_3         /* $receiver$iv$iv */
        //    42: astore          5
        //    44: aload           5
        //    46: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    51: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    56: astore          6
        //    58: aload           6
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            131
        //    68: aload           6
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: checkcast       Ljava/util/Map$Entry;
        //    78: astore          element$iv$iv
        //    80: aload           element$iv$iv
        //    82: astore          it
        //    84: aload           it
        //    86: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    91: checkcast       Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo;
        //    94: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo.getLevel:()Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;
        //    97: iconst_0       
        //    98: iconst_0       
        //    99: iconst_1       
        //   100: invokevirtual   net/ndrei/teslacorelib/inventory/SyncProviderLevel.shouldSync:(ZZZ)Z
        //   103: ifeq            128
        //   106: aload           destination$iv$iv
        //   108: aload           element$iv$iv
        //   110: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   115: aload           element$iv$iv
        //   117: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   122: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   127: pop            
        //   128: goto            58
        //   131: aload           destination$iv$iv
        //   133: nop            
        //   134: astore          14
        //   136: aload           12
        //   138: aload           13
        //   140: aload           14
        //   142: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity.writeSyncParts:(Lnet/minecraft/nbt/NBTTagCompound;Ljava/util/Map;)Lnet/minecraft/nbt/NBTTagCompound;
        //   145: areturn        
        //    StackMapTable: 00 03 FF 00 3A 00 0E 07 00 02 07 00 C3 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 00 00 00 00 00 07 00 02 07 00 C3 00 00 FF 00 45 00 0E 07 00 02 07 00 C3 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 07 00 CF 07 00 CF 00 00 00 07 00 02 07 00 C3 00 00 FF 00 02 00 0E 07 00 02 07 00 C3 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 00 00 00 00 00 07 00 02 07 00 C3 00 00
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
    
    private final NBTTagCompound writePartialNBT(final Set<String> keys) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: ldc             "PARTIAL_SYNC"
        //     4: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.setupSpecialNBTMessage:(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;
        //     7: aload_0         /* this */
        //     8: getfield        net/ndrei/teslacorelib/tileentities/SyncTileEntity.syncParts:Ljava/util/Map;
        //    11: astore_2       
        //    12: astore          13
        //    14: astore          12
        //    16: aload_2         /* $receiver$iv */
        //    17: astore_3       
        //    18: new             Ljava/util/LinkedHashMap;
        //    21: dup            
        //    22: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    25: checkcast       Ljava/util/Map;
        //    28: astore          destination$iv$iv
        //    30: aload_3         /* $receiver$iv$iv */
        //    31: astore          5
        //    33: aload           5
        //    35: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    40: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    45: astore          6
        //    47: aload           6
        //    49: invokeinterface java/util/Iterator.hasNext:()Z
        //    54: ifeq            155
        //    57: aload           6
        //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    64: checkcast       Ljava/util/Map$Entry;
        //    67: astore          element$iv$iv
        //    69: aload           element$iv$iv
        //    71: astore          it
        //    73: aload_1         /* keys */
        //    74: aload           it
        //    76: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    81: invokeinterface java/util/Set.contains:(Ljava/lang/Object;)Z
        //    86: ifeq            126
        //    89: aload           it
        //    91: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    96: checkcast       Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo;
        //    99: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo.getLevel:()Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;
        //   102: aload_0         /* this */
        //   103: getfield        net/ndrei/teslacorelib/tileentities/SyncTileEntity.containerRefCount:I
        //   106: ifle            113
        //   109: iconst_1       
        //   110: goto            114
        //   113: iconst_0       
        //   114: iconst_1       
        //   115: iconst_0       
        //   116: invokevirtual   net/ndrei/teslacorelib/inventory/SyncProviderLevel.shouldSync:(ZZZ)Z
        //   119: ifeq            126
        //   122: iconst_1       
        //   123: goto            127
        //   126: iconst_0       
        //   127: ifeq            152
        //   130: aload           destination$iv$iv
        //   132: aload           element$iv$iv
        //   134: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   139: aload           element$iv$iv
        //   141: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   146: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   151: pop            
        //   152: goto            47
        //   155: aload           destination$iv$iv
        //   157: nop            
        //   158: astore          14
        //   160: aload           12
        //   162: aload           13
        //   164: aload           14
        //   166: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity.writeSyncParts:(Lnet/minecraft/nbt/NBTTagCompound;Ljava/util/Map;)Lnet/minecraft/nbt/NBTTagCompound;
        //   169: areturn        
        //    Signature:
        //  (Ljava/util/Set<Ljava/lang/String;>;)Lnet/minecraft/nbt/NBTTagCompound;
        //    StackMapTable: 00 07 FF 00 2F 00 0E 07 00 02 07 00 BD 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 00 00 00 00 00 07 00 02 07 00 C3 00 00 FF 00 41 00 0E 07 00 02 07 00 BD 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 07 00 CF 07 00 CF 00 00 00 07 00 02 07 00 C3 00 01 07 00 D8 FF 00 00 00 0E 07 00 02 07 00 BD 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 07 00 CF 07 00 CF 00 00 00 07 00 02 07 00 C3 00 02 07 00 D8 01 0B 40 01 18 FF 00 02 00 0E 07 00 02 07 00 BD 07 00 9D 07 00 9D 07 00 9D 07 00 9D 07 00 C5 00 00 00 00 00 07 00 02 07 00 C3 00 00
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
    
    private final NBTTagCompound writeSyncParts(@NotNull final NBTTagCompound $receiver, final Map<String, SyncPartInfo> parts) {
        final NBTTagCompound nbt = $receiver;
        parts.forEach((BiConsumer<? super String, ? super SyncPartInfo>)new BiConsumer<String, SyncPartInfo>(nbt) {
            @Override
            public final void accept(@NotNull final String key, @NotNull final SyncPartInfo part) {
                Intrinsics.checkParameterIsNotNull((Object)key, "key");
                Intrinsics.checkParameterIsNotNull((Object)part, "part");
                final NBTBase tag = (NBTBase)part.getWriter().invoke();
                if (tag != null) {
                    this.$nbt.func_74782_a(key, (NBTBase)part.getWriter().invoke());
                }
            }
        });
        return $receiver;
    }
    
    @NotNull
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound func_189517_E_ = super.func_189517_E_();
        final NBTTagCompound compound;
        final NBTTagCompound it = compound = func_189517_E_;
        Intrinsics.checkExpressionValueIsNotNull((Object)compound, "it");
        this.func_189515_b(compound);
        final NBTTagCompound nbtTagCompound = func_189517_E_;
        Intrinsics.checkExpressionValueIsNotNull((Object)nbtTagCompound, "super.getUpdateTag().als\u2026this.writeToNBT(it)\n    }");
        return nbtTagCompound;
    }
    
    @NotNull
    public final NBTTagCompound setupSpecialNBTMessage(@Nullable final String messageType) {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74768_a("__tetId", this.entityTypeId);
        if (messageType != null && messageType.length() > 0) {
            compound.func_74778_a("__messageType", messageType);
        }
        return compound;
    }
    
    protected final void forceSync() {
        if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
            this.syncTick = 20;
        }
    }
    
    protected final void partialSync(@NotNull final String key, final boolean markDirty) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        final World func_145831_w = this.func_145831_w();
        if (func_145831_w != null) {
            if (!func_145831_w.field_72995_K && key.length() > 0) {
                this.syncKeys.add(key);
            }
        }
        if (markDirty) {
            final World func_145831_w2 = this.func_145831_w();
            if (func_145831_w2 != null) {
                func_145831_w2.func_175646_b(this.field_174879_c, (TileEntity)this);
            }
        }
        this.onSyncPartUpdated(key);
    }
    
    protected void onSyncPartUpdated(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
    }
    
    @SideOnly(Side.CLIENT)
    protected void onSyncPartSynced(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
    }
    
    @Nullable
    public final SimpleNBTMessage handleServerMessage(@NotNull final SimpleNBTMessage message) {
        Intrinsics.checkParameterIsNotNull((Object)message, "message");
        final NBTTagCompound compound = message.getCompound();
        if (compound != null) {
            final int tetId = compound.func_74762_e("__tetId");
            if (tetId == this.entityTypeId) {
                if (compound.func_150297_b("__messageType", 8)) {
                    final String func_74779_i;
                    final String messageType = func_74779_i = compound.func_74779_i("__messageType");
                    Intrinsics.checkExpressionValueIsNotNull((Object)func_74779_i, "messageType");
                    return this.processServerMessage(func_74779_i, compound);
                }
                this.processServerMessage(compound);
            }
            else {
                TeslaCoreLib.INSTANCE.getLogger().info("Unknown message for __tetId: " + tetId + " : " + compound.toString());
            }
        }
        return null;
    }
    
    @Nullable
    public final SimpleNBTMessage handleClientMessage(@Nullable final EntityPlayerMP player, @NotNull final SimpleNBTMessage message) {
        Intrinsics.checkParameterIsNotNull((Object)message, "message");
        final NBTTagCompound compound = message.getCompound();
        if (compound != null) {
            final int tetId = compound.func_74762_e("__tetId");
            if (tetId == this.entityTypeId) {
                if (compound.func_150297_b("__messageType", 8)) {
                    final String messageType = compound.func_74779_i("__messageType");
                    return this.processClientMessage(messageType, player, compound);
                }
            }
            else {
                TeslaCoreLib.INSTANCE.getLogger().info("Unknown message for __tetId: " + tetId + " : " + compound.toString());
            }
        }
        return null;
    }
    
    protected final void processServerMessage(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        this.func_145839_a(compound);
    }
    
    private final void testSync() {
        if (this.syncTick >= 20) {
            TeslaCoreLib.INSTANCE.getNetwork().send((IMessage)new SimpleNBTMessage(this, this.writeToNBT()));
            this.syncTick = 0;
            this.syncKeys.clear();
        }
        if (this.syncKeys.size() > 0) {
            final Set set = CollectionsKt.toSet((Iterable)this.syncKeys);
            final NBTTagCompound nbt = this.writePartialNBT(set);
            final Set func_150296_c = nbt.func_150296_c();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_150296_c, "nbt.keySet");
            final Iterable $receiver$iv = func_150296_c;
            boolean b = false;
            Label_0192: {
                if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                    b = false;
                }
                else {
                    for (final Object element$iv : $receiver$iv) {
                        final String s;
                        final String it = s = (String)element$iv;
                        Intrinsics.checkExpressionValueIsNotNull((Object)s, "it");
                        if (!StringsKt.startsWith$default(s, "__", false, 2, (Object)null)) {
                            b = true;
                            break Label_0192;
                        }
                    }
                    b = false;
                }
            }
            if (b) {
                TeslaCoreLib.INSTANCE.getNetwork().send((IMessage)new SimpleNBTMessage(this, nbt));
            }
            this.syncKeys.clear();
        }
    }
    
    @Nullable
    protected SimpleNBTMessage processServerMessage(@NotNull final String messageType, @NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)messageType, "messageType");
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        if (Intrinsics.areEqual((Object)messageType, (Object)"PARTIAL_SYNC")) {
            this.readSyncParts(compound);
        }
        return null;
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @Nullable final EntityPlayerMP player, @NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        return this.processClientMessage(messageType, compound);
    }
    
    @Nullable
    protected SimpleNBTMessage processClientMessage(@Nullable final String messageType, @NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        return null;
    }
    
    public final void sendToServer(@NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        TeslaCoreLib.INSTANCE.getNetwork().sendToServer((IMessage)new SimpleNBTMessage(this, compound));
    }
    
    private final <TT extends NBTBase> Function1<NBTBase, Unit> makeReader(@NotNull final Consumer<TT> $receiver, final String key) {
        Intrinsics.needClassReification();
        return (Function1<NBTBase, Unit>)new SyncTileEntity$makeReader.SyncTileEntity$makeReader$1((Consumer)$receiver, key);
    }
    
    private final <TT extends NBTBase> Function0<NBTBase> makeWriter(@NotNull final Supplier<TT> $receiver) {
        return (Function0<NBTBase>)new SyncTileEntity$makeWriter.SyncTileEntity$makeWriter$1((Supplier)$receiver);
    }
    
    protected final void registerSyncPart(@NotNull final String key, final int nbtType, @NotNull final Function1<? super NBTBase, Unit> reader, @NotNull final Function0<? extends NBTBase> writer, @NotNull final SyncProviderLevel level) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        Intrinsics.checkParameterIsNotNull((Object)reader, "reader");
        Intrinsics.checkParameterIsNotNull((Object)writer, "writer");
        Intrinsics.checkParameterIsNotNull((Object)level, "level");
        this.syncParts.putIfAbsent(key, new SyncPartInfo(level, nbtType, reader, writer));
    }
    
    protected final void registerSyncIntPart(@NotNull final String key, @NotNull final Consumer<NBTTagInt> reader, @NotNull final Supplier<NBTTagInt> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: iconst_3       
        //    32: aload_0         /* this */
        //    33: aload_2         /* reader */
        //    34: astore          6
        //    36: astore          5
        //    38: istore          10
        //    40: astore          9
        //    42: astore          8
        //    44: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncIntPart$$inlined$makeReader$1;
        //    47: dup            
        //    48: aload           $receiver$iv
        //    50: aload_1         /* key */
        //    51: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncIntPart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    54: checkcast       Lkotlin/jvm/functions/Function1;
        //    57: astore          11
        //    59: aload           8
        //    61: aload           9
        //    63: iload           10
        //    65: aload           11
        //    67: aload_0         /* this */
        //    68: aload_3         /* writer */
        //    69: astore          6
        //    71: astore          5
        //    73: astore          11
        //    75: istore          10
        //    77: astore          9
        //    79: astore          8
        //    81: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    84: dup            
        //    85: aload           $receiver$iv
        //    87: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    90: checkcast       Lkotlin/jvm/functions/Function0;
        //    93: astore          12
        //    95: aload           8
        //    97: aload           9
        //    99: iload           10
        //   101: aload           11
        //   103: aload           12
        //   105: aload           level
        //   107: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   110: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagInt;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagInt;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncBytePart(@NotNull final String key, @NotNull final Consumer<NBTTagByte> reader, @NotNull final Supplier<NBTTagByte> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: iconst_1       
        //    32: aload_0         /* this */
        //    33: aload_2         /* reader */
        //    34: astore          6
        //    36: astore          5
        //    38: istore          10
        //    40: astore          9
        //    42: astore          8
        //    44: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncBytePart$$inlined$makeReader$1;
        //    47: dup            
        //    48: aload           $receiver$iv
        //    50: aload_1         /* key */
        //    51: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncBytePart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    54: checkcast       Lkotlin/jvm/functions/Function1;
        //    57: astore          11
        //    59: aload           8
        //    61: aload           9
        //    63: iload           10
        //    65: aload           11
        //    67: aload_0         /* this */
        //    68: aload_3         /* writer */
        //    69: astore          6
        //    71: astore          5
        //    73: astore          11
        //    75: istore          10
        //    77: astore          9
        //    79: astore          8
        //    81: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    84: dup            
        //    85: aload           $receiver$iv
        //    87: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    90: checkcast       Lkotlin/jvm/functions/Function0;
        //    93: astore          12
        //    95: aload           8
        //    97: aload           9
        //    99: iload           10
        //   101: aload           11
        //   103: aload           12
        //   105: aload           level
        //   107: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   110: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagByte;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagByte;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncStringPart(@NotNull final String key, @NotNull final Consumer<NBTTagString> reader, @NotNull final Supplier<NBTTagString> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: bipush          8
        //    33: aload_0         /* this */
        //    34: aload_2         /* reader */
        //    35: astore          6
        //    37: astore          5
        //    39: istore          10
        //    41: astore          9
        //    43: astore          8
        //    45: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncStringPart$$inlined$makeReader$1;
        //    48: dup            
        //    49: aload           $receiver$iv
        //    51: aload_1         /* key */
        //    52: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncStringPart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    55: checkcast       Lkotlin/jvm/functions/Function1;
        //    58: astore          11
        //    60: aload           8
        //    62: aload           9
        //    64: iload           10
        //    66: aload           11
        //    68: aload_0         /* this */
        //    69: aload_3         /* writer */
        //    70: astore          6
        //    72: astore          5
        //    74: astore          11
        //    76: istore          10
        //    78: astore          9
        //    80: astore          8
        //    82: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    85: dup            
        //    86: aload           $receiver$iv
        //    88: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    91: checkcast       Lkotlin/jvm/functions/Function0;
        //    94: astore          12
        //    96: aload           8
        //    98: aload           9
        //   100: iload           10
        //   102: aload           11
        //   104: aload           12
        //   106: aload           level
        //   108: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   111: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagString;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagString;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncFloatPart(@NotNull final String key, @NotNull final Consumer<NBTTagFloat> reader, @NotNull final Supplier<NBTTagFloat> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: iconst_5       
        //    32: aload_0         /* this */
        //    33: aload_2         /* reader */
        //    34: astore          6
        //    36: astore          5
        //    38: istore          10
        //    40: astore          9
        //    42: astore          8
        //    44: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncFloatPart$$inlined$makeReader$1;
        //    47: dup            
        //    48: aload           $receiver$iv
        //    50: aload_1         /* key */
        //    51: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncFloatPart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    54: checkcast       Lkotlin/jvm/functions/Function1;
        //    57: astore          11
        //    59: aload           8
        //    61: aload           9
        //    63: iload           10
        //    65: aload           11
        //    67: aload_0         /* this */
        //    68: aload_3         /* writer */
        //    69: astore          6
        //    71: astore          5
        //    73: astore          11
        //    75: istore          10
        //    77: astore          9
        //    79: astore          8
        //    81: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    84: dup            
        //    85: aload           $receiver$iv
        //    87: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    90: checkcast       Lkotlin/jvm/functions/Function0;
        //    93: astore          12
        //    95: aload           8
        //    97: aload           9
        //    99: iload           10
        //   101: aload           11
        //   103: aload           12
        //   105: aload           level
        //   107: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   110: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagFloat;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagFloat;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncTagPart(@NotNull final String key, @NotNull final Consumer<NBTTagCompound> reader, @NotNull final Supplier<NBTTagCompound> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: bipush          10
        //    33: aload_0         /* this */
        //    34: aload_2         /* reader */
        //    35: astore          6
        //    37: astore          5
        //    39: istore          10
        //    41: astore          9
        //    43: astore          8
        //    45: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$$inlined$makeReader$1;
        //    48: dup            
        //    49: aload           $receiver$iv
        //    51: aload_1         /* key */
        //    52: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    55: checkcast       Lkotlin/jvm/functions/Function1;
        //    58: astore          11
        //    60: aload           8
        //    62: aload           9
        //    64: iload           10
        //    66: aload           11
        //    68: aload_0         /* this */
        //    69: aload_3         /* writer */
        //    70: astore          6
        //    72: astore          5
        //    74: astore          11
        //    76: istore          10
        //    78: astore          9
        //    80: astore          8
        //    82: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    85: dup            
        //    86: aload           $receiver$iv
        //    88: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    91: checkcast       Lkotlin/jvm/functions/Function0;
        //    94: astore          12
        //    96: aload           8
        //    98: aload           9
        //   100: iload           10
        //   102: aload           11
        //   104: aload           12
        //   106: aload           level
        //   108: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   111: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagCompound;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagCompound;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncTagPart(@NotNull final String key, @NotNull final INBTSerializable<NBTTagCompound> thing, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* thing */
        //     8: ldc_w           "thing"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* level */
        //    15: ldc_w           "level"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload_0         /* this */
        //    22: aload_1         /* key */
        //    23: bipush          10
        //    25: aload_0         /* this */
        //    26: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$1;
        //    29: dup            
        //    30: aload_2         /* thing */
        //    31: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$1.<init>:(Lnet/minecraftforge/common/util/INBTSerializable;)V
        //    34: checkcast       Ljava/util/function/Consumer;
        //    37: astore          5
        //    39: astore          4
        //    41: istore          9
        //    43: astore          8
        //    45: astore          7
        //    47: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$$inlined$makeReader$2;
        //    50: dup            
        //    51: aload           $receiver$iv
        //    53: aload_1         /* key */
        //    54: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$$inlined$makeReader$2.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    57: checkcast       Lkotlin/jvm/functions/Function1;
        //    60: astore          10
        //    62: aload           7
        //    64: aload           8
        //    66: iload           9
        //    68: aload           10
        //    70: aload_0         /* this */
        //    71: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$2;
        //    74: dup            
        //    75: aload_2         /* thing */
        //    76: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncTagPart$2.<init>:(Lnet/minecraftforge/common/util/INBTSerializable;)V
        //    79: checkcast       Ljava/util/function/Supplier;
        //    82: astore          5
        //    84: astore          4
        //    86: astore          10
        //    88: istore          9
        //    90: astore          8
        //    92: astore          7
        //    94: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    97: dup            
        //    98: aload           $receiver$iv
        //   100: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //   103: checkcast       Lkotlin/jvm/functions/Function0;
        //   106: astore          11
        //   108: aload           7
        //   110: aload           8
        //   112: iload           9
        //   114: aload           10
        //   116: aload           11
        //   118: aload_3         /* level */
        //   119: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   122: return         
        //    Signature:
        //  (Ljava/lang/String;Lnet/minecraftforge/common/util/INBTSerializable<Lnet/minecraft/nbt/NBTTagCompound;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncListPart(@NotNull final String key, @NotNull final Consumer<NBTTagList> reader, @NotNull final Supplier<NBTTagList> writer, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* reader */
        //     8: ldc_w           "reader"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* writer */
        //    15: ldc_w           "writer"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload           level
        //    23: ldc_w           "level"
        //    26: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    29: aload_0         /* this */
        //    30: aload_1         /* key */
        //    31: bipush          9
        //    33: aload_0         /* this */
        //    34: aload_2         /* reader */
        //    35: astore          6
        //    37: astore          5
        //    39: istore          10
        //    41: astore          9
        //    43: astore          8
        //    45: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$$inlined$makeReader$1;
        //    48: dup            
        //    49: aload           $receiver$iv
        //    51: aload_1         /* key */
        //    52: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$$inlined$makeReader$1.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    55: checkcast       Lkotlin/jvm/functions/Function1;
        //    58: astore          11
        //    60: aload           8
        //    62: aload           9
        //    64: iload           10
        //    66: aload           11
        //    68: aload_0         /* this */
        //    69: aload_3         /* writer */
        //    70: astore          6
        //    72: astore          5
        //    74: astore          11
        //    76: istore          10
        //    78: astore          9
        //    80: astore          8
        //    82: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    85: dup            
        //    86: aload           $receiver$iv
        //    88: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //    91: checkcast       Lkotlin/jvm/functions/Function0;
        //    94: astore          12
        //    96: aload           8
        //    98: aload           9
        //   100: iload           10
        //   102: aload           11
        //   104: aload           12
        //   106: aload           level
        //   108: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   111: return         
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/function/Consumer<Lnet/minecraft/nbt/NBTTagList;>;Ljava/util/function/Supplier<Lnet/minecraft/nbt/NBTTagList;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void registerSyncListPart(@NotNull final String key, @NotNull final INBTSerializable<NBTTagList> thing, @NotNull final SyncProviderLevel level) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "key"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* thing */
        //     8: ldc_w           "thing"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* level */
        //    15: ldc_w           "level"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: aload_0         /* this */
        //    22: aload_1         /* key */
        //    23: bipush          9
        //    25: aload_0         /* this */
        //    26: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$1;
        //    29: dup            
        //    30: aload_2         /* thing */
        //    31: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$1.<init>:(Lnet/minecraftforge/common/util/INBTSerializable;)V
        //    34: checkcast       Ljava/util/function/Consumer;
        //    37: astore          5
        //    39: astore          4
        //    41: istore          9
        //    43: astore          8
        //    45: astore          7
        //    47: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$$inlined$makeReader$2;
        //    50: dup            
        //    51: aload           $receiver$iv
        //    53: aload_1         /* key */
        //    54: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$$inlined$makeReader$2.<init>:(Ljava/util/function/Consumer;Ljava/lang/String;)V
        //    57: checkcast       Lkotlin/jvm/functions/Function1;
        //    60: astore          10
        //    62: aload           7
        //    64: aload           8
        //    66: iload           9
        //    68: aload           10
        //    70: aload_0         /* this */
        //    71: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$2;
        //    74: dup            
        //    75: aload_2         /* thing */
        //    76: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$registerSyncListPart$2.<init>:(Lnet/minecraftforge/common/util/INBTSerializable;)V
        //    79: checkcast       Ljava/util/function/Supplier;
        //    82: astore          5
        //    84: astore          4
        //    86: astore          10
        //    88: istore          9
        //    90: astore          8
        //    92: astore          7
        //    94: new             Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1;
        //    97: dup            
        //    98: aload           $receiver$iv
        //   100: invokespecial   net/ndrei/teslacorelib/tileentities/SyncTileEntity$makeWriter$1.<init>:(Ljava/util/function/Supplier;)V
        //   103: checkcast       Lkotlin/jvm/functions/Function0;
        //   106: astore          11
        //   108: aload           7
        //   110: aload           8
        //   112: iload           9
        //   114: aload           10
        //   116: aload           11
        //   118: aload_3         /* level */
        //   119: invokevirtual   net/ndrei/teslacorelib/tileentities/SyncTileEntity.registerSyncPart:(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
        //   122: return         
        //    Signature:
        //  (Ljava/lang/String;Lnet/minecraftforge/common/util/INBTSerializable<Lnet/minecraft/nbt/NBTTagList;>;Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;)V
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
    
    protected final void notifyNeighbours() {
        if (this.func_145831_w() != null) {
            this.func_145831_w().func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
        }
    }
    
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            this.testSync();
        }
    }
    
    public SyncTileEntity(final int entityTypeId) {
        this.entityTypeId = entityTypeId;
        this.syncTick = 20;
        this.syncKeys = new LinkedHashSet<String>();
        this.syncParts = new LinkedHashMap<String, SyncPartInfo>();
    }
    
    public SyncTileEntity() {
        this(0, 1, null);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b¢\u0006\u0002\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$SyncPartInfo;", "", "level", "Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;", "nbtType", "", "reader", "Lkotlin/Function1;", "Lnet/minecraft/nbt/NBTBase;", "", "writer", "Lkotlin/Function0;", "(Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getLevel", "()Lnet/ndrei/teslacorelib/inventory/SyncProviderLevel;", "getNbtType", "()I", "getReader", "()Lkotlin/jvm/functions/Function1;", "getWriter", "()Lkotlin/jvm/functions/Function0;", "tesla-core-lib" })
    private static final class SyncPartInfo
    {
        @NotNull
        private final SyncProviderLevel level;
        private final int nbtType;
        @NotNull
        private final Function1<NBTBase, Unit> reader;
        @NotNull
        private final Function0<NBTBase> writer;
        
        @NotNull
        public final SyncProviderLevel getLevel() {
            return this.level;
        }
        
        public final int getNbtType() {
            return this.nbtType;
        }
        
        @NotNull
        public final Function1<NBTBase, Unit> getReader() {
            return this.reader;
        }
        
        @NotNull
        public final Function0<NBTBase> getWriter() {
            return this.writer;
        }
        
        public SyncPartInfo(@NotNull final SyncProviderLevel level, final int nbtType, @NotNull final Function1<? super NBTBase, Unit> reader, @NotNull final Function0<? extends NBTBase> writer) {
            Intrinsics.checkParameterIsNotNull((Object)level, "level");
            Intrinsics.checkParameterIsNotNull((Object)reader, "reader");
            Intrinsics.checkParameterIsNotNull((Object)writer, "writer");
            this.level = level;
            this.nbtType = nbtType;
            this.reader = (Function1<NBTBase, Unit>)reader;
            this.writer = (Function0<NBTBase>)writer;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/SyncTileEntity$Companion;", "", "()V", "SYNC_ON_TICK", "", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
