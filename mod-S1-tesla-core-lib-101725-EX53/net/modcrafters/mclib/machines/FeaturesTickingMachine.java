// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.machines;

import java.util.LinkedHashSet;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.modcrafters.mclib._magic_nbtKt;
import net.minecraft.nbt.NBTBase;
import net.minecraft.network.Packet;
import net.minecraft.world.WorldServer;
import java.util.Collection;
import net.minecraft.nbt.NBTTagCompound;
import net.modcrafters.mclib.features.implementations.FeatureWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.Metadata;
import net.minecraft.util.ITickable;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0004J\b\u0010\u000f\u001a\u00020\rH\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\rR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lnet/modcrafters/mclib/machines/FeaturesTickingMachine;", "Lnet/modcrafters/mclib/machines/FeaturesMachines;", "Lnet/minecraft/util/ITickable;", "()V", "dirtyFeatures", "", "", "findDirtyFeatures", "", "Lnet/modcrafters/mclib/features/implementations/FeatureWrapper;", "getFeaturesUpdatePacket", "Lnet/minecraft/nbt/NBTTagCompound;", "handleFeatureChanged", "", "featureKey", "innerUpdate", "sendSyncPacket", "", "update", "tesla-core-lib" })
public abstract class FeaturesTickingMachine extends FeaturesMachines implements ITickable
{
    private final Set<String> dirtyFeatures;
    
    @Override
    protected final void handleFeatureChanged(@NotNull final String featureKey) {
        Intrinsics.checkParameterIsNotNull((Object)featureKey, "featureKey");
        this.dirtyFeatures.add(featureKey);
    }
    
    private final List<FeatureWrapper> findDirtyFeatures() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/modcrafters/mclib/machines/FeaturesTickingMachine.dirtyFeatures:Ljava/util/Set;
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
        //    65: invokevirtual   net/modcrafters/mclib/machines/FeaturesTickingMachine.getFeaturesMap:()Ljava/util/Map;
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
        //    StackMapTable: 00 04 FF 00 22 00 06 07 00 02 07 00 3A 07 00 3A 07 00 41 07 00 3A 07 00 47 00 00 FF 00 41 00 09 07 00 02 07 00 3A 07 00 3A 07 00 41 07 00 3A 07 00 47 07 00 60 07 00 60 07 00 51 00 01 07 00 5D 00 F8 00 03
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
        //     1: invokespecial   net/modcrafters/mclib/machines/FeaturesTickingMachine.findDirtyFeatures:()Ljava/util/List;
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
        //    StackMapTable: 00 02 FF 00 1A 00 05 07 00 02 07 00 3A 07 00 79 07 00 79 07 00 47 00 00 32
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
    
    private final boolean sendSyncPacket() {
        final World world = this.func_145831_w();
        if (!this.dirtyFeatures.isEmpty() && world instanceof WorldServer) {
            final NBTTagCompound nbt = this.getFeaturesUpdatePacket();
            this.dirtyFeatures.clear();
            if (nbt != null) {
                final Chunk func_175726_f = this.func_145831_w().func_175726_f(this.func_174877_v());
                Intrinsics.checkExpressionValueIsNotNull((Object)func_175726_f, "this.getWorld().getChunk(this.getPos())");
                final ChunkPos pos = func_175726_f.func_76632_l();
                final PlayerChunkMapEntry func_187301_b;
                final PlayerChunkMapEntry entry = func_187301_b = ((WorldServer)world).func_184164_w().func_187301_b(pos.field_77276_a, pos.field_77275_b);
                if (func_187301_b != null) {
                    func_187301_b.func_187267_a((Packet)new SPacketUpdateTileEntity(this.field_174879_c, 42, _magic_nbtKt.wrapInTag((NBTBase)nbt, "_sync_")));
                }
                return true;
            }
        }
        return false;
    }
    
    public final void func_73660_a() {
        this.innerUpdate();
        this.sendSyncPacket();
    }
    
    protected final void innerUpdate() {
    }
    
    public FeaturesTickingMachine() {
        this.dirtyFeatures = new LinkedHashSet<String>();
    }
}
