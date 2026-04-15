// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import net.minecraft.nbt.NBTTagCompound;
import scala.Enumeration;
import net.minecraft.entity.Entity;
import scala.runtime.TraitSetter;
import net.minecraft.world.World;
import scala.collection.mutable.HashMap;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005UaaB\u0001\u0003!\u0003\r\t!\u0004\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014(BA\u0002\u0005\u0003\u0011\u0011\u0017m]3\u000b\u0005\u00151\u0011\u0001\u00023bi\u0006T!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000f!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fM\")Q\u0003\u0001C\u0001-\u00051A%\u001b8ji\u0012\"\u0012a\u0006\t\u0003\u001faI!!\u0007\t\u0003\tUs\u0017\u000e\u001e\u0005\u00067\u00011\t\u0001H\u0001\u000fO\u0016$xk\u001c:mI>\u0013'.Z2u+\u0005i\u0002C\u0001\u0010$\u001b\u0005y\"B\u0001\u0011\"\u0003\u00159xN\u001d7e\u0015\t\u0011#\"A\u0005nS:,7M]1gi&\u0011Ae\b\u0002\u0006/>\u0014H\u000e\u001a\u0005\u0006M\u00011\taJ\u0001\u0010I\u0006$\u0018m\u00157pi\u000eC\u0017M\\4fIR\u0011q\u0003\u000b\u0005\u0006S\u0015\u0002\rAK\u0001\u0005g2|G\u000f\u0005\u0002,Y5\t!!\u0003\u0002.\u0005\tAA)\u0019;b'2|G\u000fC\u00040\u0001\t\u0007I\u0011\u0001\u0019\u0002\u0013\u0011\fG/Y*m_R\u001cX#A\u0019\u0011\tI:\u0014HK\u0007\u0002g)\u0011A'N\u0001\b[V$\u0018M\u00197f\u0015\t1\u0004#\u0001\u0006d_2dWm\u0019;j_:L!\u0001O\u001a\u0003\u000f!\u000b7\u000f['baB\u0011!(\u0010\b\u0003\u001fmJ!\u0001\u0010\t\u0002\rA\u0013X\rZ3g\u0013\tqtH\u0001\u0004TiJLgn\u001a\u0006\u0003yAAa!\u0011\u0001!\u0002\u0013\t\u0014A\u00033bi\u0006\u001cFn\u001c;tA!91\t\u0001a\u0001\n\u0003!\u0015A\u00037bgR\u001c\u0005.\u00198hKV\tQ\t\u0005\u0002\u0010\r&\u0011q\t\u0005\u0002\u0005\u0019>tw\rC\u0004J\u0001\u0001\u0007I\u0011\u0001&\u0002\u001d1\f7\u000f^\"iC:<Wm\u0018\u0013fcR\u0011qc\u0013\u0005\b\u0019\"\u000b\t\u00111\u0001F\u0003\rAH%\r\u0005\u0007\u001d\u0002\u0001\u000b\u0015B#\u0002\u00171\f7\u000f^\"iC:<W\r\t\u0005\b!\u0002\u0001\r\u0011\"\u0001E\u00035a\u0017m\u001d;Hk&\u0004\u0016mY6fi\"9!\u000b\u0001a\u0001\n\u0003\u0019\u0016!\u00057bgR<U/\u001b)bG.,Go\u0018\u0013fcR\u0011q\u0003\u0016\u0005\b\u0019F\u000b\t\u00111\u0001F\u0011\u00191\u0006\u0001)Q\u0005\u000b\u0006qA.Y:u\u000fVL\u0007+Y2lKR\u0004\u0003\"\u0002-\u0001\r\u0003I\u0016aD5t\u000b:$\u0018\u000e^=J]J\u000bgnZ3\u0015\u0007ikF\r\u0005\u0002\u00107&\u0011A\f\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015qv\u000b1\u0001`\u0003\u0019)g\u000e^5usB\u0011\u0001MY\u0007\u0002C*\u0011a,I\u0005\u0003G\u0006\u0014a!\u00128uSRL\b\"B3X\u0001\u00041\u0017!\u0002:b]\u001e,\u0007CA\bh\u0013\tA\u0007C\u0001\u0004E_V\u0014G.\u001a\u0005\bU\u0002\u0011\r\u0011\"\u0002l\u0003\u0015!&+Q\"F+\u0005aw\"A7\u001a\u0003\u0001Aaa\u001c\u0001!\u0002\u001ba\u0017A\u0002+S\u0003\u000e+\u0005\u0005C\u0003r\u0001\u0011\u0005!/\u0001\u0004e_N\u000bg/\u001a\u000b\u0004/Ml\b\"\u0002;q\u0001\u0004)\u0018\u0001B6j]\u0012\u0004\"A^=\u000f\u0005-:\u0018B\u0001=\u0003\u0003))\u0006\u000fZ1uK.Kg\u000eZ\u0005\u0003un\u0014QAV1mk\u0016L!\u0001 \t\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\u0006}B\u0004\ra`\u0001\u0002iB!\u0011\u0011AA\u0004\u001b\t\t\u0019AC\u0002\u0002\u0006\u0005\n1A\u001c2u\u0013\u0011\tI!a\u0001\u0003\u001d9\u0013E\u000bV1h\u0007>l\u0007o\\;oI\"9\u0011Q\u0002\u0001\u0005\u0002\u0005=\u0011A\u00023p\u0019>\fG\rF\u0003\u0018\u0003#\t\u0019\u0002\u0003\u0004u\u0003\u0017\u0001\r!\u001e\u0005\u0007}\u0006-\u0001\u0019A@")
public interface DataSlotContainer
{
    void net$bdew$lib$data$base$DataSlotContainer$_setter_$dataSlots_$eq(final HashMap p0);
    
    World getWorldObject();
    
    void dataSlotChanged(final DataSlot p0);
    
    HashMap<String, DataSlot> dataSlots();
    
    long lastChange();
    
    @TraitSetter
    void lastChange_$eq(final long p0);
    
    long lastGuiPacket();
    
    @TraitSetter
    void lastGuiPacket_$eq(final long p0);
    
    boolean isEntityInRange(final Entity p0, final double p1);
    
    boolean TRACE();
    
    void doSave(final Enumeration.Value p0, final NBTTagCompound p1);
    
    void doLoad(final Enumeration.Value p0, final NBTTagCompound p1);
}
