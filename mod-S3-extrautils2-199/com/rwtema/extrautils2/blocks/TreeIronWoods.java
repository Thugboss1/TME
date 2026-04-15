// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraft.block.BlockFire;
import net.minecraft.block.material.Material;
import javax.annotation.Nullable;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.utils.Lang;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.conditions.RandomChance;
import net.minecraft.world.storage.loot.functions.SetMetadata;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.block.Block;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootTableList;
import com.rwtema.extrautils2.eventhandlers.DropsHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.crafting.FurnaceRecipes;
import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;

public class TreeIronWoods extends XUTree
{
    public static final PropertyEnumSimple<TreeType> TREE_TYPE;
    public static final int ENCOURAGABILITY = 15;
    
    public TreeIronWoods() {
        super("ironwood", (Map<Map<IProperty<?>, Comparable<?>>, TreeModel>)ImmutableMap.of((Object)ImmutableMap.of((Object)TreeIronWoods.TREE_TYPE, (Object)TreeType.RAW), (Object)new TreeModelTex("tree/iron_wood_raw"), (Object)ImmutableMap.of((Object)TreeIronWoods.TREE_TYPE, (Object)TreeType.BURNT), (Object)new TreeModelTex("tree/iron_wood_burnt")));
    }
    
    public IBlockState convert(final IBlockState base, final XUBlock other) {
        IBlockState result = other.func_176223_P();
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : base.func_177228_b().entrySet()) {
            final IProperty key = entry.getKey();
            final Comparable value = entry.getValue();
            if (result.func_177228_b().containsKey((Object)key)) {
                result = result.func_177226_a(key, value);
            }
        }
        return result;
    }
    
    @Override
    public void addRecipes() {
        super.addRecipes();
        FurnaceRecipes.func_77602_a().func_151396_a((Item)((TreeBlocks)this.value).planks.itemBlock, new ItemStack(Items.field_191525_da, 1), 0.0f);
        final XUTreeSapling sapling = ((TreeBlocks)this.value).sapling;
        final int metaFromState = sapling.func_176201_c(sapling.func_176223_P().func_177226_a((IProperty)TreeIronWoods.TREE_TYPE, (Comparable)TreeType.RAW));
        DropsHandler.lootDrops.put((Object)LootTableList.field_186425_g, (Object)new LootPool(new LootEntry[] { (LootEntry)new LootEntryItem(Item.func_150898_a((Block)sapling), 1, 0, new LootFunction[] { (LootFunction)new SetMetadata(new LootCondition[0], new RandomValueRange((float)metaFromState, (float)metaFromState)) }, new LootCondition[] { (LootCondition)new RandomChance(0.1f) }, "ferrousjuniperSapling") }, new LootCondition[0], new RandomValueRange(0.0f, 3.0f), new RandomValueRange(0.0f, 0.0f), "xuLootDropOfEvil"));
    }
    
    @Override
    protected XUBlockStateCreator.Builder getBuilder(final XUBlock block) {
        return new XUBlockStateCreator.Builder(block).addDropProperties((IProperty)TreeIronWoods.TREE_TYPE);
    }
    
    @Override
    public XUTreePlanks getXuTreePlanks() {
        return new XUTreePlanks();
    }
    
    @Override
    public XUTreeSapling getXuTreeSapling() {
        return new XUTreeSapling() {
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                switch ((TreeType)this.xuBlockState.getStateFromItemStack(stack).func_177229_b((IProperty)TreeIronWoods.TREE_TYPE)) {
                    case RAW: {
                        tooltip.add(Lang.translate("A strange and weak sapling."));
                        break;
                    }
                    case BURNT: {
                        tooltip.add(Lang.translate("It's dead."));
                        break;
                    }
                }
            }
            
            @Override
            public void generateTree(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    return;
                }
                super.generateTree(worldIn, pos, state, rand);
            }
            
            @Override
            protected void tryGrow(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    return;
                }
                super.tryGrow(worldIn, pos, state, rand);
            }
            
            @Override
            public void grow(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    return;
                }
                super.grow(worldIn, pos, state, rand);
            }
            
            @Override
            public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    this.func_176226_b(worldIn, pos, state, 0);
                    worldIn.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 3);
                }
                else {
                    super.func_180650_b(worldIn, pos, state, rand);
                }
            }
            
            @Override
            public void func_176474_b(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    return;
                }
                super.func_176474_b(worldIn, rand, pos, state);
            }
            
            @Override
            public boolean func_180670_a(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
                return state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) != TreeType.BURNT && super.func_180670_a(worldIn, rand, pos, state);
            }
            
            @Override
            public boolean func_176473_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean isClient) {
                return state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) != TreeType.BURNT && super.func_176473_a(worldIn, pos, state, isClient);
            }
        };
    }
    
    @Override
    public XUTreeLog getXuTreeLog() {
        return new XUTreeLog() {
            {
                this.func_149675_a(true);
                this.func_149711_c(0.5f);
            }
            
            public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                super.func_180650_b(worldIn, pos, state, rand);
                TreeIronWoods.this.performUpdate(worldIn, pos, state, rand);
            }
            
            @Nonnull
            @Override
            public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) != TreeType.RAW) {
                    return super.getDrops(world, pos, state, fortune);
                }
                final Random r = (world instanceof World) ? ((World)world).field_73012_v : XURandom.rand;
                final int i = r.nextInt(100);
                if (i == 0) {
                    return super.getDrops(world, pos, state, fortune);
                }
                return ((TreeBlocks)TreeIronWoods.this.value).planks.getDrops(world, pos, ((TreeBlocks)TreeIronWoods.this.value).planks.func_176223_P().func_177226_a((IProperty)TreeIronWoods.TREE_TYPE, (Comparable)TreeType.RAW), fortune);
            }
            
            public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
                return 0;
            }
            
            @Override
            public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
                if (neighborBlock == Blocks.field_150480_ab) {}
            }
            
            public boolean isFlammable(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing face) {
                return world.func_180495_p(pos).func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.RAW;
            }
            
            public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
                return 15;
            }
            
            public boolean isFireSource(@Nonnull final World world, final BlockPos pos, final EnumFacing side) {
                return world.func_180495_p(pos).func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.RAW;
            }
        };
    }
    
    public void addIronInformation(final ItemStack stack, final EntityPlayer player, final List<String> tooltip, final boolean advanced) {
    }
    
    @Override
    public XUTreeLeaves getXuTreeLeaves() {
        return new XUTreeLeaves() {
            {
                this.func_149675_a(true);
            }
            
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                TreeIronWoods.this.addIronInformation(stack, playerIn, tooltip, advanced);
            }
            
            @Override
            protected ItemStack getAppleDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state, final Random rand, final int fortune, final int chance) {
                if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
                    return new ItemStack(Items.field_151065_br);
                }
                return super.getAppleDrop(world, pos, state, rand, fortune, chance);
            }
            
            @Override
            public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
                super.func_180650_b(worldIn, pos, state, rand);
                TreeIronWoods.this.performUpdate(worldIn, pos, state, rand);
            }
            
            public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
                final IBlockState blockState = world.func_180495_p(pos);
                return (blockState.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT && false) ? 1 : 0;
            }
            
            public boolean isFlammable(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final EnumFacing face) {
                final IBlockState blockState = world.func_180495_p(pos);
                return true;
            }
            
            public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
                final IBlockState blockState = world.func_180495_p(pos);
                return (blockState.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) ? 0 : 15;
            }
            
            public boolean isFireSource(@Nonnull final World world, final BlockPos pos, final EnumFacing side) {
                return true;
            }
            
            public void func_176199_a(final World worldIn, final BlockPos pos, final Entity entityIn) {
                final IBlockState blockState = worldIn.func_180495_p(pos);
                if (blockState.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT && !entityIn.func_70045_F() && entityIn instanceof EntityLivingBase && !EnchantmentHelper.func_189869_j((EntityLivingBase)entityIn)) {
                    entityIn.func_70015_d(1);
                    entityIn.func_70097_a(DamageSource.field_190095_e, 1.0f);
                }
                super.func_176199_a(worldIn, pos, entityIn);
            }
        };
    }
    
    @Override
    public int getHeight(final World worldIn, final Random rand, final IBlockState state, final BlockPos pos) {
        return 5;
    }
    
    @Override
    protected int getLeavesColour(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT) {
            return -1;
        }
        return super.getLeavesColour(state, worldIn, pos, tintIndex);
    }
    
    private void performUpdate(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (state.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.RAW) {
            for (final EnumFacing facing : EnumFacing.values()) {
                final IBlockState fireState = worldIn.func_180495_p(pos.func_177972_a(facing));
                if (fireState.func_177230_c() == Blocks.field_150480_ab || fireState.func_185904_a() == Material.field_151581_o || (fireState.func_177230_c() == ((TreeBlocks)this.value).leaves && fireState.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.BURNT)) {
                    for (final EnumFacing enumFacing : EnumFacing.values()) {
                        final BlockPos offset = pos.func_177972_a(enumFacing);
                        final IBlockState blockState = worldIn.func_180495_p(offset);
                        if (blockState.func_177230_c() == Blocks.field_150480_ab || blockState.func_177230_c().isAir(blockState, (IBlockAccess)worldIn, offset)) {
                            worldIn.func_180501_a(offset, Blocks.field_150480_ab.func_176223_P().func_177226_a((IProperty)BlockFire.field_176543_a, (Comparable)0), 3);
                        }
                        else if (blockState.func_177228_b().containsKey((Object)TreeIronWoods.TREE_TYPE)) {
                            for (final EnumFacing enumFacing2 : EnumFacing.values()) {
                                if (!rand.nextBoolean()) {
                                    final BlockPos offset2 = pos.func_177972_a(enumFacing2);
                                    final IBlockState blockState2 = worldIn.func_180495_p(offset2);
                                    if (blockState2.func_177230_c() == Blocks.field_150480_ab || blockState2.func_177230_c().isAir(blockState2, (IBlockAccess)worldIn, offset2) || blockState2.func_177230_c().func_176200_f((IBlockAccess)worldIn, offset2)) {
                                        worldIn.func_180501_a(offset2, Blocks.field_150480_ab.func_176223_P().func_177226_a((IProperty)BlockFire.field_176543_a, (Comparable)0), 3);
                                    }
                                }
                            }
                        }
                    }
                    worldIn.func_175656_a(pos, state.func_177226_a((IProperty)TreeIronWoods.TREE_TYPE, (Comparable)TreeType.BURNT));
                    for (final EnumFacing enumFacing : EnumFacing.values()) {
                        if (!rand.nextBoolean()) {
                            final BlockPos offset = pos.func_177972_a(enumFacing);
                            final IBlockState offsetBlockState = worldIn.func_180495_p(offset);
                            if (offsetBlockState.func_177228_b().containsKey((Object)TreeIronWoods.TREE_TYPE) && offsetBlockState.func_177229_b((IProperty)TreeIronWoods.TREE_TYPE) == TreeType.RAW) {
                                worldIn.func_175656_a(offset, offsetBlockState.func_177226_a((IProperty)TreeIronWoods.TREE_TYPE, (Comparable)TreeType.BURNT));
                            }
                        }
                    }
                    return;
                }
            }
        }
    }
    
    static {
        TREE_TYPE = new PropertyEnumSimple<TreeType>(TreeType.class);
    }
    
    public enum TreeType
    {
        RAW, 
        BURNT;
    }
}
