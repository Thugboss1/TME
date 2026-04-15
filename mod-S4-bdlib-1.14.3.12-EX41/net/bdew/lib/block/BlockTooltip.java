// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import scala.collection.immutable.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBlock;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]3q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\u0007CY>\u001c7\u000eV8pYRL\u0007O\u0003\u0002\u0004\t\u0005)!\r\\8dW*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u00192\u0001\u0001\u0007\u0014!\ti\u0011#D\u0001\u000f\u0015\t\u0019qB\u0003\u0002\u0011\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003%9\u0011QA\u00117pG.\u0004\"\u0001F\u000b\u000e\u0003\tI!A\u0006\u0002\u0003\u0019!\u000b7/\u0013;f[\ncwnY6\t\u000ba\u0001A\u0011A\r\u0002\r\u0011Jg.\u001b;%)\u0005Q\u0002CA\u000e\u001f\u001b\u0005a\"\"A\u000f\u0002\u000bM\u001c\u0017\r\\1\n\u0005}a\"\u0001B+oSRDq!\t\u0001C\u0002\u0013\u0005#%A\tji\u0016l'\t\\8dW&s7\u000f^1oG\u0016,\u0012a\t\t\u0003I\u001dj\u0011!\n\u0006\u0003M=\tA!\u001b;f[&\u0011\u0001&\n\u0002\n\u0013R,WN\u00117pG.DaA\u000b\u0001!\u0002\u0013\u0019\u0013AE5uK6\u0014En\\2l\u0013:\u001cH/\u00198dK\u0002BQ\u0001\f\u0001\u0007\u00025\n!bZ3u)>|G\u000e^5q)\u0011q\u0013IR'\u0011\u0007=:$H\u0004\u00021k9\u0011\u0011\u0007N\u0007\u0002e)\u00111GC\u0001\u0007yI|w\u000e\u001e \n\u0003uI!A\u000e\u000f\u0002\u000fA\f7m[1hK&\u0011\u0001(\u000f\u0002\u0005\u0019&\u001cHO\u0003\u000279A\u00111H\u0010\b\u00037qJ!!\u0010\u000f\u0002\rA\u0013X\rZ3g\u0013\ty\u0004I\u0001\u0004TiJLgn\u001a\u0006\u0003{qAQAQ\u0016A\u0002\r\u000bQa\u001d;bG.\u0004\"\u0001\n#\n\u0005\u0015+#!C%uK6\u001cF/Y2l\u0011\u001595\u00061\u0001I\u0003\u00159xN\u001d7e!\tI5*D\u0001K\u0015\t9u\"\u0003\u0002M\u0015\n)qk\u001c:mI\")aj\u000ba\u0001\u001f\u0006)a\r\\1hgB\u0011\u0001+V\u0007\u0002#*\u0011!kU\u0001\u0005kRLGN\u0003\u0002U\u001f\u000511\r\\5f]RL!AV)\u0003\u0019%#vn\u001c7uSB4E.Y4")
public interface BlockTooltip extends HasItemBlock
{
    void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock p0);
    
    ItemBlock itemBlockInstance();
    
    List<String> getTooltip(final ItemStack p0, final World p1, final ITooltipFlag p2);
}
