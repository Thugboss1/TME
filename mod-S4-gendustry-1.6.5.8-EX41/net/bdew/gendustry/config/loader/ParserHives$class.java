// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.util.parsing.combinator.RegexParsers;
import scala.Function1;
import scala.Function0;
import net.bdew.lib.recipes.RecipeParser;
import scala.util.parsing.combinator.Parsers;

public abstract class ParserHives$class
{
    private static Parsers.Parser blocks(final ParserHives $this) {
        return ((RecipeParser)$this).spec().$tilde((Function0)new ParserHives$$anonfun$blocks.ParserHives$$anonfun$blocks$1($this)).$up$up((Function1)new ParserHives$$anonfun$blocks.ParserHives$$anonfun$blocks$2($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserHives$$strings(final ParserHives $this) {
        return ((RecipeParser)$this).str().$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$strings.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$strings$1($this)).$up$up((Function1)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$strings.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$strings$2($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserHives$$blockFilter(final ParserHives $this) {
        return blocks($this).$up$up((Function1)BlockFilterRef$.MODULE$).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter$1($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter$2($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$blockFilter$3($this));
    }
    
    private static Parsers.Parser intRange(final ParserHives $this) {
        return ((RecipeParser)$this).int().$tilde((Function0)new ParserHives$$anonfun$intRange.ParserHives$$anonfun$intRange$1($this)).$up$up((Function1)new ParserHives$$anonfun$intRange.ParserHives$$anonfun$intRange$2($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry(final ParserHives $this) {
        return ((RecipeParser)$this).int().$less$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry$1($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry$2($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry$3($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry$4($this)).$up$up((Function1)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDropEntry$5($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement(final ParserHives $this) {
        return ((RegexParsers)$this).literal("YLevel").$tilde$greater((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$1($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$2($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$3($this)).$up$up((Function1)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$4($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$5($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$6($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$7($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$8($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$9($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$10($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$11($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$12($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$13($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$14($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$15($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$16($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$17($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$18($this)).$bar((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDefStatement$19($this));
    }
    
    public static Parsers.Parser net$bdew$gendustry$config$loader$ParserHives$$hiveDef(final ParserHives $this) {
        return ((RegexParsers)$this).literal("HiveGen").$tilde$greater((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef$1($this)).$tilde((Function0)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef$2($this)).$up$up((Function1)new ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef.ParserHives$$anonfun$net$bdew$gendustry$config$loader$ParserHives$$hiveDef$3($this));
    }
    
    public static Parsers.Parser configStatement(final ParserHives $this) {
        return $this.net$bdew$gendustry$config$loader$ParserHives$$super$configStatement().$bar((Function0)new ParserHives$$anonfun$configStatement.ParserHives$$anonfun$configStatement$1($this));
    }
    
    public static void $init$(final ParserHives $this) {
    }
}
