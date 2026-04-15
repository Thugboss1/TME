// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.SoundType;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import java.util.ArrayList;
import java.util.HashMap;
import com.google.common.collect.Sets;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.EnumPushReaction;
import java.util.Map;
import net.minecraft.util.BlockRenderLayer;
import java.util.Set;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;

public class BlockIEBase<E extends Enum<E> & IBlockEnum> extends Block implements IEBlockInterfaces.IIEMetaBlock
{
    protected static IProperty[] tempProperties;
    protected static IUnlistedProperty[] tempUnlistedProperties;
    public final String name;
    public final PropertyEnum<E> property;
    public final IProperty[] additionalProperties;
    public final IUnlistedProperty[] additionalUnlistedProperties;
    public final E[] enumValues;
    boolean[] isMetaHidden;
    boolean[] hasFlavour;
    protected Set<BlockRenderLayer> renderLayers;
    protected Set<BlockRenderLayer>[] metaRenderLayers;
    protected Map<Integer, Integer> metaLightOpacities;
    protected Map<Integer, Float> metaHardness;
    protected Map<Integer, Integer> metaResistances;
    protected EnumPushReaction[] metaMobilityFlags;
    protected boolean[] canHammerHarvest;
    protected boolean[] metaNotNormalBlock;
    private boolean opaqueCube;
    
    public BlockIEBase(final String name, final Material material, final PropertyEnum<E> mainProperty, final Class<? extends ItemBlockIEBase> itemBlock, final Object... additionalProperties) {
        super(setTempProperties(material, mainProperty, additionalProperties));
        this.renderLayers = Sets.newHashSet((Object[])new BlockRenderLayer[] { BlockRenderLayer.SOLID });
        this.metaLightOpacities = new HashMap<Integer, Integer>();
        this.metaHardness = new HashMap<Integer, Float>();
        this.metaResistances = new HashMap<Integer, Integer>();
        this.opaqueCube = false;
        this.name = name;
        this.property = mainProperty;
        this.enumValues = mainProperty.func_177699_b().getEnumConstants();
        this.isMetaHidden = new boolean[this.enumValues.length];
        this.hasFlavour = new boolean[this.enumValues.length];
        this.metaRenderLayers = new Set[this.enumValues.length];
        this.canHammerHarvest = new boolean[this.enumValues.length];
        this.metaMobilityFlags = new EnumPushReaction[this.enumValues.length];
        final ArrayList<IProperty> propList = new ArrayList<IProperty>();
        final ArrayList<IUnlistedProperty> unlistedPropList = new ArrayList<IUnlistedProperty>();
        for (final Object o : additionalProperties) {
            if (o instanceof IProperty) {
                propList.add((IProperty)o);
            }
            if (o instanceof IProperty[]) {
                for (final IProperty p : (IProperty[])o) {
                    propList.add(p);
                }
            }
            if (o instanceof IUnlistedProperty) {
                unlistedPropList.add((IUnlistedProperty)o);
            }
            if (o instanceof IUnlistedProperty[]) {
                for (final IUnlistedProperty p2 : (IUnlistedProperty[])o) {
                    unlistedPropList.add(p2);
                }
            }
        }
        this.additionalProperties = propList.toArray(new IProperty[propList.size()]);
        this.additionalUnlistedProperties = unlistedPropList.toArray(new IUnlistedProperty[unlistedPropList.size()]);
        this.func_180632_j(this.getInitDefaultState());
        final String registryName = this.createRegistryName();
        this.func_149663_c(registryName.replace(':', '.'));
        this.func_149647_a(ImmersiveEngineering.creativeTab);
        this.adjustSound();
        IEContent.registeredIEBlocks.add(this);
        try {
            IEContent.registeredIEItems.add((Item)itemBlock.getConstructor(Block.class).newInstance(this));
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.field_149786_r = 255;
    }
    
    public String getIEBlockName() {
        return this.name;
    }
    
    public Enum[] getMetaEnums() {
        return this.enumValues;
    }
    
    public IBlockState getInventoryState(final int meta) {
        return this.func_176203_a(meta);
    }
    
    public PropertyEnum<E> getMetaProperty() {
        return this.property;
    }
    
    public boolean useCustomStateMapper() {
        return false;
    }
    
    public String getCustomStateMapping(final int meta, final boolean itemBlock) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public StateMapperBase getCustomMapper() {
        return null;
    }
    
    public boolean appendPropertiesToState() {
        return true;
    }
    
    public String getTranslationKey(final ItemStack stack) {
        final String subName = ((Enum)this.func_176203_a(stack.func_77952_i()).func_177229_b((IProperty)this.property)).toString().toLowerCase(Locale.US);
        return super.func_149739_a() + "." + subName;
    }
    
    protected static Material setTempProperties(final Material material, final PropertyEnum<?> property, final Object... additionalProperties) {
        final ArrayList<IProperty> propList = new ArrayList<IProperty>();
        final ArrayList<IUnlistedProperty> unlistedPropList = new ArrayList<IUnlistedProperty>();
        propList.add((IProperty)property);
        for (final Object o : additionalProperties) {
            if (o instanceof IProperty) {
                propList.add((IProperty)o);
            }
            if (o instanceof IProperty[]) {
                for (final IProperty p : (IProperty[])o) {
                    propList.add(p);
                }
            }
            if (o instanceof IUnlistedProperty) {
                unlistedPropList.add((IUnlistedProperty)o);
            }
            if (o instanceof IUnlistedProperty[]) {
                for (final IUnlistedProperty p2 : (IUnlistedProperty[])o) {
                    unlistedPropList.add(p2);
                }
            }
        }
        BlockIEBase.tempProperties = propList.toArray(new IProperty[propList.size()]);
        BlockIEBase.tempUnlistedProperties = unlistedPropList.toArray(new IUnlistedProperty[unlistedPropList.size()]);
        return material;
    }
    
    protected static Object[] combineProperties(final Object[] currentProperties, final Object... addedProperties) {
        final Object[] array = new Object[currentProperties.length + addedProperties.length];
        for (int i = 0; i < currentProperties.length; ++i) {
            array[i] = currentProperties[i];
        }
        for (int i = 0; i < addedProperties.length; ++i) {
            array[currentProperties.length + i] = addedProperties[i];
        }
        return array;
    }
    
    public BlockIEBase setMetaHidden(final int... meta) {
        for (final int i : meta) {
            if (i >= 0 && i < this.isMetaHidden.length) {
                this.isMetaHidden[i] = true;
            }
        }
        return this;
    }
    
    public BlockIEBase setMetaUnhidden(final int... meta) {
        for (final int i : meta) {
            if (i >= 0 && i < this.isMetaHidden.length) {
                this.isMetaHidden[i] = false;
            }
        }
        return this;
    }
    
    public boolean isMetaHidden(final int meta) {
        return this.isMetaHidden[Math.max(0, Math.min(meta, this.isMetaHidden.length - 1))];
    }
    
    public BlockIEBase setHasFlavour(final int... meta) {
        if (meta == null || meta.length < 1) {
            for (int i = 0; i < this.hasFlavour.length; ++i) {
                this.hasFlavour[i] = true;
            }
        }
        else {
            for (final int j : meta) {
                if (j >= 0 && j < this.hasFlavour.length) {
                    this.hasFlavour[j] = false;
                }
            }
        }
        return this;
    }
    
    public boolean hasFlavour(final ItemStack stack) {
        return this.hasFlavour[Math.max(0, Math.min(stack.func_77952_i(), this.hasFlavour.length - 1))];
    }
    
    public BlockIEBase<E> setBlockLayer(final BlockRenderLayer... layer) {
        this.renderLayers = Sets.newHashSet((Object[])layer);
        return this;
    }
    
    public BlockIEBase<E> setMetaBlockLayer(final int meta, final BlockRenderLayer... layer) {
        this.metaRenderLayers[Math.max(0, Math.min(meta, this.metaRenderLayers.length - 1))] = Sets.newHashSet((Object[])layer);
        return this;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        final int meta = this.func_176201_c(state);
        if (meta >= 0 && meta < this.metaRenderLayers.length && this.metaRenderLayers[meta] != null) {
            return this.metaRenderLayers[meta].contains(layer);
        }
        return this.renderLayers.contains(layer);
    }
    
    public BlockIEBase<E> setMetaLightOpacity(final int meta, final int opacity) {
        this.metaLightOpacities.put(meta, opacity);
        return this;
    }
    
    public int getLightOpacity(final IBlockState state, final IBlockAccess w, final BlockPos pos) {
        final int meta = this.func_176201_c(state);
        if (this.metaLightOpacities.containsKey(meta)) {
            return this.metaLightOpacities.get(meta);
        }
        return super.getLightOpacity(state, w, pos);
    }
    
    public BlockIEBase<E> setMetaHardness(final int meta, final float hardness) {
        this.metaHardness.put(meta, hardness);
        return this;
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final int meta = this.func_176201_c(state);
        if (this.metaHardness.containsKey(meta)) {
            return this.metaHardness.get(meta);
        }
        return super.func_176195_g(state, world, pos);
    }
    
    public BlockIEBase<E> setMetaExplosionResistance(final int meta, final int resistance) {
        this.metaResistances.put(meta, resistance);
        return this;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final int meta = this.func_176201_c(world.func_180495_p(pos));
        if (this.metaResistances.containsKey(meta)) {
            return this.metaResistances.get(meta);
        }
        return super.getExplosionResistance(world, pos, exploder, explosion);
    }
    
    public BlockIEBase<E> setMetaMobilityFlag(final int meta, final EnumPushReaction flag) {
        this.metaMobilityFlags[meta] = flag;
        return this;
    }
    
    public EnumPushReaction func_149656_h(final IBlockState state) {
        final int meta = this.func_176201_c(state);
        if (this.metaMobilityFlags[meta] == null) {
            return EnumPushReaction.NORMAL;
        }
        return this.metaMobilityFlags[meta];
    }
    
    public BlockIEBase<E> setNotNormalBlock(final int meta) {
        if (this.metaNotNormalBlock == null) {
            this.metaNotNormalBlock = new boolean[this.enumValues.length];
        }
        this.metaNotNormalBlock[meta] = true;
        return this;
    }
    
    public BlockIEBase<E> setAllNotNormalBlock() {
        if (this.metaNotNormalBlock == null) {
            this.metaNotNormalBlock = new boolean[this.enumValues.length];
        }
        for (int i = 0; i < this.metaNotNormalBlock.length; ++i) {
            this.metaNotNormalBlock[i] = true;
        }
        return this;
    }
    
    protected boolean normalBlockCheck(final IBlockState state) {
        if (this.metaNotNormalBlock == null) {
            return true;
        }
        final int meta = this.func_176201_c(state);
        return meta < 0 || meta >= this.metaNotNormalBlock.length || !this.metaNotNormalBlock[meta];
    }
    
    public boolean func_149730_j(final IBlockState state) {
        return this.normalBlockCheck(state);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return this.normalBlockCheck(state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return this.normalBlockCheck(state);
    }
    
    public boolean func_176214_u(final IBlockState state) {
        if (this.metaNotNormalBlock == null) {
            return true;
        }
        int majority = 0;
        for (final boolean b : this.metaNotNormalBlock) {
            if (b) {
                ++majority;
            }
        }
        return majority < this.metaNotNormalBlock.length / 2;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.normalBlockCheck(state);
    }
    
    protected BlockStateContainer createNotTempBlockState() {
        final IProperty[] array = new IProperty[1 + this.additionalProperties.length];
        array[0] = (IProperty)this.property;
        for (int i = 0; i < this.additionalProperties.length; ++i) {
            array[1 + i] = this.additionalProperties[i];
        }
        if (this.additionalUnlistedProperties.length > 0) {
            return (BlockStateContainer)new ExtendedBlockState((Block)this, array, this.additionalUnlistedProperties);
        }
        return new BlockStateContainer((Block)this, array);
    }
    
    protected IBlockState getInitDefaultState() {
        IBlockState state = this.field_176227_L.func_177621_b().func_177226_a((IProperty)this.property, (Comparable)this.enumValues[0]);
        for (int i = 0; i < this.additionalProperties.length; ++i) {
            if (this.additionalProperties[i] != null && !this.additionalProperties[i].func_177700_c().isEmpty()) {
                state = this.applyProperty(state, (net.minecraft.block.properties.IProperty<Comparable>)this.additionalProperties[i], this.additionalProperties[i].func_177700_c().iterator().next());
            }
        }
        return state;
    }
    
    protected <V extends Comparable<V>> IBlockState applyProperty(final IBlockState in, final IProperty<V> prop, final Object val) {
        return in.func_177226_a((IProperty)prop, (Comparable)val);
    }
    
    public void onIEBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase placer, final ItemStack stack) {
    }
    
    public boolean canIEBlockBePlaced(final World world, final BlockPos pos, final IBlockState newState, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityPlayer player, final ItemStack stack) {
        return true;
    }
    
    protected BlockStateContainer func_180661_e() {
        if (this.property != null) {
            return this.createNotTempBlockState();
        }
        if (BlockIEBase.tempUnlistedProperties.length > 0) {
            return (BlockStateContainer)new ExtendedBlockState((Block)this, BlockIEBase.tempProperties, BlockIEBase.tempUnlistedProperties);
        }
        return new BlockStateContainer((Block)this, BlockIEBase.tempProperties);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    public int func_176201_c(final IBlockState state) {
        if (state == null || !this.equals(state.func_177230_c())) {
            return 0;
        }
        return ((IBlockEnum)state.func_177229_b((IProperty)this.property)).getMeta();
    }
    
    protected E fromMeta(int meta) {
        if (meta < 0 || meta >= this.enumValues.length) {
            meta = 0;
        }
        return this.enumValues[meta];
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.property, (Comparable)this.fromMeta(meta));
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final E type : this.enumValues) {
            if (type.listForCreative() && !this.isMetaHidden[type.getMeta()]) {
                list.add((Object)new ItemStack((Block)this, 1, type.getMeta()));
            }
        }
    }
    
    void adjustSound() {
        if (this.field_149764_J == Material.field_151574_g) {
            this.field_149762_H = SoundType.field_185858_k;
        }
        else if (this.field_149764_J == Material.field_151593_r || this.field_149764_J == Material.field_151580_n) {
            this.field_149762_H = SoundType.field_185854_g;
        }
        else if (this.field_149764_J == Material.field_151592_s || this.field_149764_J == Material.field_151588_w) {
            this.field_149762_H = SoundType.field_185853_f;
        }
        else if (this.field_149764_J == Material.field_151577_b || this.field_149764_J == Material.field_151590_u || this.field_149764_J == Material.field_151585_k || this.field_149764_J == Material.field_151582_l) {
            this.field_149762_H = SoundType.field_185850_c;
        }
        else if (this.field_149764_J == Material.field_151578_c) {
            this.field_149762_H = SoundType.field_185849_b;
        }
        else if (this.field_149764_J == Material.field_151573_f) {
            this.field_149762_H = SoundType.field_185852_e;
        }
        else if (this.field_149764_J == Material.field_151595_p) {
            this.field_149762_H = SoundType.field_185855_h;
        }
        else if (this.field_149764_J == Material.field_151597_y) {
            this.field_149762_H = SoundType.field_185856_i;
        }
        else if (this.field_149764_J == Material.field_151576_e) {
            this.field_149762_H = SoundType.field_185851_d;
        }
        else if (this.field_149764_J == Material.field_151575_d || this.field_149764_J == Material.field_151570_A) {
            this.field_149762_H = SoundType.field_185848_a;
        }
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int eventID, final int eventParam) {
        if (worldIn.field_72995_K && eventID == 255) {
            worldIn.func_184138_a(pos, state, state, 3);
            return true;
        }
        return super.func_189539_a(state, worldIn, pos, eventID, eventParam);
    }
    
    public BlockIEBase<E> setMetaHammerHarvest(final int meta) {
        this.canHammerHarvest[meta] = true;
        return this;
    }
    
    public BlockIEBase<E> setHammerHarvest() {
        for (int i = 0; i < this.metaNotNormalBlock.length; ++i) {
            this.canHammerHarvest[i] = true;
        }
        return this;
    }
    
    public boolean allowHammerHarvest(final IBlockState blockState) {
        final int meta = this.func_176201_c(blockState);
        return meta >= 0 && meta < this.canHammerHarvest.length && this.canHammerHarvest[meta];
    }
    
    public boolean allowWirecutterHarvest(final IBlockState blockState) {
        return false;
    }
    
    public boolean isOpaqueCube() {
        return this.opaqueCube;
    }
    
    public BlockIEBase<E> setOpaque(final boolean isOpaque) {
        this.opaqueCube = isOpaque;
        this.field_149787_q = isOpaque;
        return this;
    }
    
    public boolean isToolEffective(final String type, final IBlockState state) {
        return (this.allowHammerHarvest(state) && type.equals("IE_HAMMER")) || (this.allowWirecutterHarvest(state) && type.equals("IE_WIRECUTTER")) || super.isToolEffective(type, state);
    }
    
    public String createRegistryName() {
        return "immersiveengineering:" + this.name;
    }
    
    public abstract static class IELadderBlock<E extends Enum<E> & IBlockEnum> extends BlockIEBase<E>
    {
        public IELadderBlock(final String name, final Material material, final PropertyEnum<E> mainProperty, final Class<? extends ItemBlockIEBase> itemBlock, final Object... additionalProperties) {
            super(name, material, mainProperty, itemBlock, additionalProperties);
        }
        
        public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
            super.func_180634_a(worldIn, pos, state, entityIn);
            if (entityIn instanceof EntityLivingBase && !((EntityLivingBase)entityIn).func_70617_f_() && this.isLadder(state, (IBlockAccess)worldIn, pos, (EntityLivingBase)entityIn)) {
                final float f5 = 0.15f;
                if (entityIn.field_70159_w < -f5) {
                    entityIn.field_70159_w = -f5;
                }
                if (entityIn.field_70159_w > f5) {
                    entityIn.field_70159_w = f5;
                }
                if (entityIn.field_70179_y < -f5) {
                    entityIn.field_70179_y = -f5;
                }
                if (entityIn.field_70179_y > f5) {
                    entityIn.field_70179_y = f5;
                }
                entityIn.field_70143_R = 0.0f;
                if (entityIn.field_70181_x < -0.15) {
                    entityIn.field_70181_x = -0.15;
                }
                if (entityIn.field_70181_x < 0.0 && entityIn instanceof EntityPlayer && entityIn.func_70093_af()) {
                    entityIn.field_70181_x = 0.0;
                    return;
                }
                if (entityIn.field_70123_F) {
                    entityIn.field_70181_x = 0.2;
                }
            }
        }
    }
    
    public interface IBlockEnum extends IStringSerializable
    {
        int getMeta();
        
        boolean listForCreative();
    }
}
