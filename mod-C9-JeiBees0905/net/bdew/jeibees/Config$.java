// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees;

import scala.Predef$;
import java.io.File;
import forestry.api.genetics.ISpeciesRoot;
import scala.collection.immutable.Map;

public final class Config$
{
    public static final Config$ MODULE$;
    private boolean showRequirements;
    private boolean showSecret;
    private boolean identifyGenome;
    private Map<ISpeciesRoot, Config.RootConfig> rootConfigs;
    private final Config.RootConfig disabledConfig;
    
    static {
        new Config$();
    }
    
    public boolean showRequirements() {
        return this.showRequirements;
    }
    
    public void showRequirements_$eq(final boolean x$1) {
        this.showRequirements = x$1;
    }
    
    public boolean showSecret() {
        return this.showSecret;
    }
    
    public void showSecret_$eq(final boolean x$1) {
        this.showSecret = x$1;
    }
    
    public boolean identifyGenome() {
        return this.identifyGenome;
    }
    
    public void identifyGenome_$eq(final boolean x$1) {
        this.identifyGenome = x$1;
    }
    
    public Map<ISpeciesRoot, Config.RootConfig> rootConfigs() {
        return this.rootConfigs;
    }
    
    public void rootConfigs_$eq(final Map<ISpeciesRoot, Config.RootConfig> x$1) {
        this.rootConfigs = x$1;
    }
    
    public Config.RootConfig disabledConfig() {
        return this.disabledConfig;
    }
    
    public void load(final File file) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_1         /* file */
        //     5: invokespecial   net/minecraftforge/common/config/Configuration.<init>:(Ljava/io/File;)V
        //     8: astore_2        /* cfg */
        //     9: aload_0         /* this */
        //    10: aload_2         /* cfg */
        //    11: ldc             "All"
        //    13: ldc             "ShowRequirements"
        //    15: iconst_1       
        //    16: ldc             "Set to false to disable display of mutation requirements"
        //    18: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lnet/minecraftforge/common/config/Property;
        //    21: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:()Z
        //    24: invokevirtual   net/bdew/jeibees/Config$.showRequirements_$eq:(Z)V
        //    27: aload_0         /* this */
        //    28: aload_2         /* cfg */
        //    29: ldc             "All"
        //    31: ldc             "ShowSecret"
        //    33: iconst_1       
        //    34: ldc             "Set to false to disable display of secret mutations"
        //    36: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lnet/minecraftforge/common/config/Property;
        //    39: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:()Z
        //    42: invokevirtual   net/bdew/jeibees/Config$.showSecret_$eq:(Z)V
        //    45: aload_0         /* this */
        //    46: aload_2         /* cfg */
        //    47: ldc             "All"
        //    49: ldc             "IdentifyGenome"
        //    51: iconst_1       
        //    52: ldc             "Set to false to disable showing identified genome in recipes"
        //    54: invokevirtual   net/minecraftforge/common/config/Configuration.get:(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lnet/minecraftforge/common/config/Property;
        //    57: invokevirtual   net/minecraftforge/common/config/Property.getBoolean:()Z
        //    60: invokevirtual   net/bdew/jeibees/Config$.identifyGenome_$eq:(Z)V
        //    63: getstatic       scala/collection/JavaConversions$.MODULE$:Lscala/collection/JavaConversions$;
        //    66: getstatic       forestry/api/genetics/AlleleManager.alleleRegistry:Lforestry/api/genetics/IAlleleRegistry;
        //    69: invokeinterface forestry/api/genetics/IAlleleRegistry.getSpeciesRoot:()Ljava/util/Map;
        //    74: invokevirtual   scala/collection/JavaConversions$.mapAsScalaMap:(Ljava/util/Map;)Lscala/collection/mutable/Map;
        //    77: new             Lnet/bdew/jeibees/Config$$anonfun$load$1;
        //    80: dup            
        //    81: invokespecial   net/bdew/jeibees/Config$$anonfun$load$1.<init>:()V
        //    84: invokeinterface scala/collection/mutable/Map.withFilter:(Lscala/Function1;)Lscala/collection/generic/FilterMonadic;
        //    89: new             Lnet/bdew/jeibees/Config$$anonfun$load$2;
        //    92: dup            
        //    93: aload_2         /* cfg */
        //    94: invokespecial   net/bdew/jeibees/Config$$anonfun$load$2.<init>:(Lnet/minecraftforge/common/config/Configuration;)V
        //    97: invokeinterface scala/collection/generic/FilterMonadic.foreach:(Lscala/Function1;)V
        //   102: aload_2         /* cfg */
        //   103: invokevirtual   net/minecraftforge/common/config/Configuration.save:()V
        //   106: return         
        //   107: astore_3       
        //   108: aload_2        
        //   109: invokevirtual   net/minecraftforge/common/config/Configuration.save:()V
        //   112: aload_3        
        //   113: athrow         
        //    StackMapTable: 00 01 FF 00 6B 00 03 07 00 02 07 00 83 07 00 3A 00 01 07 00 85
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  9      102    107    114    Any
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
        this.showRequirements = true;
        this.showSecret = true;
        this.identifyGenome = true;
        this.rootConfigs = (Map<ISpeciesRoot, Config.RootConfig>)Predef$.MODULE$.Map().empty();
        this.disabledConfig = new Config.RootConfig(false, false);
    }
}
