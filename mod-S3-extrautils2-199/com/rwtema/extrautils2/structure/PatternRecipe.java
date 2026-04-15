// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.structure;

import com.google.common.collect.Lists;
import net.minecraft.world.WorldType;
import net.minecraft.util.EnumFacing;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.utils.blockaccess.CompatBlockAccess;
import net.minecraft.util.math.Vec3i;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import org.apache.commons.lang3.Validate;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.utils.datastructures.ItemRef;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.ArrayList;

public class PatternRecipe
{
    public static ArrayList<PatternRecipe> recipeList;
    public final List<BlockPos> toRender;
    public final HashMap<BlockPos, IBlockState> posMap;
    public final Set<ItemRef> items;
    public final IBlockAccess blockAccess;
    public BlockPos min;
    public BlockPos max;
    public BlockPos mid;
    public IBlockState[][][] states;
    public List<ItemStack> stacks;
    
    public PatternRecipe(final String[][] stateStrings, final Map<Character, Object> mapKey, final List<ItemStack> stacks) {
        this.stacks = new ArrayList<ItemStack>();
        final int len_y = stateStrings.length;
        final int len_x = stateStrings[0].length;
        final int len_z = stateStrings[0][0].length();
        this.min = null;
        this.max = null;
        this.states = new IBlockState[len_y][len_x][len_z];
        this.items = new HashSet<ItemRef>();
        this.toRender = new ArrayList<BlockPos>();
        this.posMap = new HashMap<BlockPos, IBlockState>();
        for (int y = 0; y < stateStrings.length; ++y) {
            Validate.isTrue(stateStrings[y].length == len_x);
            final String[] stateY = stateStrings[y];
            for (int x = 0; x < stateY.length; ++x) {
                final String s = stateY[x];
                Validate.isTrue(s.length() == len_z);
                final char[] chars = s.toCharArray();
                for (int z = 0; z < chars.length; ++z) {
                    final Object o = mapKey.get(chars[z]);
                    if (o != null) {
                        IBlockState state;
                        if (o instanceof IBlockState) {
                            state = (IBlockState)o;
                        }
                        else {
                            if (!(o instanceof Block)) {
                                throw new RuntimeException("Object not recognized" + o);
                            }
                            state = ((Block)o).func_176223_P();
                        }
                        final BlockPos pos = new BlockPos(x, 128 + y, z);
                        this.posMap.put(pos, state);
                        if (state.func_177230_c() != Blocks.field_150350_a && state.func_177230_c() != Blocks.field_180401_cv) {
                            if (this.min == null) {
                                this.min = pos;
                                this.max = pos;
                            }
                            else {
                                this.min = new BlockPos(Math.min(this.min.func_177958_n(), pos.func_177958_n()), Math.min(this.min.func_177956_o(), pos.func_177956_o()), Math.min(this.min.func_177952_p(), pos.func_177952_p()));
                                this.max = new BlockPos(Math.max(this.max.func_177958_n(), pos.func_177958_n()), Math.max(this.max.func_177956_o(), pos.func_177956_o()), Math.max(this.max.func_177952_p(), pos.func_177952_p()));
                            }
                            this.toRender.add(pos);
                            final Block block = state.func_177230_c();
                            final Item itemDropped = Item.func_150898_a(block);
                            if (itemDropped != StackHelper.nullItem()) {
                                this.items.add(ItemRef.wrap(new ItemStack(itemDropped, 1, block.func_180651_a(state))));
                            }
                        }
                    }
                }
            }
        }
        this.mid = this.min.func_177971_a((Vec3i)this.max);
        this.mid = new BlockPos(this.mid.func_177958_n() / 2, this.mid.func_177956_o() / 2, this.mid.func_177952_p() / 2);
        this.stacks = stacks;
        this.blockAccess = (IBlockAccess)new CompatBlockAccess() {
            @Nullable
            public TileEntity func_175625_s(@Nonnull final BlockPos pos) {
                return null;
            }
            
            public int func_175626_b(@Nonnull final BlockPos pos, final int lightValue) {
                int j = 15;
                if (j < lightValue) {
                    j = lightValue;
                }
                return 0xF00000 | j << 4;
            }
            
            @Nonnull
            public IBlockState func_180495_p(@Nonnull final BlockPos pos) {
                return PatternRecipe.this.posMap.getOrDefault(pos, BlockStates.AIR);
            }
            
            public boolean func_175623_d(@Nonnull final BlockPos pos) {
                final IBlockState blockState = this.func_180495_p(pos);
                return blockState == BlockStates.AIR || blockState.func_177230_c().isAir(blockState, (IBlockAccess)this, pos);
            }
            
            @Nonnull
            public Biome func_180494_b(@Nonnull final BlockPos pos) {
                return Biomes.field_76772_c;
            }
            
            @Override
            public boolean extendedLevelsInChunkCache() {
                return false;
            }
            
            public int func_175627_a(@Nonnull final BlockPos pos, @Nonnull final EnumFacing direction) {
                return 0;
            }
            
            @Nonnull
            public WorldType func_175624_G() {
                return WorldType.field_77138_c;
            }
            
            public boolean isSideSolid(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side, final boolean _default) {
                return this.func_180495_p(pos).isSideSolid((IBlockAccess)this, pos, side);
            }
        };
    }
    
    public static void register(final String[][] stateStrings, final Map<Character, Object> mapKey, final ItemStack... stacks) {
        final PatternRecipe patternRecipe = new PatternRecipe(stateStrings, mapKey, Lists.newArrayList((Object[])stacks));
        PatternRecipe.recipeList.add(patternRecipe);
    }
    
    static {
        PatternRecipe.recipeList = new ArrayList<PatternRecipe>();
    }
}
