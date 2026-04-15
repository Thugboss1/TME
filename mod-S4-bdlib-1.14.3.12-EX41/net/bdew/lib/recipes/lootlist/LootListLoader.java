// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import net.bdew.lib.recipes.StackRef;
import net.minecraft.item.ItemStack;
import scala.Tuple2;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import net.bdew.lib.recipes.gencfg.GenericConfigLoader;

@ScalaSignature(bytes = "\u0006\u0001Q3q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\bM_>$H*[:u\u0019>\fG-\u001a:\u000b\u0005\r!\u0011\u0001\u00037p_Rd\u0017n\u001d;\u000b\u0005\u00151\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001q!\u0003\u0005\u0002\u0010!5\tA!\u0003\u0002\u0012\t\ta!+Z2ja\u0016du.\u00193feB\u00111CF\u0007\u0002))\u0011Q\u0003B\u0001\u0007O\u0016t7MZ4\n\u0005]!\"aE$f]\u0016\u0014\u0018nY\"p]\u001aLw\rT8bI\u0016\u0014\b\"B\r\u0001\t\u0003Q\u0012A\u0002\u0013j]&$H\u0005F\u0001\u001c!\tar$D\u0001\u001e\u0015\u0005q\u0012!B:dC2\f\u0017B\u0001\u0011\u001e\u0005\u0011)f.\u001b;\t\u000b\t\u0002A\u0011A\u0012\u0002\u001fI,7o\u001c7wK2{w\u000e\u001e'jgR$\"\u0001\n \u0011\u0007\u0015j\u0003G\u0004\u0002'W9\u0011qEK\u0007\u0002Q)\u0011\u0011\u0006D\u0001\u0007yI|w\u000e\u001e \n\u0003yI!\u0001L\u000f\u0002\u000fA\f7m[1hK&\u0011af\f\u0002\u0005\u0019&\u001cHO\u0003\u0002-;A!A$M\u001a7\u0013\t\u0011TD\u0001\u0004UkBdWM\r\t\u00039QJ!!N\u000f\u0003\r\u0011{WO\u00197f!\t9D(D\u00019\u0015\tI$(\u0001\u0003ji\u0016l'BA\u001e\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002>q\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006\u007f\u0005\u0002\r\u0001Q\u0001\u0006K:$(/\u001f\t\u0003\u0003\nk\u0011AA\u0005\u0003\u0007\n\u0011Q\"\u00128uefdun\u001c;MSN$\b\"\u0002\u0012\u0001\t\u0003)EC\u0001$N!\r9E\nM\u0007\u0002\u0011*\u0011\u0011JS\u0001\nS6lW\u000f^1cY\u0016T!aS\u000f\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002/\u0011\")a\n\u0012a\u0001\u001f\u0006!A.[:u!\r)S\u0006\u0015\t\u00059E\u001a\u0014\u000b\u0005\u0002\u0010%&\u00111\u000b\u0002\u0002\t'R\f7m\u001b*fM\u0002")
public interface LootListLoader extends GenericConfigLoader
{
    List<Tuple2<Object, ItemStack>> resolveLootList(final EntryLootList p0);
    
    List<Tuple2<Object, ItemStack>> resolveLootList(final List<Tuple2<Object, StackRef>> p0);
}
