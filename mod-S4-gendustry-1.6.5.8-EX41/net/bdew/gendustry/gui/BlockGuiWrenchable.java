// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q4q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\nCY>\u001c7nR;j/J,gn\u00195bE2,'BA\u0002\u0005\u0003\r9W/\u001b\u0006\u0003\u000b\u0019\t\u0011bZ3oIV\u001cHO]=\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\u000b\tdwnY6\u000b\u0005EA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019bBA\u0003CY>\u001c7\u000eC\u0003\u0016\u0001\u0011\u0005a#\u0001\u0004%S:LG\u000f\n\u000b\u0002/A\u0011\u0001dG\u0007\u00023)\t!$A\u0003tG\u0006d\u0017-\u0003\u0002\u001d3\t!QK\\5u\u0011\u001dq\u0002A1A\u0007\u0002}\tQaZ;j\u0013\u0012,\u0012\u0001\t\t\u00031\u0005J!AI\r\u0003\u0007%sG\u000fC\u0003%\u0001\u0011\u0005Q%\u0001\tuef4E.^5e\u0013:$XM]1diR)a%\u000b\u0019;\u0007B\u0011\u0001dJ\u0005\u0003Qe\u0011qAQ8pY\u0016\fg\u000eC\u0003+G\u0001\u00071&A\u0003x_JdG\r\u0005\u0002-]5\tQF\u0003\u0002+!%\u0011q&\f\u0002\u0006/>\u0014H\u000e\u001a\u0005\u0006c\r\u0002\rAM\u0001\u0004a>\u001c\bCA\u001a9\u001b\u0005!$BA\u001b7\u0003\u0011i\u0017\r\u001e5\u000b\u0005]\u0002\u0012\u0001B;uS2L!!\u000f\u001b\u0003\u0011\tcwnY6Q_NDQaO\u0012A\u0002q\na\u0001\u001d7bs\u0016\u0014\bCA\u001fB\u001b\u0005q$BA\u001e@\u0015\t\u0001\u0005#\u0001\u0004f]RLG/_\u0005\u0003\u0005z\u0012A\"\u00128uSRL\b\u000b\\1zKJDQ\u0001R\u0012A\u0002\u0015\u000bAa]5eKB\u0011aiR\u0007\u0002m%\u0011\u0001J\u000e\u0002\u000b\u000b:,XNR1dS:<\u0007\"\u0002&\u0001\t\u0003Z\u0015\u0001E8o\u00052|7m[!di&4\u0018\r^3e))1C*\u0014(V-nk&\r\u001a\u0005\u0006U%\u0003\ra\u000b\u0005\u0006c%\u0003\rA\r\u0005\u0006\u001f&\u0003\r\u0001U\u0001\u0006gR\fG/\u001a\t\u0003#Nk\u0011A\u0015\u0006\u0003\u001f:I!\u0001\u0016*\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\u0006w%\u0003\r\u0001\u0010\u0005\u0006/&\u0003\r\u0001W\u0001\u0005Q\u0006tG\r\u0005\u0002G3&\u0011!L\u000e\u0002\t\u000b:,X\u000eS1oI\")A,\u0013a\u0001\u000b\u00061a-Y2j]\u001eDQAX%A\u0002}\u000bA\u0001[5u1B\u0011\u0001\u0004Y\u0005\u0003Cf\u0011QA\u00127pCRDQaY%A\u0002}\u000bA\u0001[5u3\")Q-\u0013a\u0001?\u0006!\u0001.\u001b;[\u0011-9\u0007\u0001%A\u0002\u0002\u0003%I\u0001[>\u0002-M,\b/\u001a:%_:\u0014En\\2l\u0003\u000e$\u0018N^1uK\u0012$\"BJ5l[>\f8/^<z\u0011\u001dQg-!AA\u0002-\n1\u0001\u001f\u00132\u0011\u001dag-!AA\u0002I\n1\u0001\u001f\u00133\u0011\u001dqg-!AA\u0002A\u000b1\u0001\u001f\u00134\u0011\u001d\u0001h-!AA\u0002q\n1\u0001\u001f\u00135\u0011\u001d\u0011h-!AA\u0002a\u000b1\u0001\u001f\u00136\u0011\u001d!h-!AA\u0002\u0015\u000b1\u0001\u001f\u00137\u0011\u001d1h-!AA\u0002}\u000b1\u0001\u001f\u00138\u0011\u001dAh-!AA\u0002}\u000b1\u0001\u001f\u00139\u0011\u001dQh-!AA\u0002}\u000b1\u0001\u001f\u0013:\u0013\tQ%\u0003")
public interface BlockGuiWrenchable
{
    int guiId();
    
    boolean tryFluidInteract(final World p0, final BlockPos p1, final EntityPlayer p2, final EnumFacing p3);
    
    boolean onBlockActivated(final World p0, final BlockPos p1, final IBlockState p2, final EntityPlayer p3, final EnumHand p4, final EnumFacing p5, final float p6, final float p7, final float p8);
}
