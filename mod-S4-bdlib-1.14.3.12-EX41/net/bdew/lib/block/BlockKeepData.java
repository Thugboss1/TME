// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005-e!C\u0001\u0003!\u0003\r\taCA1\u00055\u0011En\\2l\u0017\u0016,\u0007\u000fR1uC*\u00111\u0001B\u0001\u0006E2|7m\u001b\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001a1\u0003\u0005\u0002\u000e#5\taB\u0003\u0002\u0004\u001f)\u0011\u0001\u0003C\u0001\n[&tWm\u0019:bMRL!A\u0005\b\u0003\u000b\tcwnY6\u0011\u0005Q)R\"\u0001\u0002\n\u0005Y\u0011!\u0001\u0004%bg&#X-\u001c\"m_\u000e\\\u0007\"\u0002\r\u0001\t\u0003I\u0012A\u0002\u0013j]&$H\u0005F\u0001\u001b!\tYb$D\u0001\u001d\u0015\u0005i\u0012!B:dC2\f\u0017BA\u0010\u001d\u0005\u0011)f.\u001b;\t\u000f\u0005\u0002!\u0019!C!E\u0005\t\u0012\u000e^3n\u00052|7m[%ogR\fgnY3\u0016\u0003\r\u0002\"\u0001J\u0014\u000e\u0003\u0015R!AJ\b\u0002\t%$X-\\\u0005\u0003Q\u0015\u0012\u0011\"\u0013;f[\ncwnY6\t\r)\u0002\u0001\u0015!\u0003$\u0003IIG/Z7CY>\u001c7.\u00138ti\u0006t7-\u001a\u0011\t\u000b1\u0002A\u0011A\u0017\u0002\u001b\u001d,GoU1wK\u0012\u0014En\\2l)\u0011q\u0013\u0007\u000f\"\u0011\u0005\u0011z\u0013B\u0001\u0019&\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u00033W\u0001\u00071'A\u0003x_JdG\r\u0005\u00025m5\tQG\u0003\u00023\u001f%\u0011q'\u000e\u0002\r\u0013\ncwnY6BG\u000e,7o\u001d\u0005\u0006s-\u0002\rAO\u0001\u0004a>\u001c\bCA\u001eA\u001b\u0005a$BA\u001f?\u0003\u0011i\u0017\r\u001e5\u000b\u0005}z\u0011\u0001B;uS2L!!\u0011\u001f\u0003\u0011\tcwnY6Q_NDQaQ\u0016A\u0002\u0011\u000bQa\u001d;bi\u0016\u0004\"!R$\u000e\u0003\u0019S!a\u0011\b\n\u0005!3%aC%CY>\u001c7n\u0015;bi\u0016DQA\u0013\u0001\u0005B-\u000b\u0001bZ3u\tJ|\u0007o\u001d\u000b\u0006\u0019N#VK\u0016\t\u0004\u001bFsS\"\u0001(\u000b\u0005}z%\"\u0001)\u0002\t)\fg/Y\u0005\u0003%:\u0013\u0011\"\u0011:sCfd\u0015n\u001d;\t\u000bIJ\u0005\u0019A\u001a\t\u000beJ\u0005\u0019\u0001\u001e\t\u000b\rK\u0005\u0019\u0001#\t\u000b]K\u0005\u0019\u0001-\u0002\u000f\u0019|'\u000f^;oKB\u00111$W\u0005\u00035r\u00111!\u00138u\u0011\u0015a\u0006\u0001\"\u0011^\u0003=\u0011X-\\8wK\u0012\u0014\u0015\u0010\u00157bs\u0016\u0014HC\u00020bE\u001a<\u0007\u000f\u0005\u0002\u001c?&\u0011\u0001\r\b\u0002\b\u0005>|G.Z1o\u0011\u0015\u00195\f1\u0001E\u0011\u0015\u00114\f1\u0001d!\t!D-\u0003\u0002fk\t)qk\u001c:mI\")\u0011h\u0017a\u0001u!)\u0001n\u0017a\u0001S\u00061\u0001\u000f\\1zKJ\u0004\"A\u001b8\u000e\u0003-T!\u0001\u001b7\u000b\u00055|\u0011AB3oi&$\u00180\u0003\u0002pW\naQI\u001c;jif\u0004F.Y=fe\")\u0011o\u0017a\u0001=\u0006Yq/\u001b7m\u0011\u0006\u0014h/Z:u\u0011\u0015\u0019\b\u0001\"\u0011u\u00031A\u0017M\u001d<fgR\u0014En\\2l)!QRO^<ys\u0006\r\u0001\"\u0002\u001as\u0001\u0004\u0019\u0007\"\u00025s\u0001\u0004I\u0007\"B\u001ds\u0001\u0004Q\u0004\"B\"s\u0001\u0004!\u0005\"\u0002>s\u0001\u0004Y\u0018A\u0001;f!\tax0D\u0001~\u0015\tqx\"\u0001\u0006uS2,WM\u001c;jifL1!!\u0001~\u0005)!\u0016\u000e\\3F]RLG/\u001f\u0005\u0007\u0003\u000b\u0011\b\u0019\u0001\u0018\u0002\u000bM$\u0018mY6\t\u000f\u0005%\u0001\u0001\"\u0011\u0002\f\u0005aq-\u001a;QS\u000e\\'\t\\8dWRYa&!\u0004\u0002\u0010\u0005e\u00111DA\u000f\u0011\u0019\u0019\u0015q\u0001a\u0001\t\"A\u0011\u0011CA\u0004\u0001\u0004\t\u0019\"\u0001\u0004uCJ<W\r\u001e\t\u0004w\u0005U\u0011bAA\fy\tq!+Y=Ue\u0006\u001cWMU3tk2$\bB\u0002\u001a\u0002\b\u0001\u00071\r\u0003\u0004:\u0003\u000f\u0001\rA\u000f\u0005\u0007Q\u0006\u001d\u0001\u0019A5\t\u000f\u0005\u0005\u0002\u0001\"\u0001\u0002$\u0005\t\"/Z:u_J,G+\u001b7f\u000b:$\u0018\u000e^=\u0015\u0013i\t)#a\n\u0002*\u00055\u0002B\u0002\u001a\u0002 \u0001\u00071\r\u0003\u0004:\u0003?\u0001\rA\u000f\u0005\b\u0003W\ty\u00021\u0001/\u0003\tI7\u000f\u0003\u0004i\u0003?\u0001\r!\u001b\u0005\u000f\u0003c\u0001\u0001\u0013aA\u0001\u0002\u0013%\u00111GA%\u0003U\u0019X\u000f]3sII,Wn\u001c<fI\nK\b\u000b\\1zKJ$2BXA\u001b\u0003s\ti$!\u0011\u0002F!I\u0011qGA\u0018\u0003\u0003\u0005\r\u0001R\u0001\u0004q\u0012\n\u0004\"CA\u001e\u0003_\t\t\u00111\u0001d\u0003\rAHE\r\u0005\n\u0003\u007f\ty#!AA\u0002i\n1\u0001\u001f\u00134\u0011%\t\u0019%a\f\u0002\u0002\u0003\u0007\u0011.A\u0002yIQB\u0011\"a\u0012\u00020\u0005\u0005\t\u0019\u00010\u0002\u0007a$S'\u0003\u0002]#!q\u0011Q\n\u0001\u0011\u0002\u0007\u0005\t\u0011\"\u0003\u0002P\u0005}\u0013AE:va\u0016\u0014H\u0005[1sm\u0016\u001cHO\u00117pG.$RBGA)\u0003'\n)&a\u0016\u0002Z\u0005m\u0003\"CA\u001c\u0003\u0017\n\t\u00111\u0001d\u0011%\tY$a\u0013\u0002\u0002\u0003\u0007\u0011\u000eC\u0005\u0002@\u0005-\u0013\u0011!a\u0001u!I\u00111IA&\u0003\u0003\u0005\r\u0001\u0012\u0005\n\u0003\u000f\nY%!AA\u0002mD\u0011\"!\u0018\u0002L\u0005\u0005\t\u0019\u0001\u0018\u0002\u0007a$c'\u0003\u0002t#I1\u00111MA6\u0003[2a!!\u001a\u0001\u0001\u0005\u0005$\u0001\u0004\u001fsK\u001aLg.Z7f]Rt$bAA5\u0015\u00051AH]8piz\u0002\"\u0001\u0006\u00011\t\u0005=\u0014\u0011\u0010\t\u0006)\u0005E\u0014QO\u0005\u0004\u0003g\u0012!!\u0002%bgR+\u0005\u0003BA<\u0003sb\u0001\u0001B\u0006\u0002|\u0001\t\t\u0011!A\u0003\u0002\u0005u$aA0%cE!\u0011qPAC!\rY\u0012\u0011Q\u0005\u0004\u0003\u0007c\"a\u0002(pi\"Lgn\u001a\t\u0004)\u0005\u001d\u0015bAAE\u0005\taA+\u001b7f\u0017\u0016,\u0007\u000fR1uC\u0002")
public interface BlockKeepData extends HasItemBlock
{
    void net$bdew$lib$block$BlockKeepData$_setter_$itemBlockInstance_$eq(final ItemBlock p0);
    
    ItemBlock itemBlockInstance();
    
    ItemStack getSavedBlock(final IBlockAccess p0, final BlockPos p1, final IBlockState p2);
    
    ArrayList<ItemStack> getDrops(final IBlockAccess p0, final BlockPos p1, final IBlockState p2, final int p3);
    
    boolean removedByPlayer(final IBlockState p0, final World p1, final BlockPos p2, final EntityPlayer p3, final boolean p4);
    
    void harvestBlock(final World p0, final EntityPlayer p1, final BlockPos p2, final IBlockState p3, final TileEntity p4, final ItemStack p5);
    
    ItemStack getPickBlock(final IBlockState p0, final RayTraceResult p1, final World p2, final BlockPos p3, final EntityPlayer p4);
    
    void restoreTileEntity(final World p0, final BlockPos p1, final ItemStack p2, final EntityPlayer p3);
}
