// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.common.block.BlockMod;

public class BlockBlaze extends BlockMod implements ILexiconable
{
    public BlockBlaze() {
        super(Material.field_151573_f, "blazeBlock");
        this.func_149711_c(3.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149715_a(1.0f);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.blazeBlock;
    }
}
