// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityManaStorm;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.mana.IManaTrigger;

public class BlockManaBomb extends BlockMod implements IManaTrigger, ILexiconable
{
    public BlockManaBomb() {
        super(Material.field_151575_d, "manaBomb");
        this.func_149711_c(12.0f);
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    @Override
    public void onBurstCollision(final IManaBurst burst, final World world, final BlockPos pos) {
        if (!burst.isFake() && !world.field_72995_K) {
            world.func_175718_b(2001, pos, Block.func_176210_f(this.func_176223_P()));
            world.func_175698_g(pos);
            final EntityManaStorm storm = new EntityManaStorm(world);
            storm.func_70107_b(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
            world.func_72838_d((Entity)storm);
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.manaBomb;
    }
}
