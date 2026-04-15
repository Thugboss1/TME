// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.basic;

import net.minecraft.inventory.IInventory;
import thaumcraft.common.container.InventoryFake;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import thaumcraft.common.tiles.crafting.TileResearchTable;
import net.minecraft.block.properties.IProperty;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import thaumcraft.api.items.IScribeTools;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.BlockTC;

public class BlockTable extends BlockTC
{
    public BlockTable(final Material mat, final String name, final SoundType st) {
        super(mat, name, st);
    }
    
    public boolean isSideSolid(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return side == EnumFacing.UP;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean canHarvestBlock(final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        if (this == BlocksTC.tableWood && player.func_184586_b(hand).func_77973_b() instanceof IScribeTools) {
            IBlockState bs = BlocksTC.researchTable.func_176223_P();
            bs = bs.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)player.func_174811_aO());
            world.func_175656_a(pos, bs);
            final TileResearchTable tile = (TileResearchTable)world.func_175625_s(pos);
            tile.func_70299_a(0, player.func_184586_b(hand).func_77946_l());
            player.func_184611_a(hand, ItemStack.field_190927_a);
            player.field_71071_by.func_70296_d();
            tile.func_70296_d();
            world.markAndNotifyBlock(pos, world.func_175726_f(pos), bs, bs, 3);
            FMLCommonHandler.instance().firePlayerCraftingEvent(player, new ItemStack(BlocksTC.researchTable), (IInventory)new InventoryFake(1));
        }
        return true;
    }
}
