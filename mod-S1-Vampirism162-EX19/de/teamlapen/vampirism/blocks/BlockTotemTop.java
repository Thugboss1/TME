// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.core.ModBlocks;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.Explosion;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.tileentity.TileTotem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockTotemTop extends VampirismBlockContainer
{
    protected static final AxisAlignedBB BBOX;
    private static final String regName = "totem_top";
    
    public BlockTotemTop() {
        super("totem_top", Material.field_151576_e);
        this.func_149711_c(40.0f);
        this.func_149752_b(2000.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return false;
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileTotem();
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockTotemTop.BBOX;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, @Nullable final Entity exploder, final Explosion explosion) {
        return Float.MAX_VALUE;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof TileTotem) {
            ((TileTotem)tile).updateTotem();
            worldIn.func_175641_c(pos, (Block)this, 1, 0);
        }
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        final TileTotem tile = this.getTile(world, pos);
        return (tile == null || tile.canPlayerRemoveBlock(player)) && super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileTotem tile = this.getTile(worldIn, pos);
        if (tile != null) {
            tile.onTileRemoved();
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    @Nullable
    private TileTotem getTile(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileTotem) {
            return (TileTotem)tile;
        }
        return null;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final IPlayableFaction f = FactionPlayerHandler.get(playerIn).getCurrentFaction();
        final TileTotem t = this.getTile(worldIn, pos);
        if (f != null && t != null && worldIn.func_180495_p(pos.func_177977_b()).func_177230_c().equals(ModBlocks.totem_base)) {
            t.initiateCapture(f, playerIn);
            return true;
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    static {
        BBOX = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.7, 1.0);
    }
}
