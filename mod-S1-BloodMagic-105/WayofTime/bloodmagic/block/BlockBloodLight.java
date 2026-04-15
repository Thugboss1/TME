// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.item.ItemStack;
import net.minecraft.client.entity.EntityPlayerSP;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraft.util.EnumHand;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockBloodLight extends Block
{
    protected static final AxisAlignedBB AABB;
    
    public BlockBloodLight() {
        super(Material.field_151580_n);
        this.func_149663_c("bloodmagic.bloodLight");
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBloodLight.AABB;
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return BlockBloodLight.field_185506_k;
    }
    
    public boolean func_176200_f(final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public int func_149750_m(final IBlockState state) {
        return 15;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager particleManager) {
        if (world.func_180495_p(pos).func_177230_c() == this) {
            final Random random = new Random();
            particleManager.func_178927_a(EnumParticleTypes.REDSTONE.func_179348_c(), pos.func_177958_n() + 0.5 + random.nextGaussian() / 8.0, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5 + random.nextGaussian() / 8.0, 0.0, 0.0, 0.0, new int[0]);
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState state, final World world, final BlockPos pos, final Random rand) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (rand.nextInt(3) != 0) {
            world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5 + rand.nextGaussian() / 8.0, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5 + rand.nextGaussian() / 8.0, 0.0, 0.0, 0.0, new int[] { 0 });
            final ItemStack heldItem = player.func_184586_b(EnumHand.MAIN_HAND);
            if (heldItem.func_190926_b() || heldItem.func_77973_b() != RegistrarBloodMagicItems.SIGIL_BLOOD_LIGHT) {
                return;
            }
            for (int i = 0; i < 8; ++i) {
                world.func_175688_a(EnumParticleTypes.REDSTONE, pos.func_177958_n() + 0.5 + rand.nextGaussian() / 8.0, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5 + rand.nextGaussian() / 8.0, 0.0, 0.0, 0.0, new int[] { 0 });
            }
        }
    }
    
    public int func_149745_a(final Random par1Random) {
        return 0;
    }
    
    static {
        AABB = new AxisAlignedBB(0.4, 0.4, 0.4, 0.6, 0.6, 0.6);
    }
}
