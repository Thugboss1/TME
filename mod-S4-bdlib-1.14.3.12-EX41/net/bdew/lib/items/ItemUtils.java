// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import scala.collection.Iterable;
import net.minecraftforge.items.IItemHandler;
import scala.collection.immutable.Seq;
import net.minecraft.util.EnumFacing;
import scala.Option;
import net.minecraft.item.Item;
import net.minecraft.inventory.IInventory;
import java.util.Random;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005mx!B\u0001\u0003\u0011\u0003Y\u0011!C%uK6,F/\u001b7t\u0015\t\u0019A!A\u0003ji\u0016l7O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\n\u0013R,W.\u0016;jYN\u001c\"!\u0004\t\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\r\u0005s\u0017PU3g\u0011\u00159R\u0002\"\u0001\u0019\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u0003\u001b\u001b\u0011\u00051$A\u0006uQJ|w/\u0013;f[\u0006#H\u0003\u0002\u000f QI\u0002\"!E\u000f\n\u0005y\u0011\"\u0001B+oSRDQ\u0001I\rA\u0002\u0005\nQa^8sY\u0012\u0004\"A\t\u0014\u000e\u0003\rR!\u0001\t\u0013\u000b\u0005\u0015B\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t93EA\u0003X_JdG\rC\u0003*3\u0001\u0007!&A\u0002q_N\u0004\"a\u000b\u0019\u000e\u00031R!!\f\u0018\u0002\t5\fG\u000f\u001b\u0006\u0003_\u0011\nA!\u001e;jY&\u0011\u0011\u0007\f\u0002\t\u00052|7m\u001b)pg\")1'\u0007a\u0001i\u0005)1\u000f^1dWB\u0011Q\u0007O\u0007\u0002m)\u0011q\u0007J\u0001\u0005SR,W.\u0003\u0002:m\tI\u0011\n^3n'R\f7m\u001b\u0005\u0006w5!\t\u0001P\u0001\u0011IJ|\u0007/\u0013;f[R{\u0007\u000b\\1zKJ$B\u0001H\u001f?\u000f\")\u0001E\u000fa\u0001C!)qH\u000fa\u0001\u0001\u00061\u0001\u000f\\1zKJ\u0004\"!Q#\u000e\u0003\tS!aP\"\u000b\u0005\u0011#\u0013AB3oi&$\u00180\u0003\u0002G\u0005\naQI\u001c;jif\u0004F.Y=fe\")1G\u000fa\u0001i!)\u0011*\u0004C\u0001\u0015\u0006Q\u0011n]*b[\u0016LE/Z7\u0015\u0007-s\u0005\u000b\u0005\u0002\u0012\u0019&\u0011QJ\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015y\u0005\n1\u00015\u0003\u0019\u0019H/Y2lc!)\u0011\u000b\u0013a\u0001i\u000511\u000f^1dWJBQaU\u0007\u0005\u0002Q\u000bq\"\u00193e'R\f7m\u001b+p'2|Go\u001d\u000b\u0006iU3fl\u001c\u0005\u0006gI\u0003\r\u0001\u000e\u0005\u0006/J\u0003\r\u0001W\u0001\u0004S:4\bCA-]\u001b\u0005Q&BA.%\u0003%IgN^3oi>\u0014\u00180\u0003\u0002^5\nQ\u0011*\u00138wK:$xN]=\t\u000b}\u0013\u0006\u0019\u00011\u0002\u000bMdw\u000e^:\u0011\u0007\u0005LGN\u0004\u0002cO:\u00111MZ\u0007\u0002I*\u0011QMC\u0001\u0007yI|w\u000e\u001e \n\u0003MI!\u0001\u001b\n\u0002\u000fA\f7m[1hK&\u0011!n\u001b\u0002\t\u0013R,'/\u00192mK*\u0011\u0001N\u0005\t\u0003#5L!A\u001c\n\u0003\u0007%sG\u000fC\u0003q%\u0002\u00071*\u0001\u0006dQ\u0016\u001c7NV1mS\u0012DQA]\u0007\u0005\u0002M\f\u0011#\u00193e'R\f7m\u001b+p\u0011\u0006tG\r\\3s)\u0011!D/^?\t\u000bM\n\b\u0019\u0001\u001b\t\u000b]\u000b\b\u0019\u0001<\u0011\u0005]\\X\"\u0001=\u000b\u0005\rI(B\u0001>\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!\u0001 =\u0003\u0019%KE/Z7IC:$G.\u001a:\t\u000b}\u000b\b\u0019\u00011\t\u000bIlA\u0011A@\u0015\u000bQ\n\t!a\u0001\t\u000bMr\b\u0019\u0001\u001b\t\u000b]s\b\u0019\u0001<\t\u000f\u0005\u001dQ\u0002\"\u0001\u0002\n\u0005Qr-\u001a;BG\u000e,7o]5cY\u0016\u001cFn\u001c;t\rJ|WnU5eKR1\u00111BA^\u0003{\u0013\u0002\"!\u0004\u0002\u0012\u0005\u0005\u0012\u0011\u0006\u0004\u0007\u0003\u001f\u0001\u0001!a\u0003\u0003\u0019q\u0012XMZ5oK6,g\u000e\u001e \u0011\u000b\u0005M\u0011Q\u00047\u000e\u0005\u0005U!\u0002BA\f\u00033\t\u0011\"[7nkR\f'\r\\3\u000b\u0007\u0005m!#\u0001\u0006d_2dWm\u0019;j_:LA!a\b\u0002\u0016\t\u00191+Z9\u0011\u000b\u0005\r\u0012Q\u00057\u000e\u0005\u0005e\u0011\u0002BA\u0014\u00033\u00111\"\u00112tiJ\f7\r^*fcB!\u00111FA\u001b\u001b\t\tiC\u0003\u0003\u00020\u0005E\u0012AA5p\u0015\t\t\u0019$\u0001\u0003kCZ\f\u0017\u0002BA\u001c\u0003[\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"a\u000f\u0002\u000e\u0011\u0005\u0011QH\u0001\be\u00164XM]:f+\t\tyD\u0005\u0005\u0002B\u0005E\u0011\u0011EA\u0015\r\u0019\ty\u0001\u0001\u0001\u0002@!A\u00111HA!\t\u0003\t)%\u0006\u0002\u0002HIA\u0011\u0011JA\t\u0003C\tIC\u0002\u0004\u0002\u0010\u0001\u0001\u0011q\t\u0005\t\u0003w\tI\u0005\"\u0001\u0002NU\u0011\u0011q\n\n\t\u0003#\n\t\"!\t\u0002*\u00191\u0011q\u0002\u0001\u0001\u0003\u001fB\u0001\"!\u0016\u0002J\u0011\u0005\u0011qK\u0001\nIJ|\u0007OU5hQR$B!a\u0014\u0002Z!9\u00111LA*\u0001\u0004a\u0017!\u00018\t\u0011\u0005}\u0013\u0011\nC\u0001\u0003C\n\u0011\u0002^1lKJKw\r\u001b;\u0015\t\u0005=\u00131\r\u0005\b\u00037\ni\u00061\u0001m\u0011!\t9'!\u0013\u0005B\u0005%\u0014\u0001\u00023s_B$B!a\u0014\u0002l!9\u00111LA3\u0001\u0004a\u0007\u0002CA8\u0003\u0013\"\t%!\u001d\u0002\tQ\f7.\u001a\u000b\u0005\u0003\u001f\n\u0019\bC\u0004\u0002\\\u00055\u0004\u0019\u00017\t\u0011\u0005U\u0013\u0011\tC\u0001\u0003o\"B!a\u0012\u0002z!9\u00111LA;\u0001\u0004a\u0007\u0002CA0\u0003\u0003\"\t!! \u0015\t\u0005\u001d\u0013q\u0010\u0005\b\u00037\nY\b1\u0001m\u0011!\t9'!\u0011\u0005B\u0005\rE\u0003BA$\u0003\u000bCq!a\u0017\u0002\u0002\u0002\u0007A\u000e\u0003\u0005\u0002p\u0005\u0005C\u0011IAE)\u0011\t9%a#\t\u000f\u0005m\u0013q\u0011a\u0001Y\"A\u0011qRA!\t\u0003\t\t*A\u0004ta2LG/\u0011;\u0015\t\u0005M\u0015\u0011\u0014\t\b#\u0005U\u0015qJA(\u0013\r\t9J\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u000f\u0005m\u0013Q\u0012a\u0001Y\"A\u0011QKA\u0007\t\u0003\ti\n\u0006\u0003\u0002@\u0005}\u0005bBA.\u00037\u0003\r\u0001\u001c\u0005\t\u0003?\ni\u0001\"\u0001\u0002$R!\u0011qHAS\u0011\u001d\tY&!)A\u00021D\u0001\"a\u001a\u0002\u000e\u0011\u0005\u0013\u0011\u0016\u000b\u0005\u0003\u007f\tY\u000bC\u0004\u0002\\\u0005\u001d\u0006\u0019\u00017\t\u0011\u0005=\u0014Q\u0002C!\u0003_#B!a\u0010\u00022\"9\u00111LAW\u0001\u0004a\u0007\u0002CAH\u0003\u001b!\t!!.\u0015\t\u0005]\u0016\u0011\u0018\t\b#\u0005U\u0015qIA$\u0011\u001d\tY&a-A\u00021DaaVA\u0003\u0001\u0004A\u0006\u0002CA`\u0003\u000b\u0001\r!!1\u0002\tMLG-\u001a\t\u0005\u0003\u0007\f)-D\u0001/\u0013\r\t9M\f\u0002\u000b\u000b:,XNR1dS:<\u0007bBAf\u001b\u0011\u0005\u0011QZ\u0001\u0014M&tG-\u0013;f[&s\u0017J\u001c<f]R|'/\u001f\u000b\u0007\u0003\u001f\f).a6\u0011\tE\t\t\u000e\\\u0005\u0004\u0003'\u0014\"AB(qi&|g\u000e\u0003\u0004X\u0003\u0013\u0004\r\u0001\u0017\u0005\bo\u0005%\u0007\u0019AAm!\r)\u00141\\\u0005\u0004\u0003;4$\u0001B%uK6Dq!!9\u000e\t\u0003\t\u0019/\u0001\nd_BLx+\u001b;i%\u0006tGm\\7TSj,Gc\u0002\u001b\u0002f\u0006%\u0018Q\u001e\u0005\b\u0003O\fy\u000e1\u00015\u0003!!X-\u001c9mCR,\u0007bBAv\u0003?\u0004\r\u0001\\\u0001\u0004[\u0006D\b\u0002CAx\u0003?\u0004\r!!=\u0002\tI\fg\u000e\u001a\t\u0005\u0003g\f90\u0004\u0002\u0002v*\u0019q&!\r\n\t\u0005e\u0018Q\u001f\u0002\u0007%\u0006tGm\\7")
public final class ItemUtils
{
    public static ItemStack copyWithRandomSize(final ItemStack template, final int max, final Random rand) {
        return ItemUtils$.MODULE$.copyWithRandomSize(template, max, rand);
    }
    
    public static Option<Object> findItemInInventory(final IInventory inv, final Item item) {
        return ItemUtils$.MODULE$.findItemInInventory(inv, item);
    }
    
    public static Seq<Object> getAccessibleSlotsFromSide(final IInventory inventory, final EnumFacing enumFacing) {
        return (Seq<Object>)ItemUtils$.MODULE$.getAccessibleSlotsFromSide(inventory, enumFacing);
    }
    
    public static ItemStack addStackToHandler(final ItemStack stack, final IItemHandler inv) {
        return ItemUtils$.MODULE$.addStackToHandler(stack, inv);
    }
    
    public static ItemStack addStackToHandler(final ItemStack stack, final IItemHandler inv, final Iterable<Object> slots) {
        return ItemUtils$.MODULE$.addStackToHandler(stack, inv, slots);
    }
    
    public static ItemStack addStackToSlots(final ItemStack stack, final IInventory inv, final Iterable<Object> slots, final boolean checkValid) {
        return ItemUtils$.MODULE$.addStackToSlots(stack, inv, slots, checkValid);
    }
    
    public static boolean isSameItem(final ItemStack stack1, final ItemStack stack2) {
        return ItemUtils$.MODULE$.isSameItem(stack1, stack2);
    }
    
    public static void dropItemToPlayer(final World world, final EntityPlayer player, final ItemStack stack) {
        ItemUtils$.MODULE$.dropItemToPlayer(world, player, stack);
    }
    
    public static void throwItemAt(final World world, final BlockPos pos, final ItemStack stack) {
        ItemUtils$.MODULE$.throwItemAt(world, pos, stack);
    }
}
