// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.cloth;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IUnlistedProperty;
import blusunrize.immersiveengineering.api.energy.wires.TileEntityImmersiveConnectable;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.translation.I18n;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import blusunrize.immersiveengineering.common.blocks.BlockIETileProvider;

public class BlockClothDevice extends BlockIETileProvider<BlockTypes_ClothDevice>
{
    public BlockClothDevice() {
        super("cloth_device", Material.field_151580_n, PropertyEnum.func_177709_a("type", (Class)BlockTypes_ClothDevice.class), ItemBlockClothDevice.class, new Object[] { IEProperties.FACING_ALL, IEProperties.BOOLEANS[0], IOBJModelCallback.PROPERTY, CapabilityShader.BLOCKSTATE_PROPERTY, IEProperties.CONNECTIONS });
        this.func_149711_c(0.8f);
        this.setHasColours();
        this.setMetaLightOpacity(BlockTypes_ClothDevice.BALLOON.getMeta(), 0);
        this.setMetaLightOpacity(BlockTypes_ClothDevice.STRIPCURTAIN.getMeta(), 0);
        this.setMetaLightOpacity(BlockTypes_ClothDevice.SHADER_BANNER.getMeta(), 0);
        this.setMetaBlockLayer(BlockTypes_ClothDevice.BALLOON.getMeta(), BlockRenderLayer.SOLID, BlockRenderLayer.TRANSLUCENT);
        this.setNotNormalBlock(BlockTypes_ClothDevice.BALLOON.getMeta());
        this.setNotNormalBlock(BlockTypes_ClothDevice.STRIPCURTAIN.getMeta());
        this.setNotNormalBlock(BlockTypes_ClothDevice.SHADER_BANNER.getMeta());
        this.setMetaHidden(BlockTypes_ClothDevice.SHADER_BANNER.getMeta());
    }
    
    @SideOnly(Side.CLIENT)
    public int getRenderColor(final IBlockState state) {
        return 16777215;
    }
    
    public void func_190948_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag tooltipFlag) {
        if (ItemNBTHelper.hasKey(stack, "colour")) {
            final String hexCol = Integer.toHexString(ItemNBTHelper.getInt(stack, "colour"));
            tooltip.add(I18n.func_74837_a("desc.immersiveengineering.info.colour", new Object[] { "<hexcol=" + hexCol + ":#" + hexCol + ">" }));
        }
    }
    
    @Override
    public boolean useCustomStateMapper() {
        return true;
    }
    
    @Override
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        if (meta == 2) {
            return "stripcurtain";
        }
        return null;
    }
    
    public void func_180658_a(final World worldIn, final BlockPos pos, final Entity entityIn, final float fallDistance) {
        entityIn.func_180430_e(fallDistance, 0.0f);
    }
    
    @Override
    public IBlockState getExtendedState(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        state = super.getExtendedState(state, world, pos);
        if (state instanceof IExtendedBlockState) {
            IExtendedBlockState ext = (IExtendedBlockState)state;
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileEntityImmersiveConnectable) {
                ext = ext.withProperty((IUnlistedProperty)IEProperties.CONNECTIONS, (Object)((TileEntityImmersiveConnectable)te).genConnBlockstate());
            }
            state = (IBlockState)ext;
        }
        return state;
    }
    
    @Override
    public boolean allowHammerHarvest(final IBlockState state) {
        return true;
    }
    
    @Override
    public TileEntity createBasicTE(final World world, final BlockTypes_ClothDevice type) {
        switch (type) {
            case CUSHION: {
                return null;
            }
            case BALLOON: {
                return new TileEntityBalloon();
            }
            case STRIPCURTAIN: {
                return new TileEntityStripCurtain();
            }
            case SHADER_BANNER: {
                return new TileEntityShaderBanner();
            }
            default: {
                return null;
            }
        }
    }
}
