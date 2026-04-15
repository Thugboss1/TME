// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.block;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.world.World;
import thelm.packageddraconic.PackagedDraconic;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import thelm.packagedauto.block.BlockBase;

public class BlockFusionCrafter extends BlockBase
{
    public static final BlockFusionCrafter INSTANCE;
    public static final Item ITEM_INSTANCE;
    public static final ModelResourceLocation MODEL_LOCATION;
    public static final AxisAlignedBB AABB;
    
    public BlockFusionCrafter() {
        super(Material.field_151573_f);
        this.func_149711_c(15.0f);
        this.func_149752_b(25.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_149663_c("packageddraconic.fusion_crafter");
        this.setRegistryName("packageddraconic:fusion_crafter");
        this.func_149647_a(PackagedDraconic.CREATIVE_TAB);
    }
    
    public TileBase createNewTileEntity(final World worldIn, final int meta) {
        return new TileFusionCrafter();
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (playerIn.func_70093_af()) {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileFusionCrafter) {
                final TileFusionCrafter crafter = (TileFusionCrafter)tileentity;
                if (!crafter.isWorking) {
                    if (!worldIn.field_72995_K) {
                        final ITextComponent message = crafter.getMessage();
                        if (message != null) {
                            playerIn.func_145747_a(message);
                        }
                    }
                    return true;
                }
            }
        }
        return super.func_180639_a(worldIn, pos, state, playerIn, hand, facing, hitX, hitY, hitZ);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileFusionCrafter) {
            final TileFusionCrafter crafter = (TileFusionCrafter)tileentity;
            if (crafter.isWorking) {
                crafter.endProcess();
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockFusionCrafter.AABB;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(BlockFusionCrafter.ITEM_INSTANCE, 0, BlockFusionCrafter.MODEL_LOCATION);
    }
    
    static {
        INSTANCE = new BlockFusionCrafter();
        ITEM_INSTANCE = (Item)new ItemBlock((Block)BlockFusionCrafter.INSTANCE).setRegistryName("packageddraconic:fusion_crafter");
        MODEL_LOCATION = new ModelResourceLocation("packageddraconic:fusion_crafter#normal");
        AABB = new AxisAlignedBB(0.0625, 0.0625, 0.0625, 0.9375, 0.9375, 0.9375);
    }
}
