// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import vazkii.botania.api.corporea.IWrappedInventory;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.client.gui.ScaledResolution;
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

public class DummyMethodHandler implements IInternalMethodHandler
{
    @Override
    public LexiconPage textPage(final String key) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage elfPaperTextPage(final String key) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage imagePage(final String key, final String resource) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage craftingRecipesPage(final String key, final List<ResourceLocation> recipes) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage craftingRecipePage(final String key, final ResourceLocation recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage petalRecipesPage(final String key, final List<RecipePetals> recipes) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage petalRecipePage(final String key, final RecipePetals recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage runeRecipesPage(final String key, final List<RecipeRuneAltar> recipes) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage runeRecipePage(final String key, final RecipeRuneAltar recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage manaInfusionRecipesPage(final String key, final List<RecipeManaInfusion> recipes) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage manaInfusionRecipePage(final String key, final RecipeManaInfusion recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage elvenTradePage(final String key, final List<RecipeElvenTrade> recipes) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage elvenTradesPage(final String key, final RecipeElvenTrade recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage brewPage(final String key, final String bottomText, final RecipeBrew recipe) {
        return this.dummyPage(key);
    }
    
    @Override
    public LexiconPage multiblockPage(final String key, final MultiblockSet mb) {
        return this.dummyPage(key);
    }
    
    private LexiconPage dummyPage(final String key) {
        return new DummyPage(key);
    }
    
    @Override
    public ItemStack getSubTileAsStack(final String subTile) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getSubTileAsFloatingFlowerStack(final String subTile) {
        return this.getSubTileAsStack(subTile);
    }
    
    @Override
    public String getStackSubTileKey(final ItemStack stack) {
        return null;
    }
    
    @Override
    public ModelResourceLocation getSubTileBlockModelForName(final String name) {
        return new ModelResourceLocation("builtin/missing", "missing");
    }
    
    @Override
    public ModelResourceLocation getSubTileItemModelForName(final String name) {
        return new ModelResourceLocation("builtin/missing", "missing");
    }
    
    @Override
    public IManaNetwork getManaNetworkInstance() {
        return DummyManaNetwork.instance;
    }
    
    @Override
    public void drawSimpleManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res) {
    }
    
    @Override
    public void drawComplexManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res, final ItemStack bindDisplay, final boolean properlyBound) {
    }
    
    @Override
    public ItemStack getBindDisplayForFlowerType(final SubTileEntity e) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void renderLexiconText(final int x, final int y, final int width, final int height, final String unlocalizedText) {
    }
    
    @Override
    public void sparkleFX(final World world, final double x, final double y, final double z, final float r, final float g, final float b, final float size, final int m) {
    }
    
    @Override
    public IInventory getBaublesInventory(final EntityPlayer player) {
        return null;
    }
    
    @Override
    public IItemHandlerModifiable getBaublesInventoryWrapped(final EntityPlayer player) {
        return null;
    }
    
    @Override
    public boolean shouldForceCheck() {
        return true;
    }
    
    @Override
    public int getPassiveFlowerDecay() {
        return 0;
    }
    
    @Override
    public ResourceLocation getDefaultBossBarTexture() {
        return null;
    }
    
    @Override
    public boolean isBuildcraftPipe(final TileEntity tile) {
        return false;
    }
    
    @Override
    public void breakOnAllCursors(final EntityPlayer player, final Item item, final ItemStack stack, final BlockPos pos, final EnumFacing side) {
    }
    
    @Override
    public boolean hasSolegnoliaAround(final Entity e) {
        return false;
    }
    
    @Override
    public long getWorldElapsedTicks() {
        return 0L;
    }
    
    @Override
    public boolean isBotaniaFlower(final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public void sendBaubleUpdatePacket(final EntityPlayer player, final int slot) {
    }
    
    @Override
    public List<IWrappedInventory> wrapInventory(final List<InvWithLocation> inventories) {
        return null;
    }
}
