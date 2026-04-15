// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockDreamwood extends BlockLivingwood
{
    public BlockDreamwood() {
        super("dreamwood");
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.elvenResources;
    }
}
