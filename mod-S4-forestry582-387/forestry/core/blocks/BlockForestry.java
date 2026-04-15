// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import forestry.core.utils.Log;
import forestry.core.tiles.TileForestry;
import com.mojang.authlib.GameProfile;
import forestry.core.owner.IOwnerHandler;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.core.owner.IOwnedTile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public abstract class BlockForestry extends Block implements IItemModelRegister, ITileEntityProvider
{
    protected BlockForestry(final Material material) {
        super(material);
        this.func_149711_c(1.5f);
        this.func_149647_a(CreativeTabForestry.tabForestry);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (world.field_72995_K) {
            return;
        }
        if (placer instanceof EntityPlayer) {
            TileUtil.actOnTile((IBlockAccess)world, pos, IOwnedTile.class, tile -> {
                final IOwnerHandler ownerHandler = tile.getOwnerHandler();
                final EntityPlayer player = (EntityPlayer)placer;
                final GameProfile gameProfile = player.func_146103_bH();
                ownerHandler.setOwner(gameProfile);
            });
        }
    }
    
    public void onNeighborChange(final IBlockAccess world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborChange(world, pos, neighbor);
        if (world instanceof World) {
            try {
                TileUtil.actOnTile(world, pos, TileForestry.class, tile -> tile.onNeighborTileChange((World)world, pos, neighbor));
            }
            catch (final StackOverflowError error) {
                Log.error("Stack Overflow Error in BlockForestry.onNeighborChange()", error);
                throw error;
            }
        }
    }
}
