// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumFacing;
import biomesoplenty.common.config.GameplayConfigurationHandler;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemShears;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPFlower;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.item.IHornHarvestable;
import net.minecraftforge.common.IShearable;

@Optional.Interface(iface = "vazkii.botania.api.item.IHornHarvestable", modid = "botania")
public class BlockBOPFlower extends BlockBOPDecoration implements IShearable, IHornHarvestable
{
    public static VariantPagingHelper<BlockBOPFlower, BOPFlowers> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPFlower.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPFlower.currentVariantProperty = (IProperty)BlockBOPFlower.paging.getVariantProperty(i);
            BlockBOPFlower.paging.addBlock(i, new BlockBOPFlower());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPFlower.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { this.variantProperty });
    }
    
    @Override
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPFlower.class;
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        return ((BOPFlowers)state.func_177229_b(this.variantProperty)).func_176610_l();
    }
    
    public BlockBOPFlower() {
        this.func_180632_j(this.field_176227_L.func_177621_b());
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPFlower.paging.getVariant(this, meta));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPFlowers flower = (BOPFlowers)state.func_177229_b(this.variantProperty);
        return BlockBOPFlower.paging.getIndex(flower);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final BOPFlowers flower = (BOPFlowers)state.func_177229_b(this.variantProperty);
        switch (flower) {
            case CLOVER: {
                return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.09375, 0.9375);
            }
            case SWAMPFLOWER:
            case VIOLET:
            case WHITE_ANEMONE:
            case BLUEBELLS: {
                return new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.4000000357627869, 0.9375);
            }
            case BLUE_HYDRANGEA:
            case BURNING_BLOSSOM: {
                return new AxisAlignedBB(0.20000001788, 0.0, 0.20000001788, 0.79999998211, 0.6000000238418579, 0.79999998211);
            }
            case ENDERLOTUS:
            case BROMELIAD:
            case PINK_HIBISCUS:
            case LILY_OF_THE_VALLEY:
            case LAVENDER: {
                return new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
            }
            default: {
                return new AxisAlignedBB(0.30000001192092896, 0.0, 0.30000001192092896, 0.699999988079071, 0.6000000238418579, 0.699999988079071);
            }
        }
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
            case GOLDENROD: {
                return MapColor.field_151673_t;
            }
            case LAVENDER: {
                return MapColor.field_151675_r;
            }
            default: {
                return this.field_181083_K;
            }
        }
    }
    
    public int func_149750_m(final IBlockState state) {
        switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
            case GLOWFLOWER: {
                return 9;
            }
            case ENDERLOTUS: {
                return 5;
            }
            case BURNING_BLOSSOM: {
                return 9;
            }
            default: {
                return super.func_149750_m(state);
            }
        }
    }
    
    public void func_180657_a(final World world, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity tileentity, final ItemStack stack) {
        super.func_180657_a(world, player, pos, state, tileentity, stack);
        if (player.func_184586_b(EnumHand.MAIN_HAND) == null || !(player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemShears)) {
            switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
                case DEATHBLOOM: {
                    player.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 300));
                    break;
                }
                case BURNING_BLOSSOM: {
                    player.func_70015_d(5);
                    break;
                }
            }
        }
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
            case DEATHBLOOM: {
                if (entity instanceof EntityLivingBase) {
                    ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_82731_v, 200));
                    break;
                }
                break;
            }
            case BURNING_BLOSSOM: {
                if (entity instanceof EntityLivingBase) {
                    entity.func_70015_d(1);
                    break;
                }
                break;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
            case DEATHBLOOM: {
                if (rand.nextInt(4) != 0) {
                    world.func_175688_a(EnumParticleTypes.TOWN_AURA, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + rand.nextFloat()), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                }
                if (rand.nextInt(4) == 0) {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + rand.nextFloat()), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                break;
            }
            case BURNING_BLOSSOM: {
                if (rand.nextInt(2) == 0) {
                    world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + rand.nextFloat()), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                }
                if (rand.nextInt(4) == 0) {
                    world.func_175688_a(EnumParticleTypes.FLAME, (double)(pos.func_177958_n() + rand.nextFloat()), (double)(pos.func_177956_o() + rand.nextFloat()), (double)(pos.func_177952_p() + rand.nextFloat()), 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                break;
            }
        }
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        final IBlockState groundState = world.func_180495_p(pos.func_177977_b());
        final Block groundBlock = groundState.func_177230_c();
        boolean onFertile = groundBlock == Blocks.field_150346_d || groundBlock == Blocks.field_150458_ak || groundBlock == BOPBlocks.farmland_0 || groundBlock == BOPBlocks.farmland_1 || groundBlock == BOPBlocks.dirt || groundBlock == Blocks.field_150349_c;
        final boolean onDry = groundBlock == Blocks.field_150405_ch || groundBlock == BOPBlocks.sand || groundBlock == Blocks.field_150354_m || groundBlock == BOPBlocks.white_sand;
        boolean onNetherrack = groundBlock == Blocks.field_150424_aL;
        final boolean onStone = groundBlock == Blocks.field_150348_b;
        final boolean onDriedSand = groundBlock == BOPBlocks.dried_sand;
        boolean onSpectralMoss = false;
        if (groundBlock instanceof BlockBOPGrass) {
            switch ((BlockBOPGrass.BOPGrassType)groundState.func_177229_b((IProperty)BlockBOPGrass.VARIANT)) {
                case SPECTRAL_MOSS: {
                    onSpectralMoss = true;
                    break;
                }
                case OVERGROWN_NETHERRACK: {
                    onFertile = true;
                    onNetherrack = true;
                    break;
                }
                case MYCELIAL_NETHERRACK: {
                    onNetherrack = true;
                    break;
                }
                default: {
                    onFertile = true;
                    break;
                }
            }
        }
        switch ((BOPFlowers)state.func_177229_b(this.variantProperty)) {
            case ENDERLOTUS: {
                return onSpectralMoss;
            }
            case BROMELIAD: {
                return onDry;
            }
            case WILTED_LILY: {
                return onDriedSand;
            }
            case BURNING_BLOSSOM: {
                return onNetherrack;
            }
            case MINERS_DELIGHT: {
                return onStone;
            }
            default: {
                return onFertile;
            }
        }
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return GameplayConfigurationHandler.flowerDropsNeedShears;
    }
    
    public void func_180653_a(final World world, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        final EntityPlayer player = this.harvesters.get();
        if (GameplayConfigurationHandler.flowerDropsNeedShears && player != null) {
            final boolean usingShears = player.func_184586_b(EnumHand.MAIN_HAND) != null && player.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() instanceof ItemShears;
            if (!usingShears) {
                return;
            }
        }
        super.func_180653_a(world, pos, state, chance, fortune);
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPFlowers flower = (BOPFlowers)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (flower) {
            case BURNING_BLOSSOM: {
                return 0;
            }
            default: {
                return Blocks.field_150328_O.getFlammability(world, pos, face);
            }
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPFlowers flower = (BOPFlowers)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (flower) {
            case BURNING_BLOSSOM: {
                return 0;
            }
            default: {
                return Blocks.field_150328_O.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        return new ArrayList<ItemStack>();
    }
    
    @Optional.Method(modid = "botania")
    public boolean canHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
        if (hornType != IHornHarvestable.EnumHornType.WILD) {
            return false;
        }
        final BOPFlowers flower = (BOPFlowers)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (flower) {
        }
        return true;
    }
    
    @Optional.Method(modid = "botania")
    public boolean hasSpecialHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
        return false;
    }
    
    @Optional.Method(modid = "botania")
    public void harvestByHorn(final World world, final BlockPos pos, final ItemStack stack, final IHornHarvestable.EnumHornType hornType) {
    }
    
    static {
        BlockBOPFlower.paging = new VariantPagingHelper<BlockBOPFlower, BOPFlowers>(16, BOPFlowers.class);
    }
}
