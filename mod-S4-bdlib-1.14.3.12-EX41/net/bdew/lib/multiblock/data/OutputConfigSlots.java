// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.runtime.TraitSetter;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001A2q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\tPkR\u0004X\u000f^\"p]\u001aLwm\u00157piNT!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000bU\u0001A\u0011\u0001\f\u0002\r\u0011Jg.\u001b;%)\u00059\u0002CA\b\u0019\u0013\tI\u0002C\u0001\u0003V]&$\bbB\u000e\u0001\u0005\u00045\t\u0001H\u0001\tg2|Go\u001d#fMV\tQ\u0004\u0005\u0002\u001f?5\t!!\u0003\u0002!\u0005\t91\u000b\\8u'\u0016$\bb\u0002\u0012\u0001\u0001\u0004%\taI\u0001\u0005g2|G/F\u0001%!\t)sE\u0004\u0002'55\t\u0001!\u0003\u0002)?\t!1\u000b\\8u\u0011\u001dQ\u0003\u00011A\u0005\u0002-\n\u0001b\u001d7pi~#S-\u001d\u000b\u0003/1Bq!L\u0015\u0002\u0002\u0003\u0007A%A\u0002yIEBaa\f\u0001!B\u0013!\u0013!B:m_R\u0004\u0003")
public interface OutputConfigSlots
{
    SlotSet slotsDef();
    
    SlotSet.Slot slot();
    
    @TraitSetter
    void slot_$eq(final SlotSet.Slot p0);
}
