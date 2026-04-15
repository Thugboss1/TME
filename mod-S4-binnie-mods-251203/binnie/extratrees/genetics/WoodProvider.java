// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics;

import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import com.google.common.base.Preconditions;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.FMLClientHandler;
import forestry.api.core.ITextureManager;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.IWoodProvider;

public class WoodProvider implements IWoodProvider
{
    private final IWoodType type;
    @SideOnly(Side.CLIENT)
    @Nullable
    private TextureAtlasSprite trunk;
    @SideOnly(Side.CLIENT)
    @Nullable
    private TextureAtlasSprite bark;
    
    public WoodProvider(final IWoodType type) {
        this.type = type;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites(final Item item, final ITextureManager manager) {
        final TextureMap textureMap = FMLClientHandler.instance().getClient().func_147117_R();
        this.trunk = textureMap.func_174942_a(new ResourceLocation(this.type.getHeartTexture()));
        this.bark = textureMap.func_174942_a(new ResourceLocation(this.type.getBarkTexture()));
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite(final boolean isTop) {
        if (isTop) {
            Preconditions.checkState(this.trunk != null, (Object)"sprites have not been registered");
            return this.trunk;
        }
        Preconditions.checkState(this.bark != null, (Object)"sprites have not been registered");
        return this.bark;
    }
    
    public ItemStack getWoodStack() {
        return TreeManager.woodAccess.getStack(this.type, WoodBlockKind.LOG, false);
    }
}
