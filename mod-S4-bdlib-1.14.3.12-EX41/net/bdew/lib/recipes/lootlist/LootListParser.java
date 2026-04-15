// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes.lootlist;

import scala.Product;
import scala.Tuple2;
import scala.util.parsing.combinator.Parsers;
import scala.reflect.ScalaSignature;
import net.bdew.lib.recipes.gencfg.GenericConfigParser;

@ScalaSignature(bytes = "\u0006\u0001Y3q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\bM_>$H*[:u!\u0006\u00148/\u001a:\u000b\u0005\r!\u0011\u0001\u00037p_Rd\u0017n\u001d;\u000b\u0005\u00151\u0011a\u0002:fG&\u0004Xm\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001q!\u0003\u0005\u0002\u0010!5\tA!\u0003\u0002\u0012\t\ta!+Z2ja\u0016\u0004\u0016M]:feB\u00111CF\u0007\u0002))\u0011Q\u0003B\u0001\u0007O\u0016t7MZ4\n\u0005]!\"aE$f]\u0016\u0014\u0018nY\"p]\u001aLw\rU1sg\u0016\u0014\b\"B\r\u0001\t\u0003Q\u0012A\u0002\u0013j]&$H\u0005F\u0001\u001c!\tar$D\u0001\u001e\u0015\u0005q\u0012!B:dC2\f\u0017B\u0001\u0011\u001e\u0005\u0011)f.\u001b;\t\u000b\t\u0002A\u0011A\u0012\u0002\u0015\u0011\u0014x\u000e]:F]R\u0014\u00180F\u0001%!\r)c\u0005M\u0007\u0002\u0001%\u0011q\u0005\u000b\u0002\u0007!\u0006\u00148/\u001a:\n\u0005%R#a\u0002)beN,'o\u001d\u0006\u0003W1\n!bY8nE&t\u0017\r^8s\u0015\tic&A\u0004qCJ\u001c\u0018N\\4\u000b\u0005=j\u0012\u0001B;uS2\u0004B\u0001H\u00194m%\u0011!'\b\u0002\u0007)V\u0004H.\u001a\u001a\u0011\u0005q!\u0014BA\u001b\u001e\u0005\u0019!u.\u001e2mKJ!q'\u000f\u001f@\r\u0011A\u0004\u0001\u0001\u001c\u0003\u0019q\u0012XMZ5oK6,g\u000e\u001e \u0011\u0005qQ\u0014BA\u001e\u001e\u0005\u001d\u0001&o\u001c3vGR\u0004\"\u0001H\u001f\n\u0005yj\"\u0001D*fe&\fG.\u001b>bE2,\u0007CA\bA\u0013\t\tEA\u0001\u0005Ti\u0006\u001c7NU3g\u0011\u0015\u0019\u0005\u0001\"\u0001E\u0003\u001d\u0019W\r\u0012:paN,\u0012!\u0012\t\u0004K\u00192\u0005CA$I\u001b\u0005\u0011\u0011BA%\u0003\u00055)e\u000e\u001e:z\u0019>|G\u000fT5ti\")1\n\u0001C!\u0019\u0006A1MZ4WC2,X-F\u0001N!\r)cE\u0014\n\u0005\u001ffb\u0004K\u0002\u00039\u0001\u0001q\u0005CA\nR\u0013\t\u0011FCA\u0006D_:4\u0017nZ#oiJL\bb\u0003+\u0001!\u0003\r\t\u0011!C\u0005\u0019V\u000bab];qKJ$3MZ4WC2,X-\u0003\u0002L-\u0001")
public interface LootListParser extends GenericConfigParser
{
    Parsers.Parser<Tuple2<Object, Product>> dropsEntry();
    
    Parsers.Parser<EntryLootList> ceDrops();
    
    Parsers.Parser<Product> cfgValue();
}
