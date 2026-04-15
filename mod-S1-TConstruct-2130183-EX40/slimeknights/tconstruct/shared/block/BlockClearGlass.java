// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import slimeknights.mantle.block.BlockConnectedTexture;

public class BlockClearGlass extends BlockConnectedTexture
{
    public BlockClearGlass() {
        super(Material.field_151592_s);
        this.func_149711_c(0.3f);
        this.setHarvestLevel("pickaxe", -1);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
}
