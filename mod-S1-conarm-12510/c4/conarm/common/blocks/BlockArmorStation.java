// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.blocks;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayerMP;
import slimeknights.mantle.inventory.BaseContainer;
import slimeknights.tconstruct.TConstruct;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import c4.conarm.common.tileentities.TileArmorStation;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import slimeknights.tconstruct.tools.common.block.ITinkerStationBlock;
import slimeknights.tconstruct.shared.block.BlockTable;

public class BlockArmorStation extends BlockTable implements ITinkerStationBlock
{
    public BlockArmorStation() {
        super(Material.field_151575_d);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_149752_b(5.0f);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("axe", 0);
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileArmorStation();
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[0], new IUnlistedProperty[] { (IUnlistedProperty)BlockArmorStation.TEXTURE, (IUnlistedProperty)BlockArmorStation.INVENTORY, (IUnlistedProperty)BlockArmorStation.FACING });
    }
    
    public boolean openGui(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            player.openGui((Object)TConstruct.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            if (player.field_71070_bA instanceof BaseContainer) {
                ((BaseContainer)player.field_71070_bA).syncOnOpen((EntityPlayerMP)player);
            }
        }
        return true;
    }
    
    public int getGuiNumber(final IBlockState state) {
        return 30;
    }
}
