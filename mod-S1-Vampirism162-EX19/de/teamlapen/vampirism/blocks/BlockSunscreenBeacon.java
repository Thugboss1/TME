// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import de.teamlapen.vampirism.tileentity.TileSunscreenBeacon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.block.material.Material;

public class BlockSunscreenBeacon extends VampirismBlockContainer
{
    private static final String regName = "sunscreen_beacon";
    
    public BlockSunscreenBeacon() {
        super("sunscreen_beacon", Material.field_151573_f);
        if (Configs.sunscreen_beacon_mineable) {
            this.func_149711_c(50.0f);
        }
        else {
            this.func_149647_a((CreativeTabs)null);
            this.func_149722_s();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, @Nullable final World player, final List<String> tooltip, final ITooltipFlag advanced) {
        super.func_190948_a(stack, player, (List)tooltip, advanced);
        tooltip.add(UtilLib.translate(this.func_149739_a() + ".tooltip1"));
        tooltip.add(UtilLib.translateFormatted(this.func_149739_a() + ".tooltip2", Configs.sunscreen_beacon_distance));
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return Configs.sunscreen_beacon_mineable;
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileSunscreenBeacon();
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer getBlockLayer() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
}
