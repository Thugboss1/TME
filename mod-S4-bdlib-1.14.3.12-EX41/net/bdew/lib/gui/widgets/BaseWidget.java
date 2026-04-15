// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005aaB\u0001\u0003!\u0003\r\t!\u0004\u0002\u000b\u0005\u0006\u001cXmV5eO\u0016$(BA\u0002\u0005\u0003\u001d9\u0018\u000eZ4fiNT!!\u0002\u0004\u0002\u0007\u001d,\u0018N\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\u0001\t\u00031\u0012A\u0002\u0013j]&$H\u0005F\u0001\u0018!\ty\u0001$\u0003\u0002\u001a!\t!QK\\5u\u0011\u001dY\u0002A1A\u0007\u0002q\tAA]3diV\tQ\u0004\u0005\u0002\u001fY9\u0011qD\u000b\b\u0003A%r!!\t\u0015\u000f\u0005\t:cBA\u0012'\u001b\u0005!#BA\u0013\r\u0003\u0019a$o\\8u}%\t1\"\u0003\u0002\n\u0015%\u0011q\u0001C\u0005\u0003\u000b\u0019I!a\u000b\u0003\u0002\u000fA\f7m[1hK&\u0011QF\f\u0002\u0005%\u0016\u001cGO\u0003\u0002,\t!I\u0001\u0007\u0001a\u0001\u0002\u0004%\t!M\u0001\u0007a\u0006\u0014XM\u001c;\u0016\u0003I\u0002\"a\r\u001b\u000e\u0003\u0011I!!\u000e\u0003\u0003\u001f]KGmZ3u\u0007>tG/Y5oKJD\u0011b\u000e\u0001A\u0002\u0003\u0007I\u0011\u0001\u001d\u0002\u0015A\f'/\u001a8u?\u0012*\u0017\u000f\u0006\u0002\u0018s!9!HNA\u0001\u0002\u0004\u0011\u0014a\u0001=%c!1A\b\u0001Q!\nI\nq\u0001]1sK:$\b\u0005C\u0003?\u0001\u0011\u0005q(\u0001\u0003j]&$HCA\fA\u0011\u0015\tU\b1\u00013\u0003\u0005\u0001\b\"B\"\u0001\r\u0003!\u0015!\u00045b]\u0012dW\rV8pYRL\u0007\u000fF\u0002\u0018\u000b&CQ!\u0011\"A\u0002\u0019\u0003\"AH$\n\u0005!s#!\u0002)pS:$\b\"\u0002&C\u0001\u0004Y\u0015a\u0001;jaB\u0019A*U*\u000e\u00035S!AT(\u0002\u000f5,H/\u00192mK*\u0011\u0001\u000bE\u0001\u000bG>dG.Z2uS>t\u0017B\u0001*N\u0005-iU\u000f^1cY\u0016d\u0015n\u001d;\u0011\u0005Q;fBA\bV\u0013\t1\u0006#\u0001\u0004Qe\u0016$WMZ\u0005\u00031f\u0013aa\u0015;sS:<'B\u0001,\u0011\u0011\u0015Y\u0006A\"\u0001]\u00031iw.^:f\u00072L7m[3e)\r9RL\u0018\u0005\u0006\u0003j\u0003\rA\u0012\u0005\u0006?j\u0003\r\u0001Y\u0001\u0007EV$Ho\u001c8\u0011\u0005=\t\u0017B\u00012\u0011\u0005\rIe\u000e\u001e\u0005\u0006I\u00021\t!Z\u0001\tW\u0016LH+\u001f9fIR\u0019a-\u001b8\u0011\u0005=9\u0017B\u00015\u0011\u0005\u001d\u0011un\u001c7fC:DQA[2A\u0002-\f\u0011a\u0019\t\u0003\u001f1L!!\u001c\t\u0003\t\rC\u0017M\u001d\u0005\u0006_\u000e\u0004\r\u0001Y\u0001\u0002S\")\u0011\u000f\u0001D\u0001e\u0006!AM]1x)\r92/\u001e\u0005\u0006iB\u0004\rAR\u0001\u0006[>,8/\u001a\u0005\u0006mB\u0004\ra^\u0001\ba\u0006\u0014H/[1m!\ty\u00010\u0003\u0002z!\t)a\t\\8bi\")1\u0010\u0001D\u0001y\u0006qAM]1x\u0005\u0006\u001c7n\u001a:pk:$GCA\f~\u0011\u0015!(\u00101\u0001G\u0011\u0015y\bA\"\u0001\u0017\u0003)awn\\:f\r>\u001cWo\u001d")
public interface BaseWidget
{
    BaseRect<Object> rect();
    
    WidgetContainer parent();
    
    @TraitSetter
    void parent_$eq(final WidgetContainer p0);
    
    void init(final WidgetContainer p0);
    
    void handleTooltip(final BasePoint<Object> p0, final MutableList<String> p1);
    
    void mouseClicked(final BasePoint<Object> p0, final int p1);
    
    boolean keyTyped(final char p0, final int p1);
    
    void draw(final BasePoint<Object> p0, final float p1);
    
    void drawBackground(final BasePoint<Object> p0);
    
    void looseFocus();
}
