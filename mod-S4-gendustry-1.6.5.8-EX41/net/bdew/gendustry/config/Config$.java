// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import java.io.File;
import net.bdew.lib.gui.GuiHandler;

public final class Config$
{
    public static final Config$ MODULE$;
    private final GuiHandler guiHandler;
    private boolean neiAddSamples;
    private boolean neiAddMutagenProducerRecipes;
    private boolean neiAddMutatronRecipes;
    private boolean neiAddSamplerRecipes;
    private boolean neiAddImprinterRecipes;
    private boolean neiAddExtractorRecipes;
    private boolean neiAddLiquifierRecipes;
    private boolean neiAddReplicatorRecipes;
    private boolean neiAddTransposerRecipes;
    private String powerShowUnits;
    private float powerShowMultiplier;
    private boolean renderBeeEffects;
    private int beeEffectFrequency;
    
    static {
        new Config$();
    }
    
    public GuiHandler guiHandler() {
        return this.guiHandler;
    }
    
    public boolean neiAddSamples() {
        return this.neiAddSamples;
    }
    
    public void neiAddSamples_$eq(final boolean x$1) {
        this.neiAddSamples = x$1;
    }
    
    public boolean neiAddMutagenProducerRecipes() {
        return this.neiAddMutagenProducerRecipes;
    }
    
    public void neiAddMutagenProducerRecipes_$eq(final boolean x$1) {
        this.neiAddMutagenProducerRecipes = x$1;
    }
    
    public boolean neiAddMutatronRecipes() {
        return this.neiAddMutatronRecipes;
    }
    
    public void neiAddMutatronRecipes_$eq(final boolean x$1) {
        this.neiAddMutatronRecipes = x$1;
    }
    
    public boolean neiAddSamplerRecipes() {
        return this.neiAddSamplerRecipes;
    }
    
    public void neiAddSamplerRecipes_$eq(final boolean x$1) {
        this.neiAddSamplerRecipes = x$1;
    }
    
    public boolean neiAddImprinterRecipes() {
        return this.neiAddImprinterRecipes;
    }
    
    public void neiAddImprinterRecipes_$eq(final boolean x$1) {
        this.neiAddImprinterRecipes = x$1;
    }
    
    public boolean neiAddExtractorRecipes() {
        return this.neiAddExtractorRecipes;
    }
    
    public void neiAddExtractorRecipes_$eq(final boolean x$1) {
        this.neiAddExtractorRecipes = x$1;
    }
    
    public boolean neiAddLiquifierRecipes() {
        return this.neiAddLiquifierRecipes;
    }
    
    public void neiAddLiquifierRecipes_$eq(final boolean x$1) {
        this.neiAddLiquifierRecipes = x$1;
    }
    
    public boolean neiAddReplicatorRecipes() {
        return this.neiAddReplicatorRecipes;
    }
    
    public void neiAddReplicatorRecipes_$eq(final boolean x$1) {
        this.neiAddReplicatorRecipes = x$1;
    }
    
    public boolean neiAddTransposerRecipes() {
        return this.neiAddTransposerRecipes;
    }
    
    public void neiAddTransposerRecipes_$eq(final boolean x$1) {
        this.neiAddTransposerRecipes = x$1;
    }
    
    public String powerShowUnits() {
        return this.powerShowUnits;
    }
    
    public void powerShowUnits_$eq(final String x$1) {
        this.powerShowUnits = x$1;
    }
    
    public float powerShowMultiplier() {
        return this.powerShowMultiplier;
    }
    
    public void powerShowMultiplier_$eq(final float x$1) {
        this.powerShowMultiplier = x$1;
    }
    
    public boolean renderBeeEffects() {
        return this.renderBeeEffects;
    }
    
    public void renderBeeEffects_$eq(final boolean x$1) {
        this.renderBeeEffects = x$1;
    }
    
    public int beeEffectFrequency() {
        return this.beeEffectFrequency;
    }
    
    public void beeEffectFrequency_$eq(final int x$1) {
        this.beeEffectFrequency = x$1;
    }
    
    public void load(final File cfg) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_1         /* cfg */
        //     5: invokespecial   net/minecraftforge/common/config/Configuration.<init>:(Ljava/io/File;)V
        //     8: astore_2        /* c */
        //     9: aload_2         /* c */
        //    10: invokevirtual   net/minecraftforge/common/config/Configuration.load:()V
        //    13: aload_0         /* this */
        //    14: aload_2         /* c */
        //    15: ldc             "NEI"
        //    17: ldc             "Add Samples to Search"
        //    19: iconst_1       
        //    20: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //    23: iconst_0       
        //    24: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //    27: invokevirtual   net/bdew/gendustry/config/Config$.neiAddSamples_$eq:(Z)V
        //    30: aload_0         /* this */
        //    31: aload_2         /* c */
        //    32: ldc             "NEI"
        //    34: ldc             "Add Mutagen Producer Recipes"
        //    36: iconst_1       
        //    37: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //    40: iconst_0       
        //    41: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //    44: invokevirtual   net/bdew/gendustry/config/Config$.neiAddMutagenProducerRecipes_$eq:(Z)V
        //    47: aload_0         /* this */
        //    48: aload_2         /* c */
        //    49: ldc             "NEI"
        //    51: ldc             "Add Mutatron Recipes"
        //    53: iconst_1       
        //    54: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //    57: iconst_0       
        //    58: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //    61: invokevirtual   net/bdew/gendustry/config/Config$.neiAddMutatronRecipes_$eq:(Z)V
        //    64: aload_0         /* this */
        //    65: aload_2         /* c */
        //    66: ldc             "NEI"
        //    68: ldc             "Add Sampler Recipes"
        //    70: iconst_1       
        //    71: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //    74: iconst_0       
        //    75: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //    78: invokevirtual   net/bdew/gendustry/config/Config$.neiAddSamplerRecipes_$eq:(Z)V
        //    81: aload_0         /* this */
        //    82: aload_2         /* c */
        //    83: ldc             "NEI"
        //    85: ldc             "Add Imprinter Recipes"
        //    87: iconst_1       
        //    88: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //    91: iconst_0       
        //    92: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //    95: invokevirtual   net/bdew/gendustry/config/Config$.neiAddImprinterRecipes_$eq:(Z)V
        //    98: aload_0         /* this */
        //    99: aload_2         /* c */
        //   100: ldc             "NEI"
        //   102: ldc             "Add Extractor Recipes"
        //   104: iconst_1       
        //   105: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //   108: iconst_0       
        //   109: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //   112: invokevirtual   net/bdew/gendustry/config/Config$.neiAddExtractorRecipes_$eq:(Z)V
        //   115: aload_0         /* this */
        //   116: aload_2         /* c */
        //   117: ldc             "NEI"
        //   119: ldc             "Add Liquifier Recipes"
        //   121: iconst_1       
        //   122: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //   125: iconst_0       
        //   126: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //   129: invokevirtual   net/bdew/gendustry/config/Config$.neiAddLiquifierRecipes_$eq:(Z)V
        //   132: aload_0         /* this */
        //   133: aload_2         /* c */
        //   134: ldc             "NEI"
        //   136: ldc             "Add Replicator Recipes"
        //   138: iconst_1       
        //   139: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //   142: iconst_0       
        //   143: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //   146: invokevirtual   net/bdew/gendustry/config/Config$.neiAddReplicatorRecipes_$eq:(Z)V
        //   149: aload_0         /* this */
        //   150: aload_2         /* c */
        //   151: ldc             "NEI"
        //   153: ldc             "Add Transposer Recipes"
        //   155: iconst_1       
        //   156: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //   159: iconst_0       
        //   160: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //   163: invokevirtual   net/bdew/gendustry/config/Config$.neiAddTransposerRecipes_$eq:(Z)V
        //   166: aload_0         /* this */
        //   167: aload_2         /* c */
        //   168: ldc             "Rendering"
        //   170: ldc             "Render Bee Effects"
        //   172: iconst_1       
        //   173: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Z)Lnet/minecraftforge/common/config/Property;
        //   176: iconst_0       
        //   177: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:(Z)Z
        //   180: invokevirtual   net/bdew/gendustry/config/Config$.renderBeeEffects_$eq:(Z)V
        //   183: aload_0         /* this */
        //   184: aload_2         /* c */
        //   185: ldc             "Rendering"
        //   187: ldc             "Bee Effects Frequency"
        //   189: iconst_2       
        //   190: ldc             "Higher = less particles"
        //   192: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lnet/minecraftforge/common/config/Property;
        //   195: iconst_2       
        //   196: invokevirtual   net/minecraftforge/common/config/Property.getInt:(I)I
        //   199: invokevirtual   net/bdew/gendustry/config/Config$.beeEffectFrequency_$eq:(I)V
        //   202: aload_0         /* this */
        //   203: invokevirtual   net/bdew/gendustry/config/Config$.beeEffectFrequency:()I
        //   206: iconst_0       
        //   207: if_icmpgt       215
        //   210: aload_0         /* this */
        //   211: iconst_0       
        //   212: invokevirtual   net/bdew/gendustry/config/Config$.renderBeeEffects_$eq:(Z)V
        //   215: aload_0         /* this */
        //   216: aload_2         /* c */
        //   217: ldc             "Display"
        //   219: ldc             "PowerShowUnits"
        //   221: ldc             "RF"
        //   223: ldc             "Units to use when displaying power. Valid values: MJ, EU, RF, T"
        //   225: iconst_4       
        //   226: anewarray       Ljava/lang/String;
        //   229: dup            
        //   230: iconst_0       
        //   231: ldc             "MJ"
        //   233: aastore        
        //   234: dup            
        //   235: iconst_1       
        //   236: ldc             "EU"
        //   238: aastore        
        //   239: dup            
        //   240: iconst_2       
        //   241: ldc             "RF"
        //   243: aastore        
        //   244: dup            
        //   245: iconst_3       
        //   246: ldc             "T"
        //   248: aastore        
        //   249: checkcast       [Ljava/lang/Object;
        //   252: checkcast       [Ljava/lang/String;
        //   255: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lnet/minecraftforge/common/config/Property;
        //   258: invokevirtual   net/minecraftforge/common/config/Property.getString:()Ljava/lang/String;
        //   261: invokevirtual   net/bdew/gendustry/config/Config$.powerShowUnits_$eq:(Ljava/lang/String;)V
        //   264: aload_0         /* this */
        //   265: invokevirtual   net/bdew/gendustry/config/Config$.powerShowUnits:()Ljava/lang/String;
        //   268: ldc             "MJ"
        //   270: astore          4
        //   272: dup            
        //   273: ifnonnull       285
        //   276: pop            
        //   277: aload           4
        //   279: ifnull          330
        //   282: goto            293
        //   285: aload           4
        //   287: invokevirtual   java/lang/Object.equals:(Ljava/lang/Object;)Z
        //   290: ifne            330
        //   293: aload_0         /* this */
        //   294: getstatic       net/bdew/gendustry/config/Tuning$.MODULE$:Lnet/bdew/gendustry/config/Tuning$;
        //   297: ldc             "Power"
        //   299: invokevirtual   net/bdew/gendustry/config/Tuning$.getSection:(Ljava/lang/String;)Lnet/bdew/lib/recipes/gencfg/ConfigSection;
        //   302: new             Lscala/collection/mutable/StringBuilder;
        //   305: dup            
        //   306: invokespecial   scala/collection/mutable/StringBuilder.<init>:()V
        //   309: aload_0         /* this */
        //   310: invokevirtual   net/bdew/gendustry/config/Config$.powerShowUnits:()Ljava/lang/String;
        //   313: invokevirtual   scala/collection/mutable/StringBuilder.append:(Ljava/lang/Object;)Lscala/collection/mutable/StringBuilder;
        //   316: ldc             "_MJ_Ratio"
        //   318: invokevirtual   scala/collection/mutable/StringBuilder.append:(Ljava/lang/Object;)Lscala/collection/mutable/StringBuilder;
        //   321: invokevirtual   scala/collection/mutable/StringBuilder.toString:()Ljava/lang/String;
        //   324: invokevirtual   net/bdew/lib/recipes/gencfg/ConfigSection.getFloat:(Ljava/lang/String;)F
        //   327: invokevirtual   net/bdew/gendustry/config/Config$.powerShowMultiplier_$eq:(F)V
        //   330: aload_2         /* c */
        //   331: invokevirtual   net/minecraftforge/common/config/Configuration.save:()V
        //   334: return         
        //   335: astore_3       
        //   336: aload_2        
        //   337: invokevirtual   net/minecraftforge/common/config/Configuration.save:()V
        //   340: aload_3        
        //   341: athrow         
        //    StackMapTable: 00 05 FC 00 D7 07 00 57 FF 00 45 00 05 07 00 02 07 00 C0 07 00 57 00 07 00 AA 00 01 07 00 AA 07 24 FF 00 04 00 03 07 00 02 07 00 C0 07 00 57 00 01 07 00 E8
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  13     330    335    342    Any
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
    
    private Config$() {
        MODULE$ = this;
        this.guiHandler = new GuiHandler();
        this.neiAddSamples = false;
        this.neiAddMutagenProducerRecipes = false;
        this.neiAddMutatronRecipes = false;
        this.neiAddSamplerRecipes = false;
        this.neiAddImprinterRecipes = false;
        this.neiAddExtractorRecipes = false;
        this.neiAddLiquifierRecipes = false;
        this.neiAddReplicatorRecipes = false;
        this.neiAddTransposerRecipes = false;
        this.powerShowUnits = "MJ";
        this.powerShowMultiplier = 1.0f;
        this.renderBeeEffects = false;
        this.beeEffectFrequency = 2;
    }
}
