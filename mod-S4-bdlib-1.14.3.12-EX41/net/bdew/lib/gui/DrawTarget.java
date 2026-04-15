// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.gui.FontRenderer;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001m4q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\u0006Ee\u0006<H+\u0019:hKRT!a\u0001\u0003\u0002\u0007\u001d,\u0018N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\t\u000e\u00039Q\u0011aD\u0001\u0006g\u000e\fG.Y\u0005\u0003#9\u0011a!\u00118z%\u00164\u0007\"B\n\u0001\t\u0003!\u0012A\u0002\u0013j]&$H\u0005F\u0001\u0016!\tia#\u0003\u0002\u0018\u001d\t!QK\\5u\u0011\u0015I\u0002A\"\u0001\u001b\u0003%9W\r\u001e.MKZ,G.F\u0001\u001c!\tiA$\u0003\u0002\u001e\u001d\t)a\t\\8bi\")q\u0004\u0001D\u0001A\u0005yq-\u001a;G_:$(+\u001a8eKJ,'/F\u0001\"!\t\u0011\u0003&D\u0001$\u0015\t\u0019AE\u0003\u0002&M\u000511\r\\5f]RT!a\n\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0015$\u000511uN\u001c;SK:$WM]3s\u0011\u0015Y\u0003A\"\u0001-\u0003-!'/Y<UKb$XO]3\u0015\tUis\u0007\u0010\u0005\u0006])\u0002\raL\u0001\u0002eB\u0011\u0001\u0007\u000e\b\u0003cIj\u0011AA\u0005\u0003g\t\tq\u0001]1dW\u0006<W-\u0003\u00026m\t!!+Z2u\u0015\t\u0019$\u0001C\u00039U\u0001\u0007\u0011(A\u0001u!\t\t$(\u0003\u0002<\u0005\t9A+\u001a=ukJ,\u0007bB\u001f+!\u0003\u0005\rAP\u0001\u0006G>dwN\u001d\t\u0003c}J!\u0001\u0011\u0002\u0003\u000b\r{Gn\u001c:\t\u000b\t\u0003a\u0011A\"\u0002\u0011\u0011\u0014\u0018m\u001e+fqR$R!\u0006#N%NCQ!R!A\u0002\u0019\u000bA\u0001^3yiB\u0011qI\u0013\b\u0003\u001b!K!!\u0013\b\u0002\rA\u0013X\rZ3g\u0013\tYEJ\u0001\u0004TiJLgn\u001a\u0006\u0003\u0013:AQAT!A\u0002=\u000b\u0011\u0001\u001d\t\u0003aAK!!\u0015\u001c\u0003\u000bA{\u0017N\u001c;\t\u000bu\n\u0005\u0019\u0001 \t\u000bQ\u000b\u0005\u0019A+\u0002\rMD\u0017\rZ8x!\tia+\u0003\u0002X\u001d\t9!i\\8mK\u0006t\u0007\"B-\u0001\r\u0003Q\u0016!\u00053sC^$V\r\u001f;Nk2$\u0018\u000e\\5oKR!Qc\u0017/^\u0011\u0015)\u0005\f1\u0001G\u0011\u0015q\u0003\f1\u00010\u0011\u0015i\u0004\f1\u0001?\u0011\u0015y\u0006\u0001\"\u0001a\u0003Y!'/Y<UKb$XO]3J]R,'\u000f]8mCR,G\u0003C\u000bbE\u000e,w-[6\t\u000b9r\u0006\u0019A\u0018\t\u000bar\u0006\u0019A\u001d\t\u000b\u0011t\u0006\u0019A\u000e\u0002\u0005a\f\u0004\"\u00024_\u0001\u0004Y\u0012AA=2\u0011\u0015Ag\f1\u0001\u001c\u0003\tA(\u0007C\u0003k=\u0002\u00071$\u0001\u0002ze!9QH\u0018I\u0001\u0002\u0004q\u0004bB7\u0001#\u0003%\tA\\\u0001\u0016IJ\fw\u000fV3yiV\u0014X\r\n3fM\u0006,H\u000e\u001e\u00134+\u0005y'F\u0001 qW\u0005\t\bC\u0001:x\u001b\u0005\u0019(B\u0001;v\u0003%)hn\u00195fG.,GM\u0003\u0002w\u001d\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005a\u001c(!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9!\u0010AI\u0001\n\u0003q\u0017\u0001\t3sC^$V\r\u001f;ve\u0016Le\u000e^3sa>d\u0017\r^3%I\u00164\u0017-\u001e7uI]\u0002")
public interface DrawTarget
{
    float getZLevel();
    
    FontRenderer getFontRenderer();
    
    void drawTexture(final BaseRect<Object> p0, final Texture p1, final Color p2);
    
    void drawText(final String p0, final BasePoint<Object> p1, final Color p2, final boolean p3);
    
    Color drawTexture$default$3();
    
    void drawTextMultiline(final String p0, final BaseRect<Object> p1, final Color p2);
    
    void drawTextureInterpolate(final BaseRect<Object> p0, final Texture p1, final float p2, final float p3, final float p4, final float p5, final Color p6);
    
    Color drawTextureInterpolate$default$7();
}
