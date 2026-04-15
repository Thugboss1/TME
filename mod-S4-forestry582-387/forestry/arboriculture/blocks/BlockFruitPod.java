// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import forestry.arboriculture.render.FruitPodStateMapper;
import net.minecraft.tileentity.TileEntity;
import forestry.core.utils.BlockUtil;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import forestry.core.utils.ItemStackUtil;
import java.util.Random;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileFruitPod;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import java.util.ArrayList;
import java.util.List;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraft.block.ITileEntityProvider;
import forestry.api.core.IStateMapperRegister;
import net.minecraft.block.BlockCocoa;

public class BlockFruitPod extends BlockCocoa implements IStateMapperRegister, ITileEntityProvider
{
    private final IAlleleFruit fruit;
    
    public static List<BlockFruitPod> create() {
        final List<BlockFruitPod> blocks = new ArrayList<BlockFruitPod>();
        for (final IAlleleFruit fruit : AlleleFruits.getFruitAllelesWithModels()) {
            final BlockFruitPod block = new BlockFruitPod(fruit);
            blocks.add(block);
        }
        return blocks;
    }
    
    private BlockFruitPod(final IAlleleFruit fruit) {
        this.fruit = fruit;
    }
    
    public IAlleleFruit getFruit() {
        return this.fruit;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileFruitPod tile = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
        if (tile == null) {
            return ItemStack.field_190927_a;
        }
        return tile.getPickBlock();
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!this.func_176499_e(world, pos, state)) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
            return;
        }
        final TileFruitPod tile = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
        if (tile == null) {
            return;
        }
        tile.onBlockTick(world, pos, state, rand);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K) {
            final TileFruitPod tile = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
            if (tile != null) {
                for (final ItemStack drop : tile.getDrops()) {
                    ItemStackUtil.dropItemStackAsEntity(drop, world, pos);
                }
            }
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public boolean func_176499_e(final World world, final BlockPos pos, final IBlockState state) {
        final EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockFruitPod.field_185512_D);
        return BlockUtil.isValidPodLocation(world, pos, facing);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        world.func_175713_t(pos);
        super.func_180663_b(world, pos, state);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileFruitPod();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new FruitPodStateMapper());
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        final TileFruitPod podTile = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
        return podTile != null && podTile.canMature();
    }
    
    public void func_176474_b(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        final TileFruitPod podTile = TileUtil.getTile((IBlockAccess)world, pos, TileFruitPod.class);
        if (podTile != null) {
            podTile.addRipeness(0.5f);
        }
    }
}
