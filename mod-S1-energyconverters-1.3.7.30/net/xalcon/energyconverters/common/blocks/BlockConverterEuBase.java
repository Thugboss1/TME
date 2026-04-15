// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public abstract class BlockConverterEuBase extends BlockBase
{
    public static final PropertyEnum TYPE;
    
    public BlockConverterEuBase(final Material material, final String name) {
        super(material, name);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumTypeVoltage t : EnumTypeVoltage.values()) {
            list.add((Object)new ItemStack((Block)this, 1, t.getMeta()));
        }
    }
    
    @Override
    public Item createItemBlock() {
        return (Item)new ItemBlockEnumMeta(this, EnumTypeVoltage.values()).setRegistryName(this.getRegistryName());
    }
    
    @Override
    public void registerItemModel(final Item item) {
        for (final EnumTypeVoltage t : EnumTypeVoltage.values()) {
            ModelLoader.setCustomModelResourceLocation(item, t.getMeta(), new ModelResourceLocation(this.getRegistryName(), "tier=" + t.func_176610_l()));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockConverterEuBase.TYPE, (Comparable)EnumTypeVoltage.values()[meta]);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(Item.func_150898_a((Block)this), 1, this.func_176201_c(world.func_180495_p(pos)));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumTypeVoltage)state.func_177229_b((IProperty)BlockConverterEuBase.TYPE)).getMeta();
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockConverterEuBase.TYPE });
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("tier", (Class)EnumTypeVoltage.class);
    }
}
