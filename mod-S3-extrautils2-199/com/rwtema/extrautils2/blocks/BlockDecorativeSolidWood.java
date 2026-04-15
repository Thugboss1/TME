// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.ResourceLocation;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.crafting.EnchantRecipe;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.compatibility.XUShapelessRecipe;
import com.rwtema.extrautils2.utils.helpers.OreDicHelper;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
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

public class BlockDecorativeSolidWood extends XUBlockConnectedTextureBase
{
    public static final PropertyEnumSimple<DecorStates> decor;
    
    public BlockDecorativeSolidWood() {
        super(Material.field_151575_d);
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
        return new XUBlockStateCreator(this, false, (IProperty<?>[])new IProperty[] { (IProperty)BlockDecorativeSolidWood.decor });
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return true;
    }
    
    @Override
    public ISolidWorldTexture getConnectedTexture(final IBlockState state, final EnumFacing side) {
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeSolidWood.decor)).tex;
    }
    
    public float getEnchantPowerBonus(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return 0.0f;
        }
        return ((DecorStates)state.func_177229_b((IProperty)BlockDecorativeSolidWood.decor)).enchantBonus;
    }
    
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        ((DecorStates)this.xuBlockState.getStateFromItemStack(stack).func_177229_b((IProperty)BlockDecorativeSolidWood.decor)).addInformation(stack, playerIn, tooltip, advanced);
    }
    
    static {
        decor = new PropertyEnumSimple<DecorStates>(DecorStates.class);
    }
    
    public enum DecorStates implements IItemStackMaker
    {
        magical_planks {
            {
                this.enchantBonus = 0.625f;
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("magic_wood_planks", this.newStack(4), BlockDecorativeSolidWood$DecorStates$1.magical_wood.newStack(1));
            }
        }, 
        magical_wood {
            {
                this.enchantBonus = 2.5f;
            }
            
            @Override
            public void addRecipes() {
                OreDictionary.registerOre("blockMagicalWood", this.newStack());
                OreDicHelper.extendVanillaOre("bookshelf", Blocks.field_150342_X);
                final ResourceLocation resourceLocation = CraftingHelper.createLocation("magic_wood");
                CraftingHelper.addRecipe((IRecipe)new EnchantRecipe(resourceLocation, (IRecipe)new XUShapelessRecipe(resourceLocation, this.newStack(1), new Object[] { "bookshelf", "ingotGold" }), 4, (List<List<ItemStack>>)ImmutableList.of((Object)OreDictionary.getOres("bookshelf"), (Object)OreDictionary.getOres("ingotGold")), null));
                if (XU2Entries.machineEntry.isActive()) {
                    XUMachineEnchanter.addRecipe((List<ItemStack>)OreDictionary.getOres("bookshelf"), 1, this.newStack(), 1, 64000, "gemLapis");
                }
            }
            
            @Override
            public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
                ItemStackHelper.addInfoWidth(tooltip, stack, Lang.translate("Boosts max level of enchanting tables by 2.5 levels"));
            }
        }, 
        diagonalwood {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("diagonal_wood", this.newStack(5), "SR", "RS", 'S', "stairWood", 'R', "plankWood");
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
            return XU2Entries.decorativeSolidWood.newStack(amount, BlockDecorativeSolidWood.decor, this);
        }
        
        public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public ISolidWorldTexture createTexture(final XUBlockConnectedTextureBase block) {
            return new ConnectedTexture(this.toString(), block.xuBlockState.defaultState.func_177226_a((IProperty)BlockDecorativeSolidWood.decor, (Comparable)this), block);
        }
        
        @Override
        public ItemStack newStack() {
            return this.newStack(1);
        }
    }
}
