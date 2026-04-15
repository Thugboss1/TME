// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.item.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import thecodex6824.thaumicaugmentation.client.renderer.item.RenderItemBlockStarfieldGlass;
import thecodex6824.thaumicaugmentation.api.TAMaterials;
import net.minecraftforge.common.IRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import thecodex6824.thaumicaugmentation.api.block.property.IStarfieldGlassType;
import java.util.List;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.item.Item;
import thecodex6824.thaumicaugmentation.common.util.IModelProvider;
import net.minecraft.item.ItemMultiTexture;

public class ItemBlockStarfieldGlass extends ItemMultiTexture implements IModelProvider<Item>
{
    public ItemBlockStarfieldGlass() {
        super(TABlocks.STARFIELD_GLASS, (Block)null, (String[])IStarfieldGlassType.GLASS_TYPE.func_177700_c().stream().map((Function<? super Object, ?>)IStarfieldGlassType.GLASS_TYPE::func_177702_a).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()).toArray(new String[IStarfieldGlassType.GLASS_TYPE.func_177700_c().size()]));
    }
    
    public IRarity getForgeRarity(final ItemStack stack) {
        return TAMaterials.RARITY_ARCANE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        this.setTileEntityItemStackRenderer((TileEntityItemStackRenderer)new RenderItemBlockStarfieldGlass());
        for (final IStarfieldGlassType.GlassType type : IStarfieldGlassType.GlassType.values()) {
            ModelLoader.setCustomModelResourceLocation((Item)this, type.getMeta(), new ModelResourceLocation("ta_special:renderer_builtin:thaumicaugmentation:" + type.func_176610_l(), "inventory"));
        }
    }
}
