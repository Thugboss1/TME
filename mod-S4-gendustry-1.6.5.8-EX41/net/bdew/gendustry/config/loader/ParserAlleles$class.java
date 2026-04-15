// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.util.parsing.combinator.RegexParsers;
import scala.Function1;
import scala.Function0;
import net.bdew.lib.recipes.RecipeParser;
import scala.util.parsing.combinator.Parsers;

public abstract class ParserAlleles$class
{
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserAlleles$$blocks(final ParserAlleles $this) {
        return ((RecipeParser)$this).spec().$tilde((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$blocks.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$blocks$1($this)).$up$up((Function1)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$blocks.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$blocks$2($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter(final ParserAlleles $this) {
        return ((RegexParsers)$this).literal("Any").$up$up$up((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter$1($this)).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter$2($this)).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$plantTypeFilter$3($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement(final ParserAlleles $this) {
        return ((RegexParsers)$this).literal("Accepts").$tilde$greater((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement$1($this)).$up$up((Function1)FADAccepts$.MODULE$).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement$2($this)).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement$3($this)).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement$4($this)).$bar((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerStatement$5($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef(final ParserAlleles $this) {
        return ((RegexParsers)$this).literal("FlowerAllele").$tilde$greater((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef$1($this)).$tilde((Function0)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef$2($this)).$up$up((Function1)new ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef.ParserAlleles$$anonfun$net$bdew$gendustry$config$loader$ParserAlleles$$flowerDef$3($this));
    }
    
    public static Parsers.Parser configStatement(final ParserAlleles $this) {
        return $this.net$bdew$gendustry$config$loader$ParserAlleles$$super$configStatement().$bar((Function0)new ParserAlleles$$anonfun$configStatement.ParserAlleles$$anonfun$configStatement$1($this));
    }
    
    public static void $init$(final ParserAlleles $this) {
    }
}
