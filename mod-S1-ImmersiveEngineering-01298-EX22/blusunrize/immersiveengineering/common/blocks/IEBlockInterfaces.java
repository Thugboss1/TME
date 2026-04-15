// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.api.IEEnums;
import java.util.Collection;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.ArrayList;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.PropertyInteger;

public class IEBlockInterfaces
{
    public interface IAttachedIntegerProperies
    {
        String[] getIntPropertyNames();
        
        PropertyInteger getIntProperty(final String p0);
        
        int getIntPropertyValue(final String p0);
        
        default void setValue(final String name, final int value) {
        }
    }
    
    public interface IRedstoneOutput
    {
        default int getWeakRSOutput(final IBlockState state, final EnumFacing side) {
            return this.getStrongRSOutput(state, side);
        }
        
        int getStrongRSOutput(final IBlockState p0, final EnumFacing p1);
        
        boolean canConnectRedstone(final IBlockState p0, final EnumFacing p1);
    }
    
    public interface IDirectionalTile
    {
        EnumFacing getFacing();
        
        void setFacing(final EnumFacing p0);
        
        int getFacingLimitation();
        
        default EnumFacing getFacingForPlacement(final EntityLivingBase placer, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
            EnumFacing f = EnumFacing.DOWN;
            final int limit = this.getFacingLimitation();
            if (limit == 0) {
                f = side;
            }
            else if (limit == 1) {
                f = EnumFacing.func_190914_a(pos, placer);
            }
            else if (limit == 2) {
                f = EnumFacing.func_176733_a((double)placer.field_70177_z);
            }
            else if (limit == 3) {
                f = ((side != EnumFacing.DOWN && (side == EnumFacing.UP || hitY <= 0.5)) ? EnumFacing.UP : EnumFacing.DOWN);
            }
            else if (limit == 4) {
                f = EnumFacing.func_176733_a((double)placer.field_70177_z);
                if (f == EnumFacing.SOUTH || f == EnumFacing.WEST) {
                    f = f.func_176734_d();
                }
            }
            else if (limit == 5) {
                if (side.func_176740_k() != EnumFacing.Axis.Y) {
                    f = side.func_176734_d();
                }
                else {
                    final float xFromMid = hitX - 0.5f;
                    final float zFromMid = hitZ - 0.5f;
                    final float max = Math.max(Math.abs(xFromMid), Math.abs(zFromMid));
                    if (max == Math.abs(xFromMid)) {
                        f = ((xFromMid < 0.0f) ? EnumFacing.WEST : EnumFacing.EAST);
                    }
                    else {
                        f = ((zFromMid < 0.0f) ? EnumFacing.NORTH : EnumFacing.SOUTH);
                    }
                }
            }
            else if (limit == 6) {
                f = ((side.func_176740_k() != EnumFacing.Axis.Y) ? side.func_176734_d() : placer.func_174811_aO());
            }
            return this.mirrorFacingOnPlacement(placer) ? f.func_176734_d() : f;
        }
        
        boolean mirrorFacingOnPlacement(final EntityLivingBase p0);
        
        boolean canHammerRotate(final EnumFacing p0, final float p1, final float p2, final float p3, final EntityLivingBase p4);
        
        boolean canRotate(final EnumFacing p0);
        
        default void afterRotation(final EnumFacing oldDir, final EnumFacing newDir) {
        }
    }
    
    public interface ITileDrop
    {
        default ItemStack getTileDrop(@Nullable final EntityPlayer player, final IBlockState state) {
            final NonNullList<ItemStack> drops = this.getTileDrops(player, state);
            return (ItemStack)((drops.size() > 0) ? drops.get(0) : ItemStack.field_190927_a);
        }
        
        default NonNullList<ItemStack> getTileDrops(@Nullable final EntityPlayer player, final IBlockState state) {
            return (NonNullList<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])new ItemStack[] { this.getTileDrop(player, state) });
        }
        
        default ItemStack getPickBlock(@Nullable final EntityPlayer player, final IBlockState state, final RayTraceResult rayRes) {
            return this.getTileDrop(player, state);
        }
        
        void readOnPlacement(@Nullable final EntityLivingBase p0, final ItemStack p1);
        
        default boolean preventInventoryDrop() {
            return false;
        }
    }
    
    public interface IHasDummyBlocks extends IGeneralMultiblock
    {
        void placeDummies(final BlockPos p0, final IBlockState p1, final EnumFacing p2, final float p3, final float p4, final float p5);
        
        void breakDummies(final BlockPos p0, final IBlockState p1);
        
        boolean isDummy();
        
        default boolean isLogicDummy() {
            return this.isDummy();
        }
    }
    
    public interface IGuiTile
    {
        default boolean canOpenGui(final EntityPlayer player) {
            return this.canOpenGui();
        }
        
        boolean canOpenGui();
        
        int getGuiID();
        
        @Nullable
        TileEntity getGuiMaster();
        
        default void onGuiOpened(final EntityPlayer player, final boolean clientside) {
        }
    }
    
    public interface ICacheData
    {
        Object[] getCacheData();
    }
    
    public interface IPropertyPassthrough
    {
    }
    
    public interface INeighbourChangeTile
    {
        void onNeighborBlockChange(final BlockPos p0);
    }
    
    public interface IProcessTile
    {
        int[] getCurrentProcessesStep();
        
        int[] getCurrentProcessesMax();
    }
    
    public interface IDynamicTexture
    {
        @SideOnly(Side.CLIENT)
        HashMap<String, String> getTextureReplacements();
    }
    
    public interface IAdvancedHasObjProperty
    {
        OBJModel.OBJState getOBJState();
    }
    
    public interface IHasObjProperty
    {
        ArrayList<String> compileDisplayList();
    }
    
    public interface IGeneralMultiblock
    {
        boolean isLogicDummy();
    }
    
    public interface IAdvancedCollisionBounds extends IBlockBounds
    {
        List<AxisAlignedBB> getAdvancedColisionBounds();
    }
    
    public interface IBlockBounds
    {
        float[] getBlockBounds();
    }
    
    public interface IAdvancedSelectionBounds extends IBlockBounds
    {
        List<AxisAlignedBB> getAdvancedSelectionBounds();
        
        boolean isOverrideBox(final AxisAlignedBB p0, final EntityPlayer p1, final RayTraceResult p2, final ArrayList<AxisAlignedBB> p3);
    }
    
    public interface IFaceShape
    {
        BlockFaceShape getFaceShape(final EnumFacing p0);
    }
    
    public interface IMirrorAble extends IUsesBooleanProperty
    {
        boolean getIsMirrored();
    }
    
    public interface IUsesBooleanProperty
    {
        IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IUsesBooleanProperty> p0);
    }
    
    public interface IDualState extends IUsesBooleanProperty
    {
        boolean getIsSecondState();
    }
    
    public interface IActiveState extends IUsesBooleanProperty
    {
        boolean getIsActive();
    }
    
    public interface IPlacementInteraction
    {
        void onTilePlaced(final World p0, final BlockPos p1, final IBlockState p2, final EnumFacing p3, final float p4, final float p5, final float p6, final EntityLivingBase p7, final ItemStack p8);
    }
    
    public interface IHammerInteraction
    {
        boolean hammerUseSide(final EnumFacing p0, final EntityPlayer p1, final float p2, final float p3, final float p4);
    }
    
    public interface IPlayerInteraction
    {
        boolean interact(final EnumFacing p0, final EntityPlayer p1, final EnumHand p2, final ItemStack p3, final float p4, final float p5, final float p6);
    }
    
    public interface IEntityProof
    {
        boolean canEntityDestroy(final Entity p0);
    }
    
    public interface IAdditionalDrops
    {
        Collection<ItemStack> getExtraDrops(final EntityPlayer p0, final IBlockState p1);
    }
    
    public interface IConfigurableSides
    {
        IEEnums.SideConfig getSideConfig(final int p0);
        
        boolean toggleSide(final int p0, final EntityPlayer p1);
    }
    
    public interface IAdvancedDirectionalTile extends IDirectionalTile
    {
        void onDirectionalPlacement(final EnumFacing p0, final float p1, final float p2, final float p3, final EntityLivingBase p4);
    }
    
    public interface IColouredTile
    {
        int getRenderColour(final int p0);
    }
    
    public interface IColouredBlock
    {
        boolean hasCustomBlockColours();
        
        int getRenderColour(final IBlockState p0, @Nullable final IBlockAccess p1, @Nullable final BlockPos p2, final int p3);
    }
    
    public interface ILightValue
    {
        int getLightValue();
    }
    
    public interface IComparatorOverride
    {
        int getComparatorInputOverride();
    }
    
    public interface ISpawnInterdiction
    {
        double getInterdictionRangeSquared();
    }
    
    public interface ISoundTile
    {
        boolean shoudlPlaySound(final String p0);
    }
    
    public interface IBlockOverlayText
    {
        String[] getOverlayText(final EntityPlayer p0, final RayTraceResult p1, final boolean p2);
        
        boolean useNixieFont(final EntityPlayer p0, final RayTraceResult p1);
    }
    
    public interface IIEMetaBlock
    {
        String getIEBlockName();
        
        IProperty getMetaProperty();
        
        Enum[] getMetaEnums();
        
        IBlockState getInventoryState(final int p0);
        
        boolean useCustomStateMapper();
        
        String getCustomStateMapping(final int p0, final boolean p1);
        
        @SideOnly(Side.CLIENT)
        StateMapperBase getCustomMapper();
        
        boolean appendPropertiesToState();
    }
}
