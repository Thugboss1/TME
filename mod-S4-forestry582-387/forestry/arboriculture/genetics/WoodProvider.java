// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import forestry.api.core.ITextureManager;
import net.minecraft.item.Item;
import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.IWoodProvider;

@Deprecated
public class WoodProvider implements IWoodProvider
{
    private final String name;
    private final EnumForestryWoodType woodType;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite woodTop;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite woodBark;
    
    public WoodProvider(final EnumForestryWoodType woodType) {
        this.name = woodType.toString().toLowerCase(Locale.ENGLISH);
        this.woodType = woodType;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final Item item, final ITextureManager manager) {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        this.woodTop = textureMap.func_174942_a(new ResourceLocation("forestry", "blocks/wood/heart." + this.name));
        this.woodBark = textureMap.func_174942_a(new ResourceLocation("forestry", "blocks/wood/bark." + this.name));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite(final boolean isTop) {
        if (isTop) {
            return this.woodTop;
        }
        return this.woodBark;
    }
    
    @Override
    public ItemStack getWoodStack() {
        return TreeManager.woodAccess.getStack(this.woodType, WoodBlockKind.LOG, false);
    }
}
