// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.xalcon.energyconverters.common.tiles.TileEntityEnergyBridge;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockEnergyBridge extends BlockBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_bridge";
    
    public BlockEnergyBridge() {
        super(Material.field_151573_f, "energy_bridge");
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileEntity te = worldIn.func_175625_s(pos);
            if (te instanceof TileEntityEnergyBridge) {
                final double amount = ((TileEntityEnergyBridge)te).getStoredEnergy();
                playerIn.func_146105_b((ITextComponent)new TextComponentTranslation("energyconverters.energybridge.stored", new Object[] { Math.round(amount) }), true);
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, side, hitX, hitY, hitZ);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileEntityEnergyBridge();
    }
}
