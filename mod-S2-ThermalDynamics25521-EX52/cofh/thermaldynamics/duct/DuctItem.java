// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import cofh.thermaldynamics.render.TextureOverlay;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class DuctItem extends Duct
{
    public static final String PATHWEIGHT_NBT = "DenseType";
    public static final byte PATHWEIGHT_DENSE = 1;
    public static final byte PATHWEIGHT_VACUUM = 2;
    public TextureAtlasSprite iconBaseTextureVacuum;
    public TextureAtlasSprite iconBaseTextureDense;
    
    public DuctItem(final int id, final boolean opaque, final int pathWeight, final int type, final String name, final Type ductType, final IDuctFactory factory, final String baseTexture, final String connectionTexture, final String fluidTexture, final int fluidTransparency, final String frameTexture, final String frameFluidTexture, final int frameFluidTransparency) {
        super(id, opaque, pathWeight, type, name, ductType, factory, baseTexture, connectionTexture, fluidTexture, fluidTransparency, frameTexture, frameFluidTexture, frameFluidTransparency);
    }
    
    @Override
    public void registerIcons(final TextureMap textureMap) {
        super.registerIcons(textureMap);
        this.iconBaseTextureVacuum = TextureOverlay.generateBaseTexture(textureMap, this.baseTexture, this.opaque ? null : "trans", "vacuum");
        this.iconBaseTextureDense = TextureOverlay.generateBaseTexture(textureMap, this.baseTexture, this.opaque ? null : "trans", "dense");
    }
    
    @Override
    public TextureAtlasSprite getBaseTexture(final ItemStack itemStack) {
        if (itemStack.func_77978_p() != null) {
            final byte b = itemStack.func_77978_p().func_74771_c("DenseType");
            if (b == 1) {
                return this.iconBaseTextureDense;
            }
            if (b == 2) {
                return this.iconBaseTextureVacuum;
            }
        }
        return super.getBaseTexture(itemStack);
    }
    
    public ItemStack getDenseItemStack() {
        final ItemStack item = this.itemStack.func_77946_l();
        item.func_77982_d(new NBTTagCompound());
        item.func_77978_p().func_74774_a("DenseType", (byte)1);
        return item;
    }
    
    public ItemStack getVacuumItemStack() {
        final ItemStack item = this.itemStack.func_77946_l();
        item.func_77982_d(new NBTTagCompound());
        item.func_77978_p().func_74774_a("DenseType", (byte)2);
        return item;
    }
}
