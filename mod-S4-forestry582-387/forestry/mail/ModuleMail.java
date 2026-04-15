// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import forestry.core.ISaveEventHandler;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.core.items.ItemRegistryCore;
import forestry.api.circuits.ICircuitLayout;
import forestry.core.circuits.ItemCircuitBoard;
import forestry.api.circuits.ICircuit;
import forestry.core.circuits.EnumCircuitBoardType;
import forestry.core.items.EnumElectronTube;
import net.minecraft.block.Block;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import forestry.mail.items.EnumStampDefinition;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import forestry.mail.network.PacketRegistryMail;
import forestry.core.network.IPacketRegistry;
import forestry.mail.triggers.MailTriggers;
import net.minecraftforge.common.MinecraftForge;
import forestry.core.config.Config;
import forestry.core.commands.SubCommand;
import forestry.mail.commands.CommandMail;
import forestry.core.ModuleCore;
import forestry.api.mail.IPostalCarrier;
import forestry.api.mail.EnumAddressee;
import forestry.api.mail.PostManager;
import com.google.common.base.Preconditions;
import forestry.mail.blocks.BlockRegistryMail;
import javax.annotation.Nullable;
import forestry.mail.items.ItemRegistryMail;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "mail", name = "Mail", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.mail.description")
public class ModuleMail extends BlankForestryModule
{
    @Nullable
    private static ItemRegistryMail items;
    @Nullable
    private static BlockRegistryMail blocks;
    
    public static ItemRegistryMail getItems() {
        Preconditions.checkNotNull((Object)ModuleMail.items);
        return ModuleMail.items;
    }
    
    public static BlockRegistryMail getBlocks() {
        Preconditions.checkNotNull((Object)ModuleMail.blocks);
        return ModuleMail.blocks;
    }
    
    @Override
    public void setupAPI() {
        (PostManager.postRegistry = new PostRegistry()).registerCarrier(new PostalCarrier(EnumAddressee.PLAYER));
        PostManager.postRegistry.registerCarrier(new PostalCarrier(EnumAddressee.TRADER));
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleMail.items = new ItemRegistryMail();
        ModuleMail.blocks = new BlockRegistryMail();
    }
    
    @Override
    public void preInit() {
        ModuleCore.rootCommand.addChildCommand(new CommandMail());
        if (Config.mailAlertEnabled) {
            MinecraftForge.EVENT_BUS.register((Object)new EventHandlerMailAlert());
        }
    }
    
    @Override
    public void registerTriggers() {
        MailTriggers.initialize();
    }
    
    @Override
    public void doInit() {
        final BlockRegistryMail blocks = getBlocks();
        blocks.mailbox.init();
        blocks.tradeStation.init();
        blocks.stampCollector.init();
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryMail();
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final ItemRegistryMail items = getItems();
        final BlockRegistryMail blocks = getBlocks();
        ItemStack stampGlue;
        ItemStack letterGlue;
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            stampGlue = beeItems.honeyDrop.getItemStack();
            letterGlue = beeItems.propolis.getWildcard();
        }
        else {
            stampGlue = new ItemStack(Items.field_151123_aH);
            letterGlue = new ItemStack(Items.field_151123_aH);
        }
        RecipeUtil.addShapelessRecipe("letter", items.letters.getItemStack(), Items.field_151121_aF, letterGlue);
        if (Config.craftingStampsEnabled) {
            for (final EnumStampDefinition stampDefinition : EnumStampDefinition.VALUES) {
                if (!Config.collectorStamps.contains(stampDefinition.getUid())) {
                    final ItemStack stamps = items.stamps.get(stampDefinition, 9);
                    RecipeUtil.addRecipe("stamps_" + stampDefinition.getUid(), stamps, "XXX", "###", "ZZZ", 'X', stampDefinition.getCraftingIngredient(), '#', Items.field_151121_aF, 'Z', stampGlue);
                    RecipeManagers.carpenterManager.addRecipe(10, Fluids.SEED_OIL.getFluid(300), ItemStack.field_190927_a, stamps, "XXX", "###", 'X', stampDefinition.getCraftingIngredient(), '#', Items.field_151121_aF);
                }
            }
        }
        RecipeUtil.addRecipe("letter_recycling", new ItemStack(Items.field_151121_aF), "###", '#', "emptiedLetter");
        RecipeManagers.carpenterManager.addRecipe(10, new FluidStack(FluidRegistry.WATER, 250), ItemStack.field_190927_a, items.letters.getItemStack(), "###", "###", '#', coreItems.woodPulp);
        RecipeUtil.addShapelessRecipe("catalogue", items.catalogue.getItemStack(), items.stamps.getWildcard(), new ItemStack(Items.field_151122_aG));
        RecipeUtil.addRecipe("mailbox", new ItemStack((Block)blocks.mailbox), " # ", "#Y#", "XXX", '#', "ingotTin", 'X', "chestWood", 'Y', coreItems.sturdyCasing);
        RecipeUtil.addRecipe("trade_station", new ItemStack((Block)blocks.tradeStation), "Z#Z", "#Y#", "XWX", '#', coreItems.tubes.get(EnumElectronTube.BRONZE, 1), 'X', "chestWood", 'Y', coreItems.sturdyCasing, 'Z', coreItems.tubes.get(EnumElectronTube.IRON, 1), 'W', ItemCircuitBoard.createCircuitboard(EnumCircuitBoardType.REFINED, null, new ICircuit[0]));
    }
    
    @Override
    public ISaveEventHandler getSaveEventHandler() {
        return new SaveEventHandlerMail();
    }
}
