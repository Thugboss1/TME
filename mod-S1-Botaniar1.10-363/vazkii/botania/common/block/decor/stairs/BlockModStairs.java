// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.stairs;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.BlockStairs;

public class BlockModStairs extends BlockStairs implements ILexiconable, IModelRegister
{
    public BlockModStairs(final IBlockState state, final String name) {
        super(state);
        this.setRegistryName(new ResourceLocation("botania", name));
        this.func_149663_c(name);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.field_149783_u = true;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.decorativeBlocks;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)this), 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
