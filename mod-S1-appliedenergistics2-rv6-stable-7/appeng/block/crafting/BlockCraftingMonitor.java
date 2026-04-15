// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.crafting;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import appeng.tile.crafting.TileCraftingMonitorTile;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import appeng.api.util.AEColor;
import appeng.client.UnlistedProperty;

public class BlockCraftingMonitor extends BlockCraftingUnit
{
    public static final UnlistedProperty<AEColor> COLOR;
    
    public BlockCraftingMonitor() {
        super(CraftingUnitType.MONITOR);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockCraftingMonitor.STATE, (IUnlistedProperty)BlockCraftingMonitor.COLOR, (IUnlistedProperty)BlockCraftingMonitor.FORWARD, (IUnlistedProperty)BlockCraftingMonitor.UP });
    }
    
    @Override
    public IExtendedBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        AEColor color = AEColor.TRANSPARENT;
        EnumFacing forward = EnumFacing.NORTH;
        EnumFacing up = EnumFacing.UP;
        final TileCraftingMonitorTile te = this.getTileEntity(world, pos);
        if (te != null) {
            color = te.getColor();
            forward = te.getForward();
            up = te.getUp();
        }
        return super.getExtendedState(state, world, pos).withProperty((IUnlistedProperty)BlockCraftingMonitor.COLOR, (Object)color).withProperty((IUnlistedProperty)BlockCraftingMonitor.FORWARD, (Object)forward).withProperty((IUnlistedProperty)BlockCraftingMonitor.UP, (Object)up);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tabs, final NonNullList<ItemStack> itemStacks) {
        itemStacks.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    static {
        COLOR = new UnlistedProperty<AEColor>("color", AEColor.class);
    }
}
