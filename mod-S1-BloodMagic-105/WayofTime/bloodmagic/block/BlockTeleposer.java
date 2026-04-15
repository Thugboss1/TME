// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.command.sub.SubCommandTeleposer;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.tile.TileTeleposer;
import WayofTime.bloodmagic.item.ItemTelepositionFocus;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.BlockContainer;

public class BlockTeleposer extends BlockContainer implements IVariantProvider, IBMBlock
{
    public BlockTeleposer() {
        super(Material.field_151576_e);
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149663_c("bloodmagic.teleposer");
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack playerItem = player.func_184586_b(hand);
        if (playerItem.func_77973_b() instanceof ItemTelepositionFocus) {
            ((ItemTelepositionFocus)playerItem.func_77973_b()).setBlockPos(playerItem, world, pos);
        }
        else if (world.func_175625_s(pos) instanceof TileTeleposer) {
            player.openGui((Object)BloodMagic.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
    
    public void func_180663_b(final World world, final BlockPos blockPos, final IBlockState blockState) {
        final TileTeleposer tileTeleposer = (TileTeleposer)world.func_175625_s(blockPos);
        if (tileTeleposer != null) {
            tileTeleposer.dropItems();
            SubCommandTeleposer.teleposerSet.remove(tileTeleposer);
        }
        super.func_180663_b(world, blockPos, blockState);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileTeleposer();
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
    }
}
