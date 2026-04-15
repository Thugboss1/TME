// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import vazkii.botania.api.corporea.IWrappedInventory;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import vazkii.botania.api.recipe.RecipeBrew;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import vazkii.botania.api.recipe.RecipePetals;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import vazkii.botania.api.lexicon.LexiconPage;

public interface IInternalMethodHandler
{
    LexiconPage textPage(final String p0);
    
    LexiconPage elfPaperTextPage(final String p0);
    
    LexiconPage imagePage(final String p0, final String p1);
    
    LexiconPage craftingRecipesPage(final String p0, final List<ResourceLocation> p1);
    
    LexiconPage craftingRecipePage(final String p0, final ResourceLocation p1);
    
    LexiconPage petalRecipesPage(final String p0, final List<RecipePetals> p1);
    
    LexiconPage petalRecipePage(final String p0, final RecipePetals p1);
    
    LexiconPage runeRecipesPage(final String p0, final List<RecipeRuneAltar> p1);
    
    LexiconPage runeRecipePage(final String p0, final RecipeRuneAltar p1);
    
    LexiconPage manaInfusionRecipesPage(final String p0, final List<RecipeManaInfusion> p1);
    
    LexiconPage manaInfusionRecipePage(final String p0, final RecipeManaInfusion p1);
    
    LexiconPage elvenTradePage(final String p0, final List<RecipeElvenTrade> p1);
    
    LexiconPage elvenTradesPage(final String p0, final RecipeElvenTrade p1);
    
    LexiconPage brewPage(final String p0, final String p1, final RecipeBrew p2);
    
    LexiconPage multiblockPage(final String p0, final MultiblockSet p1);
    
    IManaNetwork getManaNetworkInstance();
    
    ItemStack getSubTileAsStack(final String p0);
    
    ItemStack getSubTileAsFloatingFlowerStack(final String p0);
    
    String getStackSubTileKey(final ItemStack p0);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getSubTileBlockModelForName(final String p0);
    
    @SideOnly(Side.CLIENT)
    ModelResourceLocation getSubTileItemModelForName(final String p0);
    
    boolean shouldForceCheck();
    
    int getPassiveFlowerDecay();
    
    IInventory getBaublesInventory(final EntityPlayer p0);
    
    IItemHandlerModifiable getBaublesInventoryWrapped(final EntityPlayer p0);
    
    void breakOnAllCursors(final EntityPlayer p0, final Item p1, final ItemStack p2, final BlockPos p3, final EnumFacing p4);
    
    boolean hasSolegnoliaAround(final Entity p0);
    
    @SideOnly(Side.CLIENT)
    void drawSimpleManaHUD(final int p0, final int p1, final int p2, final String p3, final ScaledResolution p4);
    
    @SideOnly(Side.CLIENT)
    void drawComplexManaHUD(final int p0, final int p1, final int p2, final String p3, final ScaledResolution p4, final ItemStack p5, final boolean p6);
    
    ItemStack getBindDisplayForFlowerType(final SubTileEntity p0);
    
    void renderLexiconText(final int p0, final int p1, final int p2, final int p3, final String p4);
    
    ResourceLocation getDefaultBossBarTexture();
    
    boolean isBuildcraftPipe(final TileEntity p0);
    
    void sparkleFX(final World p0, final double p1, final double p2, final double p3, final float p4, final float p5, final float p6, final float p7, final int p8);
    
    long getWorldElapsedTicks();
    
    boolean isBotaniaFlower(final World p0, final BlockPos p1);
    
    void sendBaubleUpdatePacket(final EntityPlayer p0, final int p1);
    
    List<IWrappedInventory> wrapInventory(final List<InvWithLocation> p0);
}
