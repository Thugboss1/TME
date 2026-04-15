// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.ForgeHooksClient;
import noppes.npcs.client.renderer.blocks.BlockCopyRenderer;
import noppes.npcs.client.renderer.blocks.BlockDoorRenderer;
import noppes.npcs.blocks.tiles.TileDoor;
import noppes.npcs.client.renderer.blocks.BlockScriptedRenderer;
import noppes.npcs.blocks.tiles.TileMailbox3;
import noppes.npcs.blocks.tiles.TileMailbox2;
import noppes.npcs.client.renderer.blocks.BlockMailboxRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import noppes.npcs.client.renderer.blocks.BlockCarpentryBenchRenderer;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.BlockDoor;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraftforge.client.event.ModelRegistryEvent;
import noppes.npcs.controllers.RecipeController;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.block.BlockDispenser;
import noppes.npcs.items.ItemNpcBlock;
import noppes.npcs.items.ItemSoulstoneFilled;
import noppes.npcs.items.ItemSoulstoneEmpty;
import noppes.npcs.items.ItemScriptedDoor;
import noppes.npcs.items.ItemTeleporter;
import noppes.npcs.items.ItemMounter;
import noppes.npcs.items.ItemNpcMovingPath;
import noppes.npcs.items.ItemNpcScripter;
import noppes.npcs.items.ItemNpcCloner;
import noppes.npcs.items.ItemNpcWand;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import noppes.npcs.blocks.BlockCarpentryBench;
import noppes.npcs.blocks.BlockCopy;
import noppes.npcs.blocks.BlockBuilder;
import noppes.npcs.blocks.BlockScriptedDoor;
import noppes.npcs.blocks.BlockScripted;
import noppes.npcs.blocks.BlockBorder;
import noppes.npcs.blocks.BlockWaypoint;
import noppes.npcs.blocks.BlockMailbox;
import net.minecraft.creativetab.CreativeTabs;
import noppes.npcs.blocks.BlockNpcRedstone;
import noppes.npcs.blocks.tiles.TileBorder;
import noppes.npcs.blocks.tiles.TileCopy;
import noppes.npcs.blocks.tiles.TileBuilder;
import noppes.npcs.blocks.tiles.TileScriptedDoor;
import noppes.npcs.blocks.tiles.TileScripted;
import noppes.npcs.blocks.tiles.TileWaypoint;
import noppes.npcs.blocks.tiles.TileMailbox;
import noppes.npcs.blocks.tiles.TileBlockAnvil;
import noppes.npcs.blocks.tiles.TileRedstoneBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.Block;
import noppes.npcs.items.ItemNbtBook;
import noppes.npcs.items.ItemScripted;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("customnpcs")
public class CustomItems
{
    @GameRegistry.ObjectHolder("npcwand")
    public static final Item wand;
    @GameRegistry.ObjectHolder("npcmobcloner")
    public static final Item cloner;
    @GameRegistry.ObjectHolder("npcscripter")
    public static final Item scripter;
    @GameRegistry.ObjectHolder("npcmovingpath")
    public static final Item moving;
    @GameRegistry.ObjectHolder("npcmounter")
    public static final Item mount;
    @GameRegistry.ObjectHolder("npcteleporter")
    public static final Item teleporter;
    @GameRegistry.ObjectHolder("npcscripteddoortool")
    public static final Item scriptedDoorTool;
    @GameRegistry.ObjectHolder("scripted_item")
    public static final ItemScripted scripted_item;
    @GameRegistry.ObjectHolder("nbt_book")
    public static final ItemNbtBook nbt_book;
    @GameRegistry.ObjectHolder("npcsoulstoneempty")
    public static final Item soulstoneEmpty;
    @GameRegistry.ObjectHolder("npcsoulstonefilled")
    public static final Item soulstoneFull;
    @GameRegistry.ObjectHolder("npcredstoneblock")
    public static final Block redstoneBlock;
    @GameRegistry.ObjectHolder("npcmailbox")
    public static final Block mailbox;
    @GameRegistry.ObjectHolder("npcwaypoint")
    public static final Block waypoint;
    @GameRegistry.ObjectHolder("npcborder")
    public static final Block border;
    @GameRegistry.ObjectHolder("npcscripted")
    public static final Block scripted;
    @GameRegistry.ObjectHolder("npcscripteddoor")
    public static final Block scriptedDoor;
    @GameRegistry.ObjectHolder("npcbuilderblock")
    public static final Block builder;
    @GameRegistry.ObjectHolder("npccopyblock")
    public static final Block copy;
    @GameRegistry.ObjectHolder("npccarpentybench")
    public static final Block carpentyBench;
    public static CreativeTabNpcs tab;
    
    public static void load() {
        MinecraftForge.EVENT_BUS.register((Object)new CustomItems());
    }
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        GameRegistry.registerTileEntity((Class)TileRedstoneBlock.class, "TileRedstoneBlock");
        GameRegistry.registerTileEntity((Class)TileBlockAnvil.class, "TileBlockAnvil");
        GameRegistry.registerTileEntity((Class)TileMailbox.class, "TileMailbox");
        GameRegistry.registerTileEntity((Class)TileWaypoint.class, "TileWaypoint");
        GameRegistry.registerTileEntity((Class)TileScripted.class, "TileNPCScripted");
        GameRegistry.registerTileEntity((Class)TileScriptedDoor.class, "TileNPCScriptedDoor");
        GameRegistry.registerTileEntity((Class)TileBuilder.class, "TileNPCBuilder");
        GameRegistry.registerTileEntity((Class)TileCopy.class, "TileNPCCopy");
        GameRegistry.registerTileEntity((Class)TileBorder.class, "TileNPCBorder");
        final Block redstoneBlock = new BlockNpcRedstone().func_149711_c(50.0f).func_149752_b(2000.0f).func_149663_c("npcredstoneblock").func_149647_a((CreativeTabs)CustomItems.tab);
        final Block mailbox = new BlockMailbox().func_149663_c("npcmailbox").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block waypoint = new BlockWaypoint().func_149663_c("npcwaypoint").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block border = new BlockBorder().func_149663_c("npcborder").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block scripted = new BlockScripted().func_149663_c("npcscripted").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block scriptedDoor = new BlockScriptedDoor().func_149663_c("npcscripteddoor").func_149711_c(5.0f).func_149752_b(10.0f);
        final Block builder = new BlockBuilder().func_149663_c("npcbuilderblock").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block copy = new BlockCopy().func_149663_c("npccopyblock").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        final Block carpentyBench = new BlockCarpentryBench().func_149663_c("npccarpentybench").func_149711_c(5.0f).func_149752_b(10.0f).func_149647_a((CreativeTabs)CustomItems.tab);
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Block[] { redstoneBlock, carpentyBench, mailbox, waypoint, border, scripted, scriptedDoor, builder, copy });
    }
    
    @SubscribeEvent
    public void registerItems(final RegistryEvent.Register<Item> event) {
        final Item wand = new ItemNpcWand().func_77655_b("npcwand").func_77664_n();
        final Item cloner = new ItemNpcCloner().func_77655_b("npcmobcloner").func_77664_n();
        final Item scripter = new ItemNpcScripter().func_77655_b("npcscripter").func_77664_n();
        final Item moving = new ItemNpcMovingPath().func_77655_b("npcmovingpath").func_77664_n();
        final Item mount = new ItemMounter().func_77655_b("npcmounter").func_77664_n();
        final Item teleporter = new ItemTeleporter().func_77655_b("npcteleporter").func_77664_n();
        final Item scriptedDoorTool = new ItemScriptedDoor(CustomItems.scriptedDoor).func_77655_b("npcscripteddoortool").func_77664_n();
        final Item soulstoneEmpty = new ItemSoulstoneEmpty().func_77655_b("npcsoulstoneempty").func_77637_a((CreativeTabs)CustomItems.tab);
        final Item soulstoneFull = new ItemSoulstoneFilled().func_77655_b("npcsoulstonefilled");
        final Item scripted_item = new ItemScripted().func_77655_b("scripted_item");
        final Item nbt_book = new ItemNbtBook().func_77655_b("nbt_book");
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { wand, cloner, scripter, moving, mount, teleporter, scriptedDoorTool, soulstoneEmpty, soulstoneFull, scripted_item, nbt_book });
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemNpcBlock(CustomItems.redstoneBlock), (Item)new ItemNpcBlock(CustomItems.carpentyBench), new ItemNpcBlock(CustomItems.mailbox).func_77627_a(true), (Item)new ItemNpcBlock(CustomItems.waypoint), (Item)new ItemNpcBlock(CustomItems.border), (Item)new ItemNpcBlock(CustomItems.scripted), (Item)new ItemNpcBlock(CustomItems.scriptedDoor), (Item)new ItemNpcBlock(CustomItems.builder), (Item)new ItemNpcBlock(CustomItems.copy) });
        CustomItems.tab.item = wand;
        BlockDispenser.field_149943_a.func_82595_a((Object)soulstoneFull, (Object)new BehaviorDefaultDispenseItem() {
            public ItemStack func_82487_b(final IBlockSource source, final ItemStack item) {
                final EnumFacing enumfacing = (EnumFacing)source.func_189992_e().func_177229_b((IProperty)BlockDispenser.field_176441_a);
                final double x = source.func_82615_a() + enumfacing.func_82601_c();
                final double z = source.func_82616_c() + enumfacing.func_82599_e();
                ItemSoulstoneFilled.Spawn(null, item, source.func_82618_k(), new BlockPos(x, source.func_82617_b(), z));
                item.func_77979_a(1);
                return item;
            }
        });
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        RecipeController.Registry = (IForgeRegistry<IRecipe>)event.getRegistry();
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void registerModels(final ModelRegistryEvent event) {
        ModelLoader.setCustomStateMapper(CustomItems.mailbox, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockMailbox.ROTATION, (IProperty)BlockMailbox.TYPE }).func_178441_a());
        ModelLoader.setCustomStateMapper(CustomItems.scriptedDoor, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockDoor.field_176522_N }).func_178441_a());
        ModelLoader.setCustomStateMapper(CustomItems.builder, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockBuilder.ROTATION }).func_178441_a());
        ModelLoader.setCustomStateMapper(CustomItems.carpentyBench, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockCarpentryBench.ROTATION }).func_178441_a());
        ModelLoader.setCustomModelResourceLocation(CustomItems.wand, 0, new ModelResourceLocation("customnpcs:npcwand", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.cloner, 0, new ModelResourceLocation("customnpcs:npcmobcloner", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.scripter, 0, new ModelResourceLocation("customnpcs:npcscripter", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.moving, 0, new ModelResourceLocation("customnpcs:npcmovingpath", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.mount, 0, new ModelResourceLocation("customnpcs:npcmounter", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.teleporter, 0, new ModelResourceLocation("customnpcs:npcteleporter", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.scriptedDoorTool, 0, new ModelResourceLocation("customnpcs:npcscripteddoortool", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.soulstoneEmpty, 0, new ModelResourceLocation("customnpcs:npcsoulstoneempty", "inventory"));
        ModelLoader.setCustomModelResourceLocation(CustomItems.soulstoneFull, 0, new ModelResourceLocation("customnpcs:npcsoulstonefilled", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)CustomItems.scripted_item, 0, new ModelResourceLocation("customnpcs:scripted_item", "inventory"));
        ModelLoader.setCustomModelResourceLocation((Item)CustomItems.nbt_book, 0, new ModelResourceLocation("customnpcs:nbt_book", "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.redstoneBlock), 0, new ModelResourceLocation(CustomItems.redstoneBlock.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.mailbox), 0, new ModelResourceLocation(CustomItems.mailbox.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.mailbox), 1, new ModelResourceLocation(CustomItems.mailbox.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.mailbox), 2, new ModelResourceLocation(CustomItems.mailbox.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.waypoint), 0, new ModelResourceLocation(CustomItems.waypoint.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.border), 0, new ModelResourceLocation(CustomItems.border.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.scripted), 0, new ModelResourceLocation(CustomItems.scripted.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.scriptedDoor), 0, new ModelResourceLocation(CustomItems.scriptedDoor.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.builder), 0, new ModelResourceLocation(CustomItems.builder.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.copy), 0, new ModelResourceLocation(CustomItems.copy.getRegistryName(), "inventory"));
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(CustomItems.carpentyBench), 0, new ModelResourceLocation(CustomItems.carpentyBench.getRegistryName(), "inventory"));
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileBlockAnvil.class, (TileEntitySpecialRenderer)new BlockCarpentryBenchRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileMailbox.class, (TileEntitySpecialRenderer)new BlockMailboxRenderer(0));
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileMailbox2.class, (TileEntitySpecialRenderer)new BlockMailboxRenderer(1));
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileMailbox3.class, (TileEntitySpecialRenderer)new BlockMailboxRenderer(2));
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileScripted.class, (TileEntitySpecialRenderer)new BlockScriptedRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileDoor.class, (TileEntitySpecialRenderer)new BlockDoorRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCopy.class, (TileEntitySpecialRenderer)new BlockCopyRenderer());
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a(CustomItems.carpentyBench), 0, (Class)TileBlockAnvil.class);
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a(CustomItems.mailbox), 0, (Class)TileMailbox.class);
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a(CustomItems.mailbox), 1, (Class)TileMailbox2.class);
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a(CustomItems.mailbox), 2, (Class)TileMailbox3.class);
    }
    
    static {
        wand = null;
        cloner = null;
        scripter = null;
        moving = null;
        mount = null;
        teleporter = null;
        scriptedDoorTool = null;
        scripted_item = null;
        nbt_book = null;
        soulstoneEmpty = null;
        soulstoneFull = null;
        redstoneBlock = null;
        mailbox = null;
        waypoint = null;
        border = null;
        scripted = null;
        scriptedDoor = null;
        builder = null;
        copy = null;
        carpentyBench = null;
        CustomItems.tab = new CreativeTabNpcs("cnpcs");
    }
}
