// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b6\b\u0086\u0001\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7¨\u00069" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialColors;", "", "color", "", "(Ljava/lang/String;II)V", "getColor", "()I", "WOOD", "STONE", "IRON", "GOLD", "COAL", "DIAMOND", "EMERALD", "LAPIS", "REDSTONE", "ADAMANTINE", "ANTIMONY", "AQUARIUM", "BISMUTH", "BRASS", "BRONZE", "COLDIRON", "COPPER", "CUPRONICKEL", "ELECTRUM", "INVAR", "LEAD", "MERCURY", "MITHRIL", "NICKEL", "PEWTER", "PLATINUM", "SILVER", "STARSTEEL", "STEEL", "TIN", "ZINC", "ALUMINUM", "ALUMINUM_BRASS", "CADMIUM", "CHROMIUM", "GALVANIZED_STEEL", "IRIDIUM", "MAGNESIUM", "MANGANESE", "NICHROME", "OSMIUM", "PLUTONIUM", "RUTILE", "STAINLESS_STEEL", "TANTALUM", "TITANIUM", "TUNGSTEN", "URANIUM", "ZIRCONIUM", "Companion", "tesla-core-lib" })
public enum MaterialColors
{
    WOOD(8804653), 
    STONE(8421504), 
    IRON(14200723), 
    GOLD(16576075), 
    COAL(4144959), 
    DIAMOND(6155509), 
    EMERALD(1564002), 
    LAPIS(3432131), 
    REDSTONE(13959168), 
    ADAMANTINE(5454143), 
    ANTIMONY(14214110), 
    AQUARIUM(0), 
    BISMUTH(14538699), 
    BRASS(16769908), 
    BRONZE(16229711), 
    COLDIRON(13094640), 
    COPPER(16752504), 
    CUPRONICKEL(13151087), 
    ELECTRUM(16773811), 
    INVAR(13815224), 
    LEAD(8092539), 
    MERCURY(0), 
    MITHRIL(16056319), 
    NICKEL(15663083), 
    PEWTER(9606815), 
    PLATINUM(15925247), 
    SILVER(16777215), 
    STARSTEEL(5454143), 
    STEEL(14017509), 
    TIN(16775150), 
    ZINC(12369084), 
    ALUMINUM(12961985), 
    ALUMINUM_BRASS(15444566), 
    CADMIUM(13227226), 
    CHROMIUM(13487567), 
    GALVANIZED_STEEL(10200738), 
    IRIDIUM(16313804), 
    MAGNESIUM(8355703), 
    MANGANESE(16109530), 
    NICHROME(14590036), 
    OSMIUM(8162969), 
    PLUTONIUM(11744234), 
    RUTILE(12554891), 
    STAINLESS_STEEL(12959681), 
    TANTALUM(12893890), 
    TITANIUM(7567486), 
    TUNGSTEN(9868950), 
    URANIUM(10990405), 
    ZIRCONIUM(9607059);
    
    private final int color;
    public static final Companion Companion;
    
    static {
        Companion = new Companion(null);
    }
    
    public final int getColor() {
        return this.color;
    }
    
    protected MaterialColors(final int color) {
        this.color = color;
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialColors$Companion;", "", "()V", "getColor", "", "material", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "tesla-core-lib" })
    public static final class Companion
    {
        @Nullable
        public final Integer getColor(@NotNull final String material) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "material"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: invokestatic    net/ndrei/teslacorelib/MaterialColors.values:()[Lnet/ndrei/teslacorelib/MaterialColors;
            //     9: astore_2       
            //    10: nop            
            //    11: aload_2         /* $receiver$iv */
            //    12: arraylength    
            //    13: istore_3       
            //    14: iconst_0       
            //    15: istore          4
            //    17: iload           4
            //    19: iload_3        
            //    20: if_icmpge       77
            //    23: aload_2         /* $receiver$iv */
            //    24: iload           4
            //    26: aaload         
            //    27: astore          element$iv
            //    29: aload           element$iv
            //    31: astore          it
            //    33: aload           it
            //    35: invokevirtual   net/ndrei/teslacorelib/MaterialColors.name:()Ljava/lang/String;
            //    38: aload_1         /* material */
            //    39: astore          7
            //    41: astore          8
            //    43: aload           7
            //    45: invokevirtual   java/lang/String.toUpperCase:()Ljava/lang/String;
            //    48: dup            
            //    49: ldc             "(this as java.lang.String).toUpperCase()"
            //    51: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    54: astore          9
            //    56: aload           8
            //    58: aload           9
            //    60: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //    63: ifeq            71
            //    66: aload           element$iv
            //    68: goto            78
            //    71: iinc            4, 1
            //    74: goto            17
            //    77: aconst_null    
            //    78: dup            
            //    79: ifnull          91
            //    82: invokevirtual   net/ndrei/teslacorelib/MaterialColors.getColor:()I
            //    85: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //    88: goto            93
            //    91: pop            
            //    92: aconst_null    
            //    93: areturn        
            //    StackMapTable: 00 06 FE 00 11 07 00 29 01 01 FF 00 35 00 0A 07 00 02 07 00 2F 07 00 29 01 01 07 00 19 07 00 19 07 00 2F 07 00 2F 07 00 2F 00 00 FF 00 05 00 05 07 00 02 07 00 2F 07 00 29 01 01 00 00 40 07 00 19 4C 07 00 19 41 07 00 40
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private Companion() {
        }
    }
}
