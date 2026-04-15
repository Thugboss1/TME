// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.gui.FontRenderer;
import scala.collection.Iterable;
import net.bdew.lib.gui.widgets.BaseWidget;
import scala.collection.mutable.MutableList;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005mbaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u0010/&$w-\u001a;D_:$\u0018-\u001b8fe*\u00111\u0001B\u0001\u0004OVL'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u0019I\u0001\"!\u0004\t\u000e\u00039Q\u0011aD\u0001\u0006g\u000e\fG.Y\u0005\u0003#9\u0011a!\u00118z%\u00164\u0007CA\n\u0015\u001b\u0005\u0011\u0011BA\u000b\u0003\u0005)!%/Y<UCJ<W\r\u001e\u0005\u0006/\u0001!\t\u0001G\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003e\u0001\"!\u0004\u000e\n\u0005mq!\u0001B+oSRDq!\b\u0001C\u0002\u001b\u0005a$\u0001\u0003sK\u000e$X#A\u0010\u0011\u0005\u0001\u001acBA\n\"\u0013\t\u0011#!A\u0004qC\u000e\\\u0017mZ3\n\u0005\u0011*#\u0001\u0002*fGRT!A\t\u0002\t\u000f\u001d\u0002!\u0019!C\u0001Q\u00059q/\u001b3hKR\u001cX#A\u0015\u0011\u0007)z\u0013'D\u0001,\u0015\taS&A\u0004nkR\f'\r\\3\u000b\u00059r\u0011AC2pY2,7\r^5p]&\u0011\u0001g\u000b\u0002\f\u001bV$\u0018M\u00197f\u0019&\u001cH\u000f\u0005\u00023i5\t1G\u0003\u0002(\u0005%\u0011Qg\r\u0002\u000b\u0005\u0006\u001cXmV5eO\u0016$\bBB\u001c\u0001A\u0003%\u0011&\u0001\u0005xS\u0012<W\r^:!\u0011\u0015I\u0004\u0001\"\u0001;\u00035\t7\r^5wK^KGmZ3ugV\t1\bE\u0002=\u0007Fr!!\u0010\"\u000f\u0005y\nU\"A \u000b\u0005\u0001S\u0011A\u0002\u001fs_>$h(C\u0001\u0010\u0013\t\u0011c\"\u0003\u0002E\u000b\nA\u0011\n^3sC\ndWM\u0003\u0002#\u001d!)q\t\u0001D\u0001\u0011\u0006yq-\u001a;G_:$(+\u001a8eKJ,'/F\u0001J!\tQ\u0005+D\u0001L\u0015\t\u0019AJ\u0003\u0002N\u001d\u000611\r\\5f]RT!a\u0014\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA)L\u000511uN\u001c;SK:$WM]3s\u0011\u0015\u0019\u0006\u0001\"\u0001\u0019\u0003\u0015\u0019G.Z1s\u0011\u0015)\u0006\u0001\"\u0001W\u0003\r\tG\rZ\u000b\u0003/j#\"\u0001\u00171\u0011\u0005eSF\u0002\u0001\u0003\u00067R\u0013\r\u0001\u0018\u0002\u0002)F\u0011Q,\r\t\u0003\u001byK!a\u0018\b\u0003\u000f9{G\u000f[5oO\")\u0011\r\u0016a\u00011\u0006\tq\u000fC\u0003d\u0001\u0011\u0005A-\u0001\u0007n_V\u001cXm\u00117jG.,G\rF\u0002\u001aK*DQA\u001a2A\u0002\u001d\f\u0011\u0001\u001d\t\u0003A!L!![\u0013\u0003\u000bA{\u0017N\u001c;\t\u000b-\u0014\u0007\u0019\u00017\u0002\u0005\t$\bCA\u0007n\u0013\tqgBA\u0002J]RDQ\u0001\u001d\u0001\u0005\u0002E\f\u0001b[3z)f\u0004X\r\u001a\u000b\u0004eVT\bCA\u0007t\u0013\t!hBA\u0004C_>dW-\u00198\t\u000bY|\u0007\u0019A<\u0002\u0003\r\u0004\"!\u0004=\n\u0005et!\u0001B\"iCJDQa_8A\u00021\f\u0011!\u001b\u0005\u0006{\u0002!\tA`\u0001\u000fIJ\fwOQ1dW\u001e\u0014x.\u001e8e)\tIr\u0010\u0003\u0004\u0002\u0002q\u0004\raZ\u0001\u0006[>,8/\u001a\u0005\b\u0003\u000b\u0001A\u0011AA\u0004\u0003\u0011!'/Y<\u0015\u000be\tI!a\u0003\t\u000f\u0005\u0005\u00111\u0001a\u0001O\"A\u0011QBA\u0002\u0001\u0004\ty!A\u0004qCJ$\u0018.\u00197\u0011\u00075\t\t\"C\u0002\u0002\u00149\u0011QA\u00127pCRDq!a\u0006\u0001\t\u0003\tI\"A\u0007iC:$G.\u001a+p_2$\u0018\u000e\u001d\u000b\u00063\u0005m\u0011Q\u0004\u0005\u0007M\u0006U\u0001\u0019A4\t\u0011\u0005}\u0011Q\u0003a\u0001\u0003C\t1\u0001^5q!\u0011Qs&a\t\u0011\t\u0005\u0015\u00121\u0006\b\u0004\u001b\u0005\u001d\u0012bAA\u0015\u001d\u00051\u0001K]3eK\u001aLA!!\f\u00020\t11\u000b\u001e:j]\u001eT1!!\u000b\u000f\u0011\u0019\t\u0019\u0004\u0001C\u00011\u0005QAn\\8tK\u001a{7-^:\t\u000f\u0005]\u0002A\"\u0001\u0002:\u0005\u0019r-\u001a;PM\u001a\u001cX\r\u001e$s_6<\u0016N\u001c3poV\tq\r")
public interface WidgetContainer extends DrawTarget
{
    void net$bdew$lib$gui$WidgetContainer$_setter_$widgets_$eq(final MutableList p0);
    
    BaseRect<Object> rect();
    
    MutableList<BaseWidget> widgets();
    
    Iterable<BaseWidget> activeWidgets();
    
    FontRenderer getFontRenderer();
    
    void clear();
    
     <T extends BaseWidget> T add(final T p0);
    
    void mouseClicked(final BasePoint<Object> p0, final int p1);
    
    boolean keyTyped(final char p0, final int p1);
    
    void drawBackground(final BasePoint<Object> p0);
    
    void draw(final BasePoint<Object> p0, final float p1);
    
    void handleTooltip(final BasePoint<Object> p0, final MutableList<String> p1);
    
    void looseFocus();
    
    BasePoint<Object> getOffsetFromWindow();
}
