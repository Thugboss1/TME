// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.panes;

import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import vazkii.botania.client.render.IModelRegister;
import net.minecraft.block.BlockPane;

public class BlockModPane extends BlockPane implements IModelRegister
{
    public BlockModPane(final Block source) {
        super(Material.field_151592_s, false);
        final String name = source.func_149739_a().replaceAll("tile.", "") + "Pane";
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_149663_c(name);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.func_149711_c(0.3f);
        this.func_149672_a(SoundType.field_185853_f);
        this.func_149715_a(1.0f);
        this.field_149783_u = true;
    }
    
    public boolean canPaneConnectTo(final IBlockAccess world, final BlockPos pos, @Nonnull final EnumFacing dir) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        return block == ModBlocks.elfGlass || block == ModBlocks.manaGlass || block == ModBlocks.bifrostPerm || super.canPaneConnectTo(world, pos, dir);
    }
    
    public void registerModels() {
    }
}
