// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import java.util.Iterator;
import java.util.Collection;
import forestry.api.arboriculture.ICharcoalPileWall;
import com.google.common.base.Preconditions;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ICharcoalManager;
import net.minecraft.util.math.MathHelper;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import forestry.core.config.Config;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import forestry.arboriculture.ModuleCharcoal;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.PropertyBool;
import forestry.api.core.IStateMapperRegister;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockWoodPile extends Block implements IItemModelRegister, IStateMapperRegister
{
    public static final PropertyBool IS_ACTIVE;
    public static final PropertyInteger AGE;
    public static final int RANDOM_TICK = 160;
    
    public BlockWoodPile() {
        super(Material.field_151575_d);
        this.func_149711_c(1.5f);
        this.func_149647_a(ModuleCharcoal.getTag());
        this.func_149672_a(SoundType.field_185848_a);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockWoodPile.IS_ACTIVE, (IProperty)BlockWoodPile.AGE });
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)(state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE) ? (8 + (int)state.func_177229_b((IProperty)BlockWoodPile.AGE)) : state.func_177229_b((IProperty)BlockWoodPile.AGE));
    }
    
    public IBlockState func_176203_a(final int meta) {
        final boolean isActive = meta > 7;
        return this.func_176223_P().func_177226_a((IProperty)BlockWoodPile.IS_ACTIVE, (Comparable)isActive).func_177226_a((IProperty)BlockWoodPile.AGE, (Comparable)(meta - (isActive ? 8 : 0)));
    }
    
    public int func_149738_a(final World world) {
        return 960;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149721_r(final IBlockState state) {
        return false;
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return false;
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        if (!(boolean)state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                final IBlockState facingState = world.func_180495_p(pos.func_177972_a(facing));
                if (facingState.func_177230_c() == this && (boolean)facingState.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
                    world.func_175656_a(pos, state.func_177226_a((IProperty)BlockWoodPile.IS_ACTIVE, (Comparable)true));
                    break;
                }
            }
        }
        world.func_175684_a(pos, (Block)this, this.func_149738_a(world) + world.field_73012_v.nextInt(160));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block fromBlock, final BlockPos fromPos) {
        final boolean isActive = (boolean)state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE);
        if (fromBlock == Blocks.field_150480_ab && !isActive) {
            this.activatePile(state, world, pos, true);
        }
    }
    
    private void activatePile(final IBlockState state, final World world, final BlockPos pos, final boolean scheduleUpdate) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BlockWoodPile.IS_ACTIVE, (Comparable)true), 2);
        if (scheduleUpdate) {
            world.func_175684_a(pos, (Block)this, (this.func_149738_a(world) + world.field_73012_v.nextInt(160)) / 4);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                final BlockPos position = pos.func_177972_a(facing);
                if (world.func_175667_e(position)) {
                    final IBlockState blockState = world.func_180495_p(position);
                    final Block block = blockState.func_177230_c();
                    if (block == this) {
                        if (!(boolean)state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE) && (boolean)blockState.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
                            this.activatePile(state, world, pos, false);
                        }
                        else if (!(boolean)blockState.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE) && (boolean)state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
                            this.activatePile(blockState, world, position, true);
                        }
                    }
                    else if (world.func_175623_d(position) || !blockState.isSideSolid((IBlockAccess)world, position, facing.func_176734_d()) || block.isFlammable((IBlockAccess)world, position, facing.func_176734_d())) {
                        world.func_175656_a(pos, Blocks.field_150480_ab.func_176223_P());
                        return;
                    }
                }
            }
            if (rand.nextFloat() < 0.5f) {
                if ((int)state.func_177229_b((IProperty)BlockWoodPile.AGE) < 7) {
                    world.func_180501_a(pos, state.func_177226_a((IProperty)BlockWoodPile.AGE, (Comparable)((int)state.func_177229_b((IProperty)BlockWoodPile.AGE) + 1)), 2);
                }
                else {
                    final IBlockState ashState = ModuleCharcoal.getBlocks().getAshState(Math.round(Config.charcoalAmountBase + this.getCharcoalAmount(world, pos)));
                    world.func_180501_a(pos, ashState, 2);
                }
            }
            world.func_175684_a(pos, (Block)this, this.func_149738_a(world) + world.field_73012_v.nextInt(160));
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 12;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 25;
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        if (state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
            return 10;
        }
        return super.getLightValue(state, world, pos);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        if (state.func_177229_b((IProperty)BlockWoodPile.IS_ACTIVE)) {
            if (rand.nextDouble() < 0.1) {
                world.func_184134_a((double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187643_bs, SoundCategory.BLOCKS, 1.0f + rand.nextFloat(), rand.nextFloat() * 0.7f + 0.3f, false);
            }
            final float f = pos.func_177958_n() + 0.5f;
            final float f2 = pos.func_177956_o() + 0.0f + rand.nextFloat() * 6.0f / 16.0f;
            final float f3 = pos.func_177952_p() + 0.5f;
            final float f4 = 0.52f;
            final float f5 = rand.nextFloat() * 0.6f - 0.3f;
            if (rand.nextDouble() < 0.2) {
                world.func_175688_a(EnumParticleTypes.SMOKE_LARGE, f + f4 - 0.5, (double)(f2 + 1.0f), (double)(f3 + f5), 0.0, 0.15, 0.0, new int[0]);
            }
            else {
                world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, f + f4 - 0.5, (double)(f2 + 1.0f), (double)(f3 + f5), 0.0, 0.15, 0.0, new int[0]);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0);
    }
    
    private float getCharcoalAmount(final World world, final BlockPos pos) {
        float charcoalAmount = 0.0f;
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            charcoalAmount += this.getCharcoalFaceAmount(world, pos, facing);
        }
        return MathHelper.func_76131_a(charcoalAmount / 6.0f, (float)Config.charcoalAmountBase, 63.0f - Config.charcoalAmountBase);
    }
    
    private int getCharcoalFaceAmount(final World world, final BlockPos pos, final EnumFacing facing) {
        final ICharcoalManager charcoalManager = (ICharcoalManager)Preconditions.checkNotNull((Object)TreeManager.charcoalManager);
        final Collection<ICharcoalPileWall> walls = charcoalManager.getWalls();
        final BlockPos.MutableBlockPos testPos = new BlockPos.MutableBlockPos(pos);
        testPos.func_189536_c(facing);
        for (int i = 0; i < Config.charcoalWallCheckRange && world.func_175667_e((BlockPos)testPos) && !world.func_175623_d((BlockPos)testPos); ++i) {
            final IBlockState state = world.func_180495_p((BlockPos)testPos);
            for (final ICharcoalPileWall wall : walls) {
                if (wall.matches(state)) {
                    return wall.getCharcoalAmount();
                }
            }
            testPos.func_189536_c(facing);
        }
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockWoodPile.AGE, (IProperty)BlockWoodPile.IS_ACTIVE }).func_178441_a());
    }
    
    static {
        IS_ACTIVE = PropertyBool.func_177716_a("active");
        AGE = PropertyInteger.func_177719_a("age", 0, 7);
    }
}
