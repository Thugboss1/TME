// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.containers;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.entity.player.EntityPlayerMP;
import org.jetbrains.annotations.Nullable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import kotlin.Metadata;
import net.minecraft.inventory.Container;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 1*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u000212B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010!\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0004J\u0012\u0010\"\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0004J\u0012\u0010#\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0004J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0006H\u0016J \u0010&\u001a\u0012\u0012\u000e\u0012\f0(R\b\u0012\u0004\u0012\u00028\u00000\u00000'2\u0006\u0010)\u001a\u00020\nH\u0002J\u0006\u0010*\u001a\u00020\u001aJ\u0006\u0010+\u001a\u00020,J\u0012\u0010-\u001a\u00020,2\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016J\u0006\u0010\u001d\u001a\u00020,J\u001a\u0010.\u001a\u00020/2\b\u0010%\u001a\u0004\u0018\u00010\u00062\u0006\u00100\u001a\u00020\nH\u0016R\u0010\u0010\u0004\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001c¨\u00063" }, d2 = { "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "T", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "Lnet/minecraft/inventory/Container;", "entity", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraft/entity/player/EntityPlayer;)V", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "entitySlots", "", "inventoryExtraSlotsOffsetX", "getInventoryExtraSlotsOffsetX", "()I", "inventoryExtraSlotsOffsetY", "getInventoryExtraSlotsOffsetY", "inventoryOffsetX", "getInventoryOffsetX", "inventoryOffsetY", "getInventoryOffsetY", "inventoryQuickBarOffsetY", "getInventoryQuickBarOffsetY", "playerExtraSlots", "playerQuickSlots", "playerSlots", "showPlayerExtraSlots", "", "getShowPlayerExtraSlots", "()Z", "showPlayerInventory", "getShowPlayerInventory", "showPlayerQuickBar", "getShowPlayerQuickBar", "addPlayerExtraSlots", "addPlayerInventory", "addPlayerQuickBar", "canInteractWith", "playerIn", "getSlotsRange", "", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer$SlotRange;", "sourceIndex", "hasPlayerInventory", "hidePlayerInventory", "", "onContainerClosed", "transferStackInSlot", "Lnet/minecraft/item/ItemStack;", "index", "Companion", "SlotRange", "tesla-core-lib" })
public class BasicTeslaContainer<T extends SidedTileEntity> extends Container
{
    private final int entitySlots;
    private int playerSlots;
    private int playerExtraSlots;
    private int playerQuickSlots;
    private final T entity;
    private final EntityPlayer player;
    private static final EntityEquipmentSlot[] VALID_EQUIPMENT_SLOTS;
    public static final Companion Companion;
    
    public void func_75134_a(@Nullable final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (playerIn instanceof EntityPlayerMP) {
            this.entity.containerClosed(this, (EntityPlayerMP)playerIn);
        }
    }
    
    public boolean func_75145_c(@NotNull final EntityPlayer playerIn) {
        Intrinsics.checkParameterIsNotNull((Object)playerIn, "playerIn");
        return !this.entity.func_145837_r() && playerIn.func_174818_b(this.entity.func_174877_v().func_177963_a(0.5, 0.5, 0.5)) <= 64.0;
    }
    
    protected int getInventoryOffsetX() {
        return 8;
    }
    
    protected int getInventoryOffsetY() {
        return 102;
    }
    
    protected int getInventoryQuickBarOffsetY() {
        return 160;
    }
    
    protected int getInventoryExtraSlotsOffsetX() {
        return 174;
    }
    
    protected int getInventoryExtraSlotsOffsetY() {
        return 84;
    }
    
    protected final int addPlayerQuickBar(@Nullable final EntityPlayer player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifnull          11
        //     4: aload_0         /* this */
        //     5: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getShowPlayerQuickBar:()Z
        //     8: ifne            13
        //    11: iconst_0       
        //    12: ireturn        
        //    13: aload_1         /* player */
        //    14: getfield        net/minecraft/entity/player/EntityPlayer.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //    17: astore_2        /* playerInventory */
        //    18: iconst_0       
        //    19: istore_3       
        //    20: bipush          8
        //    22: istore          4
        //    24: iload_3        
        //    25: iload           4
        //    27: if_icmpgt       66
        //    30: aload_0         /* this */
        //    31: new             Lnet/minecraft/inventory/Slot;
        //    34: dup            
        //    35: aload_2         /* playerInventory */
        //    36: checkcast       Lnet/minecraft/inventory/IInventory;
        //    39: iload_3         /* x */
        //    40: aload_0         /* this */
        //    41: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryOffsetX:()I
        //    44: iload_3         /* x */
        //    45: bipush          18
        //    47: imul           
        //    48: iadd           
        //    49: aload_0         /* this */
        //    50: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryQuickBarOffsetY:()I
        //    53: invokespecial   net/minecraft/inventory/Slot.<init>:(Lnet/minecraft/inventory/IInventory;III)V
        //    56: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.func_75146_a:(Lnet/minecraft/inventory/Slot;)Lnet/minecraft/inventory/Slot;
        //    59: pop            
        //    60: iinc            x, 1
        //    63: goto            24
        //    66: bipush          9
        //    68: ireturn        
        //    StackMapTable: 00 04 0B 01 FE 00 0A 07 00 88 01 01 29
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
    
    protected boolean getShowPlayerQuickBar() {
        return true;
    }
    
    protected final int addPlayerInventory(@Nullable final EntityPlayer player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifnull          11
        //     4: aload_0         /* this */
        //     5: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getShowPlayerInventory:()Z
        //     8: ifne            13
        //    11: iconst_0       
        //    12: ireturn        
        //    13: aload_1         /* player */
        //    14: getfield        net/minecraft/entity/player/EntityPlayer.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //    17: astore_2        /* playerInventory */
        //    18: iconst_0       
        //    19: istore_3       
        //    20: iconst_2       
        //    21: istore          4
        //    23: iload_3        
        //    24: iload           4
        //    26: if_icmpgt       99
        //    29: iconst_0       
        //    30: istore          5
        //    32: bipush          8
        //    34: istore          6
        //    36: iload           5
        //    38: iload           6
        //    40: if_icmpgt       93
        //    43: aload_0         /* this */
        //    44: new             Lnet/minecraft/inventory/Slot;
        //    47: dup            
        //    48: aload_2         /* playerInventory */
        //    49: checkcast       Lnet/minecraft/inventory/IInventory;
        //    52: iload           x
        //    54: iload_3         /* y */
        //    55: iconst_1       
        //    56: iadd           
        //    57: bipush          9
        //    59: imul           
        //    60: iadd           
        //    61: aload_0         /* this */
        //    62: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryOffsetX:()I
        //    65: iload           x
        //    67: bipush          18
        //    69: imul           
        //    70: iadd           
        //    71: aload_0         /* this */
        //    72: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryOffsetY:()I
        //    75: iload_3         /* y */
        //    76: bipush          18
        //    78: imul           
        //    79: iadd           
        //    80: invokespecial   net/minecraft/inventory/Slot.<init>:(Lnet/minecraft/inventory/IInventory;III)V
        //    83: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.func_75146_a:(Lnet/minecraft/inventory/Slot;)Lnet/minecraft/inventory/Slot;
        //    86: pop            
        //    87: iinc            x, 1
        //    90: goto            36
        //    93: iinc            y, 1
        //    96: goto            23
        //    99: bipush          27
        //   101: ireturn        
        //    StackMapTable: 00 06 0B 01 FE 00 09 07 00 88 01 01 FD 00 0C 01 01 38 F9 00 05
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
    
    protected boolean getShowPlayerInventory() {
        return true;
    }
    
    protected final int addPlayerExtraSlots(@Nullable final EntityPlayer player) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifnull          11
        //     4: aload_0         /* this */
        //     5: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getShowPlayerExtraSlots:()Z
        //     8: ifne            13
        //    11: iconst_0       
        //    12: ireturn        
        //    13: aload_1         /* player */
        //    14: getfield        net/minecraft/entity/player/EntityPlayer.field_71071_by:Lnet/minecraft/entity/player/InventoryPlayer;
        //    17: astore_2        /* playerInventory */
        //    18: iconst_0       
        //    19: istore_3       
        //    20: iconst_3       
        //    21: istore          4
        //    23: iload_3        
        //    24: iload           4
        //    26: if_icmpgt       86
        //    29: getstatic       net/ndrei/teslacorelib/containers/BasicTeslaContainer.VALID_EQUIPMENT_SLOTS:[Lnet/minecraft/inventory/EntityEquipmentSlot;
        //    32: iload_3         /* k */
        //    33: aaload         
        //    34: astore          entityequipmentslot
        //    36: aload_0         /* this */
        //    37: new             Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer$addPlayerExtraSlots$1;
        //    40: dup            
        //    41: aload_0         /* this */
        //    42: aload           entityequipmentslot
        //    44: aload_1         /* player */
        //    45: aload_2         /* playerInventory */
        //    46: iload_3         /* k */
        //    47: aload_2         /* playerInventory */
        //    48: checkcast       Lnet/minecraft/inventory/IInventory;
        //    51: bipush          36
        //    53: iconst_3       
        //    54: iload_3         /* k */
        //    55: isub           
        //    56: iadd           
        //    57: aload_0         /* this */
        //    58: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryExtraSlotsOffsetX:()I
        //    61: aload_0         /* this */
        //    62: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.getInventoryExtraSlotsOffsetY:()I
        //    65: iload_3         /* k */
        //    66: bipush          18
        //    68: imul           
        //    69: iadd           
        //    70: invokespecial   net/ndrei/teslacorelib/containers/BasicTeslaContainer$addPlayerExtraSlots$1.<init>:(Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;Lnet/minecraft/inventory/EntityEquipmentSlot;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/entity/player/InventoryPlayer;ILnet/minecraft/inventory/IInventory;III)V
        //    73: checkcast       Lnet/minecraft/inventory/Slot;
        //    76: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.func_75146_a:(Lnet/minecraft/inventory/Slot;)Lnet/minecraft/inventory/Slot;
        //    79: pop            
        //    80: iinc            k, 1
        //    83: goto            23
        //    86: aload_0         /* this */
        //    87: new             Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer$addPlayerExtraSlots$2;
        //    90: dup            
        //    91: aload_2         /* playerInventory */
        //    92: aload_2         /* playerInventory */
        //    93: checkcast       Lnet/minecraft/inventory/IInventory;
        //    96: bipush          40
        //    98: sipush          174
        //   101: sipush          160
        //   104: invokespecial   net/ndrei/teslacorelib/containers/BasicTeslaContainer$addPlayerExtraSlots$2.<init>:(Lnet/minecraft/entity/player/InventoryPlayer;Lnet/minecraft/inventory/IInventory;III)V
        //   107: checkcast       Lnet/minecraft/inventory/Slot;
        //   110: invokevirtual   net/ndrei/teslacorelib/containers/BasicTeslaContainer.func_75146_a:(Lnet/minecraft/inventory/Slot;)Lnet/minecraft/inventory/Slot;
        //   113: pop            
        //   114: iconst_5       
        //   115: ireturn        
        //    StackMapTable: 00 04 0B 01 FE 00 09 07 00 88 01 01 3E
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
    
    protected boolean getShowPlayerExtraSlots() {
        return true;
    }
    
    public final boolean hasPlayerInventory() {
        return this.playerSlots > 0;
    }
    
    public final void hidePlayerInventory() {
        while (this.playerSlots > 0) {
            this.field_75151_b.remove(this.field_75151_b.size() - 1);
            this.playerSlots--;
        }
    }
    
    public final void showPlayerInventory() {
        if (this.playerSlots == 0 && this.player != null) {
            this.playerSlots = this.addPlayerInventory(this.player);
        }
    }
    
    @NotNull
    public ItemStack func_82846_b(@Nullable final EntityPlayer playerIn, final int index) {
        ItemStack copyStack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack origStack = slot.func_75211_c();
            copyStack = origStack.func_77946_l();
            boolean merged = false;
            for (final SlotRange range : this.getSlotsRange(index)) {
                if (super.func_75135_a(origStack, range.getStart(), range.getEnd(), range.getReverse())) {
                    merged = true;
                    break;
                }
            }
            if (!merged) {
                final ItemStack field_190927_a = ItemStack.field_190927_a;
                Intrinsics.checkExpressionValueIsNotNull((Object)field_190927_a, "ItemStack.EMPTY");
                return field_190927_a;
            }
        }
        final ItemStack itemStack = copyStack;
        Intrinsics.checkExpressionValueIsNotNull((Object)itemStack, "copyStack");
        return itemStack;
    }
    
    private final List<SlotRange> getSlotsRange(final int sourceIndex) {
        final int slots = this.field_75151_b.size();
        final int playerSlots = this.playerSlots + this.playerQuickSlots + this.playerExtraSlots;
        final int containerSlots = slots - playerSlots;
        final List list = new ArrayList();
        if (sourceIndex < containerSlots) {
            if (this.playerSlots > 0) {
                list.add(new SlotRange(slots - this.playerSlots, slots, false));
            }
            list.add(new SlotRange(containerSlots, containerSlots + this.playerExtraSlots - 1, false));
            list.add(new SlotRange(containerSlots + this.playerExtraSlots, containerSlots + this.playerExtraSlots + this.playerQuickSlots, true));
            list.add(new SlotRange(containerSlots + this.playerExtraSlots - 1, containerSlots + this.playerExtraSlots, false));
        }
        else {
            list.add(new SlotRange(0, containerSlots, false));
        }
        return list;
    }
    
    public BasicTeslaContainer(@NotNull final T entity, @Nullable final EntityPlayer player) {
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        this.entity = entity;
        this.player = player;
        final List slots = this.entity.getSlots(this);
        this.entitySlots = slots.size();
        final Iterable $receiver$iv = slots;
        for (final Object element$iv : $receiver$iv) {
            final Slot it = (Slot)element$iv;
            this.func_75146_a(it);
        }
        if (this.player != null) {
            this.playerExtraSlots = this.addPlayerExtraSlots(this.player);
            this.playerQuickSlots = this.addPlayerQuickBar(this.player);
            this.playerSlots = this.addPlayerInventory(this.player);
            if (this.player instanceof EntityPlayerMP) {
                this.entity.containerOpened(this, (EntityPlayerMP)this.player);
            }
        }
    }
    
    static {
        Companion = new Companion(null);
        VALID_EQUIPMENT_SLOTS = new EntityEquipmentSlot[] { EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET };
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer$SlotRange;", "", "start", "", "end", "reverse", "", "(Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;IIZ)V", "getEnd", "()I", "getReverse", "()Z", "getStart", "tesla-core-lib" })
    private final class SlotRange
    {
        private final int start;
        private final int end;
        private final boolean reverse;
        
        public final int getStart() {
            return this.start;
        }
        
        public final int getEnd() {
            return this.end;
        }
        
        public final boolean getReverse() {
            return this.reverse;
        }
        
        public SlotRange(final int start, final int end, final boolean reverse) {
            this.start = start;
            this.end = end;
            this.reverse = reverse;
        }
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer$Companion;", "", "()V", "VALID_EQUIPMENT_SLOTS", "", "Lnet/minecraft/inventory/EntityEquipmentSlot;", "[Lnet/minecraft/inventory/EntityEquipmentSlot;", "tesla-core-lib" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
