// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import scala.runtime.TraitSetter;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Optional;
import net.bdew.lib.tile.TileTicking;
import ic2.api.energy.tile.IEnergySink;
import net.bdew.lib.power.TilePoweredBase;

@Optional.Interface(modid = "ic2", iface = "ic2.api.energy.tile.IEnergySink")
@ScalaSignature(bytes = "\u0006\u0001\u0005ebaB\u0001\u0003!\u0003\r\ta\u0003\u0002\u000e)&dW\rU8xKJ,G-R+\u000b\u0005\r!\u0011!\u00029po\u0016\u0014(BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011#\u0002\u0001\r)e!\u0003CA\u0007\u0013\u001b\u0005q!BA\b\u0011\u0003\u0011!\u0018\u000e\\3\u000b\u0005E1\u0011a\u00017jE&\u00111C\u0004\u0002\r)&dW-\u0012=uK:$W\r\u001a\t\u0003+]i\u0011A\u0006\u0006\u0003\u0007AI!\u0001\u0007\f\u0003\u001fQKG.\u001a)po\u0016\u0014X\r\u001a\"bg\u0016\u0004\"A\u0007\u0012\u000e\u0003mQ!a\u0004\u000f\u000b\u0005uq\u0012AB3oKJ<\u0017P\u0003\u0002 A\u0005\u0019\u0011\r]5\u000b\u0003\u0005\n1![23\u0013\t\u00193DA\u0006J\u000b:,'oZ=TS:\\\u0007CA\u0007&\u0013\t1cBA\u0006US2,G+[2lS:<\u0007\"\u0002\u0015\u0001\t\u0003I\u0013A\u0002\u0013j]&$H\u0005F\u0001+!\tYc&D\u0001-\u0015\u0005i\u0013!B:dC2\f\u0017BA\u0018-\u0005\u0011)f.\u001b;\t\u000fE\u0002\u0001\u0019!C\u0001e\u0005Q1/\u001a8u\u0019>\fG-\u001a3\u0016\u0003M\u0002\"a\u000b\u001b\n\u0005Ub#a\u0002\"p_2,\u0017M\u001c\u0005\bo\u0001\u0001\r\u0011\"\u00019\u00039\u0019XM\u001c;M_\u0006$W\rZ0%KF$\"AK\u001d\t\u000fi2\u0014\u0011!a\u0001g\u0005\u0019\u0001\u0010J\u0019\t\rq\u0002\u0001\u0015)\u00034\u0003-\u0019XM\u001c;M_\u0006$W\r\u001a\u0011\t\u0011y\u0002\u0001R1A\u0005\n}\nQA]1uS>,\u0012\u0001\u0011\t\u0003W\u0005K!A\u0011\u0017\u0003\u000b\u0019cw.\u0019;\t\u0011\u0011\u0003\u0001\u0012!Q!\n\u0001\u000baA]1uS>\u0004\u0003\u0002\u0003$\u0001\u0011\u000b\u0007I\u0011A$\u0002\u0011MLgn\u001b+jKJ,\u0012\u0001\u0013\t\u0003W%K!A\u0013\u0017\u0003\u0007%sG\u000f\u0003\u0005M\u0001!\u0005\t\u0015)\u0003I\u0003%\u0019\u0018N\\6US\u0016\u0014\b\u0005C\u0003O\u0001\u0011\u0005\u0013&\u0001\u0006j]Z\fG.\u001b3bi\u0016DQ\u0001\u0015\u0001\u0005B%\nQb\u001c8DQVt7.\u00168m_\u0006$\u0007\"\u0002*\u0001\t\u0003I\u0013AC:f]\u0012,f\u000e\\8bI\"\"\u0011\u000b\u00162d!\t)vL\u0004\u0002W;6\tqK\u0003\u0002Y3\u000611m\\7n_:T!AW.\u0002\u0007\u0019lGN\u0003\u0002]\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017B\u00010X\u0003!y\u0005\u000f^5p]\u0006d\u0017B\u00011b\u0005\u0019iU\r\u001e5pI*\u0011alV\u0001\u0006[>$\u0017\u000eZ\u0011\u0002C!)Q\r\u0001C\u0001S\u0005A1/\u001a8e\u0019>\fG\r\u000b\u0003e)\n\u001c\u0007\"\u00025\u0001\t\u0003J\u0017!E4fi\u0012+W.\u00198eK\u0012,e.\u001a:hsR\t!\u000e\u0005\u0002,W&\u0011A\u000e\f\u0002\u0007\t>,(\r\\3\t\u000b9\u0004A\u0011I8\u0002\u0017\u001d,GoU5oWRKWM\u001d\u000b\u0002\u0011\")\u0011\u000f\u0001C!e\u0006a\u0011N\u001c6fGR,e.\u001a:hsR!!n]?\u0000\u0011\u0015!\b\u000f1\u0001v\u00035!\u0017N]3di&|gN\u0012:p[B\u0011ao_\u0007\u0002o*\u0011\u00010_\u0001\u0005kRLGN\u0003\u0002{\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003y^\u0014!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u0015q\b\u000f1\u0001k\u0003\u0019\tWn\\;oi\"1\u0011\u0011\u00019A\u0002)\f!\u0001]\u001a\t\u000f\u0005\u0015\u0001\u0001\"\u0011\u0002\b\u0005\t\u0012mY2faR\u001cXI\\3sOf4%o\\7\u0015\u000bM\nI!a\u0005\t\u0011\u0005-\u00111\u0001a\u0001\u0003\u001b\ta\"[#oKJ<\u00170R7jiR,'\u000fE\u0002\u001b\u0003\u001fI1!!\u0005\u001c\u00059IUI\\3sOf,U.\u001b;uKJDq!!\u0006\u0002\u0004\u0001\u0007Q/\u0001\u0006f]Vlg)Y2j]\u001eDQ\"!\u0007\u0001!\u0003\r\t\u0011!C\u0005S\u0005m\u0011\u0001E:va\u0016\u0014H%\u001b8wC2LG-\u0019;f\u0013\rq\u0015QD\u0005\u0005\u0003?\t\tC\u0001\u0006US2,WI\u001c;jifT1!a\tz\u0003)!\u0018\u000e\\3f]RLG/\u001f\u0005\u000e\u0003O\u0001\u0001\u0013aA\u0001\u0002\u0013%\u0011&!\u000b\u0002'M,\b/\u001a:%_:\u001c\u0005.\u001e8l+:dw.\u00193\n\u0007A\u000bi\u0002K\u0005\u0001\u0003[\u00117-a\r\u00026A\u0019Q+a\f\n\u0007\u0005E\u0012MA\u0005J]R,'OZ1dK\u0006)\u0011NZ1dK\u0006\u0012\u0011qG\u0001 S\u000e\u0014d&\u00199j]\u0015tWM]4z]QLG.\u001a\u0018J\u000b:,'oZ=TS:\\\u0007")
public interface TilePoweredEU extends TilePoweredBase, IEnergySink, TileTicking
{
    boolean sentLoaded();
    
    @TraitSetter
    void sentLoaded_$eq(final boolean p0);
    
    float net$bdew$gendustry$power$TilePoweredEU$$ratio();
    
    int sinkTier();
    
    void invalidate();
    
    void onChunkUnload();
    
    @Optional.Method(modid = "ic2")
    void sendUnload();
    
    @Optional.Method(modid = "ic2")
    void sendLoad();
    
    double getDemandedEnergy();
    
    int getSinkTier();
    
    double injectEnergy(final EnumFacing p0, final double p1, final double p2);
    
    boolean acceptsEnergyFrom(final IEnergyEmitter p0, final EnumFacing p1);
}
