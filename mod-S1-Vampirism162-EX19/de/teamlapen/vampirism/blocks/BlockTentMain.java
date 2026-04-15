// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.world.chunk.Chunk;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import de.teamlapen.vampirism.tileentity.TileTent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.ITileEntityProvider;

public class BlockTentMain extends BlockTent implements ITileEntityProvider
{
    private static final String name = "tent_main";
    
    public BlockTentMain() {
        super("tent_main");
        this.func_149675_a(this.field_149758_A = true);
    }
    
    @Override
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileTent tile = (TileTent)worldIn.func_175625_s(pos);
        if (tile != null && tile.isSpawner()) {
            ItemStack stack = null;
            switch (worldIn.field_73012_v.nextInt(4)) {
                case 0: {
                    stack = new ItemStack(Items.field_151025_P, 1);
                    break;
                }
                case 1: {
                    stack = new ItemStack(Items.field_151044_h, 2);
                    break;
                }
                case 2: {
                    stack = new ItemStack(Blocks.field_150344_f, 1);
                    break;
                }
                default: {
                    stack = new ItemStack(Items.field_151034_e, 1);
                    break;
                }
            }
            worldIn.func_72838_d((Entity)new EntityItem(worldIn, (double)pos.func_177958_n(), pos.func_177956_o() + 0.3, (double)pos.func_177952_p(), stack));
        }
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_72838_d((Entity)new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack((Item)ModItems.item_tent, 1)));
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileTent();
    }
    
    public void func_180645_a(final World worldIn, final BlockPos pos, final IBlockState state, final Random random) {
        if (worldIn.func_175726_f(pos).func_177424_a(pos, Chunk.EnumCreateEntityType.CHECK) == null) {
            final TileEntity tile = worldIn.func_175625_s(pos);
            if (tile instanceof TileTent) {
                ((TileTent)tile).setSpawn(true);
            }
        }
    }
}
