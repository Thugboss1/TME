// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.IMachineInventory;
import net.modcrafters.mclib.ingredients.IngredientAmountMatch;
import org.jetbrains.annotations.NotNull;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import kotlin.Metadata;
import net.modcrafters.mclib.ingredients.IFluidIngredient;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient;", "Lnet/modcrafters/mclib/ingredients/IFluidIngredient;", "()V", "amount", "", "getAmount", "()I", "isMatch", "", "ingredient", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "amountMatch", "Lnet/modcrafters/mclib/ingredients/IngredientAmountMatch;", "tesla-core-lib" })
public abstract class BaseFluidIngredient implements IFluidIngredient
{
    @Override
    public boolean isMatch(@NotNull final IMachineIngredient ingredient, @NotNull final IngredientAmountMatch amountMatch) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "ingredient"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* amountMatch */
        //     7: ldc             "amountMatch"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* ingredient */
        //    13: astore_3       
        //    14: aload_3        
        //    15: instanceof      Lnet/modcrafters/mclib/ingredients/IItemIngredient;
        //    18: ifeq            366
        //    21: aload_1         /* ingredient */
        //    22: checkcast       Lnet/modcrafters/mclib/ingredients/IItemIngredient;
        //    25: invokeinterface net/modcrafters/mclib/ingredients/IItemIngredient.getItemStacks:()Ljava/util/List;
        //    30: astore          other
        //    32: aload           other
        //    34: invokeinterface java/util/List.size:()I
        //    39: iconst_1       
        //    40: if_icmpne       362
        //    43: aload           other
        //    45: iconst_0       
        //    46: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    51: checkcast       Lnet/minecraft/item/ItemStack;
        //    54: getstatic       net/minecraftforge/fluids/capability/CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY:Lnet/minecraftforge/common/capabilities/Capability;
        //    57: aconst_null    
        //    58: invokevirtual   net/minecraft/item/ItemStack.hasCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Z
        //    61: ifeq            362
        //    64: aload           other
        //    66: iconst_0       
        //    67: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //    72: checkcast       Lnet/minecraft/item/ItemStack;
        //    75: getstatic       net/minecraftforge/fluids/capability/CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY:Lnet/minecraftforge/common/capabilities/Capability;
        //    78: aconst_null    
        //    79: invokevirtual   net/minecraft/item/ItemStack.getCapability:(Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;
        //    82: checkcast       Lnet/minecraftforge/fluids/capability/IFluidHandlerItem;
        //    85: astore          cap
        //    87: aload           cap
        //    89: ifnull          358
        //    92: aload_2         /* amountMatch */
        //    93: getstatic       net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient$WhenMappings.$EnumSwitchMapping$0:[I
        //    96: swap           
        //    97: invokevirtual   net/modcrafters/mclib/ingredients/IngredientAmountMatch.ordinal:()I
        //   100: iaload         
        //   101: tableswitch {
        //                2: 128
        //                3: 163
        //                4: 205
        //          default: 347
        //        }
        //   128: aload           cap
        //   130: aload_0         /* this */
        //   131: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   134: iconst_0       
        //   135: invokeinterface net/minecraftforge/fluids/capability/IFluidHandlerItem.drain:(Lnet/minecraftforge/fluids/FluidStack;Z)Lnet/minecraftforge/fluids/FluidStack;
        //   140: astore          fluid
        //   142: aload           fluid
        //   144: ifnull          159
        //   147: aload           fluid
        //   149: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   152: ifle            159
        //   155: iconst_1       
        //   156: goto            424
        //   159: iconst_0       
        //   160: goto            424
        //   163: aload           cap
        //   165: aload_0         /* this */
        //   166: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   169: iconst_0       
        //   170: invokeinterface net/minecraftforge/fluids/capability/IFluidHandlerItem.drain:(Lnet/minecraftforge/fluids/FluidStack;Z)Lnet/minecraftforge/fluids/FluidStack;
        //   175: astore          fluid
        //   177: aload           fluid
        //   179: ifnull          201
        //   182: aload           fluid
        //   184: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   187: aload_0         /* this */
        //   188: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   191: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   194: if_icmpne       201
        //   197: iconst_1       
        //   198: goto            424
        //   201: iconst_0       
        //   202: goto            424
        //   205: aload           cap
        //   207: aload_0         /* this */
        //   208: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   211: iconst_0       
        //   212: invokeinterface net/minecraftforge/fluids/capability/IFluidHandlerItem.drain:(Lnet/minecraftforge/fluids/FluidStack;Z)Lnet/minecraftforge/fluids/FluidStack;
        //   217: astore          fluid
        //   219: aload           fluid
        //   221: ifnull          343
        //   224: aload           fluid
        //   226: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   229: aload_0         /* this */
        //   230: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   233: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   236: if_icmpne       343
        //   239: aload           cap
        //   241: invokeinterface net/minecraftforge/fluids/capability/IFluidHandlerItem.getTankProperties:()[Lnet/minecraftforge/fluids/capability/IFluidTankProperties;
        //   246: dup            
        //   247: ldc             "cap.tankProperties"
        //   249: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   252: astore          $receiver$iv
        //   254: iconst_0       
        //   255: istore          sum$iv
        //   257: aload           $receiver$iv
        //   259: arraylength    
        //   260: istore          9
        //   262: iconst_0       
        //   263: istore          10
        //   265: iload           10
        //   267: iload           9
        //   269: if_icmpge       327
        //   272: aload           $receiver$iv
        //   274: iload           10
        //   276: aaload         
        //   277: astore          element$iv
        //   279: iload           sum$iv
        //   281: aload           element$iv
        //   283: astore          12
        //   285: istore          15
        //   287: aload           it
        //   289: dup            
        //   290: ldc             "it"
        //   292: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   295: invokeinterface net/minecraftforge/fluids/capability/IFluidTankProperties.getContents:()Lnet/minecraftforge/fluids/FluidStack;
        //   300: dup            
        //   301: ifnull          310
        //   304: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   307: goto            312
        //   310: pop            
        //   311: iconst_0       
        //   312: istore          16
        //   314: iload           15
        //   316: iload           16
        //   318: iadd           
        //   319: istore          sum$iv
        //   321: iinc            10, 1
        //   324: goto            265
        //   327: iload           sum$iv
        //   329: aload_0         /* this */
        //   330: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   333: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   336: if_icmpne       343
        //   339: iconst_1       
        //   340: goto            424
        //   343: iconst_0       
        //   344: goto            424
        //   347: new             Lkotlin/NoWhenBranchMatchedException;
        //   350: dup            
        //   351: invokespecial   kotlin/NoWhenBranchMatchedException.<init>:()V
        //   354: athrow         
        //   355: nop            
        //   356: nop            
        //   357: athrow         
        //   358: iconst_0       
        //   359: goto            424
        //   362: iconst_0       
        //   363: goto            424
        //   366: aload_3        
        //   367: instanceof      Lnet/modcrafters/mclib/ingredients/IFluidIngredient;
        //   370: ifeq            423
        //   373: aload_1         /* ingredient */
        //   374: checkcast       Lnet/modcrafters/mclib/ingredients/IFluidIngredient;
        //   377: invokeinterface net/modcrafters/mclib/ingredients/IFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   382: astore          other
        //   384: aload_0         /* this */
        //   385: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   388: aload           other
        //   390: invokevirtual   net/minecraftforge/fluids/FluidStack.isFluidEqual:(Lnet/minecraftforge/fluids/FluidStack;)Z
        //   393: ifeq            419
        //   396: aload_2         /* amountMatch */
        //   397: aload_0         /* this */
        //   398: invokevirtual   net/modcrafters/mclib/ingredients/implementations/BaseFluidIngredient.getFluidStack:()Lnet/minecraftforge/fluids/FluidStack;
        //   401: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   404: aload           other
        //   406: getfield        net/minecraftforge/fluids/FluidStack.amount:I
        //   409: invokevirtual   net/modcrafters/mclib/ingredients/IngredientAmountMatch.compare:(II)Z
        //   412: ifeq            419
        //   415: iconst_1       
        //   416: goto            424
        //   419: iconst_0       
        //   420: goto            424
        //   423: iconst_0       
        //   424: ireturn        
        //    StackMapTable: 00 12 FE 00 80 07 00 57 07 00 31 07 00 4A FC 00 1E 07 00 61 FA 00 03 FC 00 25 07 00 61 FA 00 03 FF 00 3B 00 0B 07 00 02 07 00 57 07 00 52 07 00 57 07 00 31 07 00 4A 07 00 61 07 00 6F 01 01 01 00 00 FF 00 2C 00 10 07 00 02 07 00 57 07 00 52 07 00 57 07 00 31 07 00 4A 07 00 61 07 00 6F 01 01 01 07 00 73 07 00 73 00 00 01 00 01 07 00 61 41 01 FF 00 0E 00 0B 07 00 02 07 00 57 07 00 52 07 00 57 07 00 31 07 00 4A 07 00 61 07 00 6F 01 01 01 00 00 FF 00 0F 00 07 07 00 02 07 00 57 07 00 52 07 00 57 07 00 31 07 00 4A 07 00 61 00 00 FA 00 03 FF 00 07 00 00 00 01 07 00 7D FF 00 02 00 06 07 00 02 07 00 57 07 00 52 07 00 57 07 00 31 07 00 4A 00 00 FA 00 03 FA 00 03 FC 00 34 07 00 61 FA 00 03 40 01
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
    
    @Override
    public int getAmount() {
        return this.getFluidStack().amount;
    }
    
    @Override
    public boolean isMatch(@NotNull final IMachineInventory inventory, final int slot, @NotNull final IngredientAmountMatch amountMatch) {
        Intrinsics.checkParameterIsNotNull((Object)inventory, "inventory");
        Intrinsics.checkParameterIsNotNull((Object)amountMatch, "amountMatch");
        return DefaultImpls.isMatch(this, inventory, slot, amountMatch);
    }
    
    @Override
    public boolean isSame(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSame(this, ingredient);
    }
    
    @Override
    public boolean isEnough(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isEnough(this, ingredient);
    }
    
    @Override
    public boolean isSameIngredient(@NotNull final IMachineIngredient ingredient) {
        Intrinsics.checkParameterIsNotNull((Object)ingredient, "ingredient");
        return DefaultImpls.isSameIngredient(this, ingredient);
    }
}
