// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import binnie.core.util.I18N;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.arboriculture.ITreeGenome;
import java.util.Collections;
import java.util.HashMap;
import forestry.api.genetics.IFruitFamily;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.arboriculture.IFruitProvider;

public class ETFruitProviderNone implements IFruitProvider
{
    protected final Map<ItemStack, Float> products;
    protected final IFruitFamily family;
    protected final String name;
    protected static final int RIPENING_PERIOD = 2;
    
    public ETFruitProviderNone(final String name, final IFruitFamily family) {
        this.name = name;
        this.family = family;
        this.products = new HashMap<ItemStack, Float>();
    }
    
    public void addDrop(final ItemStack product, final float chance) {
        this.products.put(product, chance);
    }
    
    public Map<ItemStack, Float> getSpecialty() {
        return Collections.emptyMap();
    }
    
    public int getDecorativeColor() {
        return 16777215;
    }
    
    public String getModID() {
        return "extratrees";
    }
    
    public int getColour(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        return 16777215;
    }
    
    public String getDescription() {
        return I18N.localise("extratrees.fruits." + this.name);
    }
    
    public String getName() {
        return this.name;
    }
    
    public IFruitFamily getFamily() {
        return this.family;
    }
    
    public int getRipeningPeriod() {
        return 2;
    }
    
    public Map<ItemStack, Float> getProducts() {
        return Collections.unmodifiableMap((Map<? extends ItemStack, ? extends Float>)this.products);
    }
    
    public boolean isFruitLeaf(final ITreeGenome genome, final World world, final BlockPos pos) {
        return false;
    }
    
    public NonNullList<ItemStack> getFruits(final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Nullable
    public String getModelName() {
        return null;
    }
    
    @Nullable
    public ResourceLocation getSprite(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        return null;
    }
    
    @Nullable
    public ResourceLocation getDecorativeSprite() {
        return null;
    }
    
    public boolean requiresFruitBlocks() {
        return false;
    }
    
    public boolean trySpawnFruitBlock(final ITreeGenome genome, final World world, final Random rand, final BlockPos pos) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites() {
    }
}
