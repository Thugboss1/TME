// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.devices;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.IBlockAccess;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.common.world.aura.AuraHandler;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.config.ConfigItems;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.Block;

public class BlockVisBattery extends Block
{
    public static final PropertyInteger CHARGE;
    
    public BlockVisBattery() {
        super(Material.field_151576_e);
        this.func_149663_c("vis_battery");
        this.setRegistryName("thaumcraft", "vis_battery");
        this.func_149711_c(0.5f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149675_a(true);
        this.func_149647_a(ConfigItems.TABTC);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockVisBattery.CHARGE, (Comparable)0));
    }
    
    public int func_180651_a(final IBlockState state) {
        return 0;
    }
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!worldIn.field_72995_K) {
            final int charge = this.func_176201_c(state);
            if (worldIn.func_175640_z(pos)) {
                if (charge > 0) {
                    AuraHandler.addVis(worldIn, pos, 1.0f);
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockVisBattery.CHARGE, (Comparable)(charge - 1)));
                    worldIn.func_175684_a(pos, state.func_177230_c(), 5);
                }
            }
            else {
                final float aura = AuraHelper.getVis(worldIn, pos);
                final int base = AuraHelper.getAuraBase(worldIn, pos);
                if (charge < 10 && aura > base * 0.9 && aura > 1.0f) {
                    AuraHandler.drainVis(worldIn, pos, 1.0f, false);
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockVisBattery.CHARGE, (Comparable)(charge + 1)));
                    worldIn.func_175684_a(pos, state.func_177230_c(), 100 + rand.nextInt(100));
                }
                else if (charge > 0 && aura < base * 0.75) {
                    AuraHandler.addVis(worldIn, pos, 1.0f);
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockVisBattery.CHARGE, (Comparable)(charge - 1)));
                    worldIn.func_175684_a(pos, state.func_177230_c(), 20 + rand.nextInt(20));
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
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return this.func_176201_c(state);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177230_c().func_176201_c(state);
    }
    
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
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockVisBattery.CHARGE });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockVisBattery.CHARGE, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockVisBattery.CHARGE);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    static {
        CHARGE = PropertyInteger.func_177719_a("charge", 0, 10);
    }
}
