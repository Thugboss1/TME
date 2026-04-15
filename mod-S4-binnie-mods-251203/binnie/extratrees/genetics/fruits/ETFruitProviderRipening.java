// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.arboriculture.ITreeGenome;
import java.awt.Color;
import forestry.api.genetics.IFruitFamily;
import javax.annotation.Nullable;

public class ETFruitProviderRipening extends ETFruitProviderNone
{
    private int ripeningPeriod;
    private int colourCallow;
    private int diffR;
    private int diffG;
    private int diffB;
    @Nullable
    private final FruitSprite sprite;
    
    public ETFruitProviderRipening(final String name, final IFruitFamily family, final FruitSprite sprite) {
        super(name, family);
        this.colourCallow = 16777215;
        this.sprite = sprite;
    }
    
    public ETFruitProviderRipening setColours(final Color ripe, final Color callow) {
        this.colourCallow = callow.getRGB();
        final int ripeRGB = ripe.getRGB();
        this.diffR = (ripeRGB >> 16 & 0xFF) - (this.colourCallow >> 16 & 0xFF);
        this.diffG = (ripeRGB >> 8 & 0xFF) - (this.colourCallow >> 8 & 0xFF);
        this.diffB = (ripeRGB & 0xFF) - (this.colourCallow & 0xFF);
        return this;
    }
    
    public ETFruitProviderRipening setRipeningPeriod(final int period) {
        this.ripeningPeriod = period;
        return this;
    }
    
    private float getRipeningStage(final int ripeningTime) {
        if (ripeningTime >= this.ripeningPeriod) {
            return 1.0f;
        }
        return ripeningTime / (float)this.ripeningPeriod;
    }
    
    @Override
    public int getRipeningPeriod() {
        return this.ripeningPeriod;
    }
    
    @Override
    public int getColour(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        final float stage = this.getRipeningStage(ripeningTime);
        return this.getColour(stage);
    }
    
    @Override
    public NonNullList<ItemStack> getFruits(final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        final NonNullList<ItemStack> product = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Map.Entry<ItemStack, Float> entry : this.products.entrySet()) {
            if (world.field_73012_v.nextFloat() <= entry.getValue()) {
                product.add((Object)entry.getKey().func_77946_l());
            }
        }
        return product;
    }
    
    private int getColour(final float stage) {
        final int r = (this.colourCallow >> 16 & 0xFF) + (int)(this.diffR * stage);
        final int g = (this.colourCallow >> 8 & 0xFF) + (int)(this.diffG * stage);
        final int b = (this.colourCallow & 0xFF) + (int)(this.diffB * stage);
        return (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    @Override
    public boolean isFruitLeaf(final ITreeGenome genome, final World world, final BlockPos pos) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
    }
    
    @Nullable
    @Override
    public ResourceLocation getSprite(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        if (this.sprite != null) {
            return this.sprite.getLocation();
        }
        return null;
    }
    
    @Nullable
    @Override
    public ResourceLocation getDecorativeSprite() {
        if (this.sprite != null) {
            return this.sprite.getLocation();
        }
        return null;
    }
    
    @Override
    public int getDecorativeColor() {
        return this.getColour(1.0f);
    }
}
