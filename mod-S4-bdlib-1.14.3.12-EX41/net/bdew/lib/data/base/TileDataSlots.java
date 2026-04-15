// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001!4q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\u0007US2,G)\u0019;b'2|Go\u001d\u0006\u0003\u0007\u0011\tAAY1tK*\u0011QAB\u0001\u0005I\u0006$\u0018M\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u00019!\u0002CA\b\u0013\u001b\u0005\u0001\"BA\t\u0007\u0003\u0011!\u0018\u000e\\3\n\u0005M\u0001\"\u0001\u0004+jY\u0016,\u0005\u0010^3oI\u0016$\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u0005E!\u0015\r^1TY>$8i\u001c8uC&tWM\u001d\u0005\u00063\u0001!\tAG\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003m\u0001\"\u0001H\u0010\u000e\u0003uQ\u0011AH\u0001\u0006g\u000e\fG.Y\u0005\u0003Au\u0011A!\u00168ji\")!\u0005\u0001C!G\u0005qq-\u001a;X_JdGm\u00142kK\u000e$X#\u0001\u0013\u0011\u0005\u0015RS\"\u0001\u0014\u000b\u0005\u001dB\u0013!B<pe2$'BA\u0015\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002,M\t)qk\u001c:mI\")Q\u0006\u0001C!]\u0005yA-\u0019;b'2|Go\u00115b]\u001e,G\r\u0006\u0002\u001c_!)\u0001\u0007\fa\u0001c\u0005!1\u000f\\8u!\t)\"'\u0003\u00024\u0005\tAA)\u0019;b'2|G\u000fC\u00036\u0001\u0011\u0005a'A\thKR$\u0015\r^1TY>$\b+Y2lKR,\u0012a\u000e\t\u0003q}j\u0011!\u000f\u0006\u0003um\naa]3sm\u0016\u0014(B\u0001\u001f>\u0003\u0011\u0001H.Y=\u000b\u0005yB\u0013a\u00028fi^|'o[\u0005\u0003\u0001f\u0012qc\u0015)bG.,G/\u00169eCR,G+\u001b7f\u000b:$\u0018\u000e^=\t\u000b\t\u0003A\u0011K\"\u0002\u001b\u0015DH\u000fR1uCB\u000b7m[3u)\rYB)\u0013\u0005\u0006\u000b\u0006\u0003\rAR\u0001\u0003S\u0012\u0004\"\u0001H$\n\u0005!k\"aA%oi\")Q!\u0011a\u0001\u0015B\u00111JT\u0007\u0002\u0019*\u0011Q\nK\u0001\u0004]\n$\u0018BA(M\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012DQ!\u0015\u0001\u0005BI\u000bq\"[:F]RLG/_%o%\u0006tw-\u001a\u000b\u0004'Zk\u0006C\u0001\u000fU\u0013\t)VDA\u0004C_>dW-\u00198\t\u000b]\u0003\u0006\u0019\u0001-\u0002\r\u0015tG/\u001b;z!\tI6,D\u0001[\u0015\t9\u0006&\u0003\u0002]5\n1QI\u001c;jifDQA\u0018)A\u0002}\u000bQA]1oO\u0016\u0004\"\u0001\b1\n\u0005\u0005l\"A\u0002#pk\ndW\rC\u0006d\u0001A\u0005\u0019\u0011!A\u0005\n\u0011<\u0017aE:va\u0016\u0014H%\u001a=u\t\u0006$\u0018\rU1dW\u0016$HcA\u000efM\")QI\u0019a\u0001\r\")QA\u0019a\u0001\u0015&\u0011!I\u0005")
public interface TileDataSlots extends DataSlotContainer
{
    World getWorldObject();
    
    void dataSlotChanged(final DataSlot p0);
    
    SPacketUpdateTileEntity getDataSlotPacket();
    
    void extDataPacket(final int p0, final NBTTagCompound p1);
    
    boolean isEntityInRange(final Entity p0, final double p1);
}
