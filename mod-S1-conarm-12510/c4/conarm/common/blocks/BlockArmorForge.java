// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.blocks;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import java.util.List;
import java.util.Iterator;
import slimeknights.tconstruct.common.config.Config;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import c4.conarm.common.tileentities.TileArmorForge;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayerMP;
import slimeknights.mantle.inventory.BaseContainer;
import slimeknights.tconstruct.TConstruct;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import com.google.common.collect.Sets;
import net.minecraft.block.material.Material;
import java.util.Set;
import slimeknights.tconstruct.tools.common.block.ITinkerStationBlock;
import slimeknights.tconstruct.shared.block.BlockTable;

public class BlockArmorForge extends BlockTable implements ITinkerStationBlock
{
    public final Set<String> baseBlocks;
    
    public BlockArmorForge() {
        super(Material.field_151573_f);
        this.baseBlocks = Sets.newLinkedHashSet();
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149752_b(10.0f);
        this.func_149711_c(2.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    public boolean openGui(final EntityPlayer player, final World world, final BlockPos pos) {
        player.openGui((Object)TConstruct.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        if (player.field_71070_bA instanceof BaseContainer) {
            ((BaseContainer)player.field_71070_bA).syncOnOpen((EntityPlayerMP)player);
        }
        return true;
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileArmorForge();
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final String oredict : this.baseBlocks) {
            final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(oredict, false);
            if (ores.size() > 0) {
                list.add((Object)createItemstack((BlockTable)this, 0, func_149634_a(ores.get(0).func_77973_b()), ores.get(0).func_77952_i()));
                if (!Config.listAllTables) {
                    return;
                }
                continue;
            }
        }
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { (IUnlistedProperty)BlockArmorForge.TEXTURE, (IUnlistedProperty)BlockArmorForge.INVENTORY, (IUnlistedProperty)BlockArmorForge.FACING });
    }
    
    public int getGuiNumber(final IBlockState state) {
        return 30;
    }
}
