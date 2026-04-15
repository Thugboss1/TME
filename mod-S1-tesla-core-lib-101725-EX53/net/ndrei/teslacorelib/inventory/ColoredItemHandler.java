// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraftforge.items.IItemHandler;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.gui.IGuiContainerPiece;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.ndrei.teslacorelib.containers.BasicTeslaContainer;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.EnumDyeColor;
import kotlin.Metadata;
import net.ndrei.teslacorelib.gui.IGuiContainerPiecesProvider;
import net.ndrei.teslacorelib.containers.IContainerSlotsProvider;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\"H\u0016J\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001f2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030%H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00158DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006&" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;", "Lnet/ndrei/teslacorelib/inventory/FilteredItemHandler;", "Lnet/ndrei/teslacorelib/containers/IContainerSlotsProvider;", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiecesProvider;", "handler", "Lnet/minecraftforge/items/IItemHandler;", "color", "Lnet/minecraft/item/EnumDyeColor;", "name", "", "boundingBox", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "(Lnet/minecraftforge/items/IItemHandler;Lnet/minecraft/item/EnumDyeColor;Ljava/lang/String;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;)V", "index", "", "(Lnet/minecraftforge/items/IItemHandler;Lnet/minecraft/item/EnumDyeColor;Ljava/lang/String;Ljava/lang/Integer;Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;)V", "getBoundingBox", "()Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "getColor", "()Lnet/minecraft/item/EnumDyeColor;", "containerItemHandler", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "itemHandlerForContainer", "getItemHandlerForContainer", "()Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "getName", "()Ljava/lang/String;", "getGuiContainerPieces", "", "Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;", "container", "Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer;", "getSlots", "Lnet/minecraft/inventory/Slot;", "Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;", "tesla-core-lib" })
public class ColoredItemHandler extends FilteredItemHandler implements IContainerSlotsProvider, IGuiContainerPiecesProvider
{
    private IFilteredItemHandler containerItemHandler;
    @NotNull
    private final EnumDyeColor color;
    @NotNull
    private final String name;
    @Nullable
    private final Integer index;
    @NotNull
    private final BoundingRectangle boundingBox;
    
    @NotNull
    @Override
    public List<Slot> getSlots(@NotNull final BasicTeslaContainer<?> container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/util/ArrayList;
        //     9: dup            
        //    10: invokespecial   java/util/ArrayList.<init>:()V
        //    13: checkcast       Ljava/util/List;
        //    16: astore_2        /* result */
        //    17: aload_0         /* this */
        //    18: getfield        net/ndrei/teslacorelib/inventory/ColoredItemHandler.boundingBox:Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;
        //    21: astore_3        /* box */
        //    22: aload_3         /* box */
        //    23: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.isEmpty:()Z
        //    26: ifne            159
        //    29: aload_3         /* box */
        //    30: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.getWidth:()I
        //    33: bipush          18
        //    35: idiv           
        //    36: istore          columns
        //    38: iconst_0       
        //    39: aload_0         /* this */
        //    40: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getInnerHandler:()Lnet/minecraftforge/items/IItemHandler;
        //    43: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    48: invokestatic    kotlin/ranges/RangesKt.until:(II)Lkotlin/ranges/IntRange;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: astore          $receiver$iv
        //    56: aload           $receiver$iv
        //    58: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    63: astore          6
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.hasNext:()Z
        //    72: ifeq            153
        //    75: aload           6
        //    77: checkcast       Lkotlin/collections/IntIterator;
        //    80: invokevirtual   kotlin/collections/IntIterator.nextInt:()I
        //    83: istore          item$iv
        //    85: aload_2         /* result */
        //    86: checkcast       Ljava/util/Collection;
        //    89: iload           item$iv
        //    91: istore          8
        //    93: astore          11
        //    95: new             Lnet/ndrei/teslacorelib/containers/FilteredSlot;
        //    98: dup            
        //    99: aload_0         /* this */
        //   100: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getItemHandlerForContainer:()Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;
        //   103: iload           it
        //   105: aload_3         /* box */
        //   106: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.getLeft:()I
        //   109: iconst_1       
        //   110: iadd           
        //   111: iload           it
        //   113: iload           columns
        //   115: irem           
        //   116: bipush          18
        //   118: imul           
        //   119: iadd           
        //   120: aload_3         /* box */
        //   121: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.getTop:()I
        //   124: iconst_1       
        //   125: iadd           
        //   126: iload           it
        //   128: iload           columns
        //   130: idiv           
        //   131: bipush          18
        //   133: imul           
        //   134: iadd           
        //   135: invokespecial   net/ndrei/teslacorelib/containers/FilteredSlot.<init>:(Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;III)V
        //   138: astore          12
        //   140: aload           11
        //   142: aload           12
        //   144: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   149: pop            
        //   150: goto            65
        //   153: aload_2         /* result */
        //   154: checkcast       Ljava/util/Collection;
        //   157: pop            
        //   158: nop            
        //   159: aload_2         /* result */
        //   160: areturn        
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer<*>;)Ljava/util/List<Lnet/minecraft/inventory/Slot;>;
        //    StackMapTable: 00 03 FF 00 41 00 07 07 00 02 07 00 70 07 00 4E 07 00 52 01 07 00 6A 07 00 72 00 00 FB 00 57 F8 00 05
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
    @Override
    public List<IGuiContainerPiece> getGuiContainerPieces(@NotNull final BasicTeslaGuiContainer<?> container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/util/ArrayList;
        //     9: dup            
        //    10: invokespecial   java/util/ArrayList.<init>:()V
        //    13: checkcast       Ljava/util/List;
        //    16: astore_2        /* result */
        //    17: aload_0         /* this */
        //    18: getfield        net/ndrei/teslacorelib/inventory/ColoredItemHandler.boundingBox:Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;
        //    21: astore_3        /* box */
        //    22: aload_3         /* box */
        //    23: invokevirtual   net/ndrei/teslacorelib/inventory/BoundingRectangle.isEmpty:()Z
        //    26: ifne            231
        //    29: aload_1         /* container */
        //    30: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.getTeslaContainer:()Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;
        //    33: ifnull          231
        //    36: aload_0         /* this */
        //    37: aload_1         /* container */
        //    38: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.getTeslaContainer:()Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;
        //    41: dup            
        //    42: ifnonnull       48
        //    45: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    48: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getSlots:(Lnet/ndrei/teslacorelib/containers/BasicTeslaContainer;)Ljava/util/List;
        //    51: checkcast       Ljava/lang/Iterable;
        //    54: astore          $receiver$iv
        //    56: iconst_0       
        //    57: istore          index$iv
        //    59: aload           $receiver$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          6
        //    68: aload           6
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            230
        //    78: aload           6
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          item$iv
        //    87: iload           index$iv
        //    89: iinc            index$iv, 1
        //    92: aload           item$iv
        //    94: checkcast       Lnet/minecraft/inventory/Slot;
        //    97: astore          8
        //    99: istore          index
        //   101: aload_2         /* result */
        //   102: new             Lnet/ndrei/teslacorelib/gui/TiledRenderedGuiPiece;
        //   105: dup            
        //   106: aload           it
        //   108: getfield        net/minecraft/inventory/Slot.field_75223_e:I
        //   111: iconst_1       
        //   112: isub           
        //   113: aload           it
        //   115: getfield        net/minecraft/inventory/Slot.field_75221_f:I
        //   118: iconst_1       
        //   119: isub           
        //   120: bipush          18
        //   122: bipush          18
        //   124: iconst_1       
        //   125: iconst_1       
        //   126: getstatic       net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer.Companion:Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer$Companion;
        //   129: invokevirtual   net/ndrei/teslacorelib/gui/BasicTeslaGuiContainer$Companion.getMACHINE_BACKGROUND:()Lnet/minecraft/util/ResourceLocation;
        //   132: bipush          108
        //   134: sipush          225
        //   137: aload_0         /* this */
        //   138: getfield        net/ndrei/teslacorelib/inventory/ColoredItemHandler.color:Lnet/minecraft/item/EnumDyeColor;
        //   141: invokespecial   net/ndrei/teslacorelib/gui/TiledRenderedGuiPiece.<init>:(IIIIIILnet/minecraft/util/ResourceLocation;IILnet/minecraft/item/EnumDyeColor;)V
        //   144: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   149: pop            
        //   150: aload_0         /* this */
        //   151: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getInnerHandler:()Lnet/minecraftforge/items/IItemHandler;
        //   154: instanceof      Lnet/ndrei/teslacorelib/inventory/LockableItemHandler;
        //   157: ifeq            226
        //   160: aload_2         /* result */
        //   161: new             Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler$getGuiContainerPieces$$inlined$forEachIndexed$lambda$1;
        //   164: dup            
        //   165: iload           index
        //   167: aload           it
        //   169: aload           it
        //   171: getfield        net/minecraft/inventory/Slot.field_75223_e:I
        //   174: iconst_1       
        //   175: isub           
        //   176: aload           it
        //   178: getfield        net/minecraft/inventory/Slot.field_75221_f:I
        //   181: iconst_1       
        //   182: isub           
        //   183: aload_0         /* this */
        //   184: aload_2         /* result */
        //   185: invokespecial   net/ndrei/teslacorelib/inventory/ColoredItemHandler$getGuiContainerPieces$$inlined$forEachIndexed$lambda$1.<init>:(ILnet/minecraft/inventory/Slot;IILnet/ndrei/teslacorelib/inventory/ColoredItemHandler;Ljava/util/List;)V
        //   188: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   193: pop            
        //   194: aload_2         /* result */
        //   195: new             Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler$getGuiContainerPieces$$inlined$forEachIndexed$lambda$2;
        //   198: dup            
        //   199: aload           it
        //   201: aload           it
        //   203: getfield        net/minecraft/inventory/Slot.field_75223_e:I
        //   206: aload           it
        //   208: getfield        net/minecraft/inventory/Slot.field_75221_f:I
        //   211: bipush          18
        //   213: bipush          18
        //   215: aload_0         /* this */
        //   216: aload_2         /* result */
        //   217: invokespecial   net/ndrei/teslacorelib/inventory/ColoredItemHandler$getGuiContainerPieces$$inlined$forEachIndexed$lambda$2.<init>:(Lnet/minecraft/inventory/Slot;IIIILnet/ndrei/teslacorelib/inventory/ColoredItemHandler;Ljava/util/List;)V
        //   220: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   225: pop            
        //   226: nop            
        //   227: goto            68
        //   230: nop            
        //   231: aload_2         /* result */
        //   232: areturn        
        //    Signature:
        //  (Lnet/ndrei/teslacorelib/gui/BasicTeslaGuiContainer<*>;)Ljava/util/List<Lnet/ndrei/teslacorelib/gui/IGuiContainerPiece;>;
        //    StackMapTable: 00 05 FF 00 30 00 04 07 00 02 07 00 9C 07 00 4E 07 00 52 00 02 07 00 02 07 00 70 FE 00 13 07 00 6A 01 07 00 72 FE 00 9D 07 00 D1 07 00 AB 01 F8 00 03 F8 00 00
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
    protected final IFilteredItemHandler getItemHandlerForContainer() {
        if (this.containerItemHandler == null) {
            this.containerItemHandler = (IFilteredItemHandler)new ColoredItemHandler$itemHandlerForContainer.ColoredItemHandler$itemHandlerForContainer$1(this, this.getInnerHandler());
        }
        final IFilteredItemHandler containerItemHandler = this.containerItemHandler;
        if (containerItemHandler == null) {
            Intrinsics.throwNpe();
        }
        return containerItemHandler;
    }
    
    @NotNull
    public final EnumDyeColor getColor() {
        return this.color;
    }
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @Nullable
    public final Integer getIndex() {
        return this.index;
    }
    
    @NotNull
    public final BoundingRectangle getBoundingBox() {
        return this.boundingBox;
    }
    
    public ColoredItemHandler(@NotNull final IItemHandler handler, @NotNull final EnumDyeColor color, @NotNull final String name, @Nullable final Integer index, @NotNull final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        super(handler);
        this.color = color;
        this.name = name;
        this.index = index;
        this.boundingBox = boundingBox;
    }
    
    public ColoredItemHandler(@NotNull final IItemHandler handler, @NotNull final EnumDyeColor color, @NotNull final String name, @NotNull final BoundingRectangle boundingBox) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        Intrinsics.checkParameterIsNotNull((Object)color, "color");
        Intrinsics.checkParameterIsNotNull((Object)name, "name");
        Intrinsics.checkParameterIsNotNull((Object)boundingBox, "boundingBox");
        this(handler, color, name, null, boundingBox);
    }
}
