// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import forestry.core.CreativeTabForestry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public class BlockResourceStorage extends Block implements IItemModelRegister, IBlockWithMeta
{
    public static final PropertyEnum<EnumResourceType> STORAGE_RESOURCES;
    
    public BlockResourceStorage() {
        super(Material.field_151573_f);
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149647_a(CreativeTabForestry.tabForestry);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockResourceStorage.STORAGE_RESOURCES, (Comparable)EnumResourceType.APATITE));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockResourceStorage.STORAGE_RESOURCES });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumResourceType)state.func_177229_b((IProperty)BlockResourceStorage.STORAGE_RESOURCES)).getMeta();
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockResourceStorage.STORAGE_RESOURCES, (Comparable)EnumResourceType.VALUES[meta]);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumResourceType resourceType : EnumResourceType.VALUES) {
            list.add((Object)this.get(resourceType));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final EnumResourceType resourceType : EnumResourceType.VALUES) {
            manager.registerItemModel(item, resourceType.getMeta(), "storage/" + resourceType.func_176610_l());
        }
    }
    
    public ItemStack get(final EnumResourceType type) {
        return new ItemStack((Block)this, 1, type.getMeta());
    }
    
    public String getNameFromMeta(final int meta) {
        final EnumResourceType resourceType = (EnumResourceType)this.func_176203_a(meta).func_177229_b((IProperty)BlockResourceStorage.STORAGE_RESOURCES);
        return resourceType.func_176610_l();
    }
    
    static {
        STORAGE_RESOURCES = PropertyEnum.func_177709_a("resource", (Class)EnumResourceType.class);
    }
}
