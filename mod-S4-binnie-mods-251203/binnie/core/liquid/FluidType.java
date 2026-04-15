// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import binnie.core.Binnie;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.util.I18N;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import java.awt.Color;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;

public class FluidType
{
    private ResourceLocation textureFlowing;
    private ResourceLocation textureStill;
    private int color;
    private int containerColor;
    private int transparency;
    private String unlocalizedName;
    private final String identifier;
    private ContainerShowHandler showHandler;
    private ContainerPlaceHandler placeHandler;
    private boolean flammable;
    private int flammability;
    
    public FluidType(final String identifier, final String unlocalizedName, final int color) {
        this.showHandler = (t -> true);
        this.placeHandler = (t -> true);
        this.flammable = false;
        this.flammability = 0;
        this.identifier = "binnie." + identifier;
        this.unlocalizedName = unlocalizedName.toLowerCase();
        this.color = color;
        this.containerColor = color;
        final ResourceLocation texture = new ResourceLocation("binniecore", "blocks/liquids/blank");
        this.textureFlowing = texture;
        this.textureStill = texture;
    }
    
    public FluidType setFlammable(final boolean flammable) {
        this.flammable = flammable;
        return this;
    }
    
    public FluidType setFlammability(final int flammability) {
        this.flammability = flammability;
        return this;
    }
    
    public Block makeBlock() {
        return (Block)new BlockBinnieFluid(this, this.flammability, this.flammable);
    }
    
    public final Color getParticleColor() {
        return new Color(this.color);
    }
    
    @Nullable
    public final Fluid getFluid() {
        return FluidRegistry.getFluid(this.identifier);
    }
    
    public FluidType setTextures(final ResourceLocation texture) {
        this.textureFlowing = texture;
        this.textureStill = texture;
        return this;
    }
    
    public FluidType setTextureFlowing(final ResourceLocation textureFlowing) {
        this.textureFlowing = textureFlowing;
        return this;
    }
    
    public ResourceLocation getFlowing() {
        return this.textureFlowing;
    }
    
    public FluidType setTextureStill(final ResourceLocation textureStill) {
        this.textureStill = textureStill;
        return this;
    }
    
    public ResourceLocation getStill() {
        return this.textureStill;
    }
    
    public String getDisplayName() {
        return I18N.localise(this.unlocalizedName);
    }
    
    public String getTranslationKey() {
        return this.unlocalizedName;
    }
    
    public FluidType setTranslationKey(final String unlocalizedName) {
        this.unlocalizedName = unlocalizedName;
        return this;
    }
    
    public String getIdentifier() {
        return this.identifier;
    }
    
    @Override
    public String toString() {
        return this.getDisplayName();
    }
    
    public FluidStack get(final int amount) {
        return Binnie.LIQUID.getFluidStack(this.getIdentifier(), amount);
    }
    
    public FluidStack get() {
        return this.get(1000);
    }
    
    public FluidType setColor(final int color) {
        this.color = color;
        return this;
    }
    
    public int getColor() {
        return this.color;
    }
    
    public FluidType setContainerColor(final int containerColor) {
        this.containerColor = containerColor;
        return this;
    }
    
    public int getContainerColor() {
        return this.containerColor;
    }
    
    public FluidType setTransparency(final double transparency) {
        this.transparency = (int)(Math.min(1.0, transparency + 0.3) * 255.0);
        return this;
    }
    
    public FluidType setTransparency(final int transparency) {
        this.transparency = transparency;
        return this;
    }
    
    public int getTransparency() {
        return this.transparency;
    }
    
    public FluidType setPlaceHandler(final ContainerPlaceHandler placeHandler) {
        this.placeHandler = placeHandler;
        return this;
    }
    
    public FluidType setShowHandler(final ContainerShowHandler showHandler) {
        this.showHandler = showHandler;
        return this;
    }
    
    public boolean canPlaceIn(final FluidContainerType type) {
        return this.placeHandler.canPlaceIn(type);
    }
    
    public boolean showInCreative(final FluidContainerType type) {
        return this.showHandler.showInCreative(type);
    }
    
    public FluidType getDefinition() {
        return this;
    }
    
    public interface ContainerPlaceHandler
    {
        boolean canPlaceIn(final FluidContainerType p0);
    }
    
    public interface ContainerShowHandler
    {
        boolean showInCreative(final FluidContainerType p0);
    }
}
