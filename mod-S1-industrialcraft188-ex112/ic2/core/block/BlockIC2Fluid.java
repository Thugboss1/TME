// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import ic2.core.util.LiquidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.EntityLivingBase;
import ic2.core.block.type.ResourceBlock;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.lang.reflect.AnnotatedElement;
import ic2.core.profile.Version;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import ic2.core.ref.BlockName;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import ic2.core.item.block.ItemBlockIC2;
import ic2.core.init.BlocksItems;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import net.minecraft.block.material.Material;
import ic2.core.ref.FluidName;
import net.minecraftforge.fluids.Fluid;
import ic2.core.ref.IBlockModelProvider;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockIC2Fluid extends BlockFluidClassic implements IBlockModelProvider
{
    protected final Fluid fluid;
    private final int color;
    
    public BlockIC2Fluid(final FluidName name, final Fluid fluid, final Material material, final int color) {
        super(fluid, material);
        this.func_149663_c(name.name());
        this.func_149647_a((CreativeTabs)IC2.tabIC2);
        this.fluid = fluid;
        this.color = color;
        if (this.density <= FluidRegistry.WATER.getDensity()) {
            this.displacements.put(Blocks.field_150355_j, false);
            this.displacements.put(Blocks.field_150358_i, false);
        }
        if (this.density <= FluidRegistry.LAVA.getDensity()) {
            this.displacements.put(Blocks.field_150353_l, false);
            this.displacements.put(Blocks.field_150356_k, false);
        }
        final ResourceLocation regName = IC2.getIdentifier(name.name());
        BlocksItems.registerBlock(this, regName);
        BlocksItems.registerItem(new ItemBlockIC2((Block)this), regName);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final BlockName name) {
        BlockBase.registerDefaultItemModel((Block)this);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        final boolean defaultState = Version.shouldEnable(FluidName.class);
        try {
            if (Version.shouldEnable(FluidName.class.getField(super.func_149739_a().substring(5)), defaultState)) {
                items.add((Object)new ItemStack((Block)this));
            }
        }
        catch (final NoSuchFieldException e) {
            throw new RuntimeException("Impossible missing enum field!", e);
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random random) {
        super.func_180650_b(world, pos, state, random);
        if (!world.field_72995_K) {
            if (this.fluid == FluidName.pahoehoe_lava.getInstance()) {
                if (this.isSourceBlock((IBlockAccess)world, pos) && world.func_175671_l(pos) >= world.field_73012_v.nextInt(120)) {
                    world.func_175656_a(pos, BlockName.resource.getBlockState(ResourceBlock.basalt));
                }
                else if (!this.hardenFromNeighbors(world, pos)) {
                    world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
                }
            }
            else if (this.fluid == FluidName.hot_water.getInstance()) {
                if (this.isSourceBlock((IBlockAccess)world, pos) && !isLavaBlock(world.func_180495_p(pos.func_177979_c(2)).func_177230_c()) && world.func_180495_p(pos.func_177977_b()).func_177230_c() != this && world.field_73012_v.nextInt(60) == 0) {
                    world.func_175656_a(pos, Blocks.field_150358_i.func_176223_P());
                }
                else {
                    world.func_175684_a(pos, (Block)this, this.func_149738_a(world));
                }
            }
        }
    }
    
    private static boolean isLavaBlock(final Block block) {
        return block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos neighborPos) {
        super.func_189540_a(state, world, pos, block, neighborPos);
        this.hardenFromNeighbors(world, pos);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        this.hardenFromNeighbors(world, pos);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (world.field_72995_K) {
            return;
        }
        if (this.fluid == FluidName.biogas.getInstance() || this.fluid == FluidName.air.getInstance()) {
            world.func_175698_g(pos);
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187616_bj, SoundCategory.BLOCKS, 1.0f, BlockIC2Fluid.RANDOM.nextFloat() * 0.4f + 0.8f);
        }
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        this.func_176199_a(worldIn, pos, entityIn);
    }
    
    public void func_176199_a(final World world, final BlockPos pos, final Entity entity) {
        if (world.field_72995_K) {
            return;
        }
        if (this.fluid == FluidName.pahoehoe_lava.getInstance()) {
            entity.func_70015_d(10);
        }
        else if (this.fluid == FluidName.hot_coolant.getInstance()) {
            entity.func_70015_d(30);
        }
        if (entity instanceof EntityLivingBase) {
            final EntityLivingBase living = (EntityLivingBase)entity;
            if (this.fluid == FluidName.construction_foam.getInstance()) {
                addPotion(living, MobEffects.field_76421_d, 300, 2);
            }
            else if (this.fluid == FluidName.uu_matter.getInstance()) {
                addPotion(living, MobEffects.field_76428_l, 100, 1);
            }
            else if (this.fluid == FluidName.steam.getInstance() || this.fluid == FluidName.superheated_steam.getInstance()) {
                addPotion(living, MobEffects.field_76440_q, 300, 0);
            }
            else if (this.fluid == FluidName.hot_water.getInstance()) {
                Potion potion;
                if (((EntityLivingBase)entity).func_70662_br()) {
                    potion = MobEffects.field_82731_v;
                }
                else {
                    potion = MobEffects.field_76428_l;
                }
                addPotion(living, potion, 100, IC2.random.nextInt(2));
            }
        }
    }
    
    private static void addPotion(final EntityLivingBase entity, final Potion potion, final int duration, final int amplifier) {
        if (entity.func_70644_a(potion)) {
            return;
        }
        entity.func_70690_d(new PotionEffect(potion, duration, amplifier, true, true));
    }
    
    public String func_149739_a() {
        return "ic2." + super.func_149739_a().substring(5);
    }
    
    public int getColor() {
        return this.color;
    }
    
    private boolean hardenFromNeighbors(final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return false;
        }
        if (this.fluid == FluidName.pahoehoe_lava.getInstance()) {
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final LiquidUtil.LiquidData data = LiquidUtil.getLiquid(world, pos.func_177972_a(dir));
                if (data != null && data.liquid.getTemperature() <= this.fluid.getTemperature() / 4) {
                    if (this.isSourceBlock((IBlockAccess)world, pos)) {
                        world.func_175656_a(pos, BlockName.resource.getBlockState(ResourceBlock.basalt));
                    }
                    else {
                        world.func_175698_g(pos);
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
