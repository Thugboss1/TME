// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;

public abstract class BlockIPMultiblock<E extends Enum<E> & IBlockEnum> extends BlockIPTileProvider<E>
{
    public BlockIPMultiblock(final String name, final Material material, final PropertyEnum<E> mainProperty, final Class<? extends ItemBlockIPBase> itemBlock, final Object... additionalProperties) {
        super(name, material, mainProperty, itemBlock, BlockIPBase.combineProperties(additionalProperties, IEProperties.FACING_HORIZONTAL, IEProperties.MULTIBLOCKSLAVE));
    }
    
    @Override
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.func_176221_a(state, world, pos);
        return state;
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileEntityMultiblockPart && world.func_82736_K().func_82766_b("doTileDrops")) {
            final TileEntityMultiblockPart tile = (TileEntityMultiblockPart)tileEntity;
            if (!tile.formed && tile.field_174879_c == -1 && tile.getOriginalBlock() != null) {
                world.func_72838_d((Entity)new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, tile.getOriginalBlock().func_77946_l()));
            }
            if (tileEntity instanceof IInventory) {
                InventoryHelper.func_180175_a(world, pos, (IInventory)tile);
            }
        }
        if (tileEntity instanceof TileEntityMultiblockPart) {
            ((TileEntityMultiblockPart)tileEntity).disassemble();
        }
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        return new ArrayList<ItemStack>();
    }
    
    @Override
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = this.getOriginalBlock(world, pos);
        if (!stack.func_190926_b()) {
            return stack;
        }
        return super.getPickBlock(state, target, world, pos, player);
    }
    
    public ItemStack getOriginalBlock(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityMultiblockPart) {
            return ((TileEntityMultiblockPart)te).getOriginalBlock();
        }
        return ItemStack.field_190927_a;
    }
}
