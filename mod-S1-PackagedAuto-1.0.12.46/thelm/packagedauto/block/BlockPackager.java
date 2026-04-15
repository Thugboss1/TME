// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.block;

import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import thelm.packagedauto.tile.TilePackager;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import thelm.packagedauto.PackagedAuto;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;

public class BlockPackager extends BlockBase
{
    public static final BlockPackager INSTANCE;
    public static final Item ITEM_INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    
    protected BlockPackager() {
        super(Material.field_151573_f);
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c("packagedauto.packager");
        this.setRegistryName("packagedauto:packager");
        this.func_149647_a(PackagedAuto.CREATIVE_TAB);
    }
    
    @Override
    public TileBase createNewTileEntity(final World worldIn, final int meta) {
        return new TilePackager();
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TilePackager) {
            ((TilePackager)tileentity).updatePowered();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(BlockPackager.ITEM_INSTANCE, 0, BlockPackager.MODEL_LOCATION);
    }
    
    static {
        INSTANCE = new BlockPackager();
        ITEM_INSTANCE = (Item)new ItemBlock((Block)BlockPackager.INSTANCE).setRegistryName("packagedauto:packager");
        MODEL_LOCATION = new ModelResourceLocation("packagedauto:packager#normal");
    }
}
