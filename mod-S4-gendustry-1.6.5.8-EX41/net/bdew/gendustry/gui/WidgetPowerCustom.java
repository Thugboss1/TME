// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui;

import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import net.bdew.gendustry.config.Config$;
import net.bdew.lib.DecFormat$;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.power.DataSlotPower;
import scala.reflect.ScalaSignature;
import net.bdew.lib.power.WidgetPowerGauge;

@ScalaSignature(bytes = "\u0006\u0001q3A!\u0001\u0002\u0001\u0017\t\tr+\u001b3hKR\u0004vn^3s\u0007V\u001cHo\\7\u000b\u0005\r!\u0011aA4vS*\u0011QAB\u0001\nO\u0016tG-^:uefT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001bIi\u0011A\u0004\u0006\u0003\u001fA\tQ\u0001]8xKJT!!\u0005\u0004\u0002\u00071L'-\u0003\u0002\u0014\u001d\t\u0001r+\u001b3hKR\u0004vn^3s\u000f\u0006,x-\u001a\u0005\n+\u0001\u0011\t\u0011)A\u0005-%\nAA]3diB\u0011qC\n\b\u00031\rr!!\u0007\u0012\u000f\u0005i\tcBA\u000e!\u001d\tar$D\u0001\u001e\u0015\tq\"\"\u0001\u0004=e>|GOP\u0005\u0002\u0013%\u0011q\u0001C\u0005\u0003#\u0019I!a\u0001\t\n\u0005\u0011*\u0013a\u00029bG.\fw-\u001a\u0006\u0003\u0007AI!a\n\u0015\u0003\tI+7\r\u001e\u0006\u0003I\u0015J!!\u0006\n\t\u0011-\u0002!\u0011!Q\u0001\n1\nq\u0001^3yiV\u0014X\r\u0005\u0002.]5\tQ%\u0003\u00020K\t9A+\u001a=ukJ,\u0007\u0002C\u0019\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u001a\u0002\u000b\u0011\u001cFn\u001c;\u0011\u00055\u0019\u0014B\u0001\u001b\u000f\u00055!\u0015\r^1TY>$\bk\\<fe\")a\u0007\u0001C\u0001o\u00051A(\u001b8jiz\"B\u0001\u000f\u001e<yA\u0011\u0011\bA\u0007\u0002\u0005!)Q#\u000ea\u0001-!)1&\u000ea\u0001Y!)\u0011'\u000ea\u0001e!)a\b\u0001C!\u007f\u0005i\u0001.\u00198eY\u0016$vn\u001c7uSB$2\u0001\u0011$L!\t\tE)D\u0001C\u0015\u0005\u0019\u0015!B:dC2\f\u0017BA#C\u0005\u0011)f.\u001b;\t\u000b\u001dk\u0004\u0019\u0001%\u0002\u0003A\u0004\"aF%\n\u0005)C#!\u0002)pS:$\b\"\u0002'>\u0001\u0004i\u0015a\u0001;jaB\u0019ajU+\u000e\u0003=S!\u0001U)\u0002\u000f5,H/\u00192mK*\u0011!KQ\u0001\u000bG>dG.Z2uS>t\u0017B\u0001+P\u0005-iU\u000f^1cY\u0016d\u0015n\u001d;\u0011\u0005YKfBA!X\u0013\tA&)\u0001\u0004Qe\u0016$WMZ\u0005\u00035n\u0013aa\u0015;sS:<'B\u0001-C\u0001")
public class WidgetPowerCustom extends WidgetPowerGauge
{
    private final DataSlotPower dSlot;
    
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        tip.$plus$eq((Object)new StringBuilder().append((Object)DecFormat$.MODULE$.round(this.dSlot.stored() * Config$.MODULE$.powerShowMultiplier())).append((Object)"/").append((Object)DecFormat$.MODULE$.round(this.dSlot.capacity() * Config$.MODULE$.powerShowMultiplier())).append((Object)" ").append((Object)Config$.MODULE$.powerShowUnits()).toString());
    }
    
    public WidgetPowerCustom(final BaseRect<Object> rect, final Texture texture, final DataSlotPower dSlot) {
        super((BaseRect)rect, texture, this.dSlot = dSlot);
    }
}
