// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;

public class Gas
{
    private final String name;
    private String unlocalizedName;
    private Fluid fluid;
    private ResourceLocation iconLocation;
    private TextureAtlasSprite sprite;
    private boolean visible;
    private boolean from_fluid;
    private int tint;
    
    public Gas(final String s, final String icon) {
        this(s, new ResourceLocation(icon));
    }
    
    public Gas(final String s, final ResourceLocation icon) {
        this.visible = true;
        this.from_fluid = false;
        this.tint = 16777215;
        this.name = s;
        this.unlocalizedName = s;
        this.iconLocation = icon;
    }
    
    public Gas(final String s, final int t) {
        this(s, "mekanism:blocks/liquid/liquid");
        this.setTint(t);
    }
    
    public Gas(final Fluid f) {
        this.visible = true;
        this.from_fluid = false;
        this.tint = 16777215;
        final String name = f.getName();
        this.name = name;
        this.unlocalizedName = name;
        this.iconLocation = f.getStill();
        this.fluid = f;
        this.from_fluid = true;
        this.setTint(f.getColor() & 0xFFFFFF);
    }
    
    public static Gas readFromNBT(final NBTTagCompound nbtTags) {
        if (nbtTags == null || nbtTags.func_82582_d()) {
            return null;
        }
        return GasRegistry.getGas(nbtTags.func_74779_i("gasName"));
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public Gas setVisible(final boolean v) {
        this.visible = v;
        return this;
    }
    
    @Deprecated
    public String getUnlocalizedName() {
        return this.getTranslationKey();
    }
    
    @Deprecated
    public Gas setUnlocalizedName(final String s) {
        return this.setTranslationKey(s);
    }
    
    public String getTranslationKey() {
        return "gas." + this.unlocalizedName;
    }
    
    public Gas setTranslationKey(final String s) {
        this.unlocalizedName = s;
        return this;
    }
    
    public String getLocalizedName() {
        return I18n.func_74838_a(this.getTranslationKey());
    }
    
    public ResourceLocation getIcon() {
        if (this.from_fluid) {
            return this.getFluid().getStill();
        }
        return this.iconLocation;
    }
    
    public TextureAtlasSprite getSprite() {
        final TextureMap texMap = Minecraft.func_71410_x().func_147117_R();
        if (this.from_fluid) {
            return texMap.func_110572_b(this.fluid.getStill().toString());
        }
        if (this.sprite == null) {
            this.sprite = texMap.func_110572_b(this.getIcon().toString());
        }
        return this.sprite;
    }
    
    TextureAtlasSprite getSpriteRaw() {
        return this.sprite;
    }
    
    public Gas registerIcon(final TextureMap map) {
        map.func_174942_a(this.iconLocation);
        this.from_fluid = false;
        return this;
    }
    
    public Gas updateIcon(final TextureMap map) {
        final TextureAtlasSprite tex = map.getTextureExtry(this.iconLocation.toString());
        if (tex != null) {
            this.sprite = tex;
        }
        return this;
    }
    
    public int getID() {
        return GasRegistry.getGasID(this);
    }
    
    public NBTTagCompound write(final NBTTagCompound nbtTags) {
        nbtTags.func_74778_a("gasName", this.getName());
        return nbtTags;
    }
    
    public boolean hasFluid() {
        return this.fluid != null;
    }
    
    public Fluid getFluid() {
        return this.fluid;
    }
    
    public Gas registerFluid(final String name) {
        if (this.fluid == null) {
            if (FluidRegistry.getFluid(name) == null) {
                int tint = this.getTint();
                if ((tint & 0xFF000000) == 0x0) {
                    tint |= 0xFF000000;
                }
                FluidRegistry.registerFluid(this.fluid = new Fluid(name, this.getIcon(), this.getIcon(), tint));
            }
            else {
                this.fluid = FluidRegistry.getFluid(name);
            }
        }
        return this;
    }
    
    public Gas registerFluid() {
        return this.registerFluid(this.getName());
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public int getTint() {
        return this.tint;
    }
    
    public void setTint(final int tint) {
        this.tint = tint;
    }
}
