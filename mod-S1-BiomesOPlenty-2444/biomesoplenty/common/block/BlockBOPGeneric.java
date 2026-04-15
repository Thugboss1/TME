// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraftforge.common.IPlantable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.HashSet;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.common.EnumPlantType;
import java.util.Set;
import net.minecraft.block.Block;

public class BlockBOPGeneric extends Block implements IBOPBlock, ISustainsPlantType
{
    public Set<EnumPlantType> plantTypesICanSustain;
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[0];
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return "";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPGeneric() {
        this(Material.field_151576_e, SoundType.field_185851_d);
    }
    
    public BlockBOPGeneric(final Material material, final SoundType soundType) {
        super(material);
        this.plantTypesICanSustain = new HashSet<EnumPlantType>();
        this.func_149711_c(1.0f);
        this.func_149672_a(soundType);
    }
    
    public BlockBOPGeneric addSupportedPlantType(final EnumPlantType... plantTypes) {
        for (final EnumPlantType plantType : plantTypes) {
            this.plantTypesICanSustain.add(plantType);
        }
        return this;
    }
    
    public boolean canSustainPlantType(final IBlockAccess world, final BlockPos pos, final EnumPlantType plantType) {
        return this.plantTypesICanSustain.contains(plantType);
    }
    
    public boolean canSustainPlant(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing direction, final IPlantable plantable) {
        return this.canSustainPlantType(world, pos, plantable.getPlantType(world, pos.func_177972_a(direction)));
    }
}
