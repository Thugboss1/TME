// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.api.resonator.IResonatorRecipe;
import java.util.Iterator;
import java.util.Collection;
import com.rwtema.extrautils2.tile.TileRainbowGenerator;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.crafting.ResonatorRecipe;
import net.minecraft.world.IBlockAccess;
import com.rwtema.extrautils2.textures.TextureLocation;
import com.rwtema.extrautils2.textures.TextureRandom;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.tile.TileResonator;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import com.rwtema.extrautils2.textures.ConnectedTexture;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.block.state.BlockStateContainer;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.rwtema.extrautils2.textures.ISolidWorldTexture;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.PropertyEnumSimple;
import com.rwtema.extrautils2.backend.XUBlockConnectedTextureBase;

public class BlockDecorativeSolid extends XUBlockConnectedTextureBase
{
    public static final PropertyEnumSimple<DecorStates> decor;
    
    public BlockDecorativeSolid() {
        super(Material.field_151576_e);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        for (final DecorStates decorState : DecorStates.values()) {
            decorState.tex = decorState.createTexture(this);
        }
    }
    
    @Nonnull
    @Override
    protected XUBlockStateCreator createBlockState() {
        return new XUBlockStateCreator(this, false, (IProperty<?>[])new IProperty[] { (IProperty)BlockDecorativeSolid.decor });
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    @Override
    public ISolidWorldTexture getConnectedTexture(final IBlockState state, final EnumFacing side) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeSolid.decor)).tex;
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return 0.0f;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeSolid.decor)).enchantBonus;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        ((DecorStates)this.xuBlockState.getStateFromItemStack(stack).func_177229_b((IProperty)BlockDecorativeSolid.decor)).addInformation(stack, playerIn, tooltip, advanced);
    }
    
    static {
        decor = new PropertyEnumSimple<DecorStates>(DecorStates.class);
    }
    
    public enum DecorStates implements IItemStackMaker
    {
        borderstone {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless(this.name(), this.newStack(4), "stone", "bricksStone", "stone", "bricksStone");
            }
        }, 
        stonecross {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless(this.name(), this.newStack(4), BlockDecorativeSolid$DecorStates$2.borderstone, BlockDecorativeSolid$DecorStates$2.borderstone, BlockDecorativeSolid$DecorStates$2.borderstone, BlockDecorativeSolid$DecorStates$2.borderstone);
            }
        }, 
        stoneslab {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("stoneslab", this.newStack(4), "SS", "SS", 'S', Blocks.field_150417_aV);
            }
        }, 
        stoneburnt {
            @Override
            public void addRecipes() {
                if (XU2Entries.resonator.enabled) {
                    TileResonator.register(BlockDecorativeSolid$DecorStates$4.stoneslab.newStack(1), this.newStack(1), 800);
                }
                else {
                    CraftingHelper.addShaped("stoneburnt", this.newStack(8), "SSS", "ScS", "SSS", 'S', BlockDecorativeSolid$DecorStates$4.stoneslab.newStack(1), 'c', Items.field_151044_h);
                }
            }
        }, 
        sandy_glass {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless(this.name(), this.newStack(4), "sand", "blockGlassColorless", "sand", "blockGlassColorless");
            }
        }, 
        truchet {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("truchet", this.newStack(4), BlockDecorativeSolid$DecorStates$6.stoneslab, BlockDecorativeSolid$DecorStates$6.borderstone, BlockDecorativeSolid$DecorStates$6.stoneslab, BlockDecorativeSolid$DecorStates$6.borderstone);
            }
            
            @Nonnull
            @SideOnly(Side.CLIENT)
            @Override
            public ISolidWorldTexture createTexture(final XUBlockConnectedTextureBase block) {
                return new TextureRandom("truchet") {
                    @Override
                    protected void assignBaseTextures() {
                        for (int i = 0; i < 6; ++i) {
                            this.baseTexture[i] = this.textures[0];
                        }
                    }
                };
            }
        }, 
        blue_quartz {
            @Override
            public void addRecipes() {
            }
            
            @Nonnull
            @SideOnly(Side.CLIENT)
            @Override
            public ISolidWorldTexture createTexture(final XUBlockConnectedTextureBase block) {
                return new TextureLocation("blue_quartz_thue_morse") {
                    @Override
                    protected void assignBaseTextures() {
                        for (int i = 0; i < 6; ++i) {
                            final int j = (i == 0 || i == 2 || i == 3) ? 2 : 0;
                            this.baseTexture[i] = this.textures[j % this.textures.length];
                        }
                    }
                    
                    @Override
                    protected int getRandomIndex(final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
                        int i = this.bitSumXor(pos.func_177958_n()) ^ this.bitSumXor(pos.func_177956_o()) ^ this.bitSumXor(pos.func_177952_p());
                        this.assignBaseTextures();
                        if (side == EnumFacing.DOWN || side == EnumFacing.NORTH || side == EnumFacing.SOUTH) {
                            i ^= 0x2;
                        }
                        return i & 0xFF;
                    }
                    
                    public int bitSumXor(int x) {
                        int t = 0;
                        while (x != 0) {
                            t ^= x;
                            x >>>= 1;
                        }
                        return t;
                    }
                };
            }
        }, 
        burnt_quartz {
            @Override
            public void addRecipes() {
                if (XU2Entries.resonator.enabled) {
                    TileResonator.register(new ItemStack(Blocks.field_150371_ca), this.newStack(1), 800);
                }
            }
        }, 
        rainbow {
            @Override
            public void addRecipes() {
                if (XU2Entries.resonator.enabled) {
                    TileResonator.register(new ResonatorRecipe(BlockDecorativeSolid$DecorStates$9.stoneburnt.newStack(1), this.newStack(1), 6400, false) {
                        @Override
                        public String getRequirementText() {
                            return Lang.translate("[Requires an active Rainbow Generator]");
                        }
                        
                        @Override
                        public boolean shouldProgress(final TileEntity resonator, final int frequency, final ItemStack input) {
                            final PowerManager.PowerFreq freq = PowerManager.instance.getPowerFreqRaw(frequency);
                            if (freq != null) {
                                final Collection<TileRainbowGenerator> s = freq.getSubTypes(TileRainbowGenerator.rainbowGenerators);
                                if (s != null) {
                                    for (final TileRainbowGenerator power : s) {
                                        if (power.providing) {
                                            return true;
                                        }
                                    }
                                }
                            }
                            return false;
                        }
                    });
                }
            }
        };
        
        @SideOnly(Side.CLIENT)
        public ISolidWorldTexture tex;
        public float enchantBonus;
        
        private DecorStates() {
            this.enchantBonus = 0.0f;
        }
        
        public abstract void addRecipes();
        
        @Override
        public ItemStack newStack(final int amount) {
            return XU2Entries.decorativeSolid.newStack(amount, BlockDecorativeSolid.decor, this);
        }
        
        public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public ISolidWorldTexture createTexture(final XUBlockConnectedTextureBase block) {
            return new ConnectedTexture(this.toString(), block.xuBlockState.defaultState.func_177226_a((IProperty)BlockDecorativeSolid.decor, (Comparable)this), block);
        }
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
    }
}
