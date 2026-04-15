// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.tileentities;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.ndrei.teslacorelib.capabilities.inventory.SidedItemHandlerConfig;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import net.ndrei.teslacorelib.energy.EnergySystemFactory;
import net.minecraft.util.EnumFacing;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraftforge.common.util.INBTSerializable;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.IItemHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.items.ItemStackHandler;
import net.ndrei.teslacorelib.inventory.EnergyStorage;
import kotlin.Metadata;
import net.ndrei.teslacorelib.gui.IGeneratorInfoProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u000f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u001d\u001a\u00020\tH$J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0014J\b\u0010!\u001a\u00020\u001fH\u0014J\b\u0010\"\u001a\u00020\u001fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000b¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/ElectricGenerator;", "Lnet/ndrei/teslacorelib/tileentities/ElectricTileEntity;", "Lnet/ndrei/teslacorelib/gui/IGeneratorInfoProvider;", "typeId", "", "(I)V", "chargePadItems", "Lnet/minecraftforge/items/ItemStackHandler;", "energyFillRate", "", "getEnergyFillRate", "()J", "energyInputRate", "getEnergyInputRate", "energyOutputRate", "getEnergyOutputRate", "generatedPower", "Lnet/ndrei/teslacorelib/inventory/EnergyStorage;", "generatedPowerCapacity", "getGeneratedPowerCapacity", "generatedPowerReleaseRate", "getGeneratedPowerReleaseRate", "generatedPowerStored", "getGeneratedPowerStored", "isGeneratedPowerLostIfFull", "", "()Z", "maxEnergy", "getMaxEnergy", "consumeFuel", "fuelConsumed", "", "initializeInventories", "processImmediateInventories", "protectedUpdate", "Companion", "tesla-core-lib" })
public abstract class ElectricGenerator extends ElectricTileEntity implements IGeneratorInfoProvider
{
    private EnergyStorage generatedPower;
    private ItemStackHandler chargePadItems;
    @NotNull
    protected static final String SYNC_GENERATED_ENERGY = "generated_energy";
    @NotNull
    protected static final String SYNC_CHARGE_PAD_ITEMS = "inv_charge_pad";
    public static final Companion Companion;
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.chargePadItems = (ItemStackHandler)new ElectricGenerator$initializeInventories.ElectricGenerator$initializeInventories$1(this, 2);
        final ItemStackHandler chargePadItems = this.chargePadItems;
        if (chargePadItems == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chargePadItems");
        }
        super.addInventory((IItemHandler)new ElectricGenerator$initializeInventories.ElectricGenerator$initializeInventories$2(this, (IItemHandler)chargePadItems, EnumDyeColor.BROWN, "teslacorelib:Charge Pad", Integer.valueOf(-10), new BoundingRectangle(34, 34, 18, 36)));
        final ItemStackHandler chargePadItems2 = this.chargePadItems;
        if (chargePadItems2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chargePadItems");
        }
        super.addInventoryToStorage(chargePadItems2, "inv_charge_pad");
        this.generatedPower = (EnergyStorage)new ElectricGenerator$initializeInventories.ElectricGenerator$initializeInventories$3(this, 0L, 0L, 0L);
        final String key = "generated_energy";
        final EnergyStorage generatedPower = this.generatedPower;
        if (generatedPower == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        this.registerSyncTagPart(key, (INBTSerializable<NBTTagCompound>)generatedPower, SyncProviderLevel.GUI);
    }
    
    @Override
    protected long getMaxEnergy() {
        return 100000L;
    }
    
    @Override
    protected long getEnergyInputRate() {
        return 0L;
    }
    
    @Override
    protected long getEnergyOutputRate() {
        return 80L;
    }
    
    protected long getEnergyFillRate() {
        return 160L;
    }
    
    @Override
    public final long getGeneratedPowerCapacity() {
        final EnergyStorage generatedPower = this.generatedPower;
        if (generatedPower == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        return generatedPower.getCapacity();
    }
    
    @Override
    public final long getGeneratedPowerStored() {
        final EnergyStorage generatedPower = this.generatedPower;
        if (generatedPower == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        return generatedPower.getStored();
    }
    
    @Override
    public final long getGeneratedPowerReleaseRate() {
        final EnergyStorage generatedPower = this.generatedPower;
        if (generatedPower == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        return generatedPower.getEnergyOutputRate();
    }
    
    protected abstract long consumeFuel();
    
    protected void fuelConsumed() {
    }
    
    protected final boolean isGeneratedPowerLostIfFull() {
        return true;
    }
    
    public void protectedUpdate() {
        final EnergyStorage generatedPower = this.generatedPower;
        if (generatedPower == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        if (!generatedPower.isEmpty()) {
            final EnergyStorage generatedPower2 = this.generatedPower;
            if (generatedPower2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
            }
            final EnergyStorage generatedPower3 = this.generatedPower;
            if (generatedPower3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
            }
            final long power = generatedPower2.takePower(generatedPower3.getEnergyOutputRate(), !this.isGeneratedPowerLostIfFull());
            final long consumed = this.getEnergyStorage().givePower(power);
            if (consumed > 0L && this.isGeneratedPowerLostIfFull()) {
                final EnergyStorage generatedPower4 = this.generatedPower;
                if (generatedPower4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
                }
                generatedPower4.takePower(consumed);
            }
            final EnergyStorage generatedPower5 = this.generatedPower;
            if (generatedPower5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
            }
            if (generatedPower5.isEmpty()) {
                this.fuelConsumed();
            }
        }
        final EnergyStorage generatedPower6 = this.generatedPower;
        if (generatedPower6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
        }
        if (generatedPower6.isEmpty() && !this.getEnergyStorage().isFull() && !this.func_145831_w().field_72995_K) {
            final EnergyStorage generatedPower7 = this.generatedPower;
            if (generatedPower7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
            }
            generatedPower7.setCapacity(0L);
            final long power = this.consumeFuel();
            if (power > 0L) {
                final EnergyStorage generatedPower8 = this.generatedPower;
                if (generatedPower8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
                }
                generatedPower8.setCapacity(power);
                final EnergyStorage generatedPower9 = this.generatedPower;
                if (generatedPower9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
                }
                generatedPower9.setEnergyOutputRate(this.getEnergyFillRate());
                final EnergyStorage generatedPower10 = this.generatedPower;
                if (generatedPower10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("generatedPower");
                }
                generatedPower10.givePower(power);
            }
        }
        if (!this.getEnergyStorage().isEmpty() && !this.field_145850_b.field_72995_K) {
            final List consumers = new ArrayList();
            final SidedItemHandlerConfig sideConfig = this.getSideConfig();
            final EnumDyeColor color = this.getEnergyStorage().getColor();
            if (color == null) {
                Intrinsics.throwNpe();
            }
            final List powerSides = sideConfig.getSidesForColor(color);
            if (!powerSides.isEmpty()) {
                final BlockPos pos = this.func_174877_v();
                final EnumFacing facing = this.getFacing();
                for (final EnumFacing side : powerSides) {
                    EnumFacing oriented = this.orientFacing(side);
                    if (oriented != EnumFacing.DOWN && oriented != EnumFacing.UP && (facing == EnumFacing.EAST || facing == EnumFacing.WEST)) {
                        final EnumFacing func_176734_d = oriented.func_176734_d();
                        Intrinsics.checkExpressionValueIsNotNull((Object)func_176734_d, "oriented.opposite");
                        oriented = func_176734_d;
                    }
                    final TileEntity func_175625_s = this.func_145831_w().func_175625_s(pos.func_177972_a(oriented));
                    if (func_175625_s != null) {
                        final TileEntity entity = func_175625_s;
                        final EnergySystemFactory instance = EnergySystemFactory.INSTANCE;
                        final TileEntity te = entity;
                        Intrinsics.checkExpressionValueIsNotNull((Object)te, "entity");
                        final EnumFacing func_176734_d2 = oriented.func_176734_d();
                        Intrinsics.checkExpressionValueIsNotNull((Object)func_176734_d2, "oriented.opposite");
                        final IGenericEnergyStorage wrapTileEntity = instance.wrapTileEntity(te, func_176734_d2);
                        if (wrapTileEntity == null) {
                            continue;
                        }
                        final IGenericEnergyStorage wrapper = wrapTileEntity;
                        consumers.add(wrapper);
                    }
                }
            }
            if (consumers.size() > 0) {
                long total = this.getEnergyStorage().getEnergyOutputRate();
                total = this.getEnergyStorage().takePower(total, true);
                long totalConsumed = 0L;
                int consumerCount = consumers.size();
                for (final IGenericEnergyStorage consumer : consumers) {
                    final long perConsumer = total / consumerCount;
                    --consumerCount;
                    if (perConsumer > 0L) {
                        final long consumed2 = consumer.givePower(perConsumer, false);
                        if (consumed2 <= 0L) {
                            continue;
                        }
                        totalConsumed += consumed2;
                    }
                }
                if (totalConsumed > 0L) {
                    this.getEnergyStorage().takePower(totalConsumed);
                }
            }
        }
    }
    
    @Override
    protected void processImmediateInventories() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   net/ndrei/teslacorelib/tileentities/ElectricTileEntity.processImmediateInventories:()V
        //     4: iconst_0       
        //     5: istore_1       
        //     6: iconst_1       
        //     7: istore_2       
        //     8: iload_1        
        //     9: iload_2        
        //    10: if_icmpgt       125
        //    13: aload_0         /* this */
        //    14: getfield        net/ndrei/teslacorelib/tileentities/ElectricGenerator.chargePadItems:Lnet/minecraftforge/items/ItemStackHandler;
        //    17: dup            
        //    18: ifnonnull       26
        //    21: ldc             "chargePadItems"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    26: iload_1         /* index */
        //    27: invokevirtual   net/minecraftforge/items/ItemStackHandler.getStackInSlot:(I)Lnet/minecraft/item/ItemStack;
        //    30: astore_3        /* stack */
        //    31: aload_3         /* stack */
        //    32: dup            
        //    33: ldc_w           "stack"
        //    36: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    39: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //    42: ifeq            48
        //    45: goto            119
        //    48: aload_0         /* this */
        //    49: invokevirtual   net/ndrei/teslacorelib/tileentities/ElectricGenerator.getEnergyStorage:()Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //    52: aload_0         /* this */
        //    53: invokevirtual   net/ndrei/teslacorelib/tileentities/ElectricGenerator.getEnergyStorage:()Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //    56: invokevirtual   net/ndrei/teslacorelib/inventory/EnergyStorage.getEnergyOutputRate:()J
        //    59: iconst_1       
        //    60: invokevirtual   net/ndrei/teslacorelib/inventory/EnergyStorage.takePower:(JZ)J
        //    63: lstore          available
        //    65: lload           available
        //    67: lconst_0       
        //    68: lcmp           
        //    69: ifne            75
        //    72: goto            125
        //    75: getstatic       net/ndrei/teslacorelib/energy/EnergySystemFactory.INSTANCE:Lnet/ndrei/teslacorelib/energy/EnergySystemFactory;
        //    78: aload_3         /* stack */
        //    79: invokevirtual   net/ndrei/teslacorelib/energy/EnergySystemFactory.wrapItemStack:(Lnet/minecraft/item/ItemStack;)Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;
        //    82: astore          wrapper
        //    84: aload           wrapper
        //    86: ifnull          119
        //    89: aload           wrapper
        //    91: lload           available
        //    93: iconst_0       
        //    94: invokeinterface net/modcrafters/mclib/energy/IGenericEnergyStorage.givePower:(JZ)J
        //    99: lstore          consumed
        //   101: lload           consumed
        //   103: lconst_0       
        //   104: lcmp           
        //   105: ifle            119
        //   108: aload_0         /* this */
        //   109: invokevirtual   net/ndrei/teslacorelib/tileentities/ElectricGenerator.getEnergyStorage:()Lnet/ndrei/teslacorelib/inventory/EnergyStorage;
        //   112: lload           consumed
        //   114: iconst_0       
        //   115: invokevirtual   net/ndrei/teslacorelib/inventory/EnergyStorage.takePower:(JZ)J
        //   118: pop2           
        //   119: iinc            index, 1
        //   122: goto            8
        //   125: return         
        //    StackMapTable: 00 06 FD 00 08 01 01 51 07 00 4E FC 00 15 07 01 5C FC 00 1A 04 FA 00 2B FA 00 05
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
    
    protected ElectricGenerator(final int typeId) {
        super(typeId);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/ElectricGenerator$Companion;", "", "()V", "SYNC_CHARGE_PAD_ITEMS", "", "SYNC_GENERATED_ENERGY", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
