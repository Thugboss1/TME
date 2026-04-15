// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import thaumcraft.api.aura.AuraHelper;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockTW;

public class BlockFluxCapacitor extends BlockTW
{
    public static final PropertyInteger CHARGE;
    
    public BlockFluxCapacitor() {
        super(Material.field_151576_e, "flux_capacitor");
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockFluxCapacitor.CHARGE, (Comparable)0));
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!worldIn.field_72995_K) {
            final int charge = this.func_176201_c(state);
            if (worldIn.func_175640_z(pos)) {
                if (charge > 0) {
                    AuraHelper.polluteAura(worldIn, pos, 1.0f, true);
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockFluxCapacitor.CHARGE, (Comparable)(charge - 1)));
                    worldIn.func_175684_a(pos, state.func_177230_c(), 5);
                }
            }
            else {
                final float flux = AuraHelper.getFlux(worldIn, pos);
                if (charge < 10 && flux >= 1.0f) {
                    AuraHelper.drainFlux(worldIn, pos, 1.0f, false);
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockFluxCapacitor.CHARGE, (Comparable)(charge + 1)));
                    worldIn.func_175684_a(pos, state.func_177230_c(), 100 + rand.nextInt(100));
                }
            }
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (worldIn.func_175640_z(pos)) {
            worldIn.func_175684_a(pos, (Block)this, 1);
        }
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return this.func_176201_c(blockState);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public int func_185484_c(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final int i = source.func_175626_b(pos, state.getLightValue(source, pos));
        final int j = 180;
        final int k = i & 0xFF;
        final int l = j & 0xFF;
        final int i2 = i >> 16 & 0xFF;
        final int j2 = j >> 16 & 0xFF;
        return ((k > l) ? k : l) | ((i2 > j2) ? i2 : j2) << 16;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockFluxCapacitor.CHARGE });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockFluxCapacitor.CHARGE, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockFluxCapacitor.CHARGE);
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, final TileEntity te, final ItemStack stack) {
        final ItemStack drop = new ItemStack((Block)this);
        if (!drop.func_77942_o()) {
            drop.func_77982_d(new NBTTagCompound());
        }
        drop.func_77978_p().func_74768_a("charge", this.func_176201_c(state));
        func_180635_a(worldIn, pos, drop);
    }
    
    public int getCharge(final World worldIn, final BlockPos pos) {
        final IBlockState state = worldIn.func_180495_p(pos);
        if (state.func_177230_c() == BlocksTW.FLUX_CAPACITOR) {
            return state.func_177230_c().func_176201_c(state);
        }
        return 0;
    }
    
    public void decrementCharge(final World worldIn, final BlockPos pos, final int amount) {
        final IBlockState state = worldIn.func_180495_p(pos);
        if (state.func_177230_c() == BlocksTW.FLUX_CAPACITOR) {
            final int charge = this.func_176201_c(state);
            final int newCharge = Math.max(0, charge - amount);
            worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockFluxCapacitor.CHARGE, (Comparable)newCharge));
        }
    }
    
    static {
        CHARGE = PropertyInteger.func_177719_a("charge", 0, 10);
    }
}
