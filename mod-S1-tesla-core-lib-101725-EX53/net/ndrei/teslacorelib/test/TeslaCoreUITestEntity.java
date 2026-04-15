// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.test;

import kotlin.jvm.functions.Function2;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.jvm.functions.Function1;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fluids.IFluidTank;
import kotlin.Metadata;
import net.ndrei.teslacorelib.tileentities.ElectricMachine;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\rH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/test/TeslaCoreUITestEntity;", "Lnet/ndrei/teslacorelib/tileentities/ElectricMachine;", "()V", "inputs", "Lnet/minecraftforge/items/IItemHandler;", "lavaTank", "Lnet/minecraftforge/fluids/IFluidTank;", "outputs", "tempTank", "waterTank", "initializeInventories", "", "performWork", "", "tesla-core-lib" })
public final class TeslaCoreUITestEntity extends ElectricMachine
{
    private IFluidTank waterTank;
    private IFluidTank lavaTank;
    private IFluidTank tempTank;
    private IItemHandler inputs;
    private IItemHandler outputs;
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.waterTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Water Tank", EnumDyeColor.BLUE, 43, 25, FluidTankType.INPUT, (Function1)TeslaCoreUITestEntity$initializeInventories.TeslaCoreUITestEntity$initializeInventories$1.INSTANCE, (Function1)null, 128, (Object)null);
        this.lavaTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Lava Tank", EnumDyeColor.RED, 61, 25, FluidTankType.INPUT, (Function1)TeslaCoreUITestEntity$initializeInventories.TeslaCoreUITestEntity$initializeInventories$2.INSTANCE, (Function1)null, 128, (Object)null);
        this.tempTank = SidedTileEntity.addSimpleFluidTank$default((SidedTileEntity)this, 5000, "Temp Tank", EnumDyeColor.LIME, 79, 25, (FluidTankType)null, (Function1)null, (Function1)null, 224, (Object)null);
        super.ensureFluidItems();
        this.inputs = (IItemHandler)SidedTileEntity.addSimpleInventory$default((SidedTileEntity)this, 3, "inv_inputs", EnumDyeColor.GREEN, "Input Items", BoundingRectangle.Companion.slots(115, 25, 3, 1), (Function2)null, (Function2)TeslaCoreUITestEntity$initializeInventories.TeslaCoreUITestEntity$initializeInventories$3.INSTANCE, false, (Integer)null, 416, (Object)null);
        this.outputs = (IItemHandler)SidedTileEntity.addSimpleInventory$default((SidedTileEntity)this, 6, "inv_outputs", EnumDyeColor.PURPLE, "Output Items", BoundingRectangle.Companion.slots(115, 43, 3, 2), (Function2)TeslaCoreUITestEntity$initializeInventories.TeslaCoreUITestEntity$initializeInventories$4.INSTANCE, (Function2)null, false, (Integer)null, 448, (Object)null);
    }
    
    @Override
    protected float performWork() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: fstore_1        /* result */
        //     2: aload_0         /* this */
        //     3: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.waterTank:Lnet/minecraftforge/fluids/IFluidTank;
        //     6: dup            
        //     7: ifnonnull       15
        //    10: ldc             "waterTank"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    15: sipush          250
        //    18: iconst_0       
        //    19: invokeinterface net/minecraftforge/fluids/IFluidTank.drain:(IZ)Lnet/minecraftforge/fluids/FluidStack;
        //    24: astore_2        /* water */
        //    25: aload_0         /* this */
        //    26: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.lavaTank:Lnet/minecraftforge/fluids/IFluidTank;
        //    29: dup            
        //    30: ifnonnull       38
        //    33: ldc             "lavaTank"
        //    35: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //    38: bipush          125
        //    40: iconst_0       
        //    41: invokeinterface net/minecraftforge/fluids/IFluidTank.drain:(IZ)Lnet/minecraftforge/fluids/FluidStack;
        //    46: astore_3        /* lava */
        //    47: aload_2         /* water */
        //    48: ifnull          167
        //    51: aload_2         /* water */
        //    52: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //    55: sipush          250
        //    58: if_icmpne       167
        //    61: aload_3         /* lava */
        //    62: ifnull          167
        //    65: aload_3         /* lava */
        //    66: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //    69: bipush          125
        //    71: if_icmpne       167
        //    74: new             Lnet/minecraft/item/ItemStack;
        //    77: dup            
        //    78: getstatic       net/minecraft/init/Blocks.field_150347_e:Lnet/minecraft/block/Block;
        //    81: iconst_1       
        //    82: invokespecial   net/minecraft/item/ItemStack.<init>:(Lnet/minecraft/block/Block;I)V
        //    85: astore          cobble
        //    87: getstatic       net/ndrei/teslacorelib/compatibility/ItemStackUtil.INSTANCE:Lnet/ndrei/teslacorelib/compatibility/ItemStackUtil;
        //    90: aload_0         /* this */
        //    91: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.outputs:Lnet/minecraftforge/items/IItemHandler;
        //    94: dup            
        //    95: ifnonnull       103
        //    98: ldc             "outputs"
        //   100: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   103: aload           cobble
        //   105: iconst_0       
        //   106: invokevirtual   net/ndrei/teslacorelib/compatibility/ItemStackUtil.insertItems:(Lnet/minecraftforge/items/IItemHandler;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;
        //   109: astore          cobble
        //   111: aload           cobble
        //   113: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   116: ifeq            167
        //   119: aload_0         /* this */
        //   120: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.waterTank:Lnet/minecraftforge/fluids/IFluidTank;
        //   123: dup            
        //   124: ifnonnull       132
        //   127: ldc             "waterTank"
        //   129: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   132: sipush          250
        //   135: iconst_1       
        //   136: invokeinterface net/minecraftforge/fluids/IFluidTank.drain:(IZ)Lnet/minecraftforge/fluids/FluidStack;
        //   141: pop            
        //   142: aload_0         /* this */
        //   143: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.lavaTank:Lnet/minecraftforge/fluids/IFluidTank;
        //   146: dup            
        //   147: ifnonnull       155
        //   150: ldc             "lavaTank"
        //   152: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   155: bipush          125
        //   157: iconst_1       
        //   158: invokeinterface net/minecraftforge/fluids/IFluidTank.drain:(IZ)Lnet/minecraftforge/fluids/FluidStack;
        //   163: pop            
        //   164: ldc             0.25
        //   166: fstore_1        /* result */
        //   167: iconst_1       
        //   168: istore          moved
        //   170: iload           moved
        //   172: ifeq            320
        //   175: fload_1         /* result */
        //   176: ldc             0.85
        //   178: fcmpg          
        //   179: ifgt            320
        //   182: iconst_0       
        //   183: istore          moved
        //   185: iconst_0       
        //   186: istore          5
        //   188: iconst_2       
        //   189: istore          6
        //   191: iload           5
        //   193: iload           6
        //   195: if_icmpgt       317
        //   198: aload_0         /* this */
        //   199: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.inputs:Lnet/minecraftforge/items/IItemHandler;
        //   202: dup            
        //   203: ifnonnull       211
        //   206: ldc             "inputs"
        //   208: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   211: iload           x
        //   213: iconst_1       
        //   214: iconst_1       
        //   215: invokeinterface net/minecraftforge/items/IItemHandler.extractItem:(IIZ)Lnet/minecraft/item/ItemStack;
        //   220: astore          stack
        //   222: aload           stack
        //   224: dup            
        //   225: ldc             "stack"
        //   227: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   230: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   233: ifeq            239
        //   236: goto            311
        //   239: getstatic       net/ndrei/teslacorelib/compatibility/ItemStackUtil.INSTANCE:Lnet/ndrei/teslacorelib/compatibility/ItemStackUtil;
        //   242: aload_0         /* this */
        //   243: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.outputs:Lnet/minecraftforge/items/IItemHandler;
        //   246: dup            
        //   247: ifnonnull       255
        //   250: ldc             "outputs"
        //   252: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   255: aload           stack
        //   257: iconst_0       
        //   258: invokevirtual   net/ndrei/teslacorelib/compatibility/ItemStackUtil.insertItems:(Lnet/minecraftforge/items/IItemHandler;Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/item/ItemStack;
        //   261: astore          stack
        //   263: aload           stack
        //   265: dup            
        //   266: ldc             "stack"
        //   268: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   271: invokevirtual   net/minecraft/item/ItemStack.func_190926_b:()Z
        //   274: ifeq            311
        //   277: aload_0         /* this */
        //   278: getfield        net/ndrei/teslacorelib/test/TeslaCoreUITestEntity.inputs:Lnet/minecraftforge/items/IItemHandler;
        //   281: dup            
        //   282: ifnonnull       290
        //   285: ldc             "inputs"
        //   287: invokestatic    kotlin/jvm/internal/Intrinsics.throwUninitializedPropertyAccessException:(Ljava/lang/String;)V
        //   290: iload           x
        //   292: iconst_1       
        //   293: iconst_0       
        //   294: invokeinterface net/minecraftforge/items/IItemHandler.extractItem:(IIZ)Lnet/minecraft/item/ItemStack;
        //   299: pop            
        //   300: fload_1         /* result */
        //   301: ldc             0.15
        //   303: fadd           
        //   304: fstore_1        /* result */
        //   305: iconst_1       
        //   306: istore          moved
        //   308: goto            317
        //   311: iinc            x, 1
        //   314: goto            191
        //   317: goto            170
        //   320: fload_1         /* result */
        //   321: freturn        
        //    StackMapTable: 00 0F FF 00 0F 00 02 07 00 02 02 00 01 07 00 8F FF 00 16 00 03 07 00 02 02 07 00 96 00 01 07 00 8F FF 00 40 00 05 07 00 02 02 07 00 96 07 00 96 07 00 9C 00 02 07 00 A8 07 00 76 5C 07 00 8F 56 07 00 8F FA 00 0B FC 00 02 01 FD 00 14 01 01 53 07 00 76 FC 00 1B 07 00 9C FF 00 0F 00 08 07 00 02 02 07 00 96 07 00 96 01 01 01 07 00 9C 00 02 07 00 A8 07 00 76 62 07 00 76 14 FA 00 05 F9 00 02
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
    
    public TeslaCoreUITestEntity() {
        super(-1);
    }
}
