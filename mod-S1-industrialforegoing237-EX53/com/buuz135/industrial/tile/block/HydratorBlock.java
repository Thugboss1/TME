// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.block;

import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.IGrowable;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.buuz135.industrial.book.BookCategory;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.init.Blocks;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.init.Items;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import com.buuz135.industrial.tile.agriculture.HydratorTile;

public class HydratorBlock extends CustomAreaOrientedBlock<HydratorTile>
{
    public HydratorBlock() {
        super("hydrator", HydratorTile.class, Material.field_151576_e, 1000, 10, RangeType.UP, 4, 0, true);
    }
    
    @Override
    public void createRecipe() {
        RecipeUtils.addShapedRecipe(new ItemStack((Block)this), "pfp", "cmc", "rir", 'p', ItemRegistry.plastic, 'f', Items.field_151131_as, 'r', "gearIron", 'm', MachineCaseItem.INSTANCE, 'i', Blocks.field_150331_J, 'c', ItemRegistry.fertilizer);
    }
    
    public BookCategory getCategory() {
        return BookCategory.AGRICULTURE;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        super.func_180655_c(stateIn, worldIn, pos, rand);
        for (final BlockPos pos2 : BlockPos.func_177975_b(pos.func_177982_a(-2, 0, -2), pos.func_177982_a(2, 0, 2))) {
            if (worldIn.func_180495_p(pos2).func_177230_c() instanceof IGrowable && rand.nextBoolean() && rand.nextBoolean() && rand.nextBoolean()) {
                worldIn.func_175688_a(EnumParticleTypes.WATER_WAKE, pos2.func_177958_n() + rand.nextDouble(), (double)pos2.func_177956_o(), pos2.func_177952_p() + rand.nextDouble(), 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public boolean func_176200_f(final IBlockAccess worldIn, final BlockPos pos) {
        return false;
    }
    
    public void func_180663_b(@NotNull final World worldIn, @NotNull final BlockPos pos, @NotNull final IBlockState state) {
        if (!worldIn.field_72995_K) {
            final TileEntity entity = worldIn.func_175625_s(pos);
            if (entity instanceof HydratorTile) {
                ((HydratorTile)entity).getFarmlandTicket().invalidate();
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
}
