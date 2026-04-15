// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import forestry.api.core.ITextureManager;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.IWoodProvider;

@Deprecated
public class WoodProviderVanilla implements IWoodProvider
{
    private final EnumVanillaWoodType woodType;
    private TextureAtlasSprite woodTop;
    private TextureAtlasSprite woodBark;
    
    public WoodProviderVanilla(final EnumVanillaWoodType woodType) {
        this.woodType = woodType;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final Item item, final ITextureManager manager) {
        String name = null;
        switch (this.woodType) {
            case OAK: {
                name = "oak";
                break;
            }
            case SPRUCE: {
                name = "spruce";
                break;
            }
            case BIRCH: {
                name = "birch";
                break;
            }
            case JUNGLE: {
                name = "jungle";
                break;
            }
            case ACACIA: {
                name = "acacia";
                break;
            }
            case DARK_OAK: {
                name = "big_oak";
                break;
            }
            default: {
                return;
            }
        }
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        this.woodTop = textureMap.func_174942_a(new ResourceLocation("minecraft", "blocks/log_" + name + "_top"));
        this.woodBark = textureMap.func_174942_a(new ResourceLocation("minecraft", "blocks/log_" + name));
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
