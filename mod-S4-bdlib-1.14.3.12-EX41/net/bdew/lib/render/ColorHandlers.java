// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.collection.immutable.Map;
import net.minecraft.client.renderer.color.IItemColor;
import net.bdew.lib.items.BaseItem;
import net.minecraft.client.renderer.color.IBlockColor;
import net.bdew.lib.block.BaseBlock;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@ScalaSignature(bytes = "\u0006\u0001M<Q!\u0001\u0002\t\u0002-\tQbQ8m_JD\u0015M\u001c3mKJ\u001c(BA\u0002\u0005\u0003\u0019\u0011XM\u001c3fe*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011QbQ8m_JD\u0015M\u001c3mKJ\u001c8CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\b55\u0001\r\u0011\"\u0001\u001c\u00031IG/Z7IC:$G.\u001a:t+\u0005a\u0002\u0003B\u000f#I)j\u0011A\b\u0006\u0003?\u0001\n\u0011\"[7nkR\f'\r\\3\u000b\u0005\u0005\u0012\u0012AC2pY2,7\r^5p]&\u00111E\b\u0002\u0004\u001b\u0006\u0004\bCA\u0013)\u001b\u00051#BA\u0014\u0005\u0003\u0015IG/Z7t\u0013\tIcE\u0001\u0005CCN,\u0017\n^3n!\tYC'D\u0001-\u0015\tic&A\u0003d_2|'O\u0003\u00020a\u0005A!/\u001a8eKJ,'O\u0003\u00022e\u000511\r\\5f]RT!a\r\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u001b-\u0005)I\u0015\n^3n\u0007>dwN\u001d\u0005\bo5\u0001\r\u0011\"\u00019\u0003AIG/Z7IC:$G.\u001a:t?\u0012*\u0017\u000f\u0006\u0002:yA\u0011\u0011CO\u0005\u0003wI\u0011A!\u00168ji\"9QHNA\u0001\u0002\u0004a\u0012a\u0001=%c!1q(\u0004Q!\nq\tQ\"\u001b;f[\"\u000bg\u000e\u001a7feN\u0004\u0003bB!\u000e\u0001\u0004%\tAQ\u0001\u000eE2|7m\u001b%b]\u0012dWM]:\u0016\u0003\r\u0003B!\b\u0012E\u0015B\u0011Q\tS\u0007\u0002\r*\u0011q\tB\u0001\u0006E2|7m[\u0005\u0003\u0013\u001a\u0013\u0011BQ1tK\ncwnY6\u0011\u0005-Z\u0015B\u0001'-\u0005-I%\t\\8dW\u000e{Gn\u001c:\t\u000f9k\u0001\u0019!C\u0001\u001f\u0006\t\"\r\\8dW\"\u000bg\u000e\u001a7feN|F%Z9\u0015\u0005e\u0002\u0006bB\u001fN\u0003\u0003\u0005\ra\u0011\u0005\u0007%6\u0001\u000b\u0015B\"\u0002\u001d\tdwnY6IC:$G.\u001a:tA!)A+\u0004C\u0001+\u0006A!/Z4jgR,'\u000fF\u0002:-bCQaV*A\u0002\u0011\nA!\u001b;f[\")\u0011l\u0015a\u0001U\u00059\u0001.\u00198eY\u0016\u0014\b\"\u0002+\u000e\t\u0003YFcA\u001d];\")qI\u0017a\u0001\t\")\u0011L\u0017a\u0001\u0015\")q,\u0004C\u0001A\u0006Q\u0011\r\u001a3EK2\f\u00170\u001a3\u0015\u0003eBC!\u00042m[B\u00111M[\u0007\u0002I*\u0011QMZ\u0001\u000be\u0016d\u0017-\u001e8dQ\u0016\u0014(BA4i\u0003\r1W\u000e\u001c\u0006\u0003S\"\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002lI\nA1+\u001b3f\u001f:d\u00170A\u0003wC2,X\rJ\u0001o\u0013\ty\u0007/\u0001\u0004D\u0019&+e\n\u0016\u0006\u0003c\u0012\fAaU5eK\"\"\u0001A\u00197n\u0001")
public final class ColorHandlers
{
    public static void addDelayed() {
        ColorHandlers$.MODULE$.addDelayed();
    }
    
    public static void register(final BaseBlock block, final IBlockColor handler) {
        ColorHandlers$.MODULE$.register(block, handler);
    }
    
    public static void register(final BaseItem item, final IItemColor handler) {
        ColorHandlers$.MODULE$.register(item, handler);
    }
    
    public static void blockHandlers_$eq(final Map<BaseBlock, IBlockColor> x$1) {
        ColorHandlers$.MODULE$.blockHandlers_$eq(x$1);
    }
    
    public static Map<BaseBlock, IBlockColor> blockHandlers() {
        return ColorHandlers$.MODULE$.blockHandlers();
    }
    
    public static void itemHandlers_$eq(final Map<BaseItem, IItemColor> x$1) {
        ColorHandlers$.MODULE$.itemHandlers_$eq(x$1);
    }
    
    public static Map<BaseItem, IItemColor> itemHandlers() {
        return ColorHandlers$.MODULE$.itemHandlers();
    }
}
