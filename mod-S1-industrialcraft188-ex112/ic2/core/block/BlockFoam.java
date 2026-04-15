// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.block.type.ResourceBlock;
import java.util.ArrayList;
import ic2.core.block.state.IIdProvider;
import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.Block;
import ic2.core.util.StackUtil;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.properties.IProperty;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import ic2.core.ref.BlockName;

public class BlockFoam extends BlockMultiID<FoamType>
{
    public static BlockFoam create() {
        return BlockMultiID.create(BlockFoam.class, FoamType.class, new Object[0]);
    }
    
    private BlockFoam() {
        super(BlockName.foam, Material.field_151580_n);
        this.func_149675_a(true);
        this.func_149711_c(0.01f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185854_g);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess world, final BlockPos pos) {
        return null;
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public void func_180645_a(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        final int tickSpeed = world.func_82736_K().func_180263_c("randomTickSpeed");
        if (tickSpeed <= 0) {
            throw new IllegalStateException("Foam was randomly ticked when world " + world + " isn't ticking?");
        }
        final FoamType type = (FoamType)state.func_177229_b((IProperty)this.typeProperty);
        final float chance = getHardenChance(world, pos, state, type) * 4096.0f / tickSpeed;
        if (random.nextFloat() < chance) {
            world.func_175656_a(pos, ((FoamType)state.func_177229_b((IProperty)this.typeProperty)).getResult());
        }
    }
    
    public static float getHardenChance(final World world, final BlockPos pos, final IBlockState state, final FoamType type) {
        int light = world.func_175671_l(pos);
        if (!state.func_185916_f() && state.func_177230_c().getLightOpacity(state, (IBlockAccess)world, pos) == 0) {
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                light = Math.max(light, world.func_175721_c(pos.func_177972_a(side), false));
            }
        }
        final int avgTime = type.hardenTime * (16 - light);
        return 1.0f / (avgTime * 20);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (StackUtil.consume(player, hand, StackUtil.sameItem((Block)Blocks.field_150354_m), 1)) {
            world.func_175656_a(pos, ((FoamType)state.func_177229_b((IProperty)this.typeProperty)).getResult());
            return true;
        }
        return false;
    }
    
    @Override
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return ((FoamType)state.func_177229_b((IProperty)this.typeProperty)).getDrops();
    }
    
    public boolean canCreatureSpawn(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityLiving.SpawnPlacementType type) {
        return false;
    }
    
    public enum FoamType implements IIdProvider
    {
        normal(300), 
        reinforced(600);
        
        public final int hardenTime;
        
        private FoamType(final int hardenTime) {
            this.hardenTime = hardenTime;
        }
        
        @Override
        public String getName() {
            return this.name();
        }
        
        @Override
        public int getId() {
            return this.ordinal();
        }
        
        public List<ItemStack> getDrops() {
            switch (this) {
                case normal: {
                    return new ArrayList<ItemStack>();
                }
                case reinforced: {
                    final List<ItemStack> ret = new ArrayList<ItemStack>();
                    ret.add(BlockName.scaffold.getItemStack(BlockScaffold.ScaffoldType.iron));
                    return ret;
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
        
        public IBlockState getResult() {
            switch (this) {
                case normal: {
                    return BlockName.wall.getBlockState(BlockWall.defaultColor);
                }
                case reinforced: {
                    return BlockName.resource.getBlockState(ResourceBlock.reinforced_stone);
                }
                default: {
                    throw new UnsupportedOperationException();
                }
            }
        }
    }
}
