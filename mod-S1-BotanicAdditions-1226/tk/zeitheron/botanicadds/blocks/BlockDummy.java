// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.function.Supplier;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.Block;

public class BlockDummy extends Block implements ILexiconable
{
    Supplier<LexiconEntry> lexicon;
    
    public BlockDummy(final String name) {
        this(Material.field_151576_e, SoundType.field_185851_d, name);
    }
    
    public BlockDummy(final Material mat, final String name) {
        this(mat, SoundType.field_185851_d, name);
    }
    
    public BlockDummy(final Material mat, final SoundType type, final String name) {
        super(mat);
        this.func_149672_a(type);
        this.func_149663_c(name);
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
    }
    
    public BlockDummy setLexiconEntry(final Supplier<LexiconEntry> e) {
        this.lexicon = e;
        return this;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (this.lexicon != null) ? this.lexicon.get() : null;
    }
}
