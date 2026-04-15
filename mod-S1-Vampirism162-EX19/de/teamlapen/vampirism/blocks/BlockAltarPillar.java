// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.init.Blocks;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockAltarPillar extends VampirismBlock
{
    public static final PropertyEnum<EnumPillarType> typeProperty;
    private static final String name = "altar_pillar";
    
    public BlockAltarPillar() {
        super("altar_pillar", Material.field_151576_e);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(0.9f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockAltarPillar.typeProperty, (Comparable)EnumPillarType.NONE));
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        list.add(new ItemStack(Item.func_150898_a((Block)this), 1));
        final EnumPillarType type = (EnumPillarType)state.func_177229_b((IProperty)BlockAltarPillar.typeProperty);
        if (type != EnumPillarType.NONE) {
            list.add(new ItemStack(Item.func_150898_a(type.fillerBlock), 1));
        }
        return list;
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumPillarType)state.func_177229_b((IProperty)BlockAltarPillar.typeProperty)).meta;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockAltarPillar.typeProperty, (Comparable)EnumPillarType.byMetadata(meta));
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final EnumPillarType type = (EnumPillarType)state.func_177229_b((IProperty)BlockAltarPillar.typeProperty);
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (type != EnumPillarType.NONE && heldItem.func_190926_b()) {
            if (!playerIn.field_71075_bZ.field_75098_d) {
                playerIn.func_184201_a((hand == EnumHand.MAIN_HAND) ? EntityEquipmentSlot.MAINHAND : EntityEquipmentSlot.OFFHAND, new ItemStack(Item.func_150898_a(type.fillerBlock)));
            }
            worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockAltarPillar.typeProperty, (Comparable)EnumPillarType.NONE));
            return true;
        }
        if (type == EnumPillarType.NONE && !heldItem.func_190926_b()) {
            final ItemStack stack = heldItem;
            for (final EnumPillarType t : EnumPillarType.values()) {
                if (stack.func_77973_b().equals(Item.func_150898_a(t.fillerBlock))) {
                    if (!playerIn.field_71075_bZ.field_75098_d) {
                        stack.func_190918_g(1);
                    }
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BlockAltarPillar.typeProperty, (Comparable)t));
                    return true;
                }
            }
        }
        return false;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockAltarPillar.typeProperty });
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("type", (Class)EnumPillarType.class);
    }
    
    public enum EnumPillarType implements IStringSerializable
    {
        NONE(0, "none", 0.0f, Blocks.field_150350_a), 
        STONE(1, "stone", 1.0f, Blocks.field_150417_aV), 
        IRON(2, "iron", 2.0f, Blocks.field_150339_S), 
        GOLD(3, "gold", 3.0f, Blocks.field_150340_R), 
        BONE(4, "bone", 1.5f, Blocks.field_189880_di), 
        ENDBRICK(5, "end", 1.5f, Blocks.field_185772_cY);
        
        private static final EnumPillarType[] METADATA_LOOKUP;
        public final String name;
        public final Block fillerBlock;
        public final int meta;
        private final float value;
        
        public static EnumPillarType byMetadata(int metadata) {
            if (metadata < 0 || metadata >= EnumPillarType.METADATA_LOOKUP.length) {
                metadata = 0;
            }
            return EnumPillarType.METADATA_LOOKUP[metadata];
        }
        
        private EnumPillarType(final int meta, final String name, final float value, final Block fillerBlock) {
            this.meta = meta;
            this.name = name;
            this.fillerBlock = fillerBlock;
            this.value = value;
        }
        
        public String func_176610_l() {
            return this.name;
        }
        
        public float getValue() {
            return this.value;
        }
        
        static {
            METADATA_LOOKUP = new EnumPillarType[values().length];
            for (final EnumPillarType type : values()) {
                EnumPillarType.METADATA_LOOKUP[type.meta] = type;
            }
        }
    }
}
