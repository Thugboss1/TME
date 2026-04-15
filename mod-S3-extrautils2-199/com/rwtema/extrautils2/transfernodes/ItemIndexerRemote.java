// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import net.minecraft.world.WorldServer;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemIndexerRemote extends XUItemFlatMetadata implements IDynamicHandler
{
    public ItemIndexerRemote() {
        super(new String[] { "indexer_remote" });
        this.func_77625_d(1);
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUseBase(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return (worldIn.func_175625_s(pos) instanceof TileIndexer) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        final TileEntity entity = worldIn.func_175625_s(pos);
        if (!(entity instanceof TileIndexer)) {
            return EnumActionResult.FAIL;
        }
        final TileIndexer indexer = (TileIndexer)entity;
        if (!indexer.isValidPlayer(playerIn)) {
            return EnumActionResult.SUCCESS;
        }
        final NBTTagCompound nbt = NBTHelper.getOrInitTagCompound(stack);
        nbt.func_74768_a("Dimension", worldIn.field_73011_w.getDimension());
        nbt.func_74782_a("BlockPos", (NBTBase)NBTHelper.blockPosToNBT(pos));
        return EnumActionResult.SUCCESS;
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (worldIn.field_72995_K) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
        }
        if (!itemStackIn.func_77942_o()) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        final NBTTagCompound nbt = itemStackIn.func_77978_p();
        final int dimension = nbt.func_74762_e("Dimension");
        final WorldServer world = DimensionManager.getWorld(dimension);
        if (world == null) {
            playerIn.func_145747_a((ITextComponent)Lang.chat("Unable to contact indexer", new Object[0]));
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        final BlockPos blockPos = NBTHelper.nbtToBlockPos(nbt.func_74775_l("BlockPos"));
        if (!world.func_175667_e(blockPos)) {
            playerIn.func_145747_a((ITextComponent)Lang.chat("Unable to contact indexer", new Object[0]));
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        final TileEntity tile = world.func_175625_s(blockPos);
        if (!(tile instanceof TileIndexer)) {
            playerIn.func_145747_a((ITextComponent)Lang.chat("Unable to contact indexer", new Object[0]));
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        if (((TileIndexer)tile).isValidPlayer(playerIn)) {
            playerIn.openGui((Object)ExtraUtils2.instance, -1, (World)world, blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final BlockPos pos = new BlockPos(x, y, z);
        TileIndexer indexer;
        if (world.field_72995_K) {
            indexer = new TileIndexer();
            indexer.func_145834_a(world);
            indexer.func_174878_a(pos);
        }
        else {
            if (!world.func_175667_e(pos)) {
                return null;
            }
            final TileEntity tile = world.func_175625_s(pos);
            if (!(tile instanceof TileIndexer)) {
                return null;
            }
            indexer = (TileIndexer)tile;
            indexer.positionsHash = 0L;
            indexer.reload();
        }
        return new TileIndexer.ContainerIndexer(indexer, player, 2);
    }
}
