// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.block;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import thelm.packagedauto.tile.TileCrafter;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import thelm.packagedauto.PackagedAuto;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;

public class BlockCrafter extends BlockBase
{
    public static final BlockCrafter INSTANCE;
    public static final Item ITEM_INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    
    protected BlockCrafter() {
        super(Material.field_151573_f);
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c("packagedauto.crafter");
        this.setRegistryName("packagedauto:crafter");
        this.func_149647_a(PackagedAuto.CREATIVE_TAB);
    }
    
    @Override
    public TileBase createNewTileEntity(final World worldIn, final int meta) {
        return new TileCrafter();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(BlockCrafter.ITEM_INSTANCE, 0, BlockCrafter.MODEL_LOCATION);
    }
    
    static {
        INSTANCE = new BlockCrafter();
        ITEM_INSTANCE = (Item)new ItemBlock((Block)BlockCrafter.INSTANCE).setRegistryName("packagedauto:crafter");
        MODEL_LOCATION = new ModelResourceLocation("packagedauto:crafter#normal");
    }
}
