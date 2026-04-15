// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.material.MapColor;
import biomesoplenty.common.item.ItemJarFilled;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import biomesoplenty.api.particle.BOPParticleTypes;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.potion.PotionEffect;
import biomesoplenty.api.potion.BOPPotions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;

public class BlockBOPBlueFire extends Block implements IBOPBlock
{
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPBlueFire() {
        super(Material.field_151581_o);
        this.func_149711_c(0.0f);
        this.func_149715_a(0.8f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_149649_H();
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockBOPBlueFire.field_185506_k;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity instanceof EntityLivingBase) {
            ((EntityLivingBase)entity).func_70690_d(new PotionEffect(BOPPotions.curse, 200));
            if (world.field_73012_v.nextInt(5) == 0) {
                final double d0 = pos.func_177958_n() + world.field_73012_v.nextDouble();
                final double d2 = pos.func_177956_o() + world.field_73012_v.nextDouble() * 0.5 + 0.5;
                final double d3 = pos.func_177952_p() + world.field_73012_v.nextDouble();
                BiomesOPlenty.proxy.spawnParticle(BOPParticleTypes.CURSE, d0, d2, d3, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public int func_149745_a(final Random random) {
        return 0;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return worldIn.func_180495_p(pos.func_177977_b()).func_185896_q();
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!worldIn.func_180495_p(pos.func_177977_b()).func_185896_q()) {
            worldIn.func_175698_g(pos);
        }
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (worldIn.field_73011_w.func_186058_p().func_186068_a() > 0) {
            if (!worldIn.func_180495_p(pos.func_177977_b()).func_185896_q()) {
                worldIn.func_175698_g(pos);
            }
            else {
                worldIn.func_175684_a(pos, (Block)this, this.func_149738_a(worldIn) + worldIn.field_73012_v.nextInt(10));
            }
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(BOPItems.jar_filled, 1, ItemJarFilled.JarContents.BLUE_FIRE.ordinal());
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return MapColor.field_151674_s;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (rand.nextInt(32) == 0) {
            worldIn.func_184134_a((double)(pos.func_177958_n() + 0.5f), (double)(pos.func_177956_o() + 0.5f), (double)(pos.func_177952_p() + 0.5f), SoundEvents.field_187643_bs, SoundCategory.BLOCKS, 1.0f + rand.nextFloat(), rand.nextFloat() * 0.7f + 0.3f, false);
        }
        if (rand.nextInt(5) == 0) {
            final double d0 = pos.func_177958_n() + rand.nextDouble();
            final double d2 = pos.func_177956_o() + rand.nextDouble() * 0.5 + 0.5;
            final double d3 = pos.func_177952_p() + rand.nextDouble();
            worldIn.func_175688_a(EnumParticleTypes.SMOKE_LARGE, d0, d2, d3, 0.0, 0.0, 0.0, new int[0]);
        }
        if (rand.nextInt(15) == 0) {
            final double d0 = pos.func_177958_n() + rand.nextDouble();
            final double d2 = pos.func_177956_o() + rand.nextDouble() * 0.5 + 0.5;
            final double d3 = pos.func_177952_p() + rand.nextDouble();
            BiomesOPlenty.proxy.spawnParticle(BOPParticleTypes.CURSE, d0, d2, d3, 0.0, 0.0, 0.0, new int[0]);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
}
