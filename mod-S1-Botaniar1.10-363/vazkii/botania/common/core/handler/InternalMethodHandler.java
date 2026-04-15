// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import vazkii.botania.api.corporea.ICorporeaSpark;
import java.util.Iterator;
import vazkii.botania.common.integration.corporea.WrappedIInventory;
import vazkii.botania.api.corporea.CorporeaHelper;
import java.util.ArrayList;
import vazkii.botania.api.corporea.IWrappedInventory;
import vazkii.botania.api.corporea.InvWithLocation;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import baubles.common.network.PacketSync;
import baubles.common.network.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.block.Block;
import vazkii.botania.api.subtile.ISpecialFlower;
import vazkii.botania.common.block.decor.BlockFloatingFlower;
import vazkii.botania.common.block.BlockModFlower;
import vazkii.botania.common.block.subtile.functional.SubTileSolegnolia;
import net.minecraft.entity.Entity;
import vazkii.botania.common.item.relic.ItemLokiRing;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.handler.BossBarHandler;
import vazkii.botania.common.Botania;
import net.minecraft.world.World;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.api.subtile.SubTileGenerating;
import vazkii.botania.api.subtile.SubTileEntity;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.items.IItemHandlerModifiable;
import baubles.api.BaublesApi;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.internal.IManaNetwork;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.lexicon.page.PageMultiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import vazkii.botania.common.lexicon.page.PageBrew;
import vazkii.botania.api.recipe.RecipeBrew;
import vazkii.botania.common.lexicon.page.PageElvenRecipe;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import vazkii.botania.common.lexicon.page.PageManaInfusionRecipe;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import vazkii.botania.common.lexicon.page.PageRuneRecipe;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import vazkii.botania.common.lexicon.page.PagePetalRecipe;
import vazkii.botania.api.recipe.RecipePetals;
import vazkii.botania.api.BotaniaAPIClient;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.common.lexicon.page.PageCraftingRecipe;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import vazkii.botania.common.lexicon.page.PageImage;
import vazkii.botania.common.lexicon.page.PageLoreText;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.internal.DummyMethodHandler;

public class InternalMethodHandler extends DummyMethodHandler
{
    @Override
    public LexiconPage textPage(final String key) {
        return new PageText(key);
    }
    
    @Override
    public LexiconPage elfPaperTextPage(final String key) {
        return new PageLoreText(key);
    }
    
    @Override
    public LexiconPage imagePage(final String key, final String resource) {
        return new PageImage(key, resource);
    }
    
    @Override
    public LexiconPage craftingRecipesPage(final String key, final List<ResourceLocation> recipes) {
        return new PageCraftingRecipe(key, recipes);
    }
    
    @Override
    public LexiconPage craftingRecipePage(final String key, final ResourceLocation recipe) {
        return new PageCraftingRecipe(key, recipe);
    }
    
    @Override
    public ModelResourceLocation getSubTileBlockModelForName(final String name) {
        return BotaniaAPIClient.getRegisteredSubtileBlockModels().get(name);
    }
    
    @Override
    public ModelResourceLocation getSubTileItemModelForName(final String name) {
        return BotaniaAPIClient.getRegisteredSubtileItemModels().get(name);
    }
    
    @Override
    public LexiconPage petalRecipesPage(final String key, final List<RecipePetals> recipes) {
        return new PagePetalRecipe<Object>(key, recipes);
    }
    
    @Override
    public LexiconPage petalRecipePage(final String key, final RecipePetals recipe) {
        return new PagePetalRecipe<Object>(key, recipe);
    }
    
    @Override
    public LexiconPage runeRecipesPage(final String key, final List<RecipeRuneAltar> recipes) {
        return new PageRuneRecipe(key, recipes);
    }
    
    @Override
    public LexiconPage runeRecipePage(final String key, final RecipeRuneAltar recipe) {
        return new PageRuneRecipe(key, recipe);
    }
    
    @Override
    public LexiconPage manaInfusionRecipesPage(final String key, final List<RecipeManaInfusion> recipes) {
        return new PageManaInfusionRecipe(key, recipes);
    }
    
    @Override
    public LexiconPage manaInfusionRecipePage(final String key, final RecipeManaInfusion recipe) {
        return new PageManaInfusionRecipe(key, recipe);
    }
    
    @Override
    public LexiconPage elvenTradePage(final String key, final List<RecipeElvenTrade> recipes) {
        return new PageElvenRecipe(key, recipes);
    }
    
    @Override
    public LexiconPage elvenTradesPage(final String key, final RecipeElvenTrade recipe) {
        return new PageElvenRecipe(key, recipe);
    }
    
    @Override
    public LexiconPage brewPage(final String key, final String bottomText, final RecipeBrew recipe) {
        return new PageBrew(recipe, key, bottomText);
    }
    
    @Override
    public LexiconPage multiblockPage(final String key, final MultiblockSet mb) {
        return new PageMultiblock(key, mb);
    }
    
    @Override
    public ItemStack getSubTileAsStack(final String subTile) {
        return ItemBlockSpecialFlower.ofType(subTile);
    }
    
    @Override
    public ItemStack getSubTileAsFloatingFlowerStack(final String subTile) {
        return ItemBlockSpecialFlower.ofType(new ItemStack(ModBlocks.floatingSpecialFlower), subTile);
    }
    
    @Override
    public String getStackSubTileKey(final ItemStack stack) {
        return ItemBlockSpecialFlower.getType(stack);
    }
    
    @Override
    public IManaNetwork getManaNetworkInstance() {
        return ManaNetworkHandler.instance;
    }
    
    @Override
    public IInventory getBaublesInventory(final EntityPlayer player) {
        return BaublesApi.getBaubles(player);
    }
    
    @Override
    public IItemHandlerModifiable getBaublesInventoryWrapped(final EntityPlayer player) {
        return (IItemHandlerModifiable)BaublesApi.getBaublesHandler(player);
    }
    
    @Override
    public void drawSimpleManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res) {
        HUDHandler.drawSimpleManaHUD(color, mana, maxMana, name, res);
    }
    
    @Override
    public void drawComplexManaHUD(final int color, final int mana, final int maxMana, final String name, final ScaledResolution res, final ItemStack bindDisplay, final boolean properlyBound) {
        HUDHandler.drawComplexManaHUD(color, mana, maxMana, name, res, bindDisplay, properlyBound);
    }
    
    @Override
    public ItemStack getBindDisplayForFlowerType(final SubTileEntity e) {
        return (e instanceof SubTileGenerating) ? new ItemStack(ModBlocks.spreader) : ((e instanceof SubTileFunctional) ? new ItemStack(ModBlocks.pool) : new ItemStack(ModItems.twigWand));
    }
    
    @Override
    public void renderLexiconText(final int x, final int y, final int width, final int height, final String unlocalizedText) {
        PageText.renderText(x, y, width, height, unlocalizedText);
    }
    
    @Override
    public void sparkleFX(final World world, final double x, final double y, final double z, final float r, final float g, final float b, final float size, final int m) {
        Botania.proxy.sparkleFX(x, y, z, r, g, b, size, m);
    }
    
    @Override
    public ResourceLocation getDefaultBossBarTexture() {
        return BossBarHandler.defaultBossBar;
    }
    
    @Override
    public boolean shouldForceCheck() {
        return ConfigHandler.flowerForceCheck;
    }
    
    @Override
    public int getPassiveFlowerDecay() {
        return 72000;
    }
    
    @Optional.Method(modid = "BuildCraft|Transport")
    @Override
    public boolean isBuildcraftPipe(final TileEntity tile) {
        return false;
    }
    
    @Override
    public void breakOnAllCursors(final EntityPlayer player, final Item item, final ItemStack stack, final BlockPos pos, final EnumFacing side) {
        ItemLokiRing.breakOnAllCursors(player, item, stack, pos, side);
    }
    
    @Override
    public boolean hasSolegnoliaAround(final Entity e) {
        return SubTileSolegnolia.hasSolegnoliaAround(e);
    }
    
    @Override
    public long getWorldElapsedTicks() {
        return Botania.proxy.getWorldElapsedTicks();
    }
    
    @Override
    public boolean isBotaniaFlower(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        return block instanceof BlockModFlower || block instanceof BlockFloatingFlower || block instanceof ISpecialFlower;
    }
    
    @Override
    public void sendBaubleUpdatePacket(final EntityPlayer player, final int slot) {
        if (player instanceof EntityPlayerMP) {
            PacketHandler.INSTANCE.sendTo((IMessage)new PacketSync(player, slot, BaublesApi.getBaublesHandler(player).getStackInSlot(slot)), (EntityPlayerMP)player);
        }
    }
    
    @Override
    public List<IWrappedInventory> wrapInventory(final List<InvWithLocation> inventories) {
        final List<IWrappedInventory> arrayList = new ArrayList<IWrappedInventory>();
        for (final InvWithLocation inv : inventories) {
            final ICorporeaSpark spark = CorporeaHelper.getSparkForInventory(inv);
            IWrappedInventory wrapped = null;
            if (wrapped == null) {
                wrapped = WrappedIInventory.wrap(inv, spark);
            }
            arrayList.add(wrapped);
        }
        return arrayList;
    }
}
