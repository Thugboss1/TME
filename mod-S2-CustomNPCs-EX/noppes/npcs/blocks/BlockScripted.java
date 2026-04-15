// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.Block;
import net.minecraft.world.Explosion;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.IScriptBlockHandler;
import noppes.npcs.EventHooks;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import noppes.npcs.blocks.tiles.TileScripted;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import noppes.npcs.util.IPermission;

public class BlockScripted extends BlockInterface implements IPermission
{
    public static final AxisAlignedBB AABB;
    public static final AxisAlignedBB AABB_EMPTY;
    
    public BlockScripted() {
        super(Material.field_151576_e);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileScripted();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockScripted.AABB;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess world, final BlockPos pos) {
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        if (tile != null && tile.isPassible) {
            return BlockScripted.AABB_EMPTY;
        }
        return BlockScripted.AABB;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (currentItem != null && (currentItem.func_77973_b() == CustomItems.wand || currentItem.func_77973_b() == CustomItems.scripter)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.ScriptBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        return !EventHooks.onScriptBlockInteract(tile, player, side.func_176745_a(), hitX, hitY, hitZ);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        if (entity instanceof EntityPlayer && !world.field_72995_K) {
            NoppesUtilServer.sendOpenGui((EntityPlayer)entity, EnumGuiType.ScriptBlock, null, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (world.field_72995_K) {
            return;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        EventHooks.onScriptBlockCollide(tile, entityIn);
    }
    
    public void func_176224_k(final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        EventHooks.onScriptBlockRainFill(tile);
    }
    
    public void func_180658_a(final World world, final BlockPos pos, final Entity entity, float fallDistance) {
        if (world.field_72995_K) {
            return;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        fallDistance = EventHooks.onScriptBlockFallenUpon(tile, entity, fallDistance);
        super.func_180658_a(world, pos, entity, fallDistance);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        if (world.field_72995_K) {
            return;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        EventHooks.onScriptBlockClicked(tile, player);
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (!world.field_72995_K) {
            final TileScripted tile = (TileScripted)world.func_175625_s(pos);
            EventHooks.onScriptBlockBreak(tile);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K) {
            final TileScripted tile = (TileScripted)world.func_175625_s(pos);
            if (EventHooks.onScriptBlockHarvest(tile, player)) {
                return false;
            }
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosion) {
        if (!world.field_72995_K) {
            final TileScripted tile = (TileScripted)world.func_175625_s(pos);
            if (EventHooks.onScriptBlockExploded(tile)) {
                return;
            }
        }
        super.onBlockExploded(world, pos, explosion);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos pos2) {
        if (world.field_72995_K) {
            return;
        }
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        EventHooks.onScriptBlockNeighborChanged(tile, pos2);
        int power = 0;
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            final int p = world.func_175651_c(pos.func_177972_a(enumfacing), enumfacing);
            if (p > power) {
                power = p;
            }
        }
        if (tile.prevPower != power && tile.powering <= 0) {
            tile.newPower = power;
        }
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos, final EnumFacing side) {
        return this.func_176211_b(state, worldIn, pos, side);
    }
    
    public int func_176211_b(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return ((TileScripted)world.func_175625_s(pos)).activePowering;
    }
    
    public boolean isLadder(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLivingBase entity) {
        return ((TileScripted)world.func_175625_s(pos)).isLadder;
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return true;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileScripted tile = (TileScripted)world.func_175625_s(pos);
        if (tile == null) {
            return 0;
        }
        return tile.lightValue;
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return ((TileScripted)world.func_175625_s(pos)).isPassible;
    }
    
    public boolean canEntityDestroy(final IBlockState state, final IBlockAccess world, final BlockPos pos, final Entity entity) {
        return super.canEntityDestroy(state, world, pos, entity);
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        return super.getEnchantPowerBonus(world, pos);
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileScripted)world.func_175625_s(pos)).blockHardness;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        return ((TileScripted)world.func_175625_s(pos)).blockResistance;
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.SaveTileEntity || e == EnumPacketServer.ScriptBlockDataSave;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0010000000474974513, 0.0010000000474974513, 0.0010000000474974513, 0.9980000257492065, 0.9980000257492065, 0.9980000257492065);
        AABB_EMPTY = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
}
