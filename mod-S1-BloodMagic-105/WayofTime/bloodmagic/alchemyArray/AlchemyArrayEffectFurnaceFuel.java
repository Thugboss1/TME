// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.block.BlockFurnace;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.util.DamageSourceBloodMagic;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;

public class AlchemyArrayEffectFurnaceFuel extends AlchemyArrayEffect
{
    static double radius;
    static int burnTicksAdded;
    
    public AlchemyArrayEffectFurnaceFuel(final String key) {
        super(key);
    }
    
    @Override
    public boolean update(final TileEntity tile, final int ticksActive) {
        final BlockPos pos = tile.func_174877_v();
        final World world = tile.func_145831_w();
        EntityPlayer sacrifice = null;
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos furnacePos = pos.func_177972_a(face);
            final Block block = world.func_180495_p(furnacePos).func_177230_c();
            if (block == Blocks.field_150460_al) {
                final TileEntity bottomTile = world.func_175625_s(furnacePos);
                if (bottomTile instanceof TileEntityFurnace) {
                    final TileEntityFurnace furnaceTile = (TileEntityFurnace)bottomTile;
                    if (canFurnaceSmelt(furnaceTile) && !furnaceTile.func_145950_i()) {
                        if (sacrifice == null || sacrifice.field_70128_L) {
                            final AxisAlignedBB bb = new AxisAlignedBB(pos).func_186662_g(AlchemyArrayEffectFurnaceFuel.radius);
                            final List<EntityPlayer> playerList = world.func_72872_a((Class)EntityPlayer.class, bb);
                            for (final EntityPlayer player : playerList) {
                                if (!player.field_70128_L) {
                                    sacrifice = player;
                                }
                            }
                        }
                        if (sacrifice == null || sacrifice.field_70128_L) {
                            return false;
                        }
                        if (addFuelTime(furnaceTile, world, furnacePos, AlchemyArrayEffectFurnaceFuel.burnTicksAdded) && !sacrifice.field_71075_bZ.field_75098_d) {
                            sacrifice.field_70172_ad = 0;
                            sacrifice.func_70097_a((DamageSource)DamageSourceBloodMagic.INSTANCE, 1.0f);
                        }
                    }
                }
            }
        }
        return false;
    }
    
    public static boolean addFuelTime(final TileEntityFurnace furnaceTile, final World world, final BlockPos furnacePos, final int cookTime) {
        furnaceTile.func_174885_b(0, cookTime);
        BlockFurnace.func_176446_a(true, world, furnacePos);
        return true;
    }
    
    public static boolean canFurnaceSmelt(final TileEntityFurnace furnaceTile) {
        final ItemStack burnStack = furnaceTile.func_70301_a(0);
        if (burnStack.func_190926_b()) {
            return false;
        }
        final ItemStack resultStack = FurnaceRecipes.func_77602_a().func_151395_a(burnStack);
        if (resultStack.func_190926_b()) {
            return false;
        }
        final ItemStack finishStack = furnaceTile.func_70301_a(2);
        return finishStack.func_190926_b() || (finishStack.func_77969_a(resultStack) && ((finishStack.func_190916_E() + resultStack.func_190916_E() <= furnaceTile.func_70297_j_() && finishStack.func_190916_E() + resultStack.func_190916_E() <= finishStack.func_77976_d()) || finishStack.func_190916_E() + resultStack.func_190916_E() <= resultStack.func_77976_d()));
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    @Override
    public AlchemyArrayEffect getNewCopy() {
        return new AlchemyArrayEffectFurnaceFuel(this.key);
    }
    
    static {
        AlchemyArrayEffectFurnaceFuel.radius = 10.0;
        AlchemyArrayEffectFurnaceFuel.burnTicksAdded = 401;
    }
}
