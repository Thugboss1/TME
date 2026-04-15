// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.gencfg;

import net.bdew.lib.recipes.RecipeParser;
import scala.Function1;
import scala.util.parsing.combinator.RegexParsers;
import scala.Function0;
import scala.util.parsing.combinator.Parsers;

public abstract class GenericConfigParser$class
{
    public static Parsers.Parser configStatement(final GenericConfigParser $this) {
        return $this.statementCfg().$bar((Function0)new GenericConfigParser$$anonfun$configStatement.GenericConfigParser$$anonfun$configStatement$1($this));
    }
    
    public static Parsers.Parser signedNumber(final GenericConfigParser $this) {
        return ((RegexParsers)$this).literal("0x").$tilde$greater((Function0)new GenericConfigParser$$anonfun$signedNumber.GenericConfigParser$$anonfun$signedNumber$1($this)).$up$up((Function1)new GenericConfigParser$$anonfun$signedNumber.GenericConfigParser$$anonfun$signedNumber$2($this)).$bar((Function0)new GenericConfigParser$$anonfun$signedNumber.GenericConfigParser$$anonfun$signedNumber$3($this)).$bar((Function0)new GenericConfigParser$$anonfun$signedNumber.GenericConfigParser$$anonfun$signedNumber$4($this));
    }
    
    public static Parsers.Parser cvNum(final GenericConfigParser $this) {
        return $this.signedNumber().$up$up((Function1)EntryDouble$.MODULE$);
    }
    
    public static Parsers.Parser cvStr(final GenericConfigParser $this) {
        return ((RecipeParser)$this).str().$up$up((Function1)EntryStr$.MODULE$);
    }
    
    public static Parsers.Parser cvNumList(final GenericConfigParser $this) {
        return ((RegexParsers)$this).literal("=").$tilde$greater((Function0)new GenericConfigParser$$anonfun$cvNumList.GenericConfigParser$$anonfun$cvNumList$1($this)).$tilde$greater((Function0)new GenericConfigParser$$anonfun$cvNumList.GenericConfigParser$$anonfun$cvNumList$2($this)).$less$tilde((Function0)new GenericConfigParser$$anonfun$cvNumList.GenericConfigParser$$anonfun$cvNumList$3($this)).$up$up((Function1)EntryNumList$.MODULE$);
    }
    
    public static Parsers.Parser cvStrList(final GenericConfigParser $this) {
        return ((RegexParsers)$this).literal("=").$tilde$greater((Function0)new GenericConfigParser$$anonfun$cvStrList.GenericConfigParser$$anonfun$cvStrList$1($this)).$tilde$greater((Function0)new GenericConfigParser$$anonfun$cvStrList.GenericConfigParser$$anonfun$cvStrList$2($this)).$less$tilde((Function0)new GenericConfigParser$$anonfun$cvStrList.GenericConfigParser$$anonfun$cvStrList$3($this)).$up$up((Function1)EntryStrList$.MODULE$);
    }
    
    public static Parsers.Parser cfgValue(final GenericConfigParser $this) {
        return $this.cvNum().$bar((Function0)new GenericConfigParser$$anonfun$cfgValue.GenericConfigParser$$anonfun$cfgValue$1($this)).$bar((Function0)new GenericConfigParser$$anonfun$cfgValue.GenericConfigParser$$anonfun$cfgValue$2($this)).$bar((Function0)new GenericConfigParser$$anonfun$cfgValue.GenericConfigParser$$anonfun$cfgValue$3($this));
    }
    
    public static Parsers.Parser ceSub(final GenericConfigParser $this) {
        return $this.cfgBlock().$up$up((Function1)new GenericConfigParser$$anonfun$ceSub.GenericConfigParser$$anonfun$ceSub$1($this));
    }
    
    public static Parsers.Parser ceAssign(final GenericConfigParser $this) {
        return ((RecipeParser)$this).str().$tilde((Function0)new GenericConfigParser$$anonfun$ceAssign.GenericConfigParser$$anonfun$ceAssign$1($this)).$tilde((Function0)new GenericConfigParser$$anonfun$ceAssign.GenericConfigParser$$anonfun$ceAssign$2($this)).$up$up((Function1)new GenericConfigParser$$anonfun$ceAssign.GenericConfigParser$$anonfun$ceAssign$3($this));
    }
    
    public static Parsers.Parser cfgEntry(final GenericConfigParser $this) {
        return $this.ceSub().$bar((Function0)new GenericConfigParser$$anonfun$cfgEntry.GenericConfigParser$$anonfun$cfgEntry$1($this));
    }
    
    public static Parsers.Parser cfgBlock(final GenericConfigParser $this) {
        return ((RegexParsers)$this).literal("cfg").$tilde$greater((Function0)new GenericConfigParser$$anonfun$cfgBlock.GenericConfigParser$$anonfun$cfgBlock$1($this)).$tilde((Function0)new GenericConfigParser$$anonfun$cfgBlock.GenericConfigParser$$anonfun$cfgBlock$2($this)).$up$up((Function1)new GenericConfigParser$$anonfun$cfgBlock.GenericConfigParser$$anonfun$cfgBlock$3($this));
    }
    
    public static Parsers.Parser statementCfg(final GenericConfigParser $this) {
        return $this.cfgBlock().$up$up((Function1)new GenericConfigParser$$anonfun$statementCfg.GenericConfigParser$$anonfun$statementCfg$1($this));
    }
    
    public static void $init$(final GenericConfigParser $this) {
    }
}
