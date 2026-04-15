// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.item.ItemEntryWithCount;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftbquests.tile.TileLootCrateOpener;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.feed_the_beast.ftblib.lib.block.BlockSpecialDrop;

public class BlockLootCrateOpener extends BlockSpecialDrop
{
    public BlockLootCrateOpener() {
        super(Material.field_151575_d, MapColor.field_151663_o);
        this.func_149711_c(1.8f);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileLootCrateOpener();
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Deprecated
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K) {
            final TileEntity tileEntity = world.func_175625_s(pos);
            if (tileEntity instanceof TileLootCrateOpener) {
                int items = 0;
                for (final ItemEntryWithCount entry : ((TileLootCrateOpener)tileEntity).items) {
                    items += entry.count;
                }
                player.func_146105_b((ITextComponent)new TextComponentTranslation("tile.ftbquests.loot_crate_opener.rightclick", new Object[] { items }), true);
            }
        }
        return true;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity instanceof TileLootCrateOpener) {
            final TileLootCrateOpener tile = (TileLootCrateOpener)tileEntity;
            tile.owner = placer.func_110124_au();
        }
    }
}
