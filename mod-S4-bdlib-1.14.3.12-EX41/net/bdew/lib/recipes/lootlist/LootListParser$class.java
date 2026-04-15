// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import scala.util.parsing.combinator.RegexParsers;
import scala.Function1;
import scala.Function0;
import scala.util.parsing.combinator.JavaTokenParsers;
import scala.util.parsing.combinator.Parsers;

public abstract class LootListParser$class
{
    public static Parsers.Parser dropsEntry(final LootListParser $this) {
        return ((JavaTokenParsers)$this).decimalNumber().$less$tilde((Function0)new LootListParser$$anonfun$dropsEntry.LootListParser$$anonfun$dropsEntry$1($this)).$tilde((Function0)new LootListParser$$anonfun$dropsEntry.LootListParser$$anonfun$dropsEntry$2($this)).$up$up((Function1)new LootListParser$$anonfun$dropsEntry.LootListParser$$anonfun$dropsEntry$3($this));
    }
    
    public static Parsers.Parser ceDrops(final LootListParser $this) {
        return ((RegexParsers)$this).literal("DropsList").$tilde$greater((Function0)new LootListParser$$anonfun$ceDrops.LootListParser$$anonfun$ceDrops$1($this)).$tilde$greater((Function0)new LootListParser$$anonfun$ceDrops.LootListParser$$anonfun$ceDrops$2($this)).$less$tilde((Function0)new LootListParser$$anonfun$ceDrops.LootListParser$$anonfun$ceDrops$3($this)).$up$up((Function1)EntryLootList$.MODULE$);
    }
    
    public static Parsers.Parser cfgValue(final LootListParser $this) {
        return $this.ceDrops().$bar((Function0)new LootListParser$$anonfun$cfgValue.LootListParser$$anonfun$cfgValue$1($this));
    }
    
    public static void $init$(final LootListParser $this) {
    }
}
