// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.reflect.ScalaSignature;
import net.minecraft.item.ItemBlock;

@ScalaSignature(bytes = "\u0006\u0001Q2A!\u0001\u0002\u0001\u0017\ti!)Y:f\u0013R,WN\u00117pG.T!a\u0001\u0003\u0002\u000b%$X-\\:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001A\u0002\u0006\t\u0003\u001bIi\u0011A\u0004\u0006\u0003\u001fA\tA!\u001b;f[*\u0011\u0011\u0003C\u0001\n[&tWm\u0019:bMRL!a\u0005\b\u0003\u0013%#X-\u001c\"m_\u000e\\\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u00055\u0011\u0015m]3Ji\u0016lW*\u001b=j]\"A\u0011\u0004\u0001BC\u0002\u0013\u0005!$\u0001\u0003oC6,W#A\u000e\u0011\u0005q\u0011cBA\u000f!\u001b\u0005q\"\"A\u0010\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0005r\u0012A\u0002)sK\u0012,g-\u0003\u0002$I\t11\u000b\u001e:j]\u001eT!!\t\u0010\t\u0011\u0019\u0002!\u0011!Q\u0001\nm\tQA\\1nK\u0002B\u0001\u0002\u000b\u0001\u0003\u0002\u0003\u0006I!K\u0001\u0006E2|7m\u001b\t\u0003U1j\u0011a\u000b\u0006\u0003QAI!!L\u0016\u0003\u000b\tcwnY6\t\u000b=\u0002A\u0011\u0001\u0019\u0002\rqJg.\u001b;?)\r\t$g\r\t\u0003+\u0001AQ!\u0007\u0018A\u0002mAQ\u0001\u000b\u0018A\u0002%\u0002")
public class BaseItemBlock extends ItemBlock implements BaseItemMixin
{
    private final String name;
    private final String modId;
    
    public String modId() {
        return this.modId;
    }
    
    public void net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(final String x$1) {
        this.modId = x$1;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerItemModels() {
        BaseItemMixin$class.registerItemModels(this);
    }
    
    public String name() {
        return this.name;
    }
    
    public BaseItemBlock(final String name, final Block block) {
        this.name = name;
        super(block);
        BaseItemMixin$class.$init$(this);
    }
}
