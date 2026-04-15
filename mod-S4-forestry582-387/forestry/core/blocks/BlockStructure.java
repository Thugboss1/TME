// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import forestry.core.circuits.ISocketable;
import forestry.core.utils.InventoryUtil;
import net.minecraft.inventory.IInventory;
import forestry.core.multiblock.MultiblockUtil;
import forestry.api.multiblock.IMultiblockComponent;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import forestry.api.multiblock.IMultiblockController;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.core.multiblock.MultiblockTileEntityForestry;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;

public abstract class BlockStructure extends BlockForestry
{
    protected long previousMessageTick;
    
    protected BlockStructure(final Material material) {
        super(material);
        this.previousMessageTick = 0L;
        this.func_149711_c(1.0f);
    }
    
    public boolean canSilkHarvest(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (playerIn.func_70093_af()) {
            return false;
        }
        final MultiblockTileEntityForestry part = TileUtil.getTile((IBlockAccess)worldIn, pos, MultiblockTileEntityForestry.class);
        if (part == null) {
            return false;
        }
        final IMultiblockController controller = part.getMultiblockLogic().getController();
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (heldItem.func_190926_b()) {
            if (controller == null) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("for.multiblock.error.notConnected", new Object[0]));
                return true;
            }
            if (!controller.isAssembled()) {
                final String validationError = controller.getLastValidationError();
                if (validationError != null) {
                    final long tick = worldIn.func_82737_E();
                    if (tick > this.previousMessageTick + 20L) {
                        playerIn.func_145747_a((ITextComponent)new TextComponentString(validationError));
                        this.previousMessageTick = tick;
                    }
                    return true;
                }
            }
        }
        if (controller == null || !controller.isAssembled()) {
            return false;
        }
        if (!worldIn.field_72995_K) {
            part.openGui(playerIn);
        }
        return true;
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (world.field_72995_K) {
            return;
        }
        if (placer instanceof EntityPlayer) {
            TileUtil.actOnTile((IBlockAccess)world, pos, MultiblockTileEntityForestry.class, tile -> {
                final EntityPlayer player = (EntityPlayer)placer;
                final GameProfile gameProfile = player.func_146103_bH();
                tile.setOwner(gameProfile);
            });
        }
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        TileUtil.actOnTile((IBlockAccess)world, pos, IMultiblockComponent.class, tile -> {
            if (MultiblockUtil.getNeighboringParts(world, tile).isEmpty()) {
                if (tile instanceof IInventory) {
                    InventoryUtil.dropInventory((IInventory)tile, world, pos);
                }
                if (tile instanceof ISocketable) {
                    InventoryUtil.dropSockets((ISocketable)tile, world, pos);
                }
            }
            return;
        });
        super.func_180663_b(world, pos, state);
    }
}
