// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.minecraft.util.EnumFacing;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.bdew.lib.power.TilePoweredBase;

@Optional.Interface(modid = "redstoneflux", iface = "cofh.redstoneflux.api.IEnergyReceiver")
@ScalaSignature(bytes = "\u0006\u0001-4q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0007US2,\u0007k\\<fe\u0016$'K\u0012\u0006\u0003\u0007\u0011\tQ\u0001]8xKJT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u00153A\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\u0005i&dWM\u0003\u0002\u0012\r\u0005\u0019A.\u001b2\n\u0005Mq!\u0001\u0004+jY\u0016,\u0005\u0010^3oI\u0016$\u0007CA\u000b\u0018\u001b\u00051\"BA\u0002\u0011\u0013\tAbCA\bUS2,\u0007k\\<fe\u0016$')Y:f!\tQ\u0012%D\u0001\u001c\u0015\taR$A\u0002ba&T!AH\u0010\u0002\u0019I,Gm\u001d;p]\u00164G.\u001e=\u000b\u0003\u0001\nAaY8gQ&\u0011!e\u0007\u0002\u0010\u0013\u0016sWM]4z%\u0016\u001cW-\u001b<fe\")A\u0005\u0001C\u0001K\u00051A%\u001b8ji\u0012\"\u0012A\n\t\u0003O)j\u0011\u0001\u000b\u0006\u0002S\u0005)1oY1mC&\u00111\u0006\u000b\u0002\u0005+:LG\u000f\u0003\u0005.\u0001!\u0015\r\u0011\"\u0003/\u0003\u0015\u0011\u0018\r^5p+\u0005y\u0003CA\u00141\u0013\t\t\u0004FA\u0003GY>\fG\u000f\u0003\u00054\u0001!\u0005\t\u0015)\u00030\u0003\u0019\u0011\u0018\r^5pA!)Q\u0007\u0001C!m\u0005i!/Z2fSZ,WI\\3sOf$Ba\u000e\u001eE\rB\u0011q\u0005O\u0005\u0003s!\u00121!\u00138u\u0011\u0015YD\u00071\u0001=\u0003\u00111'o\\7\u0011\u0005u\u0012U\"\u0001 \u000b\u0005}\u0002\u0015\u0001B;uS2T!!\u0011\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA\"?\u0005))e.^7GC\u000eLgn\u001a\u0005\u0006\u000bR\u0002\raN\u0001\u000b[\u0006D(+Z2fSZ,\u0007\"B$5\u0001\u0004A\u0015\u0001C:j[Vd\u0017\r^3\u0011\u0005\u001dJ\u0015B\u0001&)\u0005\u001d\u0011un\u001c7fC:DQ\u0001\u0014\u0001\u0005B5\u000b\u0001cY1o\u0007>tg.Z2u\u000b:,'oZ=\u0015\u0005!s\u0005\"B\u001eL\u0001\u0004a\u0004\"\u0002)\u0001\t\u0003\n\u0016aD4fi\u0016sWM]4z'R|'/\u001a3\u0015\u0005]\u0012\u0006\"B\u001eP\u0001\u0004a\u0004\"\u0002+\u0001\t\u0003*\u0016AE4fi6\u000b\u00070\u00128fe\u001eL8\u000b^8sK\u0012$\"a\u000e,\t\u000bm\u001a\u0006\u0019\u0001\u001f)\r\u0001Afm\u001a5j!\tI6M\u0004\u0002[C6\t1L\u0003\u0002];\u000611m\\7n_:T!AX0\u0002\u0007\u0019lGN\u0003\u0002a\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017B\u00012\\\u0003!y\u0005\u000f^5p]\u0006d\u0017B\u00013f\u0005%Ie\u000e^3sM\u0006\u001cWM\u0003\u0002c7\u0006)Qn\u001c3jI\u0006\na$A\u0003jM\u0006\u001cW-I\u0001k\u0003\u0015\u001awN\u001a5/e\u0016$7\u000f^8oK\u001adW\u000f\u001f\u0018ba&t\u0013*\u00128fe\u001eL(+Z2fSZ,'\u000f")
public interface TilePoweredRF extends TilePoweredBase, IEnergyReceiver
{
    float net$bdew$gendustry$power$TilePoweredRF$$ratio();
    
    int receiveEnergy(final EnumFacing p0, final int p1, final boolean p2);
    
    boolean canConnectEnergy(final EnumFacing p0);
    
    int getEnergyStored(final EnumFacing p0);
    
    int getMaxEnergyStored(final EnumFacing p0);
}
