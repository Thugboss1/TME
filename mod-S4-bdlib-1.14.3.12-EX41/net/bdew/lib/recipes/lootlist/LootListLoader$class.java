// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import scala.collection.immutable.List$;
import scala.Function1;
import scala.collection.generic.GenericTraversableTemplate;
import scala.collection.immutable.List;

public abstract class LootListLoader$class
{
    public static List resolveLootList(final LootListLoader $this, final EntryLootList entry) {
        return $this.resolveLootList(entry.list());
    }
    
    public static List resolveLootList(final LootListLoader $this, final List list) {
        return (List)((GenericTraversableTemplate)list.withFilter((Function1)new LootListLoader$$anonfun$resolveLootList.LootListLoader$$anonfun$resolveLootList$1($this)).map((Function1)new LootListLoader$$anonfun$resolveLootList.LootListLoader$$anonfun$resolveLootList$2($this), List$.MODULE$.canBuildFrom())).flatten((Function1)new LootListLoader$$anonfun$resolveLootList.LootListLoader$$anonfun$resolveLootList$3($this));
    }
    
    public static void $init$(final LootListLoader $this) {
    }
}
