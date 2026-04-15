// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Optional;
import vazkii.botania.api.item.IHornHarvestable;
import thaumcraft.api.crafting.IInfusionStabiliser;
import vazkii.botania.common.block.BlockModFlower;

@Optional.Interface(modid = "thaumcraft", iface = "thaumcraft.api.crafting.IInfusionStabiliser", striprefs = true)
public class BlockShinyFlower extends BlockModFlower implements IInfusionStabiliser, IHornHarvestable
{
    public BlockShinyFlower() {
        super("shinyFlower");
        this.func_149715_a(1.0f);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.shinyFlowers;
    }
    
    @Override
    public boolean func_176473_a(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean fuckifiknow) {
        return false;
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return ConfigHandler.enableThaumcraftStablizers;
    }
    
    public boolean canHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
        return false;
    }
    
    public boolean hasSpecialHornHarvest(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
        return false;
    }
    
    public void harvestByHorn(final World world, final BlockPos pos, final ItemStack stack, final EnumHornType hornType) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { this.func_176494_l() }).func_178441_a());
        ModelHandler.registerCustomItemblock((Block)this, EnumDyeColor.values().length, i -> "glimmering_flower_" + EnumDyeColor.func_176764_b(i).func_176610_l());
    }
}
