// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import vazkii.botania.api.lexicon.ILexiconable;
import com.zeitheron.hammercore.utils.IRegisterListener;
import net.minecraft.block.BlockLog;

public class BlockElvenwoodLog extends BlockLog implements IRegisterListener, ILexiconable
{
    public BlockElvenwoodLog() {
        this.func_149663_c("elvenwood_log");
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockElvenwoodLog.field_176299_a });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockElvenwoodLog.field_176299_a)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockElvenwoodLog.field_176299_a, (Comparable)BlockLog.EnumAxis.values()[meta % 4]);
    }
    
    public void onRegistered() {
        OreDictionary.registerOre("logElvenwood", (Block)this);
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.elvenResources;
    }
}
