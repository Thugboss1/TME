// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.block;

import net.minecraft.item.EnumDyeColor;
import com.supermartijn642.core.ToolType;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import net.minecraft.item.ItemBlock;
import net.minecraft.nbt.NBTBase;
import java.util.List;
import java.util.Collection;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.util.function.ToIntFunction;
import net.minecraft.block.Block;

public class BaseBlock extends Block
{
    private final boolean saveTileData;
    private final ToIntFunction<IBlockState> lightLevel;
    
    public BaseBlock(final String registryName, final boolean saveTileData, final Properties properties) {
        super(properties.material, properties.mapColor);
        this.setRegistryName(registryName);
        this.func_149663_c(this.getRegistryName().func_110624_b() + "." + this.getRegistryName().func_110623_a());
        this.saveTileData = saveTileData;
        this.func_149672_a(properties.soundType);
        this.lightLevel = properties.lightLevel;
        this.func_149752_b(properties.resistance);
        this.func_149711_c(properties.hardness);
        this.func_149675_a(properties.ticksRandomly);
        this.setDefaultSlipperiness(properties.slipperiness);
        if (properties.harvestTool != null) {
            this.setHarvestLevel(properties.harvestTool.getName(), properties.harvestLevel);
        }
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        if (!this.saveTileData) {
            return;
        }
        NBTTagCompound tag = stack.func_77978_p();
        tag = ((tag == null) ? null : (tag.func_74764_b("tileData") ? tag.func_74775_l("tileData") : null));
        if (tag == null || tag.func_82582_d()) {
            return;
        }
        final TileEntity tile = worldIn.func_175625_s(pos);
        if (tile instanceof BaseTileEntity) {
            ((BaseTileEntity)tile).readData(tag);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        drops.addAll((Collection)this.getActualDrops(world, pos, state, fortune));
    }
    
    public List<ItemStack> getActualDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        super.getDrops((NonNullList)drops, world, pos, state, fortune);
        if (!this.saveTileData) {
            return (List<ItemStack>)drops;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof BaseTileEntity)) {
            return (List<ItemStack>)drops;
        }
        if (((BaseTileEntity)tile).destroyedByCreativePlayer) {
            return (List<ItemStack>)NonNullList.func_191196_a();
        }
        final NBTTagCompound tileTag = ((BaseTileEntity)tile).writeItemStackData();
        if (tileTag == null || tileTag.func_82582_d()) {
            return (List<ItemStack>)drops;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("tileData", (NBTBase)tileTag);
        for (final ItemStack stack : drops) {
            if (stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d() == this) {
                stack.func_77982_d(tag);
            }
        }
        return (List<ItemStack>)drops;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final ItemStack stack = super.getPickBlock(state, target, world, pos, player);
        if (!this.saveTileData) {
            return stack;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof BaseTileEntity)) {
            return stack;
        }
        final NBTTagCompound tileTag = ((BaseTileEntity)tile).writeItemStackData();
        if (tileTag == null || tileTag.func_82582_d()) {
            return stack;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74782_a("tileData", (NBTBase)tileTag);
        if (stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d() == this) {
            stack.func_77982_d(tag);
        }
        return stack;
    }
    
    public int func_149750_m(final IBlockState state) {
        return this.lightLevel.applyAsInt(state);
    }
    
    public static class Properties
    {
        private final Material material;
        private final MapColor mapColor;
        private SoundType soundType;
        private ToIntFunction<IBlockState> lightLevel;
        private float resistance;
        private float hardness;
        private boolean requiresTool;
        private boolean ticksRandomly;
        private float slipperiness;
        private float speedFactor;
        private float jumpFactor;
        private int harvestLevel;
        private ToolType harvestTool;
        private boolean variableOpacity;
        
        private Properties(final Material material, final MapColor color) {
            this.soundType = SoundType.field_185851_d;
            this.lightLevel = (state -> 0);
            this.slipperiness = 0.6f;
            this.speedFactor = 1.0f;
            this.jumpFactor = 1.0f;
            this.harvestLevel = -1;
            this.material = material;
            this.mapColor = color;
        }
        
        public static Properties create(final Material material, final MapColor color) {
            return new Properties(material, color);
        }
        
        public static Properties create(final Material material, final EnumDyeColor color) {
            return new Properties(material, MapColor.func_193558_a(color));
        }
        
        public static Properties create(final Material material) {
            return new Properties(material, material.func_151565_r());
        }
        
        public Properties harvestLevel(final int harvestLevel) {
            this.harvestLevel = harvestLevel;
            return this;
        }
        
        public Properties harvestTool(final ToolType harvestTool) {
            this.harvestTool = harvestTool;
            return this;
        }
        
        public int getHarvestLevel() {
            return this.harvestLevel;
        }
        
        public ToolType getHarvestTool() {
            return this.harvestTool;
        }
        
        public Properties slipperiness(final float slipperinessIn) {
            this.slipperiness = slipperinessIn;
            return this;
        }
        
        public Properties speedFactor(final float factor) {
            this.speedFactor = factor;
            return this;
        }
        
        public Properties jumpFactor(final float factor) {
            this.jumpFactor = factor;
            return this;
        }
        
        public Properties sound(final SoundType soundTypeIn) {
            this.soundType = soundTypeIn;
            return this;
        }
        
        public Properties setLightLevel(final ToIntFunction<IBlockState> stateLightFunction) {
            this.lightLevel = stateLightFunction;
            return this;
        }
        
        public Properties hardnessAndResistance(final float hardnessIn, final float resistanceIn) {
            this.hardness = hardnessIn;
            this.resistance = Math.max(0.0f, resistanceIn);
            return this;
        }
        
        public Properties zeroHardnessAndResistance() {
            return this.hardnessAndResistance(0.0f);
        }
        
        public Properties hardnessAndResistance(final float hardnessAndResistance) {
            this.hardnessAndResistance(hardnessAndResistance, hardnessAndResistance);
            return this;
        }
        
        public Properties tickRandomly() {
            this.ticksRandomly = true;
            return this;
        }
        
        public Properties setRequiresTool() {
            this.requiresTool = true;
            return this;
        }
    }
}
