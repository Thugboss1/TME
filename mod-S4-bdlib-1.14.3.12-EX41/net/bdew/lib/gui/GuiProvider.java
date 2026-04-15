// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001y3q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0006Hk&\u0004&o\u001c<jI\u0016\u0014(BA\u0002\u0005\u0003\r9W/\u001b\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\rC\u0003\u0014\u0001\u0011\u0005A#\u0001\u0004%S:LG\u000f\n\u000b\u0002+A\u0011QBF\u0005\u0003/9\u0011A!\u00168ji\")\u0011\u0004\u0001D\u00015\u0005)q-^5JIV\t1\u0004\u0005\u0002\u000e9%\u0011QD\u0004\u0002\u0004\u0013:$H!B\u0010\u0001\u0005\u0003\u0001#a\u0002+F\u00072\f7o]\t\u0003C\u0011\u0002\"!\u0004\u0012\n\u0005\rr!a\u0002(pi\"Lgn\u001a\t\u0003\u001b\u0015J!A\n\b\u0003\u0007\u0005s\u0017\u0010C\u0003)\u0001\u0019\u0005\u0011&\u0001\u0004hKR<U/\u001b\u000b\u0004\u0019)r\u0003\"B\u0016(\u0001\u0004a\u0013A\u0001;f!\tic$D\u0001\u0001\u0011\u0015ys\u00051\u00011\u0003\u0019\u0001H.Y=feB\u0011\u0011gN\u0007\u0002e)\u0011qf\r\u0006\u0003iU\na!\u001a8uSRL(B\u0001\u001c\t\u0003%i\u0017N\\3de\u00064G/\u0003\u00029e\taQI\u001c;jif\u0004F.Y=fe\"\"qE\u000f#F!\tY$)D\u0001=\u0015\tid(\u0001\u0006sK2\fWO\\2iKJT!a\u0010!\u0002\u0007\u0019lGN\u0003\u0002B\u0011\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA\"=\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%\u0001$\n\u0005\u001dC\u0015AB\"M\u0013\u0016sEK\u0003\u0002Jy\u0005!1+\u001b3f\u0011\u0015Y\u0005A\"\u0001M\u000319W\r^\"p]R\f\u0017N\\3s)\raQJ\u0014\u0005\u0006W)\u0003\r\u0001\f\u0005\u0006_)\u0003\r\u0001\r\u0005\u0006Q\u0001!\t\u0001\u0015\u000b\u0004\u0019EC\u0006\"B\u0016P\u0001\u0004\u0011\u0006CA*W\u001b\u0005!&BA+6\u0003)!\u0018\u000e\\3f]RLG/_\u0005\u0003/R\u0013!\u0002V5mK\u0016sG/\u001b;z\u0011\u0015ys\n1\u00011Q\u0011y%\bR#\t\u000b-\u0003A\u0011A.\u0015\u00071aV\fC\u0003,5\u0002\u0007!\u000bC\u000305\u0002\u0007\u0001\u0007")
public interface GuiProvider
{
    int guiId();
    
    @SideOnly(Side.CLIENT)
    Object getGui(final Object p0, final EntityPlayer p1);
    
    Object getContainer(final Object p0, final EntityPlayer p1);
    
    @SideOnly(Side.CLIENT)
    Object getGui(final TileEntity p0, final EntityPlayer p1);
    
    Object getContainer(final TileEntity p0, final EntityPlayer p1);
}
