// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.imc;

import net.minecraft.item.ItemStack;
import appeng.core.AELog;
import appeng.api.AEApi;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import appeng.core.api.IIMCProcessor;

public class IMCBlackListSpatial implements IIMCProcessor
{
    @Override
    public void process(final FMLInterModComms.IMCMessage m) {
        final ItemStack is = m.getItemStackValue();
        if (!is.func_190926_b()) {
            final Block blk = Block.func_149634_a(is.func_77973_b());
            if (blk != Blocks.field_150350_a) {
                AEApi.instance().registries().movable().blacklistBlock(blk);
                return;
            }
        }
        AELog.info("Bad Block blacklisted by " + m.getSender(), new Object[0]);
    }
}
