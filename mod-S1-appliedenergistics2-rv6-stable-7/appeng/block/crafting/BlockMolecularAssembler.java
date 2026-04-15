// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.crafting;

import net.minecraft.tileentity.TileEntity;
import appeng.util.Platform;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import appeng.tile.crafting.TileMolecularAssembler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.block.AEBaseTileBlock;

public class BlockMolecularAssembler extends AEBaseTileBlock
{
    public static final PropertyBool POWERED;
    
    public BlockMolecularAssembler() {
        super(Material.field_151573_f);
        this.setOpaque(false);
        this.field_149786_r = 1;
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockMolecularAssembler.POWERED };
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        boolean powered = false;
        final TileMolecularAssembler te = this.getTileEntity(worldIn, pos);
        if (te != null) {
            powered = te.isPowered();
        }
        return super.func_176221_a(state, worldIn, pos).func_177226_a((IProperty)BlockMolecularAssembler.POWERED, (Comparable)powered);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean func_180639_a(final World w, final BlockPos pos, final IBlockState state, final EntityPlayer p, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileMolecularAssembler tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg != null && !p.func_70093_af()) {
            Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_MAC);
            return true;
        }
        return super.func_180639_a(w, pos, state, p, hand, side, hitX, hitY, hitZ);
    }
    
    static {
        POWERED = PropertyBool.func_177716_a("powered");
    }
}
