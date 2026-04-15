// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.lexicon;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ILexiconable
{
    LexiconEntry getEntry(final World p0, final BlockPos p1, final EntityPlayer p2, final ItemStack p3);
}
