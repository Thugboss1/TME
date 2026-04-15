// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import net.minecraft.util.math.BlockPos;
import scala.Option;
import scala.reflect.ClassTag;
import net.bdew.lib.multiblock.data.DataSlotPos;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.TileDataSlots;

@ScalaSignature(bytes = "\u0006\u0001Q4q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\u0006US2,Wj\u001c3vY\u0016T!a\u0001\u0003\u0002\tQLG.\u001a\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001AD\n\u0011\u0005=\tR\"\u0001\t\u000b\u0005\r1\u0011B\u0001\n\u0011\u00051!\u0016\u000e\\3FqR,g\u000eZ3e!\t!\u0012$D\u0001\u0016\u0015\t1r#\u0001\u0003cCN,'B\u0001\r\u0007\u0003\u0011!\u0017\r^1\n\u0005i)\"!\u0004+jY\u0016$\u0015\r^1TY>$8\u000fC\u0003\u001d\u0001\u0011\u0005Q$\u0001\u0004%S:LG\u000f\n\u000b\u0002=A\u0011qDI\u0007\u0002A)\t\u0011%A\u0003tG\u0006d\u0017-\u0003\u0002$A\t!QK\\5u\u0011\u001d)\u0003A1A\u0007\u0002\u0019\nAa[5oIV\tq\u0005\u0005\u0002)W9\u0011q$K\u0005\u0003U\u0001\na\u0001\u0015:fI\u00164\u0017B\u0001\u0017.\u0005\u0019\u0019FO]5oO*\u0011!\u0006\t\u0005\b_\u0001\u0011\r\u0011\"\u00011\u0003%\u0019wN\u001c8fGR,G-F\u00012!\t\u0011D'D\u00014\u0015\tAB!\u0003\u00026g\tYA)\u0019;b'2|G\u000fU8t\u0011\u00199\u0004\u0001)A\u0005c\u0005Q1m\u001c8oK\u000e$X\r\u001a\u0011\t\u000be\u0002A\u0011\u0001\u001e\u0002\u0013\u001d,GoQ8sK\u0006\u001bXCA\u001eB)\ta4\nE\u0002 {}J!A\u0010\u0011\u0003\r=\u0003H/[8o!\t\u0001\u0015\t\u0004\u0001\u0005\u000b\tC$\u0019A\"\u0003\u0003Q\u000b\"\u0001R$\u0011\u0005})\u0015B\u0001$!\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"\u0001S%\u000e\u0003\tI!A\u0013\u0002\u0003\u001dQKG.Z\"p]R\u0014x\u000e\u001c7fe\"9A\nOA\u0001\u0002\bi\u0015AC3wS\u0012,gnY3%cA\u0019a*U \u000e\u0003=S!\u0001\u0015\u0011\u0002\u000fI,g\r\\3di&\u0011!k\u0014\u0002\t\u00072\f7o\u001d+bO\")A\u000b\u0001C\u0001+\u00069q-\u001a;D_J,W#\u0001,\u0011\u0007}it\tC\u0003Y\u0001\u0011\u0005\u0011,A\u0004d_:tWm\u0019;\u0015\u0005yQ\u0006\"B.X\u0001\u00049\u0015A\u0002;be\u001e,G\u000fC\u0003^\u0001\u0011\u0005Q$A\u0006d_J,'+Z7pm\u0016$\u0007\"B0\u0001\t\u0003i\u0012aB8o\u0005J,\u0017m\u001b\u0005\u0006C\u0002!\tAY\u0001\u0011G\u0006t7i\u001c8oK\u000e$Hk\\\"pe\u0016$\"a\u00194\u0011\u0005}!\u0017BA3!\u0005\u001d\u0011un\u001c7fC:DQa\u001a1A\u0002!\f!A\u0019:\u0011\u0005%\u0004X\"\u00016\u000b\u0005-d\u0017\u0001B7bi\"T!!\u001c8\u0002\tU$\u0018\u000e\u001c\u0006\u0003_*\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005ET'\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u000bM\u0004A\u0011A\u000f\u0002\u0015Q\u0014\u0018pQ8o]\u0016\u001cG\u000f")
public interface TileModule extends TileDataSlots
{
    void net$bdew$lib$multiblock$tile$TileModule$_setter_$connected_$eq(final DataSlotPos p0);
    
    String kind();
    
    DataSlotPos connected();
    
     <T extends TileController> Option<T> getCoreAs(final ClassTag<T> p0);
    
    Option<TileController> getCore();
    
    void connect(final TileController p0);
    
    void coreRemoved();
    
    void onBreak();
    
    boolean canConnectToCore(final BlockPos p0);
    
    void tryConnect();
}
