// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryMail extends BlockRegistry
{
    public final BlockMail mailbox;
    public final BlockMail tradeStation;
    public final BlockMail stampCollector;
    
    public BlockRegistryMail() {
        this.registerBlock(this.mailbox = new BlockMail(BlockTypeMail.MAILBOX), new ItemBlockForestry<Object>(this.mailbox), "mailbox");
        this.registerBlock(this.tradeStation = new BlockMail(BlockTypeMail.TRADE_STATION), new ItemBlockForestry<Object>(this.tradeStation), "trade_station");
        this.registerBlock(this.stampCollector = new BlockMail(BlockTypeMail.PHILATELIST), new ItemBlockForestry<Object>(this.stampCollector), "stamp_collector");
    }
}
