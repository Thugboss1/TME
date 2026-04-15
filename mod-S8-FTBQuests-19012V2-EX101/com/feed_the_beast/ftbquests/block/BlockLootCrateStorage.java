// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftbquests.tile.TileLootCrateStorage;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import com.feed_the_beast.ftblib.lib.block.BlockSpecialDrop;

public class BlockLootCrateStorage extends BlockSpecialDrop
{
    public BlockLootCrateStorage() {
        super(Material.field_151575_d, MapColor.field_151663_o);
        this.func_149711_c(1.8f);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new TileLootCrateStorage(world);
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
            if (tileEntity instanceof TileLootCrateStorage) {
                final TileLootCrateStorage tile = (TileLootCrateStorage)tileEntity;
                for (final RewardTable table : ServerQuestFile.INSTANCE.rewardTables) {
                    if (table.lootCrate != null && !table.lootCrate.stringID.isEmpty()) {
                        final ITextComponent component = (ITextComponent)new TextComponentString("");
                        component.func_150257_a((ITextComponent)new TextComponentString(table.lootCrate.stringID));
                        component.func_150258_a(": ");
                        component.func_150257_a(StringUtils.color((ITextComponent)new TextComponentString(Integer.toString(tile.crates.getInt((Object)table.lootCrate.stringID))), TextFormatting.GOLD));
                        player.func_145747_a(component);
                    }
                }
            }
        }
        return true;
    }
}
