// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.block.Block;
import net.minecraft.world.Explosion;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.util.EnumHand;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntityIEExplosive;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraftforge.common.property.Properties;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockWoodenDevice0 extends BlockIETileProvider<BlockTypes_WoodenDevice0>
{
    boolean isExploding;
    
    public BlockWoodenDevice0() {
        super("wooden_device0", Material.field_151575_d, PropertyEnum.func_177709_a("type", (Class)BlockTypes_WoodenDevice0.class), ItemBlockIEBase.ItemBlockIENoInventory.class, new Object[] { IEProperties.FACING_ALL, IEProperties.SIDECONFIG[0], IEProperties.SIDECONFIG[1], IEProperties.MULTIBLOCKSLAVE, Properties.AnimationProperty });
        this.isExploding = false;
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setMetaLightOpacity(BlockTypes_WoodenDevice0.WORKBENCH.getMeta(), 0);
        this.setNotNormalBlock(BlockTypes_WoodenDevice0.WORKBENCH.getMeta());
        this.setMetaMobilityFlag(BlockTypes_WoodenDevice0.WORKBENCH.getMeta(), EnumPushReaction.BLOCK);
    }
    
    @Override
    protected EnumFacing getDefaultFacing() {
        return EnumFacing.UP;
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (meta == BlockTypes_WoodenDevice0.WORKBENCH.getMeta()) {
            return "workbench";
        }
        if (Config.seaonal_festive && (meta == BlockTypes_WoodenDevice0.CRATE.getMeta() || meta == BlockTypes_WoodenDevice0.REINFORCED_CRATE.getMeta() || meta == BlockTypes_WoodenDevice0.GUNPOWDER_BARREL.getMeta())) {
            return "festive";
        }
        return null;
    }
    
    public int getExplosivesType(final IBlockState state) {
        if (!state.func_177227_a().contains(this.property)) {
            return -1;
        }
        if (state.func_177229_b((IProperty)this.property) == BlockTypes_WoodenDevice0.GUNPOWDER_BARREL) {
            return 0;
        }
        return -1;
    }
    
    public void doExplosion(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase igniter, final int explosivesType) {
        if (!world.field_72995_K && explosivesType == 0) {
            final EntityIEExplosive explosive = new EntityIEExplosive(world, pos, igniter, state, 4.0f).setDropChance(1.0f);
            world.func_72838_d((Entity)explosive);
            world.func_184148_a((EntityPlayer)null, explosive.field_70165_t, explosive.field_70163_u, explosive.field_70161_v, SoundEvents.field_187904_gd, SoundCategory.BLOCKS, 1.0f, 1.0f);
            world.func_175698_g(pos);
        }
    }
    
    @Override
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        if (stack.func_77952_i() != BlockTypes_WoodenDevice0.WORKBENCH.getMeta()) {
            return true;
        }
        final EnumFacing f = EnumFacing.func_176733_a((double)player.field_70177_z);
        if (f.func_176740_k() == EnumFacing.Axis.Z) {
            return world.func_180495_p(pos.func_177982_a(1, 0, 0)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177982_a(1, 0, 0)) || world.func_180495_p(pos.func_177982_a(-1, 0, 0)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177982_a(-1, 0, 0));
        }
        return world.func_180495_p(pos.func_177982_a(0, 0, 1)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177982_a(0, 0, 1)) || world.func_180495_p(pos.func_177982_a(0, 0, -1)).func_177230_c().func_176200_f((IBlockAccess)world, pos.func_177982_a(0, 0, -1));
    }
    
    @Override
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        final int explosivesType = this.getExplosivesType(state);
        if (explosivesType >= 0 && !stack.func_190926_b()) {
            final Item item = stack.func_77973_b();
            if (item == Items.field_151033_d || item == Items.field_151059_bz) {
                this.doExplosion(world, pos, state, (EntityLivingBase)player, explosivesType);
                if (item == Items.field_151033_d) {
                    stack.func_77972_a(1, (EntityLivingBase)player);
                }
                else if (!player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
                }
                return true;
            }
        }
        return super.func_180639_a(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    public boolean func_149659_a(final Explosion explosionIn) {
        this.isExploding = true;
        return super.func_149659_a(explosionIn);
    }
    
    public void func_180653_a(final World worldIn, final BlockPos pos, final IBlockState state, final float chance, final int fortune) {
        if (!this.isExploding || this.getExplosivesType(state) < 0) {
            super.func_180653_a(worldIn, pos, state, chance, fortune);
        }
        this.isExploding = false;
    }
    
    @Override
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        if (this.func_176201_c(world.func_180495_p(pos)) == BlockTypes_WoodenDevice0.REINFORCED_CRATE.getMeta()) {
            return 1200000.0f;
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    @Override
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        super.func_189540_a(state, world, pos, block, fromPos);
        final int explosivesType = this.getExplosivesType(world.func_180495_p(pos));
        if (world instanceof World && explosivesType >= 0 && world.func_175640_z(pos)) {
            this.doExplosion(world, pos, world.func_180495_p(pos), null, explosivesType);
        }
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        final int explosivesType = this.getExplosivesType(state);
        if (explosivesType >= 0 && world.func_175640_z(pos)) {
            this.doExplosion(world, pos, state, null, explosivesType);
        }
    }
    
    public void onBlockExploded(final World world, final BlockPos pos, final Explosion explosionIn) {
        final int explosivesType = this.getExplosivesType(world.func_180495_p(pos));
        if (explosivesType >= 0) {
            this.doExplosion(world, pos, world.func_180495_p(pos), null, explosivesType);
        }
        super.onBlockExploded(world, pos, explosionIn);
    }
    
    @Override
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        super.func_180634_a(world, pos, state, entity);
        final int explosivesType = this.getExplosivesType(state);
        if (!world.field_72995_K && entity instanceof EntityArrow && entity.func_70027_ad() && explosivesType >= 0) {
            this.doExplosion(world, pos, state, (((EntityArrow)entity).field_70250_c instanceof EntityLivingBase) ? ((EntityArrow)entity).field_70250_c : null, explosivesType);
        }
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_WoodenDevice0 type) {
        switch (type) {
            case CRATE: {
                return new TileEntityWoodenCrate();
            }
            case WORKBENCH: {
                return new TileEntityModWorkbench();
            }
            case BARREL: {
                return new TileEntityWoodenBarrel();
            }
            case SORTER: {
                return new TileEntitySorter();
            }
            case REINFORCED_CRATE: {
                return new TileEntityWoodenCrate();
            }
            case TURNTABLE: {
                return new TileEntityTurntable();
            }
            case FLUID_SORTER: {
                return new TileEntityFluidSorter();
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
}
