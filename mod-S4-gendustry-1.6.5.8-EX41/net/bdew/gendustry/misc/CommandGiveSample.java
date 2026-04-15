// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import scala.Some;
import scala.runtime.NonLocalReturnControl;
import scala.Function0;
import scala.reflect.ClassTag$;
import scala.collection.SeqLike;
import scala.collection.Seq$;
import scala.Predef$;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import scala.runtime.BoxesRunTime;
import forestry.api.genetics.IAllele;
import scala.collection.immutable.Map$;
import net.bdew.gendustry.forestry.GeneticsHelper$;
import scala.collection.MapLike;
import scala.Tuple2;
import scala.collection.Seq;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.command.ICommandSender;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.collection.mutable.Iterable$;
import forestry.api.genetics.AlleleManager;
import scala.collection.JavaConversions$;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import net.minecraft.command.CommandBase;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mb\u0001B\u0001\u0003\u0001-\u0011\u0011cQ8n[\u0006tGmR5wKN\u000bW\u000e\u001d7f\u0015\t\u0019A!\u0001\u0003nSN\u001c'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\ti!#D\u0001\u000f\u0015\ty\u0001#A\u0004d_6l\u0017M\u001c3\u000b\u0005EA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019bBA\u0006D_6l\u0017M\u001c3CCN,\u0007\"B\u000b\u0001\t\u00031\u0012A\u0002\u001fj]&$h\bF\u0001\u0018!\tA\u0002!D\u0001\u0003\u0011\u0015Q\u0002\u0001\"\u0011\u001c\u0003\u001d9W\r\u001e(b[\u0016$\u0012\u0001\b\t\u0003;\tj\u0011A\b\u0006\u0003?\u0001\nA\u0001\\1oO*\t\u0011%\u0001\u0003kCZ\f\u0017BA\u0012\u001f\u0005\u0019\u0019FO]5oO\")Q\u0005\u0001C!M\u0005Qr-\u001a;SKF,\u0018N]3e!\u0016\u0014X.[:tS>tG*\u001a<fYR\tq\u0005\u0005\u0002)W5\t\u0011FC\u0001+\u0003\u0015\u00198-\u00197b\u0013\ta\u0013FA\u0002J]RDQA\f\u0001\u0005B=\n\u0001bZ3u+N\fw-\u001a\u000b\u00039ABQ!M\u0017A\u0002I\n\u0011a\u0019\t\u0003\u001bMJ!\u0001\u000e\b\u0003\u001d%\u001bu.\\7b]\u0012\u001cVM\u001c3fe\"Aa\u0007\u0001EC\u0002\u0013\u0005q'\u0001\u0006wC2LGMU8piN,\u0012\u0001\u000f\t\u0004sqbbB\u0001\u0015;\u0013\tY\u0014&A\u0004qC\u000e\\\u0017mZ3\n\u0005ur$\u0001\u0002'jgRT!aO\u0015\t\u0011\u0001\u0003\u0001\u0012!Q!\na\n1B^1mS\u0012\u0014vn\u001c;tA!A!\t\u0001EC\u0002\u0013\u0005q'\u0001\u0007wC2LG-\u00117mK2,7\u000f\u0003\u0005E\u0001!\u0005\t\u0015)\u00039\u000351\u0018\r\\5e\u00032dW\r\\3tA!)a\t\u0001C\u0001\u000f\u0006\u0001b/\u00197jI\u000eC'o\\7pg>lWm\u001d\u000b\u0003\u0011F\u00032!\u0013'O\u001b\u0005Q%BA&*\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003\u001b*\u00131aU3r!\u0011As\nH\u0014\n\u0005AK#A\u0002+va2,'\u0007C\u0003S\u000b\u0002\u00071+\u0001\u0003s_>$\bC\u0001+\\\u001b\u0005)&B\u0001,X\u0003!9WM\\3uS\u000e\u001c(B\u0001-Z\u0003\r\t\u0007/\u001b\u0006\u00025\u0006Aam\u001c:fgR\u0014\u00180\u0003\u0002]+\na\u0011j\u00159fG&,7OU8pi\")a\f\u0001C\u0001?\u0006i\u0011n\u001d,bY&$\u0017\t\u001c7fY\u0016$B\u0001Y2eMB\u0011\u0001&Y\u0005\u0003E&\u0012qAQ8pY\u0016\fg\u000eC\u0003S;\u0002\u00071\u000bC\u0003f;\u0002\u0007q%\u0001\u0006dQJ|Wn\\:p[\u0016DQaZ/A\u0002!\fa!\u00197mK2,\u0007C\u0001+j\u0013\tQWKA\u0004J\u00032dW\r\\3\t\u000b1\u0004A\u0011I7\u0002\u000f\u0015DXmY;uKR!a.\u001d={!\tAs.\u0003\u0002qS\t!QK\\5u\u0011\u0015\u00118\u000e1\u0001t\u0003\u0019\u0019XM\u001d<feB\u0011AO^\u0007\u0002k*\u0011!\u000fE\u0005\u0003oV\u0014q\"T5oK\u000e\u0014\u0018M\u001a;TKJ4XM\u001d\u0005\u0006s.\u0004\rAM\u0001\u0007g\u0016tG-\u001a:\t\u000bm\\\u0007\u0019\u0001?\u0002\rA\f'/Y7t!\rASp`\u0005\u0003}&\u0012Q!\u0011:sCf\u0004B!!\u0001\u0002\b9\u0019\u0001&a\u0001\n\u0007\u0005\u0015\u0011&\u0001\u0004Qe\u0016$WMZ\u0005\u0004G\u0005%!bAA\u0003S!9\u0011Q\u0002\u0001\u0005B\u0005=\u0011!E4fiR\u000b'mQ8na2,G/[8ogRQ\u0011\u0011CA\u000e\u0003;\ty\"!\t\u0011\u000b\u0005M\u0011\u0011D@\u000e\u0005\u0005U!bAA\fA\u0005!Q\u000f^5m\u0013\ri\u0014Q\u0003\u0005\u0007e\u0006-\u0001\u0019A:\t\re\fY\u00011\u00013\u0011\u0019Y\u00181\u0002a\u0001y\"A\u00111EA\u0006\u0001\u0004\t)#A\u0002q_N\u0004B!a\n\u000205\u0011\u0011\u0011\u0006\u0006\u0005\u0003W\ti#\u0001\u0003nCRD'bAA\f!%!\u0011\u0011GA\u0015\u0005!\u0011En\\2l!>\u001c\b")
public class CommandGiveSample extends CommandBase
{
    private List<String> validRoots;
    private List<String> validAlleles;
    private volatile byte bitmap$0;
    
    private List validRoots$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.validRoots = (List<String>)((TraversableOnce)JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getSpeciesRoot()).map((Function1)new CommandGiveSample$$anonfun$validRoots.CommandGiveSample$$anonfun$validRoots$1(this), Iterable$.MODULE$.canBuildFrom())).toList();
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.validRoots;
        }
    }
    
    private List validAlleles$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.validAlleles = (List<String>)((TraversableOnce)JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getRegisteredAlleles()).map((Function1)new CommandGiveSample$$anonfun$validAlleles.CommandGiveSample$$anonfun$validAlleles$1(this), Iterable$.MODULE$.canBuildFrom())).toList();
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.validAlleles;
        }
    }
    
    public String func_71517_b() {
        return "givesample";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender c) {
        return "gendustry.givesample.usage";
    }
    
    public List<String> validRoots() {
        return (List<String>)(((byte)(this.bitmap$0 & 0x1) == 0) ? this.validRoots$lzycompute() : this.validRoots);
    }
    
    public List<String> validAlleles() {
        return (List<String>)(((byte)(this.bitmap$0 & 0x2) == 0) ? this.validAlleles$lzycompute() : this.validAlleles);
    }
    
    public Seq<Tuple2<String, Object>> validChromosomes(final ISpeciesRoot root) {
        return (Seq<Tuple2<String, Object>>)((MapLike)GeneticsHelper$.MODULE$.getCleanKaryotype(root).map((Function1)new CommandGiveSample$$anonfun$validChromosomes.CommandGiveSample$$anonfun$validChromosomes$1(this), Map$.MODULE$.canBuildFrom())).toSeq();
    }
    
    public boolean isValidAllele(final ISpeciesRoot root, final int chromosome, final IAllele allele) {
        return GeneticsHelper$.MODULE$.getCleanKaryotype(root).get((Object)BoxesRunTime.boxToInteger(chromosome)).exists((Function1)new CommandGiveSample$$anonfun$isValidAllele.CommandGiveSample$$anonfun$isValidAllele$1(this, allele));
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] params) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: arraylength    
        //     2: iconst_3       
        //     3: if_icmpeq       20
        //     6: new             Lnet/minecraft/command/WrongUsageException;
        //     9: dup            
        //    10: ldc             "gendustry.givesample.usage"
        //    12: iconst_0       
        //    13: anewarray       Ljava/lang/Object;
        //    16: invokespecial   net/minecraft/command/WrongUsageException.<init>:(Ljava/lang/String;[Ljava/lang/Object;)V
        //    19: athrow         
        //    20: aload_2         /* sender */
        //    21: invokestatic    net/minecraft/command/CommandBase.func_71521_c:(Lnet/minecraft/command/ICommandSender;)Lnet/minecraft/entity/player/EntityPlayerMP;
        //    24: astore          player
        //    26: aload_3         /* params */
        //    27: iconst_0       
        //    28: aaload         
        //    29: astore          rootUid
        //    31: aload_3         /* params */
        //    32: iconst_1       
        //    33: aaload         
        //    34: astore          chromosomeName
        //    36: aload_3         /* params */
        //    37: iconst_2       
        //    38: aaload         
        //    39: astore          alleleUid
        //    41: aload_0         /* this */
        //    42: invokevirtual   net/bdew/gendustry/misc/CommandGiveSample.validRoots:()Lscala/collection/immutable/List;
        //    45: aload           rootUid
        //    47: invokevirtual   scala/collection/immutable/List.contains:(Ljava/lang/Object;)Z
        //    50: ifeq            249
        //    53: aload_0         /* this */
        //    54: invokevirtual   net/bdew/gendustry/misc/CommandGiveSample.validAlleles:()Lscala/collection/immutable/List;
        //    57: aload           alleleUid
        //    59: invokevirtual   scala/collection/immutable/List.contains:(Ljava/lang/Object;)Z
        //    62: ifeq            229
        //    65: getstatic       forestry/api/genetics/AlleleManager.alleleRegistry:Lforestry/api/genetics/IAlleleRegistry;
        //    68: aload           rootUid
        //    70: invokeinterface forestry/api/genetics/IAlleleRegistry.getSpeciesRoot:(Ljava/lang/String;)Lforestry/api/genetics/ISpeciesRoot;
        //    75: astore          root
        //    77: aload_0         /* this */
        //    78: aload           root
        //    80: invokevirtual   net/bdew/gendustry/misc/CommandGiveSample.validChromosomes:(Lforestry/api/genetics/ISpeciesRoot;)Lscala/collection/Seq;
        //    83: getstatic       scala/Predef$.MODULE$:Lscala/Predef$;
        //    86: invokevirtual   scala/Predef$.$conforms:()Lscala/Predef$$less$colon$less;
        //    89: invokeinterface scala/collection/Seq.toMap:(Lscala/Predef$$less$colon$less;)Lscala/collection/immutable/Map;
        //    94: aload           chromosomeName
        //    96: new             Lnet/bdew/gendustry/misc/CommandGiveSample$$anonfun$1;
        //    99: dup            
        //   100: aload_0         /* this */
        //   101: aload           chromosomeName
        //   103: invokespecial   net/bdew/gendustry/misc/CommandGiveSample$$anonfun$1.<init>:(Lnet/bdew/gendustry/misc/CommandGiveSample;Ljava/lang/String;)V
        //   106: invokeinterface scala/collection/immutable/Map.getOrElse:(Ljava/lang/Object;Lscala/Function0;)Ljava/lang/Object;
        //   111: invokestatic    scala/runtime/BoxesRunTime.unboxToInt:(Ljava/lang/Object;)I
        //   114: istore          chromosome
        //   116: getstatic       forestry/api/genetics/AlleleManager.alleleRegistry:Lforestry/api/genetics/IAlleleRegistry;
        //   119: aload           alleleUid
        //   121: invokeinterface forestry/api/genetics/IAlleleRegistry.getAllele:(Ljava/lang/String;)Lforestry/api/genetics/IAllele;
        //   126: astore          allele
        //   128: aload_0         /* this */
        //   129: aload           root
        //   131: iload           chromosome
        //   133: aload           allele
        //   135: invokevirtual   net/bdew/gendustry/misc/CommandGiveSample.isValidAllele:(Lforestry/api/genetics/ISpeciesRoot;ILforestry/api/genetics/IAllele;)Z
        //   138: ifeq            214
        //   141: getstatic       net/bdew/gendustry/items/GeneSample$.MODULE$:Lnet/bdew/gendustry/items/GeneSample$;
        //   144: new             Lnet/bdew/gendustry/forestry/GeneSampleInfo;
        //   147: dup            
        //   148: aload           root
        //   150: iload           chromosome
        //   152: aload           allele
        //   154: invokespecial   net/bdew/gendustry/forestry/GeneSampleInfo.<init>:(Lforestry/api/genetics/ISpeciesRoot;ILforestry/api/genetics/IAllele;)V
        //   157: invokevirtual   net/bdew/gendustry/items/GeneSample$.newStack:(Lnet/bdew/gendustry/forestry/GeneSampleInfo;)Lnet/minecraft/item/ItemStack;
        //   160: astore          sample
        //   162: aload           player
        //   164: aload           sample
        //   166: fconst_0       
        //   167: invokevirtual   net/minecraft/entity/player/EntityPlayerMP.func_70099_a:(Lnet/minecraft/item/ItemStack;F)Lnet/minecraft/entity/item/EntityItem;
        //   170: astore          entity
        //   172: aload           entity
        //   174: iconst_0       
        //   175: invokevirtual   net/minecraft/entity/item/EntityItem.func_174867_a:(I)V
        //   178: aload_2         /* sender */
        //   179: aload_0         /* this */
        //   180: ldc_w           "gendustry.givesample.success"
        //   183: iconst_4       
        //   184: anewarray       Ljava/lang/Object;
        //   187: dup            
        //   188: iconst_0       
        //   189: aload           rootUid
        //   191: aastore        
        //   192: dup            
        //   193: iconst_1       
        //   194: aload           chromosomeName
        //   196: aastore        
        //   197: dup            
        //   198: iconst_2       
        //   199: aload           alleleUid
        //   201: aastore        
        //   202: dup            
        //   203: iconst_3       
        //   204: aload           player
        //   206: invokevirtual   net/minecraft/entity/player/EntityPlayerMP.func_145748_c_:()Lnet/minecraft/util/text/ITextComponent;
        //   209: aastore        
        //   210: invokestatic    net/minecraft/command/CommandBase.func_152373_a:(Lnet/minecraft/command/ICommandSender;Lnet/minecraft/command/ICommand;Ljava/lang/String;[Ljava/lang/Object;)V
        //   213: return         
        //   214: new             Lnet/minecraft/command/CommandException;
        //   217: dup            
        //   218: ldc_w           "gendustry.givesample.error.invalid"
        //   221: iconst_0       
        //   222: anewarray       Ljava/lang/Object;
        //   225: invokespecial   net/minecraft/command/CommandException.<init>:(Ljava/lang/String;[Ljava/lang/Object;)V
        //   228: athrow         
        //   229: new             Lnet/minecraft/command/CommandException;
        //   232: dup            
        //   233: ldc_w           "gendustry.givesample.error.allele"
        //   236: iconst_1       
        //   237: anewarray       Ljava/lang/Object;
        //   240: dup            
        //   241: iconst_0       
        //   242: aload           7
        //   244: aastore        
        //   245: invokespecial   net/minecraft/command/CommandException.<init>:(Ljava/lang/String;[Ljava/lang/Object;)V
        //   248: athrow         
        //   249: new             Lnet/minecraft/command/CommandException;
        //   252: dup            
        //   253: ldc_w           "gendustry.givesample.error.root"
        //   256: iconst_1       
        //   257: anewarray       Ljava/lang/Object;
        //   260: dup            
        //   261: iconst_0       
        //   262: aload           5
        //   264: aastore        
        //   265: invokespecial   net/minecraft/command/CommandException.<init>:(Ljava/lang/String;[Ljava/lang/Object;)V
        //   268: athrow         
        //    StackMapTable: 00 04 14 FF 00 C1 00 0B 07 00 02 07 01 12 07 01 14 07 01 16 07 00 FC 07 01 18 07 01 18 07 01 18 07 01 1A 01 07 01 1C 00 00 F8 00 0E 13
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
    
    public java.util.List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] params, final BlockPos pos) {
        final Object o = new Object();
        java.util.List list;
        try {
            final Seq seq = Predef$.MODULE$.refArrayOps((Object[])params).toSeq();
            final Some unapplySeq = Seq$.MODULE$.unapplySeq(seq);
            java.util.List func_71530_a;
            if (!unapplySeq.isEmpty() && unapplySeq.get() != null && ((SeqLike)unapplySeq.get()).lengthCompare(1) == 0) {
                func_71530_a = CommandBase.func_71530_a(params, (String[])this.validRoots().toArray(ClassTag$.MODULE$.apply((Class)String.class)));
            }
            else {
                final Some unapplySeq2 = Seq$.MODULE$.unapplySeq(seq);
                if (!unapplySeq2.isEmpty() && unapplySeq2.get() != null && ((SeqLike)unapplySeq2.get()).lengthCompare(2) == 0) {
                    final String rootUid = (String)((SeqLike)unapplySeq2.get()).apply(0);
                    java.util.List func_71530_a2;
                    if (this.validRoots().contains((Object)rootUid)) {
                        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(rootUid);
                        func_71530_a2 = CommandBase.func_71530_a(params, (String[])((TraversableOnce)this.validChromosomes(root).map((Function1)new CommandGiveSample$$anonfun$getTabCompletions.CommandGiveSample$$anonfun$getTabCompletions$1(this), Seq$.MODULE$.canBuildFrom())).toArray(ClassTag$.MODULE$.apply((Class)String.class)));
                    }
                    else {
                        func_71530_a2 = null;
                    }
                    func_71530_a = func_71530_a2;
                }
                else {
                    final Some unapplySeq3 = Seq$.MODULE$.unapplySeq(seq);
                    if (!unapplySeq3.isEmpty() && unapplySeq3.get() != null && ((SeqLike)unapplySeq3.get()).lengthCompare(3) == 0) {
                        final String rootUid2 = (String)((SeqLike)unapplySeq3.get()).apply(0);
                        final String chromosomeName = (String)((SeqLike)unapplySeq3.get()).apply(1);
                        java.util.List func_71530_a3;
                        if (this.validRoots().contains((Object)rootUid2)) {
                            final ISpeciesRoot root2 = AlleleManager.alleleRegistry.getSpeciesRoot(rootUid2);
                            final int chromosome = BoxesRunTime.unboxToInt(this.validChromosomes(root2).toMap(Predef$.MODULE$.$conforms()).getOrElse((Object)chromosomeName, (Function0)new CommandGiveSample$$anonfun.CommandGiveSample$$anonfun$2(this, o)));
                            final Seq valid = ((MapLike)JavaConversions$.MODULE$.mapAsScalaMap(AlleleManager.alleleRegistry.getRegisteredAlleles()).filter((Function1)new CommandGiveSample$$anonfun.CommandGiveSample$$anonfun$3(this, root2, chromosome))).keys().toSeq();
                            func_71530_a3 = CommandBase.func_71530_a(params, (String[])valid.toArray(ClassTag$.MODULE$.apply((Class)String.class)));
                        }
                        else {
                            func_71530_a3 = null;
                        }
                        func_71530_a = func_71530_a3;
                    }
                    else {
                        func_71530_a = null;
                    }
                }
            }
            list = func_71530_a;
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            list = (java.util.List)nonLocalReturnControl.value();
        }
        return list;
    }
}
