// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items.inventory;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.GuiProvider;

@ScalaSignature(bytes = "\u0006\u0001\u0005%baB\u0001\u0003!\u0003\r\t!\u0004\u0002\u000e\u0013R,W.\u00138wK:$xN]=\u000b\u0005\r!\u0011!C5om\u0016tGo\u001c:z\u0015\t)a!A\u0003ji\u0016l7O\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u000191\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u0011IG/Z7\u000b\u0005MQ\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t)\u0002C\u0001\u0003Ji\u0016l\u0007CA\f\u001b\u001b\u0005A\"BA\r\u0007\u0003\r9W/[\u0005\u00037a\u00111bR;j!J|g/\u001b3fe\")Q\u0004\u0001C\u0001=\u00051A%\u001b8ji\u0012\"\u0012a\b\t\u0003A\rj\u0011!\t\u0006\u0002E\u0005)1oY1mC&\u0011A%\t\u0002\u0005+:LG/\u0002\u0003'\u0001\u00019#a\u0002+F\u00072\f7o\u001d\t\u0003A!J!!K\u0011\u0003\u0007\u0005s\u0017\u0010C\u0003,\u0001\u0019\u0005A&A\u0003hk&LE-F\u0001.!\t\u0001c&\u0003\u00020C\t\u0019\u0011J\u001c;\t\u000fE\u0002!\u0019!D\u0001Y\u00059\u0011N\u001c<TSj,\u0007bB\u001a\u0001\u0005\u00045\t\u0001N\u0001\u000bS:4H+Y4OC6,W#A\u001b\u0011\u0005YJdB\u0001\u00118\u0013\tA\u0014%\u0001\u0004Qe\u0016$WMZ\u0005\u0003um\u0012aa\u0015;sS:<'B\u0001\u001d\"\u0011\u001di\u0004A1A\u0005\u0002y\na!\\8e\u001f\nTW#A \u0011\u0005\u0001+U\"A!\u000b\u0005\t\u001b\u0015\u0001\u00027b]\u001eT\u0011\u0001R\u0001\u0005U\u00064\u0018-\u0003\u0002G\u0003\n1qJ\u00196fGRDa\u0001\u0013\u0001!\u0002\u0013y\u0014aB7pI>\u0013'\u000e\t\u0005\u0006\u0015\u00021\taS\u0001\b[\u0006\\WmR;j)\rau*\u0016\t\u0003A5K!AT\u0011\u0003\r\u0005s\u0017PU3g\u0011\u0015\u0001\u0016\n1\u0001R\u0003\rIgN\u001e\t\u0003%Nk\u0011AA\u0005\u0003)\n\u0011A#\u00138wK:$xN]=Ji\u0016l\u0017\tZ1qi\u0016\u0014\b\"\u0002,J\u0001\u00049\u0016A\u00029mCf,'\u000f\u0005\u0002Y96\t\u0011L\u0003\u0002W5*\u00111LE\u0001\u0007K:$\u0018\u000e^=\n\u0005uK&\u0001D#oi&$\u0018\u0010\u00157bs\u0016\u0014\b\u0006B%`S*\u0004\"\u0001Y4\u000e\u0003\u0005T!AY2\u0002\u0015I,G.Y;oG\",'O\u0003\u0002eK\u0006\u0019a-\u001c7\u000b\u0005\u0019T\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003Q\u0006\u0014\u0001bU5eK>sG._\u0001\u0006m\u0006dW/\u001a\u0013\u0002W&\u0011A.\\\u0001\u0007\u00072KUI\u0014+\u000b\u00059\f\u0017\u0001B*jI\u0016DQ\u0001\u001d\u0001\u0007\u0002E\fQ\"\\1lK\u000e{g\u000e^1j]\u0016\u0014Hc\u0001:vmB\u0011!k]\u0005\u0003i\n\u0011acQ8oi\u0006Lg.\u001a:Ji\u0016l\u0017J\u001c<f]R|'/\u001f\u0005\u0006!>\u0004\r!\u0015\u0005\u0006->\u0004\ra\u0016\u0005\u0006q\u0002!\t!_\u0001\f[\u0006\\W-\u00113baR|'\u000f\u0006\u0002Ru\")ak\u001ea\u0001/\")A\u0010\u0001C\u0001{\u00061q-\u001a;Hk&$B\u0001\u0014@\u0002\u0006!1qp\u001fa\u0001\u0003\u0003\t!\u0001^3\u0011\u0007\u0005\rQ%D\u0001\u0001\u0011\u001516\u00101\u0001XQ\u0011Yx,\u001b6\t\u000f\u0005-\u0001\u0001\"\u0001\u0002\u000e\u0005aq-\u001a;D_:$\u0018-\u001b8feR)A*a\u0004\u0002\u0012!9q0!\u0003A\u0002\u0005\u0005\u0001B\u0002,\u0002\n\u0001\u0007q\u000bC\u0004\u0002\u0016\u0001!\t!a\u0006\u0002\u0013\u0011|w\n]3o\u000fVLG#B\u0010\u0002\u001a\u0005m\u0001B\u0002,\u0002\u0014\u0001\u0007q\u000b\u0003\u0005\u0002\u001e\u0005M\u0001\u0019AA\u0010\u0003\u00159xN\u001d7e!\u0011\t\t#!\n\u000e\u0005\u0005\r\"bAA\u000f%%!\u0011qEA\u0012\u0005\u00159vN\u001d7e\u0001")
public interface ItemInventory extends GuiProvider
{
    void net$bdew$lib$items$inventory$ItemInventory$_setter_$modObj_$eq(final Object p0);
    
    int guiId();
    
    int invSize();
    
    String invTagName();
    
    Object modObj();
    
    @SideOnly(Side.CLIENT)
    Object makeGui(final InventoryItemAdapter p0, final EntityPlayer p1);
    
    ContainerItemInventory makeContainer(final InventoryItemAdapter p0, final EntityPlayer p1);
    
    InventoryItemAdapter makeAdaptor(final EntityPlayer p0);
    
    @SideOnly(Side.CLIENT)
    Object getGui(final Object p0, final EntityPlayer p1);
    
    Object getContainer(final Object p0, final EntityPlayer p1);
    
    void doOpenGui(final EntityPlayer p0, final World p1);
}
