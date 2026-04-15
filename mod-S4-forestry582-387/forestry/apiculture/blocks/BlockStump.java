// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.blocks;

import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import forestry.apiculture.tiles.TileCandle;
import net.minecraft.block.properties.IProperty;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.api.core.Tabs;
import net.minecraft.block.SoundType;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.BlockTorch;

public class BlockStump extends BlockTorch implements IItemModelRegister
{
    public BlockStump() {
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149647_a(Tabs.tabApiculture);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "stump");
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        list.add((Object)new ItemStack((Block)this, 1, 0));
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (BlockCandle.lightingItems.contains(heldItem.func_77973_b())) {
            final IBlockState activatedState = ModuleApiculture.getBlocks().candle.func_176223_P().func_177226_a((IProperty)BlockCandle.STATE, (Comparable)BlockCandle.State.ON);
            worldIn.func_180501_a(pos, activatedState, 2);
            final TileCandle tc = new TileCandle();
            tc.setColour(16777215);
            tc.setLit(true);
            worldIn.func_175690_a(pos, (TileEntity)tc);
            return true;
        }
        return false;
    }
    
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
    }
}
