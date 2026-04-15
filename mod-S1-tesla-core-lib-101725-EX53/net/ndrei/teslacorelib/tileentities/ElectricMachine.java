// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.tileentities;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.energy.EnergySystemFactory;
import net.ndrei.teslacorelib.items.SpeedUpgradeTier2;
import net.ndrei.teslacorelib.items.SpeedUpgradeTier1;
import net.ndrei.teslacorelib.gui.WorkEnergyIndicatorPiece;
import kotlin.collections.CollectionsKt;
import java.util.Collection;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import java.util.List;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.ndrei.teslacorelib.inventory.SyncProviderLevel;
import net.minecraft.nbt.NBTTagCompound;
import java.util.function.Supplier;
import java.util.function.Consumer;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.IItemHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.inventory.EnergyStorage;
import net.minecraftforge.items.ItemStackHandler;
import kotlin.Metadata;
import net.ndrei.teslacorelib.gui.IWorkEnergyProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u000f\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001dH\u0014J\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030,H\u0016J\b\u0010-\u001a\u00020&H\u0014J\b\u0010.\u001a\u00020\fH$J\b\u0010/\u001a\u00020&H\u0014J\b\u00100\u001a\u00020&H\u0016J\u0012\u00101\u001a\u00020&2\b\b\u0002\u00102\u001a\u00020\u0014H\u0002J\u0010\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020\u0004H\u0002J\u0010\u00105\u001a\u00020&2\u0006\u00104\u001a\u00020\u0004H\u0002J\b\u00106\u001a\u00020\u0014H\u0016J\b\u00107\u001a\u00020\u0014H\u0016J\u0006\u00108\u001a\u00020&J\u0006\u00109\u001a\u00020&R\u0014\u0010\u0006\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\bR\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001fR\u000e\u0010$\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/ElectricMachine;", "Lnet/ndrei/teslacorelib/tileentities/ElectricTileEntity;", "Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;", "typeId", "", "(I)V", "energyForWork", "getEnergyForWork", "()I", "energyForWorkRate", "getEnergyForWorkRate", "energyForWorkRateMultiplier", "", "getEnergyForWorkRateMultiplier", "()F", "energyItems", "Lnet/minecraftforge/items/ItemStackHandler;", "finalEnergyForWork", "getFinalEnergyForWork", "hasWorkBuffer", "", "getHasWorkBuffer", "()Z", "lastWorkTicks", "minimumWorkTicks", "getMinimumWorkTicks", "workEnergy", "Lnet/ndrei/teslacorelib/inventory/EnergyStorage;", "workEnergyCapacity", "", "getWorkEnergyCapacity", "()J", "workEnergyStored", "getWorkEnergyStored", "workEnergyTick", "getWorkEnergyTick", "workTick", "discardUsedEnergyItem", "", "getEnergyRequiredForWork", "getGuiContainerPieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "initializeInventories", "performWork", "processImmediateInventories", "protectedUpdate", "resetWorkEnergyBuffer", "forDeserialization", "setLastWorkTicks", "value", "setWorkTicks", "supportsEnergyUpgrades", "supportsSpeedUpgrades", "updateWorkEnergyCapacity", "updateWorkEnergyRate", "Companion", "tesla-core-lib" })
public abstract class ElectricMachine extends ElectricTileEntity implements IWorkEnergyProvider
{
    private int lastWorkTicks;
    private int workTick;
    private ItemStackHandler energyItems;
    private EnergyStorage workEnergy;
    @NotNull
    protected static final String SYNC_ENERGY_ITEMS = "inv_energy_items";
    @NotNull
    protected static final String SYNC_WORK_ENERGY = "work_energy";
    @NotNull
    protected static final String SYNC_WORK_TICKS = "tick_work";
    @NotNull
    protected static final String SYNC_WORK_LAST_TICKS = "tick_lastWork";
    public static final Companion Companion;
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.energyItems = (ItemStackHandler)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$1(this, 2);
        final ItemStackHandler energyItems = this.energyItems;
        if (energyItems == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        super.addInventory((IItemHandler)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$2(this, (IItemHandler)energyItems, EnumDyeColor.CYAN, "teslacorelib:Energy Items", Integer.valueOf(-10), new BoundingRectangle(25, 25, 18, 54)));
        final ItemStackHandler energyItems2 = this.energyItems;
        if (energyItems2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        super.addInventoryToStorage(energyItems2, "inv_energy_items");
        this.registerSyncTagPart("work_energy", (Consumer<NBTTagCompound>)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$3(this), (Supplier<NBTTagCompound>)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$4(this), SyncProviderLevel.GUI);
        SyncTileEntity.registerSyncIntPart$default((SyncTileEntity)this, "tick_work", (Consumer)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$5(this), (Supplier)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$6(this), (SyncProviderLevel)null, 8, (Object)null);
        SyncTileEntity.registerSyncIntPart$default((SyncTileEntity)this, "tick_lastWork", (Consumer)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$7(this), (Supplier)new ElectricMachine$initializeInventories.ElectricMachine$initializeInventories$8(this), (SyncProviderLevel)null, 8, (Object)null);
    }
    
    @NotNull
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        Intrinsics.checkParameterIsNotNull((Object)container, "container");
        final List pieces = CollectionsKt.toMutableList((Collection)super.getGuiContainerPieces(container));
        pieces.add(new WorkEnergyIndicatorPiece(this, 7, 20));
        return pieces;
    }
    
    protected int getMinimumWorkTicks() {
        return 10;
    }
    
    protected int getEnergyForWork() {
        return 600;
    }
    
    protected int getEnergyForWorkRate() {
        return 20;
    }
    
    protected final float getEnergyForWorkRateMultiplier() {
        float ratio = 1.0f;
        if (this.hasAddon(SpeedUpgradeTier1.class)) {
            ratio *= 1.5f;
            if (this.hasAddon(SpeedUpgradeTier2.class)) {
                ratio *= 1.5f;
            }
        }
        return ratio;
    }
    
    public boolean supportsSpeedUpgrades() {
        return true;
    }
    
    public boolean supportsEnergyUpgrades() {
        return true;
    }
    
    @Override
    public boolean getHasWorkBuffer() {
        return this.workEnergy != null;
    }
    
    @Override
    public long getWorkEnergyCapacity() {
        final EnergyStorage workEnergy = this.workEnergy;
        return (workEnergy != null) ? workEnergy.getCapacity() : 0L;
    }
    
    @Override
    public long getWorkEnergyStored() {
        final EnergyStorage workEnergy = this.workEnergy;
        return (workEnergy != null) ? workEnergy.getStored() : 0L;
    }
    
    @Override
    public long getWorkEnergyTick() {
        final EnergyStorage workEnergy = this.workEnergy;
        return (workEnergy != null) ? workEnergy.getEnergyInputRate() : 0L;
    }
    
    private final int getFinalEnergyForWork() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   net/ndrei/teslacorelib/tileentities/ElectricMachine.getAddons:()Ljava/util/List;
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
        //    23: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    28: astore          4
        //    30: aload           4
        //    32: invokeinterface java/util/Iterator.hasNext:()Z
        //    37: ifeq            80
        //    40: aload           4
        //    42: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    47: astore          element$iv$iv
        //    49: aload           element$iv$iv
        //    51: checkcast       Lnet/ndrei/teslacorelib/items/BaseAddon;
        //    54: astore          it
        //    56: aload           it
        //    58: aload_0         /* this */
        //    59: checkcast       Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;
        //    62: invokevirtual   net/ndrei/teslacorelib/items/BaseAddon.isValid:(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;)Z
        //    65: ifeq            30
        //    68: aload_3         /* destination$iv$iv */
        //    69: aload           element$iv$iv
        //    71: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    76: pop            
        //    77: goto            30
        //    80: aload_3         /* destination$iv$iv */
        //    81: checkcast       Ljava/util/List;
        //    84: checkcast       Ljava/lang/Iterable;
        //    87: astore_1       
        //    88: aload_0         /* this */
        //    89: invokevirtual   net/ndrei/teslacorelib/tileentities/ElectricMachine.getEnergyForWork:()I
        //    92: i2f            
        //    93: fstore_2        /* initial$iv */
        //    94: fload_2         /* initial$iv */
        //    95: fstore_3        /* accumulator$iv */
        //    96: aload_1         /* $receiver$iv */
        //    97: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   102: astore          4
        //   104: aload           4
        //   106: invokeinterface java/util/Iterator.hasNext:()Z
        //   111: ifeq            145
        //   114: aload           4
        //   116: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   121: astore          element$iv
        //   123: fload_3         /* accumulator$iv */
        //   124: aload           element$iv
        //   126: checkcast       Lnet/ndrei/teslacorelib/items/BaseAddon;
        //   129: astore          6
        //   131: fstore          energy
        //   133: fload           energy
        //   135: aload           it
        //   137: invokevirtual   net/ndrei/teslacorelib/items/BaseAddon.getWorkEnergyMultiplier:()F
        //   140: fmul           
        //   141: fstore_3        /* accumulator$iv */
        //   142: goto            104
        //   145: fload_3         /* accumulator$iv */
        //   146: invokestatic    java/lang/Math.round:(F)I
        //   149: ireturn        
        //    StackMapTable: 00 04 FF 00 1E 00 05 07 00 02 07 00 F9 07 00 F9 07 00 C8 07 01 03 00 00 31 FF 00 17 00 05 07 00 02 07 00 F9 02 02 07 01 03 00 00 28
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
    
    private final void resetWorkEnergyBuffer(final boolean forDeserialization) {
        if (forDeserialization) {
            this.workEnergy = (EnergyStorage)new ElectricMachine$resetWorkEnergyBuffer.ElectricMachine$resetWorkEnergyBuffer$1(this, 0L, 0L, 0L);
        }
        else {
            final long energy = this.getEnergyRequiredForWork();
            this.workEnergy = ((energy <= 0L) ? null : ((EnergyStorage)new ElectricMachine$resetWorkEnergyBuffer.ElectricMachine$resetWorkEnergyBuffer$2(this, energy, energy, (long)Math.round(this.getEnergyForWorkRate() * this.getEnergyForWorkRateMultiplier()), 0L)));
        }
    }
    
    protected long getEnergyRequiredForWork() {
        return this.getFinalEnergyForWork();
    }
    
    public final void updateWorkEnergyRate() {
        if (this.workEnergy != null) {
            final EnergyStorage workEnergy = this.workEnergy;
            if (workEnergy == null) {
                Intrinsics.throwNpe();
            }
            workEnergy.setEnergyInputRate(Math.round(this.getEnergyForWorkRate() * this.getEnergyForWorkRateMultiplier()));
        }
    }
    
    public final void updateWorkEnergyCapacity() {
        if (this.workEnergy != null) {
            final EnergyStorage workEnergy = this.workEnergy;
            if (workEnergy == null) {
                Intrinsics.throwNpe();
            }
            workEnergy.setCapacity(this.getFinalEnergyForWork());
        }
    }
    
    private final void setWorkTicks(final int value) {
        if (this.workTick != value) {
            this.workTick = value;
        }
    }
    
    private final void setLastWorkTicks(final int value) {
        if (this.lastWorkTicks != value) {
            this.lastWorkTicks = value;
        }
    }
    
    public void protectedUpdate() {
        if (this.workEnergy == null) {
            resetWorkEnergyBuffer$default(this, false, 1, (Object)null);
            if (this.workEnergy != null) {
                SyncTileEntity.partialSync$default((SyncTileEntity)this, "work_energy", false, 2, (Object)null);
            }
        }
        if (this.workEnergy == null) {
            return;
        }
        final EnergyStorage workEnergy = this.workEnergy;
        if (workEnergy == null) {
            Intrinsics.throwNpe();
        }
        if (!workEnergy.isFull()) {
            final EnergyStorage workEnergy2 = this.workEnergy;
            if (workEnergy2 == null) {
                Intrinsics.throwNpe();
            }
            final long capacity = workEnergy2.getCapacity();
            final EnergyStorage workEnergy3 = this.workEnergy;
            if (workEnergy3 == null) {
                Intrinsics.throwNpe();
            }
            final long n = capacity - workEnergy3.getStored();
            final EnergyStorage workEnergy4 = this.workEnergy;
            if (workEnergy4 == null) {
                Intrinsics.throwNpe();
            }
            final long toTransfer = Math.min(n, workEnergy4.getEnergyInputRate());
            final long transferred = this.getEnergyStorage().takePower(toTransfer);
            if (transferred > 0L) {
                final EnergyStorage workEnergy5 = this.workEnergy;
                if (workEnergy5 == null) {
                    Intrinsics.throwNpe();
                }
                workEnergy5.givePower(transferred);
            }
        }
        this.setWorkTicks(Math.min(this.lastWorkTicks + 1, this.workTick + 1));
        final EnergyStorage workEnergy6 = this.workEnergy;
        if (workEnergy6 == null) {
            Intrinsics.throwNpe();
        }
        if (workEnergy6.isFull() && this.workTick >= this.lastWorkTicks && !this.func_145831_w().field_72995_K) {
            final float work = this.performWork();
            if (work > 0.0f) {
                final EnergyStorage workEnergy7 = this.workEnergy;
                if (workEnergy7 == null) {
                    Intrinsics.throwNpe();
                }
                final long oldCapacity = workEnergy7.getCapacity();
                resetWorkEnergyBuffer$default(this, false, 1, (Object)null);
                if (oldCapacity > 0L && this.workEnergy != null) {
                    final EnergyStorage workEnergy8 = this.workEnergy;
                    if (workEnergy8 == null) {
                        Intrinsics.throwNpe();
                    }
                    workEnergy8.givePower(Math.round(oldCapacity * (1 - Math.max(0.0f, Math.min(1.0f, work)))));
                }
                else {
                    SyncTileEntity.partialSync$default((SyncTileEntity)this, "work_energy", false, 2, (Object)null);
                }
            }
            this.setWorkTicks(0);
            this.setLastWorkTicks(this.getMinimumWorkTicks());
        }
    }
    
    protected abstract float performWork();
    
    @Override
    protected void processImmediateInventories() {
        super.processImmediateInventories();
        final ItemStackHandler energyItems = this.energyItems;
        if (energyItems == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        final ItemStack stack = energyItems.getStackInSlot(0);
        final EnergySystemFactory instance = EnergySystemFactory.INSTANCE;
        final ItemStack stack2 = stack;
        Intrinsics.checkExpressionValueIsNotNull((Object)stack2, "stack");
        final IGenericEnergyStorage wrapper = instance.wrapItemStack(stack2);
        if (wrapper != null) {
            final long power = wrapper.takePower(this.getEnergyStorage().getEnergyInputRate(), true);
            if (power == 0L) {
                this.discardUsedEnergyItem();
            }
            else {
                final long accepted = this.getEnergyStorage().givePower(power, false);
                if (accepted > 0L) {
                    wrapper.takePower(accepted, false);
                }
            }
        }
        else {
            this.discardUsedEnergyItem();
        }
    }
    
    private final void discardUsedEnergyItem() {
        final ItemStackHandler energyItems = this.energyItems;
        if (energyItems == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        final ItemStack stack = energyItems.getStackInSlot(0);
        final ItemStackHandler energyItems2 = this.energyItems;
        if (energyItems2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        final ItemStack remaining = energyItems2.insertItem(1, stack, false);
        final ItemStackHandler energyItems3 = this.energyItems;
        if (energyItems3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("energyItems");
        }
        energyItems3.setStackInSlot(0, remaining);
    }
    
    protected ElectricMachine(final int typeId) {
        super(typeId);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0084T¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/tileentities/ElectricMachine$Companion;", "", "()V", "SYNC_ENERGY_ITEMS", "", "SYNC_WORK_ENERGY", "SYNC_WORK_LAST_TICKS", "SYNC_WORK_TICKS", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
