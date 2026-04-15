// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import de.teamlapen.lib.lib.item.ItemMetaBlock;
import net.minecraft.block.BlockBush;

public class VampirismFlower extends BlockBush implements ItemMetaBlock.IMetaItemName
{
    public static final PropertyEnum<EnumFlowerType> TYPE;
    private static final String regName = "vampirism_flower";
    
    public VampirismFlower() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)VampirismFlower.TYPE, (Comparable)EnumFlowerType.ORCHID));
        this.func_149647_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", "vampirism_flower");
        this.func_149663_c("vampirism");
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((EnumFlowerType)state.func_177229_b((IProperty)VampirismFlower.TYPE)).getMeta();
    }
    
    public String getItemstackName(final ItemStack stack) {
        return EnumFlowerType.getType(stack.func_77952_i()).getUnlocalizedName();
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFlowerType)state.func_177229_b((IProperty)VampirismFlower.TYPE)).getMeta();
    }
    
    public String getRegisteredName() {
        return "vampirism_flower";
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)VampirismFlower.TYPE, (Comparable)EnumFlowerType.getType(meta));
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final EnumFlowerType type : EnumFlowerType.values()) {
            list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)VampirismFlower.TYPE });
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)EnumFlowerType.class);
    }
    
    public enum EnumFlowerType implements IStringSerializable
    {
        ORCHID(0, "vampire_orchid", "vampire_orchid");
        
        private static final EnumFlowerType[] TYPE_FOR_META;
        private final int meta;
        private final String name;
        private final String unlocalizedName;
        
        public static EnumFlowerType getType(final int meta) {
            if (meta >= EnumFlowerType.TYPE_FOR_META.length) {
                return EnumFlowerType.TYPE_FOR_META[0];
            }
            return EnumFlowerType.TYPE_FOR_META[meta];
        }
        
        private EnumFlowerType(final int meta, final String name, final String unlocalizedName) {
            this.meta = meta;
            this.name = name;
            this.unlocalizedName = unlocalizedName;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }
        
        static {
            TYPE_FOR_META = new EnumFlowerType[values().length];
            for (final EnumFlowerType type : values()) {
                EnumFlowerType.TYPE_FOR_META[type.getMeta()] = type;
            }
        }
    }
}
