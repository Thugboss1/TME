// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.crafting;

import net.minecraft.tileentity.TileEntity;
import appeng.core.sync.GuiBridge;
import appeng.api.util.AEPartLocation;
import appeng.util.Platform;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockRenderLayer;
import appeng.tile.crafting.TileCraftingTile;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.common.property.IUnlistedProperty;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import appeng.client.render.crafting.CraftingCubeState;
import appeng.client.UnlistedProperty;
import net.minecraft.block.properties.PropertyBool;
import appeng.block.AEBaseTileBlock;

public class BlockCraftingUnit extends AEBaseTileBlock
{
    public static final PropertyBool FORMED;
    public static final PropertyBool POWERED;
    public static final UnlistedProperty<CraftingCubeState> STATE;
    public final CraftingUnitType type;
    
    public BlockCraftingUnit(final CraftingUnitType type) {
        super(Material.field_151573_f);
        this.type = type;
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockCraftingUnit.POWERED, (IProperty)BlockCraftingUnit.FORMED };
    }
    
    public IExtendedBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final EnumSet<EnumFacing> connections = EnumSet.noneOf(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.values()) {
            if (this.isConnected(world, pos, facing)) {
                connections.add(facing);
            }
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        return extState.withProperty((IUnlistedProperty)BlockCraftingUnit.STATE, (Object)new CraftingCubeState(connections));
    }
    
    private boolean isConnected(final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        final BlockPos adjacentPos = pos.func_177972_a(side);
        return world.func_180495_p(adjacentPos).func_177230_c() instanceof BlockCraftingUnit;
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockCraftingUnit.STATE });
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCraftingUnit.POWERED, (Comparable)((meta & 0x1) == 0x1)).func_177226_a((IProperty)BlockCraftingUnit.FORMED, (Comparable)((meta & 0x2) == 0x2));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        final boolean p = (boolean)state.func_177229_b((IProperty)BlockCraftingUnit.POWERED);
        final boolean f = (boolean)state.func_177229_b((IProperty)BlockCraftingUnit.FORMED);
        return (p ? 1 : 0) | (f ? 2 : 0);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileCraftingTile cp = this.getTileEntity((IBlockAccess)worldIn, pos);
        if (cp != null) {
            cp.updateMultiBlock();
        }
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Override
    public void func_180663_b(final World w, final BlockPos pos, final IBlockState state) {
        final TileCraftingTile cp = this.getTileEntity((IBlockAccess)w, pos);
        if (cp != null) {
            cp.breakCluster();
        }
        super.func_180663_b(w, pos, state);
    }
    
    @Override
    public boolean func_180639_a(final World w, final BlockPos pos, final IBlockState state, final EntityPlayer p, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileCraftingTile tg = this.getTileEntity((IBlockAccess)w, pos);
        if (tg == null || p.func_70093_af() || !tg.isFormed() || !tg.isActive()) {
            return super.func_180639_a(w, pos, state, p, hand, side, hitX, hitY, hitZ);
        }
        if (Platform.isClient()) {
            return true;
        }
        Platform.openGUI(p, tg, AEPartLocation.fromFacing(side), GuiBridge.GUI_CRAFTING_CPU);
        return true;
    }
    
    static {
        FORMED = PropertyBool.func_177716_a("formed");
        POWERED = PropertyBool.func_177716_a("powered");
        STATE = new UnlistedProperty<CraftingCubeState>("state", CraftingCubeState.class);
    }
    
    public enum CraftingUnitType
    {
        UNIT, 
        ACCELERATOR, 
        STORAGE_1K, 
        STORAGE_4K, 
        STORAGE_16K, 
        STORAGE_64K, 
        MONITOR;
    }
}
