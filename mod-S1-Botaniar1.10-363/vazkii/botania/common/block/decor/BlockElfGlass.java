// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.recipe.IElvenItem;

public class BlockElfGlass extends BlockManaGlass implements IElvenItem, ILexiconable
{
    public BlockElfGlass() {
        super("elfGlass");
    }
    
    @Override
    public boolean isElvenItem(final ItemStack stack) {
        return true;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.elvenResources;
    }
}
