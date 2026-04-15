// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import forestry.core.utils.Translator;
import java.util.Collections;
import java.util.Map;
import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.arboriculture.ITreeGenome;
import javax.annotation.Nullable;
import forestry.api.genetics.IFruitFamily;
import java.util.HashMap;
import forestry.api.arboriculture.IFruitProvider;

public class FruitProviderNone implements IFruitProvider
{
    private static final HashMap<String, OverlayType> overlayTypes;
    private final String unlocalizedDescription;
    private final IFruitFamily family;
    protected int ripeningPeriod;
    @Nullable
    private OverlayType overlay;
    
    public FruitProviderNone(final String unlocalizedDescription, final IFruitFamily family) {
        this.ripeningPeriod = 10;
        this.overlay = null;
        this.unlocalizedDescription = unlocalizedDescription;
        this.family = family;
    }
    
    public IFruitProvider setOverlay(final String ident) {
        this.overlay = FruitProviderNone.overlayTypes.get(ident);
        return this;
    }
    
    @Override
    public IFruitFamily getFamily() {
        return this.family;
    }
    
    @Override
    public NonNullList<ItemStack> getFruits(final ITreeGenome genome, final World world, final BlockPos pos, final int ripeningTime) {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public boolean requiresFruitBlocks() {
        return false;
    }
    
    @Override
    public boolean trySpawnFruitBlock(final ITreeGenome genome, final World world, final Random rand, final BlockPos pos) {
        return false;
    }
    
    @Override
    public int getColour(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        return 16777215;
    }
    
    @Override
    public int getDecorativeColor() {
        return 16777215;
    }
    
    @Override
    public boolean isFruitLeaf(final ITreeGenome genome, final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public int getRipeningPeriod() {
        return this.ripeningPeriod;
    }
    
    @Override
    public Map<ItemStack, Float> getProducts() {
        return Collections.emptyMap();
    }
    
    @Override
    public Map<ItemStack, Float> getSpecialty() {
        return Collections.emptyMap();
    }
    
    @Override
    public String getDescription() {
        return Translator.translateToLocal(this.unlocalizedDescription);
    }
    
    @Override
    public ResourceLocation getSprite(final ITreeGenome genome, final IBlockAccess world, final BlockPos pos, final int ripeningTime) {
        if (this.overlay != null) {
            return this.overlay.sprite;
        }
        return null;
    }
    
    @Override
    public ResourceLocation getDecorativeSprite() {
        if (this.overlay != null) {
            return this.overlay.sprite;
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
        if (this.overlay != null) {
            final TextureMap map = Minecraft.func_71410_x().func_147117_R();
            map.func_174942_a(this.overlay.sprite);
        }
    }
    
    @Nullable
    @Override
    public String getModelName() {
        return null;
    }
    
    @Override
    public String getModID() {
        return "forestry";
    }
    
    static {
        (overlayTypes = new HashMap<String, OverlayType>()).put("berries", new OverlayType("berries"));
        FruitProviderNone.overlayTypes.put("pomes", new OverlayType("pomes"));
        FruitProviderNone.overlayTypes.put("nuts", new OverlayType("nuts"));
        FruitProviderNone.overlayTypes.put("citrus", new OverlayType("citrus"));
        FruitProviderNone.overlayTypes.put("plums", new OverlayType("plums"));
    }
    
    private static class OverlayType
    {
        public final String ident;
        public final ResourceLocation sprite;
        
        public OverlayType(final String ident) {
            this.ident = ident;
            this.sprite = new ResourceLocation("forestry", "blocks/leaves/fruits." + ident);
        }
    }
}
