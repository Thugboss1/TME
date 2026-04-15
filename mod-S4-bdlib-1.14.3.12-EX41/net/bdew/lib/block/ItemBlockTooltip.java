// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import java.util.Collection;
import scala.collection.Seq;
import scala.collection.JavaConversions$;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import scala.reflect.ScalaSignature;
import net.minecraft.item.ItemBlock;

@ScalaSignature(bytes = "\u0006\u0001A3A!\u0001\u0002\u0001\u0017\t\u0001\u0012\n^3n\u00052|7m\u001b+p_2$\u0018\u000e\u001d\u0006\u0003\u0007\u0011\tQA\u00197pG.T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\ti!#D\u0001\u000f\u0015\ty\u0001#\u0001\u0003ji\u0016l'BA\t\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u0014\u001d\tI\u0011\n^3n\u00052|7m\u001b\u0005\t+\u0001\u0011\t\u0011)A\u0005-\u0005\t!\r\u0005\u0002\u001835\t\u0001D\u0003\u0002\u0004!%\u0011!\u0004\u0007\u0002\u0006\u00052|7m\u001b\u0005\u00069\u0001!\t!H\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005y\u0001\u0003CA\u0010\u0001\u001b\u0005\u0011\u0001\"B\u000b\u001c\u0001\u00041\u0002\"\u0002\u0012\u0001\t\u0003\u001a\u0013AD1eI&sgm\u001c:nCRLwN\u001c\u000b\u0006I)zcg\u0012\t\u0003K!j\u0011A\n\u0006\u0002O\u0005)1oY1mC&\u0011\u0011F\n\u0002\u0005+:LG\u000fC\u0003,C\u0001\u0007A&A\u0003ti\u0006\u001c7\u000e\u0005\u0002\u000e[%\u0011aF\u0004\u0002\n\u0013R,Wn\u0015;bG.DQ\u0001M\u0011A\u0002E\nQa^8sY\u0012\u0004\"A\r\u001b\u000e\u0003MR!\u0001\r\t\n\u0005U\u001a$!B,pe2$\u0007\"B\u001c\"\u0001\u0004A\u0014a\u0002;p_2$\u0018\u000e\u001d\t\u0004sy\u0002U\"\u0001\u001e\u000b\u0005mb\u0014\u0001B;uS2T\u0011!P\u0001\u0005U\u00064\u0018-\u0003\u0002@u\t!A*[:u!\t\tEI\u0004\u0002&\u0005&\u00111IJ\u0001\u0007!J,G-\u001a4\n\u0005\u00153%AB*ue&twM\u0003\u0002DM!)\u0001*\ta\u0001\u0013\u0006)a\r\\1hgB\u0011!JT\u0007\u0002\u0017*\u00111\b\u0014\u0006\u0003\u001bB\taa\u00197jK:$\u0018BA(L\u00051IEk\\8mi&\u0004h\t\\1h\u0001")
public class ItemBlockTooltip extends ItemBlock
{
    private final Block b;
    
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flags) {
        if (this.b instanceof BlockTooltip) {
            tooltip.addAll(JavaConversions$.MODULE$.seqAsJavaList((Seq)((BlockTooltip)this.b).getTooltip(stack, world, flags)));
        }
    }
    
    public ItemBlockTooltip(final Block b) {
        super(this.b = b);
        this.setRegistryName(b.getRegistryName());
    }
}
