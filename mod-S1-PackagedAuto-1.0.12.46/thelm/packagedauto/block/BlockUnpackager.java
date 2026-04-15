// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.block;

import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.Block;
import java.util.List;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import thelm.packagedauto.api.IPackagePattern;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import thelm.packagedauto.tile.TileUnpackager;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import thelm.packagedauto.PackagedAuto;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;

public class BlockUnpackager extends BlockBase
{
    public static final BlockUnpackager INSTANCE;
    public static final Item ITEM_INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    
    protected BlockUnpackager() {
        super(Material.field_151573_f);
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c("packagedauto.unpackager");
        this.setRegistryName("packagedauto:unpackager");
        this.func_149647_a(PackagedAuto.CREATIVE_TAB);
    }
    
    @Override
    public TileBase createNewTileEntity(final World worldIn, final int meta) {
        return new TileUnpackager();
    }
    
    @Override
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileUnpackager) {
            for (final TileUnpackager.PackageTracker tracker : ((TileUnpackager)tileentity).trackers) {
                if (!tracker.isEmpty()) {
                    if (!tracker.toSend.isEmpty()) {
                        for (final ItemStack stack : tracker.toSend) {
                            if (!stack.func_190926_b()) {
                                InventoryHelper.func_180173_a(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), stack);
                            }
                        }
                    }
                    else {
                        final List<IPackagePattern> patterns = tracker.recipe.getPatterns();
                        for (int i = 0; i < tracker.received.size() && i < patterns.size(); ++i) {
                            if (tracker.received.getBoolean(i)) {
                                InventoryHelper.func_180173_a(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), patterns.get(i).getOutput());
                            }
                        }
                    }
                }
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileUnpackager) {
            ((TileUnpackager)tileentity).updatePowered();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(BlockUnpackager.ITEM_INSTANCE, 0, BlockUnpackager.MODEL_LOCATION);
    }
    
    static {
        INSTANCE = new BlockUnpackager();
        ITEM_INSTANCE = (Item)new ItemBlock((Block)BlockUnpackager.INSTANCE).setRegistryName("packagedauto:unpackager");
        MODEL_LOCATION = new ModelResourceLocation("packagedauto:unpackager#normal");
    }
}
